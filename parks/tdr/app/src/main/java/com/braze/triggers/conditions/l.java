package com.braze.triggers.conditions;

import com.braze.support.BrazeLogger;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class l implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15418b = BrazeLogger.getBrazeLogTag((Class<?>) l.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.conditions.logical.a f15419a;

    public l(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONObject(Guest.DATA).getJSONArray("property_filters");
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i5);
            ArrayList arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < jSONArray2.length(); i6++) {
                arrayList2.add(new g(jSONArray2.getJSONObject(i6)));
            }
            arrayList.add(new com.braze.triggers.conditions.logical.c(arrayList2));
        }
        this.f15419a = new com.braze.triggers.conditions.logical.a(arrayList);
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("property_filters", this.f15419a.getJsonObject());
            jSONObject.put(Guest.DATA, jSONObject2);
            return jSONObject;
        } catch (JSONException e5) {
            BrazeLogger.e(f15418b, "Caught exception creating Json.", e5);
            return jSONObject;
        }
    }
}
