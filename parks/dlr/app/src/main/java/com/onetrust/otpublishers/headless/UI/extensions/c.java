package com.onetrust.otpublishers.headless.UI.extensions;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class c {
    public static final void a(@NotNull Drawable drawable, @Nullable String str) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        drawable.setTint(Color.parseColor(str));
    }
}
