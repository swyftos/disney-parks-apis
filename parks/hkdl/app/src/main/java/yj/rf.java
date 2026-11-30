package yj;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class rf {
    public final JSONObject a;

    public rf(JSONObject jSONObject, long j, long j2, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "content");
        Intrinsics.checkNotNullParameter(str, "reportType");
        this.a = jSONObject;
        jSONObject.put("type", str);
        jSONObject.put("from", j);
        jSONObject.put("to", j2);
    }
}
