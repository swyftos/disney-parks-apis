package com.contentsquare.android.sdk;

import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0232n7 {

    @NotNull
    public final JSONObject a;

    public C0232n7(@NotNull JSONObject jSONObject, long j, long j2, @NotNull String str) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, LiveUpdateRequest.CONTENT);
        Intrinsics.checkNotNullParameter(str, "reportType");
        this.a = jSONObject;
        jSONObject.put(LiveUpdateRequest.TYPE, str);
        jSONObject.put("from", j);
        jSONObject.put("to", j2);
    }
}
