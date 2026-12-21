package com.contentsquare.android.sdk;

import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0235l0 {
    public final int a;

    @NotNull
    public final Function0<Unit> b;

    public C0235l0(@StringRes int i, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "onClick");
        this.a = i;
        this.b = function0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0235l0)) {
            return false;
        }
        C0235l0 c0235l0 = (C0235l0) obj;
        return this.a == c0235l0.a && Intrinsics.areEqual(this.b, c0235l0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    @NotNull
    public final String toString() {
        return "ButtonConfig(stringRes=" + this.a + ", onClick=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
