package bo.app;

import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class g6 implements t2 {
    private static final String c = BrazeLogger.getBrazeLogTag(g6.class);
    c b;

    public g6(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONObject("data").getJSONArray("property_filters");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                arrayList2.add(new a4(jSONArray2.getJSONObject(i2)));
            }
            arrayList.add(new w3(arrayList2));
        }
        this.b = new c(arrayList);
    }

    @Override // bo.app.t2, bo.app.c2
    public boolean a(u2 u2Var) {
        return this.b.a(u2Var);
    }

    public JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("property_filters", this.b.forJsonPut());
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.e(c, "Caught exception creating Json.", e);
            return jSONObject;
        }
    }
}
