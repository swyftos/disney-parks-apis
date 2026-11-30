package com.disney.wdpro.park.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SplashAnimationEntry {
    private String createDate;

    @SerializedName("properties")
    private SplashAnimationEntryProperties splashAnimationEntryProperties;
    private String updateDate;

    public String getCreateDate() {
        return this.createDate;
    }

    public SplashAnimationEntryProperties getSplashAnimationEntryProperties() {
        return this.splashAnimationEntryProperties;
    }

    public String getUpdateDate() {
        return this.updateDate;
    }
}
