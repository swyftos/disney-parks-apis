package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Names implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private com.google.common.base.m<String> mobileLong = com.google.common.base.m.a();

    @SerializedName("MobileShort")
    private com.google.common.base.m<String> mobileShort = com.google.common.base.m.a();

    public com.google.common.base.m<String> getMobileLong() {
        return this.mobileLong;
    }

    public com.google.common.base.m<String> getMobileShort() {
        return this.mobileShort;
    }
}
