package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k implements IPutIntoJson, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f24308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f24309c;

    public k(String str, Boolean bool, i iVar) {
        this.f24307a = str;
        this.f24308b = bool;
        this.f24309c = iVar;
    }

    public final boolean c() {
        return this.f24308b != null;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() throws JSONException {
        i iVar;
        JSONObject jSONObjectForJsonPut = forJsonPut();
        if (jSONObjectForJsonPut.length() == 0) {
            return true;
        }
        if (this.f24308b == null && (iVar = this.f24309c) != null) {
            return !iVar.f24303b;
        }
        if (jSONObjectForJsonPut.length() == 1) {
            return jSONObjectForJsonPut.has("user_id");
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    public final JSONObject forJsonPut() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f24307a;
        if (str != null && str.length() != 0) {
            jSONObject.put("user_id", this.f24307a);
        }
        Boolean bool = this.f24308b;
        if (bool != null) {
            jSONObject.put("triggers", bool.booleanValue());
        }
        i iVar = this.f24309c;
        if (iVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("config_time", iVar.f24302a);
            jSONObject.put("config", jSONObject2);
        }
        return jSONObject;
    }
}
