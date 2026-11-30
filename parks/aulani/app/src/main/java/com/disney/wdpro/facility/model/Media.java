package com.disney.wdpro.facility.model;

import com.google.common.base.Optional;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Media implements Serializable {

    @SerializedName("Mobile")
    private Optional<MobileThumbnailUrl> mobile;

    public Optional<MobileThumbnailUrl> getMobile() {
        return this.mobile;
    }
}
