package com.contentsquare.android.sdk;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0342w {
    public static boolean a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.isLaidOut() && view.getVisibility() == 0 && !(view.getAnimation() == null && view.getMatrix().isIdentity());
    }
}
