package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Names implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private com.google.common.base.p<String> mobileLong = com.google.common.base.p.a();

    @SerializedName("MobileShort")
    private com.google.common.base.p<String> mobileShort = com.google.common.base.p.a();

    public com.google.common.base.p<String> getMobileLong() {
        return this.mobileLong;
    }

    public com.google.common.base.p<String> getMobileShort() {
        return this.mobileShort;
    }
}
