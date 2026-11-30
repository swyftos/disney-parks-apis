package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.dto.FacetGroupWrapperDTO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.dto.FacilityDTO;
import com.disney.wdpro.facility.dto.ProductVersionDTO;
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
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AssembleFacilityDecoder implements Decoder {
    public static final String ASSEMBLE_KEY = "data";
    public static final String ASSEMBLE_KEY_CLIENT = "clientVersionId";
    public static final String ASSEMBLE_KEY_CURRENT = "currentVersionId";
    public static final String ASSEMBLE_KEY_FACILITY = "facility";
    public static final int BATCH_SIZE = 1;
    public static final String FACILITIES_KEY_ADDED = "added";
    public static final String FACILITIES_KEY_DUMMY_TYPES = "dummyTypes";
    public static final String FACILITIES_KEY_FACET_GROUPS = "facetGroups";
    public static final String FACILITIES_KEY_REMOVED = "removed";
    public static final String FACILITIES_KEY_TAG_GROUPS = "tagGroups";
    public static final String FACILITIES_KEY_UPDATED = "updated";
    public FacilityUpdateDAO dao;
    public ReportWriter syncReportWriter;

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
    public AssembleFacilityDecoder(FacilityUpdateDAO facilityUpdateDAO, ReportWriter reportWriter) {
        this.dao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.syncReportWriter = reportWriter;
    }

    private void handleAssembleFacility(Gson gson, JsonReader jsonReader) throws IOException {
        ProductVersionDTO productVersionDTO = new ProductVersionDTO();
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.peek() != JsonToken.NAME) {
                    jsonReader.skipValue();
                } else if ("facility".equals(jsonReader.nextName())) {
                    productVersionDTO.setType("facility");
                    handleFacilityDelta(gson, jsonReader, productVersionDTO);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (JsonSyntaxException | IllegalStateException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private void handleDummyTypes(Gson gson, JsonReader jsonReader) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (FACILITIES_KEY_DUMMY_TYPES.equals(jsonReader.nextName())) {
                    handleFacilityTypes(gson, jsonReader, arrayListNewArrayList);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (IOException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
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

    private void handleFacilityDelta(Gson gson, JsonReader jsonReader, ProductVersionDTO productVersionDTO) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (ASSEMBLE_KEY_CLIENT.equals(strNextName)) {
                    productVersionDTO.setClientVersionId(jsonReader.nextString());
                } else if (ASSEMBLE_KEY_CURRENT.equals(strNextName)) {
                    productVersionDTO.setCurrentVersionId(jsonReader.nextString());
                } else if (FACILITIES_KEY_ADDED.equals(strNextName)) {
                    handleFacilityUpdate(gson, jsonReader, arrayListNewArrayList);
                } else if (FACILITIES_KEY_UPDATED.equals(strNextName)) {
                    handleFacilityUpdate(gson, jsonReader, arrayListNewArrayList);
                } else if (FACILITIES_KEY_REMOVED.equals(strNextName)) {
                    List<String> list = (List) gson.fromJson(jsonReader, new TypeToken<List<String>>() { // from class: com.disney.wdpro.facility.business.AssembleFacilityDecoder.1
                    }.getType());
                    if (list.size() > 0) {
                        this.dao.deleteFacilities(list);
                        ReportWriter reportWriter = this.syncReportWriter;
                        if (reportWriter != null) {
                            reportWriter.writeLine("Deleted facilities: " + Arrays.toString(list.toArray()));
                        }
                    }
                } else if (FACILITIES_KEY_FACET_GROUPS.equals(strNextName)) {
                    handleFacetGroups(gson, jsonReader);
                } else if (FACILITIES_KEY_TAG_GROUPS.equals(strNextName)) {
                    handleTagGroups(gson, jsonReader);
                } else if (FACILITIES_KEY_DUMMY_TYPES.equals(strNextName)) {
                    handleDummyTypes(gson, jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            this.dao.insertAssembleProductionVersion(productVersionDTO);
            jsonReader.endObject();
        } catch (Exception e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private void handleFacilityTypes(Gson gson, JsonReader jsonReader, List<FacilityCategoryDTO> list) throws IOException {
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                FacilityCategoryDTO facilityCategoryDTO = (FacilityCategoryDTO) gson.fromJson(jsonReader, FacilityCategoryDTO.class);
                list.add(facilityCategoryDTO);
                writeReport("TypeParsed: " + facilityCategoryDTO.getName());
            }
            this.dao.insertAssembleFacilityCategories(list);
            this.dao.insertAssembleFacilitiesOrder(list);
            jsonReader.endArray();
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private int handleFacilityUpdate(Gson gson, JsonReader jsonReader, List<FacilityDTO> list) {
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
        } catch (JsonSyntaxException | IOException | IllegalStateException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
            return i;
        }
    }

    private void handleTagGroups(Gson gson, JsonReader jsonReader) throws IOException {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                jsonReader.nextName();
                FacetGroupWrapperDTO facetGroupWrapperDTO = (FacetGroupWrapperDTO) gson.fromJson(jsonReader, FacetGroupWrapperDTO.class);
                for (String str : facetGroupWrapperDTO.getTypes()) {
                    writeReport("Processing facet groups for facility type: " + str);
                    this.dao.insertOrUpdateTagGroupsForFacilityType(facetGroupWrapperDTO.getFacetGroups(), str);
                }
            }
            jsonReader.endObject();
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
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
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    try {
                        if (jsonReader.peek() != JsonToken.NAME) {
                            jsonReader.skipValue();
                        } else if ("data".equals(jsonReader.nextName())) {
                            handleAssembleFacility(gsonCreate, jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    } catch (IllegalStateException e) {
                        e.getMessage();
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                this.dao.reOrderFacets();
                System.currentTimeMillis();
                writeReport("---------------------------------");
                writeReport("COMPLETED");
                writeReport("---------------------------------");
            } finally {
                Closeables.close(inputStream, true);
            }
        } catch (JsonSyntaxException e2) {
            ReportWriter reportWriter = this.syncReportWriter;
            if (reportWriter != null) {
                reportWriter.writeLine("Parse ERROR:" + e2.getMessage());
            }
        }
        return null;
    }

    public void writeReport(String str) {
        ReportWriter reportWriter = this.syncReportWriter;
        if (reportWriter != null) {
            reportWriter.writeLine(str);
        }
    }
}
