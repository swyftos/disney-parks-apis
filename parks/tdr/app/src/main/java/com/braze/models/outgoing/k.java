package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k implements IPutIntoJson, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f14830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f14831c;

    public k(String str, Boolean bool, i iVar) {
        this.f14829a = str;
        this.f14830b = bool;
        this.f14831c = iVar;
    }

    public final boolean c() {
        return this.f14830b != null;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() throws JSONException {
        i iVar;
        JSONObject jsonObject = getJsonObject();
        if (jsonObject.length() == 0) {
            return true;
        }
        if (this.f14830b == null && (iVar = this.f14831c) != null) {
            return !iVar.f14825b;
        }
        if (jsonObject.length() == 1) {
            return jsonObject.has("user_id");
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f14829a;
        if (str != null && str.length() != 0) {
            jSONObject.put("user_id", this.f14829a);
        }
        Boolean bool = this.f14830b;
        if (bool != null) {
            jSONObject.put("triggers", bool.booleanValue());
        }
        i iVar = this.f14831c;
        if (iVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("config_time", iVar.f14824a);
            jSONObject.put("config", jSONObject2);
        }
        return jSONObject;
    }
}
