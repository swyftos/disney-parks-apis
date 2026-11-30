package com.venuenext.vnfmdata.data;

import com.venuenext.vncoredata.utils.Utils;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class PaymentMethod implements Serializable {
    private boolean available;
    private String info;
    private String name;

    public PaymentMethod(String str, boolean z) {
        this(str, z, Utils.Str.EMPTY_STRING);
    }

    public String getInfo() {
        return this.info;
    }

    public String getName() {
        return this.name;
    }

    public boolean isAvailable() {
        return this.available;
    }

    public void setAvailable(boolean z) {
        this.available = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public PaymentMethod(String str, boolean z, String str2) {
        this.name = str;
        this.available = z;
        this.info = str2;
    }
}
