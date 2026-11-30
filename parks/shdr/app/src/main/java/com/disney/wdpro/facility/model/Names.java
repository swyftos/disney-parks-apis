package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Names implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private Optional<String> mobileLong = Optional.absent();

    @SerializedName("MobileShort")
    private Optional<String> mobileShort = Optional.absent();

    public Optional<String> getMobileLong() {
        return this.mobileLong;
    }

    public Optional<String> getMobileShort() {
        return this.mobileShort;
    }
}
