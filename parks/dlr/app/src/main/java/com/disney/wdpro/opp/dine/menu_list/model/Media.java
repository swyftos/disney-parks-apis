package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Media implements Serializable {

    @SerializedName("Mobile")
    private p<MobileThumbnailUrl> mobile;

    public p<MobileThumbnailUrl> getMobile() {
        return this.mobile;
    }
}
