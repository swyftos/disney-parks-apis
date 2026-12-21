package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.id.android.Guest;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f24893d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24894c;

    public i(JSONObject jSONObject) {
        super(jSONObject);
        this.f24894c = jSONObject.getJSONObject(Guest.DATA).getString("product_id");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.f) || StringUtils.isNullOrBlank(this.f24894c)) {
            return false;
        }
        com.braze.triggers.events.f fVar = (com.braze.triggers.events.f) bVar;
        if (!StringUtils.isNullOrBlank(fVar.f24921f) && fVar.f24921f.equals(this.f24894c)) {
            return this.f24897a.a(bVar);
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonObject() {
        JSONObject jSONObjectC = super.c();
        try {
            jSONObjectC.put("type", "purchase_property");
            JSONObject jSONObject = jSONObjectC.getJSONObject(Guest.DATA);
            jSONObject.put("product_id", this.f24894c);
            jSONObjectC.put(Guest.DATA, jSONObject);
            return jSONObjectC;
        } catch (JSONException e10) {
            BrazeLogger.e(f24893d, "Caught exception creating Json.", e10);
            return jSONObjectC;
        }
    }
}
