package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Descriptions implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private com.google.common.base.m<DescriptionItem> mobileLong = com.google.common.base.m.a();

    @SerializedName("Ingredients")
    private com.google.common.base.m<DescriptionItem> ingredients = com.google.common.base.m.a();

    @SerializedName("MobileShort")
    private com.google.common.base.m<DescriptionItem> mobileShort = com.google.common.base.m.a();

    public com.google.common.base.m<DescriptionItem> getIngredients() {
        return this.ingredients;
    }

    public com.google.common.base.m<DescriptionItem> getMobileLong() {
        return this.mobileLong;
    }

    public com.google.common.base.m<DescriptionItem> getMobileShort() {
        return this.mobileShort;
    }
}
