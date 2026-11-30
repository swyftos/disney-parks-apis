package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class c {
    public static final void a(Drawable drawable, String str) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        drawable.setTint(Color.parseColor(str));
    }
}
