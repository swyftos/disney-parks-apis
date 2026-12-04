package com.contentsquare.android.sdk;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class O implements Function1<ViewGroup, String> {
    public final boolean a;

    @Nullable
    public final String b;

    @NotNull
    public final Function1<ViewGroup, String> c;

    public O(boolean z, @Nullable String str, @NotNull C0144f c0144f) {
        Intrinsics.checkNotNullParameter(c0144f, "wrappedProducer");
        this.a = z;
        this.b = str;
        this.c = c0144f;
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
