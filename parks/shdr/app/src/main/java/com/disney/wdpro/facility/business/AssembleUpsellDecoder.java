package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.dao.FacilityUpdateDAO;
import com.disney.wdpro.facility.dto.CouponDTO;
import com.disney.wdpro.facility.dto.TicketsDTO;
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
public class AssembleUpsellDecoder implements Decoder {
    public static final String ASSEMBLE_UPSELL_KEY = "data";
    public static final String ASSEMBLE_UPSELL_KEY_COMPLIMENT = "complimentaryPass";
    public static final String ASSEMBLE_UPSELL_KEY_COUPONS = "couponProduct";
    public static final String ASSEMBLE_UPSELL_KEY_DPA = "disneyPremierAccess";
    public static final String ASSEMBLE_UPSELL_KEY_ECOUPON = "ecoupon";
    public static final String ASSEMBLE_UPSELL_KEY_FACILITY = "facility";
    public static final String ASSEMBLE_UPSELL_KEY_FAST_PASS = "FastPass";
    public static final String ASSEMBLE_UPSELL_KEY_THEME_PARK = "ThemePark";
    public static final int BATCH_SIZE = 1;
    private static final String PHOTO_PASS_TYPE = "PhotoPass";
    private static final String TOILETS_TYPE = "Toilets";
    public FacilityUpdateDAO dao;
    public String dummyType;
    public String facilityId;
    public ReportWriter syncReportWriter;

    @Inject
    public AssembleUpsellDecoder(FacilityUpdateDAO facilityUpdateDAO, ReportWriter reportWriter) {
        this.dao = (FacilityUpdateDAO) Preconditions.checkNotNull(facilityUpdateDAO);
        this.syncReportWriter = reportWriter;
    }

    private void deleteFacilityCoupons(String str, String str2) {
        if (isNeedDeleteFacilityCoupon(str)) {
            this.dao.deleteFacilityCoupons(str2);
        }
    }

    private int handleCouponsUpdate(Gson gson, JsonReader jsonReader, List<CouponDTO> list) throws IOException {
        int i = 0;
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                CouponDTO couponDTO = (CouponDTO) gson.fromJson(jsonReader, CouponDTO.class);
                list.add(couponDTO);
                i++;
                writeReport("Parsed: " + couponDTO.getProductTypeId());
            }
            if (list.size() >= 1) {
                this.dao.updateRelatedCoupons(list, this.facilityId);
                list.clear();
            } else {
                deleteFacilityCoupons(this.dummyType, this.facilityId);
            }
            jsonReader.endArray();
            return i;
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
            return i;
        }
    }

    private void handleDPADelta(Gson gson, JsonReader jsonReader) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            jsonReader.beginObject();
            boolean z = false;
            while (jsonReader.hasNext()) {
                if ("FastPass".equals(jsonReader.nextName())) {
                    handleRelatedTicketsUpdate(gson, jsonReader, arrayListNewArrayList);
                    z = true;
                } else {
                    jsonReader.skipValue();
                }
            }
            if (!z) {
                this.dao.deleteFacilityTickets(this.facilityId);
            }
            jsonReader.endObject();
        } catch (IOException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private void handleECouponDelta(Gson gson, JsonReader jsonReader) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            jsonReader.beginObject();
            boolean z = false;
            while (jsonReader.hasNext()) {
                if (ASSEMBLE_UPSELL_KEY_COUPONS.equals(jsonReader.nextName())) {
                    handleCouponsUpdate(gson, jsonReader, arrayListNewArrayList);
                    z = true;
                } else {
                    jsonReader.skipValue();
                }
            }
            if (!z) {
                deleteFacilityCoupons(this.dummyType, this.facilityId);
            }
            jsonReader.endObject();
        } catch (IOException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private int handleRelatedTicketsUpdate(Gson gson, JsonReader jsonReader, List<TicketsDTO> list) throws IOException {
        int i = 0;
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                TicketsDTO ticketsDTO = (TicketsDTO) gson.fromJson(jsonReader, TicketsDTO.class);
                list.add(ticketsDTO);
                i++;
                writeReport("Parsed: " + ticketsDTO.getProductTypeId());
            }
            if (list.size() >= 1) {
                this.dao.updateRelatedTickets(list, this.facilityId);
                list.clear();
            } else {
                this.dao.deleteFacilityTickets(this.facilityId);
            }
            jsonReader.endArray();
            return i;
        } catch (JsonSyntaxException e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
            return i;
        }
    }

    private void handleUpsellFacilityDelta(Gson gson, JsonReader jsonReader) {
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (ASSEMBLE_UPSELL_KEY_DPA.equals(strNextName)) {
                    handleDPADelta(gson, jsonReader);
                } else if (ASSEMBLE_UPSELL_KEY_ECOUPON.equals(strNextName)) {
                    handleECouponDelta(gson, jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            writeReport("Parse ERROR exception:" + e.getMessage());
        }
    }

    private boolean isNeedDeleteFacilityCoupon(String str) {
        return ("Toilets".equalsIgnoreCase(str) || "PhotoPass".equalsIgnoreCase(str)) ? false : true;
    }

    @Override // com.disney.wdpro.httpclient.Decoder
    public Object decode(InputStream inputStream, Type type) throws IOException {
        writeReport("-----------------------------------------------------------");
        writeReport("process UpsellAPI response (parse and insert)");
        writeReport("------------------------------------------------------------");
        System.currentTimeMillis();
        try {
            try {
                JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                Gson gsonCreate = new GsonBuilder().create();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("facility".equals(jsonReader.nextName())) {
                        handleUpsellFacilityDelta(gsonCreate, jsonReader);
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

    public void inputDate(String str, String str2) {
        this.facilityId = str;
        this.dummyType = str2;
    }

    public void writeReport(String str) {
        ReportWriter reportWriter = this.syncReportWriter;
        if (reportWriter != null) {
            reportWriter.writeLine(str);
        }
    }
}
