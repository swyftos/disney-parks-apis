package com.contentsquare.android.sdk;

import android.view.View;
import ch.qos.logback.core.CoreConstants;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class C0177f2 {
    public boolean a;
    public int b;

    @Nullable
    public Y6 c;
    public int d;
    public double e;
    public double f;
    public double g;
    public double h;
    public int i;
    public int j;

    @Nullable
    public x8<View> k;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f2$a */
    public static final class a {
        public static boolean a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH);
            return StringsKt.contains$default(str, ">WebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">RNCWebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">CapacitorWebView", false, 2, (Object) null) || StringsKt.contains$default(str, ">SystemWebView", false, 2, (Object) null) || (StringsKt.contains$default(str, ">FlutterView", false, 2, (Object) null) && StringsKt.contains$default(str, ">PlatformViewWrapper", false, 2, (Object) null) && StringsKt.contains$default(str, "WebView", false, 2, (Object) null));
        }
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("GestureResult{unresponsive=");
        sb.append(this.a);
        sb.append(", gesture=");
        sb.append(this.b);
        sb.append(", pathDescriptor=");
        Y6 y6 = this.c;
        sb.append(y6 != null ? y6.a() : null);
        sb.append(", fingerDirection=");
        sb.append(this.d);
        sb.append(", gestureDistance=");
        sb.append(this.e);
        sb.append(", gestureVelocity=");
        sb.append(this.f);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
