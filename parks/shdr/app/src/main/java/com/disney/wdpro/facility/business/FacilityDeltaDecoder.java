package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.dto.FacetGroupWrapperDTO;
import com.disney.wdpro.facility.dto.FacilityDTO;
import com.disney.wdpro.httpclient.Decoder;
import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.io.Closeables;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDeltaDecoder implements Decoder {
    private static final int BATCH_SIZE = 1;
    private static final String FACILITIES_KEY_ADDED = "added";
    private static final String FACILITIES_KEY_FACET_GROUPS = "facetGroups";
    private static final String FACILITIES_KEY_REMOVED = "removed";
    private static final String FACILITIES_KEY_UPDATED = "updated";
    private FacilityUpdateDAO dao;
    private ReportWriter syncReportWriter;

    static class EntityTypeEnumAdapter implements JsonDeserializer {
        EntityTypeEnumAdapter() {
        }

        @Override // com.google.gson.JsonDeserializer
        public FacilityDTO.DataFacilityType deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            if (jsonElement != null) {
                return FacilityDTO.DataFacilityType.get(jsonElement.getAsString());
            }
            throw new JsonParseException("json is null");
        }
    }

    static class NonControlCharacterStringAdapter implements JsonDeserializer {
        NonControlCharacterStringAdapter() {
        }

        @Override // com.google.gson.JsonDeserializer
        public String deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            if (jsonElement != null) {
                return CharMatcher.javaIsoControl().removeFrom(jsonElement.getAsString());
            }
            throw new JsonParseException("json is null");
        }
    }

    @Inject
    public FacilityDeltaDecoder(FacilityUpdateDAO facilityUpdateDAO, ReportWriter reportWriter) {
        this.dao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.syncReportWriter = reportWriter;
    }

    private void handleFacetGroups(Gson gson, JsonReader jsonReader) throws IOException {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                jsonReader.nextName();
                FacetGroupWrapperDTO facetGroupWrapperDTO = (FacetGroupWrapperDTO) gson.fromJson(jsonReader, FacetGroupWrapperDTO.class);
                for (String str : facetGroupWrapperDTO.getTypes()) {
                    writeReport("Processing facet groups for facility type: " + str);
                    this.dao.insertOrUpdateFacetGroupsForFacilityType(facetGroupWrapperDTO.getFacetGroups(), str);
                }
            }
            jsonReader.endObject();
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private int handleFacilityUpdate(Gson gson, JsonReader jsonReader, List<FacilityDTO> list) throws IOException {
        int i = 0;
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                FacilityDTO facilityDTO = (FacilityDTO) gson.fromJson(jsonReader, FacilityDTO.class);
                list.add(facilityDTO);
                i++;
                writeReport("Parsed: " + facilityDTO.getId());
                if (list.size() >= 1) {
                    this.dao.insertFacilities(list);
                    list.clear();
                }
            }
            jsonReader.endArray();
            return i;
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
            return i;
        }
    }

    private void writeReport(String str) {
        ReportWriter reportWriter = this.syncReportWriter;
        if (reportWriter != null) {
            reportWriter.writeLine(str);
        }
    }

    @Override // com.disney.wdpro.httpclient.Decoder
    public Object decode(InputStream inputStream, Type type) throws IOException {
        writeReport("-----------------------------------------------------------");
        writeReport("process facilities response (parse and insert/update/delete)");
        writeReport("------------------------------------------------------------");
        System.currentTimeMillis();
        try {
            try {
                JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(FacilityDTO.DataFacilityType.class, new EntityTypeEnumAdapter());
                gsonBuilder.registerTypeAdapter(String.class, new NonControlCharacterStringAdapter());
                Gson gsonCreate = gsonBuilder.create();
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                jsonReader.beginObject();
                int iHandleFacilityUpdate = 0;
                int iHandleFacilityUpdate2 = 0;
                int i = 0;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    if ("added".equals(strNextName)) {
                        iHandleFacilityUpdate = handleFacilityUpdate(gsonCreate, jsonReader, arrayListNewArrayList);
                    } else if ("updated".equals(strNextName)) {
                        iHandleFacilityUpdate2 = handleFacilityUpdate(gsonCreate, jsonReader, arrayListNewArrayList);
                    } else if ("removed".equals(strNextName)) {
                        List<String> list = (List) gsonCreate.fromJson(jsonReader, new TypeToken<List<String>>() { // from class: com.disney.wdpro.facility.business.FacilityDeltaDecoder.1
                        }.getType());
                        int size = list.size();
                        if (size > 0) {
                            this.dao.deleteFacilities(list);
                            ReportWriter reportWriter = this.syncReportWriter;
                            if (reportWriter != null) {
                                reportWriter.writeLine("Deleted facilities: " + Arrays.toString(list.toArray()));
                            }
                        }
                        i = size;
                    } else if ("facetGroups".equals(strNextName)) {
                        handleFacetGroups(gsonCreate, jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                this.dao.reOrderFacets();
                System.currentTimeMillis();
                writeReport("---------------------------------");
                writeReport("COMPLETED");
                writeReport("inserted:" + iHandleFacilityUpdate);
                writeReport("updated:" + iHandleFacilityUpdate2);
                writeReport("deleted :" + i);
                writeReport("---------------------------------");
            } catch (JsonSyntaxException e) {
                ReportWriter reportWriter2 = this.syncReportWriter;
                if (reportWriter2 != null) {
                    reportWriter2.writeLine("Parse ERROR:" + e.getMessage());
                }
            }
            return null;
        } finally {
            Closeables.close(inputStream, true);
        }
    }
}
