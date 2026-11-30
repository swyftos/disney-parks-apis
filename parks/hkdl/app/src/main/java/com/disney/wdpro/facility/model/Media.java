package com.disney.wdpro.facility.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class Media implements Serializable {

    @SerializedName("Mobile")
    private com.google.common.base.m<MobileThumbnailUrl> mobile;

    public com.google.common.base.m<MobileThumbnailUrl> getMobile() {
        return this.mobile;
    }
}
