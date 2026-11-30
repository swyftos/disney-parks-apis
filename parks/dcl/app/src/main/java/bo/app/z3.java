package bo.app;

import com.braze.models.IPutIntoJson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class z3 implements IPutIntoJson, h2 {
    private final JSONObject b;
    private final JSONArray c;

    public z3(JSONObject userObject) {
        Intrinsics.checkNotNullParameter(userObject, "userObject");
        this.b = userObject;
        this.c = new JSONArray().put(userObject);
    }

    @Override // bo.app.h2
    public boolean isEmpty() {
        return this.b.length() == 0 || (this.b.length() == 1 && this.b.has("user_id"));
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONArray getJsonKey() {
        JSONArray jsonArrayForJsonPut = this.c;
        Intrinsics.checkNotNullExpressionValue(jsonArrayForJsonPut, "jsonArrayForJsonPut");
        return jsonArrayForJsonPut;
    }

    public final JSONObject v() {
        return this.b;
    }
}
