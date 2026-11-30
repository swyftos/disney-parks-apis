package com.disney.wdpro.payments.models;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class m implements Serializable {
    private static final long serialVersionUID = -3020912484453988141L;
    private Map<String, b> approved;
    private Map<String, b> declined;
    private Map<String, ?> errors;
    private Map<String, b> failed;
    private String suggestedErrorKey;

    public Map<String, b> a() {
        return this.approved;
    }

    public Map<String, b> b() {
        return this.declined;
    }

    public Map<String, ?> c() {
        return this.errors;
    }

    public Map<String, b> d() {
        return this.failed;
    }

    public String e() {
        return this.suggestedErrorKey;
    }
}
