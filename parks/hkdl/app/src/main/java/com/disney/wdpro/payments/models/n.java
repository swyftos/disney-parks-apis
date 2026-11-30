package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class n implements Serializable {
    private static final long serialVersionUID = 3998923467259334100L;
    private final e content;

    @SerializedName("currency")
    private final String currencyCode;
    private Map<String, Object> financialSettings;
    private h guestProfile;
    private String id;
    private g30.c type;

    public e a() {
        return this.content;
    }

    public Map<String, Object> b() {
        return this.financialSettings;
    }

    public g30.c c() {
        return this.type;
    }

    public h d() {
        return this.guestProfile;
    }

    public String getId() {
        return this.id;
    }
}
