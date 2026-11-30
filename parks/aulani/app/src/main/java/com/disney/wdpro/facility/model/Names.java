package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
