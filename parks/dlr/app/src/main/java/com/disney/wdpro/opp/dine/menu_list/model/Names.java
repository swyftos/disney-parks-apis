package com.disney.wdpro.opp.dine.menu_list.model;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Names implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("MobileLong")
    private p<String> mobileLong = p.a();

    @SerializedName("MobileShort")
    private p<String> mobileShort = p.a();

    public p<String> getMobileLong() {
        return this.mobileLong;
    }

    public p<String> getMobileShort() {
        return this.mobileShort;
    }
}
