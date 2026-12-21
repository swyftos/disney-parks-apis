package com.contentsquare.android.sdk;

import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0195h0 extends C0177f2 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.h0$a */
    public static final class a {
        @JvmStatic
        @NotNull
        public static C0195h0 a(@NotNull JSONObject jSONObject, @NotNull Y6 y6) {
            Y6 r8;
            Intrinsics.checkNotNullParameter(jSONObject, "gestureObject");
            Intrinsics.checkNotNullParameter(y6, "defaultPathDescriptor");
            C0195h0 c0195h0 = new C0195h0();
            c0195h0.b = jSONObject.optInt(LiveUpdateRequest.TYPE, -1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString(ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH, "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "tvp");
                String strA = y6.a();
                Intrinsics.checkNotNullParameter(strA, ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH);
                if (!StringsKt.contains$default(strA, ">FlutterView", false, 2, (Object) null) || StringsKt.contains$default(strA, ">PlatformViewWrapper", false, 2, (Object) null)) {
                    if (C0177f2.a.a(strA)) {
                        r8 = new R8(y6, strOptString);
                    }
                    c0195h0.c = y6;
                    c0195h0.e = jSONObjectOptJSONObject.optDouble("distance", 0.0d);
                    c0195h0.f = jSONObjectOptJSONObject.optDouble("velocity", 0.0d);
                    c0195h0.d = jSONObjectOptJSONObject.optInt("direction", 0);
                } else {
                    r8 = new T1(y6, strOptString);
                }
                y6 = r8;
                c0195h0.c = y6;
                c0195h0.e = jSONObjectOptJSONObject.optDouble("distance", 0.0d);
                c0195h0.f = jSONObjectOptJSONObject.optDouble("velocity", 0.0d);
                c0195h0.d = jSONObjectOptJSONObject.optInt("direction", 0);
            }
            return c0195h0;
        }
    }
}
