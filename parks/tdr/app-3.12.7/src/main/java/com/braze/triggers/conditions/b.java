package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.id.android.Guest;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f24883d = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24884c;

    public b(JSONObject jSONObject) {
        super(jSONObject);
        this.f24884c = jSONObject.getJSONObject(Guest.DATA).getString("event_name");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.a)) {
            return false;
        }
        com.braze.triggers.events.a aVar = (com.braze.triggers.events.a) bVar;
        if (StringUtils.isNullOrBlank(aVar.f24918f) || !aVar.f24918f.equals(this.f24884c)) {
            return false;
        }
        return this.f24897a.a(bVar);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonObject() {
        JSONObject jSONObjectC = super.c();
        try {
            jSONObjectC.put("type", "custom_event_property");
            JSONObject jSONObject = jSONObjectC.getJSONObject(Guest.DATA);
            jSONObject.put("event_name", this.f24884c);
            jSONObjectC.put(Guest.DATA, jSONObject);
            return jSONObjectC;
        } catch (JSONException e10) {
            BrazeLogger.e(f24883d, "Caught exception creating CustomEventWithPropertiesTriggerCondition Json.", e10);
            return jSONObjectC;
        }
    }
}
