package com.disney.wdpro.service.business;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum DestinationCode {
    WDW(APIConstants.UrlParams.WDW, APIConstants.Parks.DESTINATION_ID_WDW),
    DLR(APIConstants.UrlParams.DLR, APIConstants.Parks.DESTINATION_ID_DLR),
    HKDL("HKDL", "hkdl;entityType=destination"),
    DCL(APIConstants.UrlParams.DCL, "");

    private String destCode;
    private String oneSourceId;

    DestinationCode(String str, String str2) {
        this.destCode = str;
        this.oneSourceId = str2;
    }

    public String getDestinationCode() {
        return this.destCode;
    }

    public String getOneSourceId() {
        return this.oneSourceId;
    }
}
