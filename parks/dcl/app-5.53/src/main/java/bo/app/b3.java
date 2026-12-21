package bo.app;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.braze.support.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class b3 implements t2 {
    private String b;
    private Set c = new HashSet();

    public b3(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        this.b = jSONObject2.getString("id");
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(MessagingConstants.ContentCard.UIKeys.BUTTONS);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.c.add(jSONArrayOptJSONArray.getString(i));
            }
        }
    }

    @Override // bo.app.t2, bo.app.c2
    public boolean a(u2 u2Var) {
        if (u2Var instanceof c3) {
            c3 c3Var = (c3) u2Var;
            if (!StringUtils.isNullOrBlank(c3Var.g()) && c3Var.g().equals(this.b)) {
                if (this.c.size() > 0) {
                    return !StringUtils.isNullOrBlank(c3Var.f()) && this.c.contains(c3Var.f());
                }
                return StringUtils.isNullOrBlank(c3Var.f());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONObject forJsonPut() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "iam_click");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", this.b);
            if (this.c.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject2.put(MessagingConstants.ContentCard.UIKeys.BUTTONS, jSONArray);
            }
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
