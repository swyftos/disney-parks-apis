package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Descriptions implements Serializable {

    @SerializedName("MobileLong")
    private Optional<DescriptionItem> mobileLong = Optional.absent();

    @SerializedName("Ingredients")
    private Optional<DescriptionItem> ingredients = Optional.absent();

    @SerializedName("MobileShort")
    private Optional<DescriptionItem> mobileShort = Optional.absent();

    public Optional<DescriptionItem> getIngredients() {
        return this.ingredients;
    }

    public Optional<DescriptionItem> getMobileLong() {
        return this.mobileLong;
    }

    public Optional<DescriptionItem> getMobileShort() {
        return this.mobileShort;
    }
}
