package com.disney.wdpro.payments.models;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b implements Serializable {
    private static final long serialVersionUID = -2235910031794807510L;
    protected Double amount;
    protected Map<String, String> confirmation;
    protected Boolean failedUnlock;
    protected g30.b issuer;

    @SerializedName(alternate = {"savedToProfile"}, value = "saveToProfile")
    protected boolean saveToProfile = false;
    protected g30.a type;

    protected b() {
    }

    public Boolean a() {
        return this.failedUnlock;
    }

    public Double b() {
        return this.amount;
    }

    public Map<String, String> c() {
        return this.confirmation;
    }

    public g30.b d() {
        return this.issuer;
    }

    public g30.a e() {
        return this.type;
    }

    public boolean f() {
        return this.saveToProfile;
    }

    public void g(Double d) {
        this.amount = d;
    }

    public void h(Map<String, String> map) {
        this.confirmation = map;
    }

    public void i(g30.b bVar) {
        this.issuer = bVar;
    }

    public void j(boolean z) {
        this.saveToProfile = z;
    }
}
