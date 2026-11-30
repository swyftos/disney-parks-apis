package com.disney.wdpro.hybrid_framework.model;

import com.disney.wdpro.support.dialog.Banner;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BannerModel {
    private String message;
    private String title;

    @SerializedName("bannerType")
    private int type;

    public BannerModel(String str, String str2, int i) {
        this.message = str;
        this.title = str2;
        this.type = i;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTitle() {
        return this.title;
    }

    public Banner.Hierarchy getType() {
        int i = this.type;
        if (i == 0) {
            return Banner.Hierarchy.SERVICE_ERROR;
        }
        if (i == 1) {
            return Banner.Hierarchy.POSITIVE_ALERT;
        }
        if (i != 2) {
            return i != 3 ? Banner.Hierarchy.SERVICE_ERROR : Banner.Hierarchy.TRANSACTIONAL;
        }
        return Banner.Hierarchy.PROMOTIONAL_ALERT;
    }
}
