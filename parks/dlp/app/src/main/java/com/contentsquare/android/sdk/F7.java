package com.contentsquare.android.sdk;

import android.view.View;
import androidx.core.util.Predicate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class F7 {

    @NotNull
    public final Predicate<View> a;

    public F7(@NotNull Predicate<View> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "viewFilter");
        this.a = predicate;
    }
}
