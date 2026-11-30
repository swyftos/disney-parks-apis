package bo.app;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends g6 {
    private static final String e = BrazeLogger.getBrazeLogTag((Class<?>) e0.class);
    private String d;

    public e0(JSONObject jSONObject) {
        super(jSONObject);
        this.d = jSONObject.getJSONObject("data").getString("event_name");
    }

    @Override // bo.app.g6, bo.app.t2, bo.app.c2
    public boolean a(u2 u2Var) {
        if (!(u2Var instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) u2Var;
        if (StringUtils.isNullOrBlank(d0Var.f()) || !d0Var.f().equals(this.d)) {
            return false;
        }
        return super.a(u2Var);
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: u */
    public JSONObject getJsonObject() {
        JSONObject jsonObject = super.getJsonObject();
        try {
            jsonObject.put("type", "custom_event_property");
            JSONObject jSONObject = jsonObject.getJSONObject("data");
            jSONObject.put("event_name", this.d);
            jsonObject.put("data", jSONObject);
            return jsonObject;
        } catch (JSONException e2) {
            BrazeLogger.e(e, "Caught exception creating CustomEventWithPropertiesTriggerCondition Json.", e2);
            return jsonObject;
        }
    }
}
