package com.braze.triggers.conditions;

import com.braze.support.StringUtils;
import com.disney.id.android.Guest;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f15408b = new HashSet();

    public e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(Guest.DATA);
        this.f15407a = jSONObject2.getString("id");
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("buttons");
        if (jSONArrayOptJSONArray != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                this.f15408b.add(jSONArrayOptJSONArray.getString(i5));
            }
        }
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        if (bVar instanceof com.braze.triggers.events.d) {
            com.braze.triggers.events.d dVar = (com.braze.triggers.events.d) bVar;
            if (!StringUtils.isNullOrBlank(dVar.f15441e) && dVar.f15441e.equals(this.f15407a)) {
                if (this.f15408b.size() > 0) {
                    return !StringUtils.isNullOrBlank(dVar.f15442f) && this.f15408b.contains(dVar.f15442f);
                }
                return StringUtils.isNullOrBlank(dVar.f15442f);
            }
        }
        return false;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getJsonKey() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "iam_click");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", this.f15407a);
            if (this.f15408b.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f15408b.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject2.put("buttons", jSONArray);
            }
            jSONObject.put(Guest.DATA, jSONObject2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
