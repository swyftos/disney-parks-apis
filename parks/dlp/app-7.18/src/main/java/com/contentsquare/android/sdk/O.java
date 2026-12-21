package com.contentsquare.android.sdk;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class O implements Function1<ViewGroup, String> {
    public final boolean a;

    @Nullable
    public final String b;

    @NotNull
    public final Function1<ViewGroup, String> c;

    public O(boolean z, @Nullable String str, @NotNull C0174f c0174f) {
        Intrinsics.checkNotNullParameter(c0174f, "wrappedProducer");
        this.a = z;
        this.b = str;
        this.c = c0174f;
    }

    public final Object invoke(Object obj) {
        String str = (String) this.c.invoke((ViewGroup) obj);
        boolean z = this.a;
        String str2 = this.b;
        if (z) {
            return str2 == null ? str : str2;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return null;
        }
        return str;
    }
}
