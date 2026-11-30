package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Descriptions implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private p<DescriptionItem> mobileLong = p.a();

    @SerializedName("Ingredients")
    private p<DescriptionItem> ingredients = p.a();

    @SerializedName("MobileShort")
    private p<DescriptionItem> mobileShort = p.a();

    public p<DescriptionItem> getIngredients() {
        return this.ingredients;
    }

    public p<DescriptionItem> getMobileLong() {
        return this.mobileLong;
    }

    public p<DescriptionItem> getMobileShort() {
        return this.mobileShort;
    }
}
