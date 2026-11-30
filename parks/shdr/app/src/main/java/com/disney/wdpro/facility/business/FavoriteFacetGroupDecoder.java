package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.dto.FacetGroupWrapperDTO;
import com.disney.wdpro.httpclient.Decoder;
import com.google.common.base.Preconditions;
import com.google.common.io.Closeables;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FavoriteFacetGroupDecoder implements Decoder {
    public FacilityUpdateDAO dao;
    public ReportWriter syncReportWriter;

    @Inject
    public FavoriteFacetGroupDecoder(FacilityUpdateDAO facilityUpdateDAO, ReportWriter reportWriter) {
        this.dao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.syncReportWriter = reportWriter;
    }

    private void handleFavoriteFacetGroups(Gson gson, JsonReader jsonReader) throws IOException {
        FacetGroupWrapperDTO facetGroupWrapperDTO = (FacetGroupWrapperDTO) gson.fromJson(jsonReader, FacetGroupWrapperDTO.class);
        for (String str : facetGroupWrapperDTO.getTypes()) {
            writeReport("Processing facet groups for facility type: " + str);
            this.dao.insertOrUpdateFacetGroupsForFacilityType(facetGroupWrapperDTO.getFacetGroups(), str);
        }
    }

    @Override // com.disney.wdpro.httpclient.Decoder
    public Object decode(InputStream inputStream, Type type) throws IOException {
        writeReport("-----------------------------------------------------------");
        writeReport("process FavoriteAPI response (parse and insert)");
        writeReport("------------------------------------------------------------");
        System.currentTimeMillis();
        try {
            try {
                handleFavoriteFacetGroups(new GsonBuilder().create(), new JsonReader(new InputStreamReader(inputStream, "UTF-8")));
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

    public void writeReport(String str) {
        ReportWriter reportWriter = this.syncReportWriter;
        if (reportWriter != null) {
            reportWriter.writeLine(str);
        }
    }
}
