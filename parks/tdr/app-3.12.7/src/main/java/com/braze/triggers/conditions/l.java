package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class l implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f24896b = BrazeLogger.getBrazeLogTag((Class<?>) l.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.conditions.logical.a f24897a;

    public l(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONObject(Guest.DATA).getJSONArray("property_filters");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i10);
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                arrayList2.add(new g(jSONArray2.getJSONObject(i11)));
            }
            arrayList.add(new com.braze.triggers.conditions.logical.c(arrayList2));
        }
        this.f24897a = new com.braze.triggers.conditions.logical.a(arrayList);
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("property_filters", this.f24897a.getJsonObject());
            jSONObject.put(Guest.DATA, jSONObject2);
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.e(f24896b, "Caught exception creating Json.", e10);
            return jSONObject;
        }
    }
}
