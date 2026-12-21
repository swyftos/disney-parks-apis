package com.contentsquare.android.sdk;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0205i0 {
    public final int a;

    @NotNull
    public final String b;
    public final int c;

    @NotNull
    public final ArrayList d;

    @NotNull
    public byte[] e;

    public C0205i0(int i, int i2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "appVersion");
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = new ArrayList();
        this.e = new byte[0];
    }
}
