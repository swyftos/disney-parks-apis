package bo.app;

import com.braze.support.BrazeLogger;
import com.braze.support.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class e4 extends g6 {
    private static final String e = BrazeLogger.getBrazeLogTag(e4.class);
    private String d;

    public e4(JSONObject jSONObject) {
        super(jSONObject);
        this.d = jSONObject.getJSONObject("data").getString("product_id");
    }

    @Override // bo.app.g6, bo.app.t2, bo.app.c2
    public boolean a(u2 u2Var) {
        if (!(u2Var instanceof d4) || StringUtils.isNullOrBlank(this.d)) {
            return false;
        }
        d4 d4Var = (d4) u2Var;
        if (!StringUtils.isNullOrBlank(d4Var.f()) && d4Var.f().equals(this.d)) {
            return super.a(u2Var);
        }
        return false;
    }

    @Override // bo.app.g6
    /* JADX INFO: renamed from: u */
    public JSONObject forJsonPut() {
        JSONObject jSONObjectForJsonPut = super.forJsonPut();
        try {
            jSONObjectForJsonPut.put("type", "purchase_property");
            JSONObject jSONObject = jSONObjectForJsonPut.getJSONObject("data");
            jSONObject.put("product_id", this.d);
            jSONObjectForJsonPut.put("data", jSONObject);
            return jSONObjectForJsonPut;
        } catch (JSONException e2) {
            BrazeLogger.e(e, "Caught exception creating Json.", e2);
            return jSONObjectForJsonPut;
        }
    }
}
