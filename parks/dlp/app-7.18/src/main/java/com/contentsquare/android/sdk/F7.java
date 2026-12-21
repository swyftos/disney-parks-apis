package com.contentsquare.android.sdk;

import android.view.View;
import androidx.core.util.Predicate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class F7 {

    @NotNull
    public final Predicate<View> a;

    public F7(@NotNull Predicate<View> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "viewFilter");
        this.a = predicate;
    }
}
