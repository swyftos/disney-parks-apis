package com.contentsquare.android.sdk;

import android.graphics.Point;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0332u8 {

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.u8$a */
    public static final class a {

        @NotNull
        public final WeakReference<View> a;

        @NotNull
        public final Point b;

        public a(@NotNull WeakReference<View> weakReference, @NotNull Point point) {
            Intrinsics.checkNotNullParameter(weakReference, "scrollViewRef");
            Intrinsics.checkNotNullParameter(point, "scrollState");
            this.a = weakReference;
            this.b = point;
        }
    }
}
