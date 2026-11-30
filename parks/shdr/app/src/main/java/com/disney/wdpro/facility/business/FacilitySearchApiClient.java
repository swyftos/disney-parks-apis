package com.disney.wdpro.facility.business;

import com.disney.wdpro.facility.model.Facility;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacilitySearchApiClient {
    public static final String DESTINATION_DLP = "dlp;entityType=destination";
    public static final String DESTINATION_DLR = "80008297;entityType=destination";
    public static final String DESTINATION_HKDL = "hkdl;entityType=destination";
    public static final String DESTINATION_SHDR = "shdr;entityType=destination";
    public static final String DESTINATION_WDW = "80007798;entityType=destination";

    List<Facility> distanceLimitBasedSearch(String str, String str2, double d, double d2, int i);

    List<Facility> search(String str, String str2);
}
