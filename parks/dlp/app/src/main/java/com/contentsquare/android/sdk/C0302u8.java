package com.contentsquare.android.sdk;

import android.graphics.Point;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0302u8 {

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
