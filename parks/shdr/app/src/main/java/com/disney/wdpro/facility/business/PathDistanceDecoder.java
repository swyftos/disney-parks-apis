package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.dto.PathResultDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.httpclient.Decoder;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PathDistanceDecoder implements Decoder {
    public static final String PATH_DISTANCE_RESULT = "result";
    public FacilityDAO dao;
    private List<Facility> facilities;
    public ReportWriter syncReportWriter;
    public FacilityUpdateDAO updateDao;

    @Inject
    public PathDistanceDecoder(FacilityUpdateDAO facilityUpdateDAO, FacilityDAO facilityDAO, ReportWriter reportWriter) {
        this.updateDao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.dao = (FacilityDAO) Preconditions.checkNotNull(facilityDAO);
        this.syncReportWriter = reportWriter;
    }

    private void handlePathDistance(Gson gson, JsonReader jsonReader, List<PathResultDTO> list) throws IOException {
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                PathResultDTO pathResultDTO = (PathResultDTO) gson.fromJson(jsonReader, PathResultDTO.class);
                list.add(pathResultDTO);
                writeReport("DistanceParsed: " + pathResultDTO.getDistance());
            }
            if (list.size() == this.facilities.size()) {
                for (int i = 0; i < this.facilities.size(); i++) {
                    this.facilities.get(i).setDistance(list.get(i).getDistance().getValue() + "");
                }
            }
            this.updateDao.updateFacilityDistances(this.facilities);
            jsonReader.endArray();
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    @Override // com.disney.wdpro.httpclient.Decoder
    public Object decode(InputStream inputStream, Type type) throws IOException {
        writeReport("-----------------------------------------------------------");
        writeReport("process pathDistance response");
        writeReport("------------------------------------------------------------");
        System.currentTimeMillis();
        try {
            try {
                JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                Gson gsonCreate = new GsonBuilder().create();
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("result".equals(jsonReader.nextName())) {
                        handlePathDistance(gsonCreate, jsonReader, arrayListNewArrayList);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                System.currentTimeMillis();
                writeReport("---------------------------------");
                writeReport("COMPLETED");
                writeReport("---------------------------------");
            } catch (JsonSyntaxException e) {
                ReportWriter reportWriter = this.syncReportWriter;
                if (reportWriter != null) {
                    reportWriter.writeLine("Parse ERROR:" + e.getMessage());
                }
            }
            return null;
        } finally {
            Closeables.close(inputStream, true);
        }
    }

    public void setFacilities(List<Facility> list) {
        this.facilities = list;
    }

    public void writeReport(String str) {
        ReportWriter reportWriter = this.syncReportWriter;
        if (reportWriter != null) {
            reportWriter.writeLine(str);
        }
    }
}
