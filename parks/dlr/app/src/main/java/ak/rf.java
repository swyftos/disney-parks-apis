package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class rf {

    @NotNull
    public final JSONObject a;

    public rf(@NotNull JSONObject jSONObject, long j, long j2, @NotNull String str) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "content");
        Intrinsics.checkNotNullParameter(str, "reportType");
        this.a = jSONObject;
        jSONObject.put("type", str);
        jSONObject.put("from", j);
        jSONObject.put("to", j2);
    }
}
