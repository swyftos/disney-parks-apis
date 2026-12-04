package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import com.disney.id.android.Guest;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f15405d = BrazeLogger.getBrazeLogTag((Class<?>) b.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15406c;

    public b(JSONObject jSONObject) {
        super(jSONObject);
        this.f15406c = jSONObject.getJSONObject(Guest.DATA).getString("event_name");
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (!(bVar instanceof com.braze.triggers.events.a)) {
            return false;
        }
        com.braze.triggers.events.a aVar = (com.braze.triggers.events.a) bVar;
        if (StringUtils.isNullOrBlank(aVar.f15440f) || !aVar.f15440f.equals(this.f15406c)) {
            return false;
        }
        return this.f15419a.a(bVar);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonObject() {
        JSONObject jSONObjectC = super.c();
        try {
            jSONObjectC.put("type", "custom_event_property");
            JSONObject jSONObject = jSONObjectC.getJSONObject(Guest.DATA);
            jSONObject.put("event_name", this.f15406c);
            jSONObjectC.put(Guest.DATA, jSONObject);
            return jSONObjectC;
        } catch (JSONException e5) {
            BrazeLogger.e(f15405d, "Caught exception creating CustomEventWithPropertiesTriggerCondition Json.", e5);
            return jSONObjectC;
        }
    }
}
