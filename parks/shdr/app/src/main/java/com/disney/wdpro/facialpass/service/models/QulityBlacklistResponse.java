package com.disney.wdpro.facialpass.service.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class QulityBlacklistResponse {
    String imageData;
    boolean inBlacklist;
    String qualityData;
    String qualityResult;

    public String getImageData() {
        return this.imageData;
    }

    public String getImageQualityData() {
        return this.qualityData;
    }

    public String getQuality() {
        return this.qualityResult;
    }

    public boolean isInBlacklist() {
        return this.inBlacklist;
    }
}
