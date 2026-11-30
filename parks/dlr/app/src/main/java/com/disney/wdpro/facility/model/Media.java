package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class Media implements Serializable {

    @SerializedName("Mobile")
    private com.google.common.base.p<MobileThumbnailUrl> mobile;

    public com.google.common.base.p<MobileThumbnailUrl> getMobile() {
        return this.mobile;
    }
}
