package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.id.android.Guest;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15415d = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15416c;

    public i(JSONObject jSONObject) {
        super(jSONObject);
        this.f15416c = jSONObject.getJSONObject(Guest.DATA).getString("product_id");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.f) || StringUtils.isNullOrBlank(this.f15416c)) {
            return false;
        }
        com.braze.triggers.events.f fVar = (com.braze.triggers.events.f) bVar;
        if (!StringUtils.isNullOrBlank(fVar.f15443f) && fVar.f15443f.equals(this.f15416c)) {
            return this.f15419a.a(bVar);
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
            jSONObject.put("product_id", this.f15416c);
            jSONObjectC.put(Guest.DATA, jSONObject);
            return jSONObjectC;
        } catch (JSONException e5) {
            BrazeLogger.e(f15415d, "Caught exception creating Json.", e5);
            return jSONObjectC;
        }
    }
}
