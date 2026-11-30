package org.chromium.net;

import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class j {

    @FunctionalInterface
    interface a {
        void a(JSONObject jSONObject) throws JSONException;
    }

    static JSONObject a(JSONObject jSONObject, List<a> list) {
        if (jSONObject == null && list.isEmpty()) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(jSONObject);
            } catch (JSONException e) {
                throw new IllegalStateException("Unable to apply JSON patch!", e);
            }
        }
        return jSONObject;
    }
}
