package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Descriptions implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private com.google.common.base.p<DescriptionItem> mobileLong = com.google.common.base.p.a();

    @SerializedName("Ingredients")
    private com.google.common.base.p<DescriptionItem> ingredients = com.google.common.base.p.a();

    @SerializedName("MobileShort")
    private com.google.common.base.p<DescriptionItem> mobileShort = com.google.common.base.p.a();

    public com.google.common.base.p<DescriptionItem> getIngredients() {
        return this.ingredients;
    }

    public com.google.common.base.p<DescriptionItem> getMobileLong() {
        return this.mobileLong;
    }

    public com.google.common.base.p<DescriptionItem> getMobileShort() {
        return this.mobileShort;
    }
}
