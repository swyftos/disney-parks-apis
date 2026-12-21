package bo.app;

import com.braze.models.IPutIntoJson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class z3 implements IPutIntoJson, h2 {
    private final JSONObject b;
    private final JSONArray c;

    public z3(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "userObject");
        this.b = jSONObject;
        this.c = new JSONArray().put(jSONObject);
    }

    @Override // bo.app.h2
    public boolean isEmpty() {
        return this.b.length() == 0 || (this.b.length() == 1 && this.b.has("user_id"));
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONArray forJsonPut() {
        JSONArray jSONArray = this.c;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArrayForJsonPut");
        return jSONArray;
    }

    public final JSONObject v() {
        return this.b;
    }
}
