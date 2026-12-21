package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0223j8 extends C0203h8.a {
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223j8(@NotNull Bitmap bitmap, int i) {
        super(bitmap, true);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.e = i;
    }

    @Override // com.contentsquare.android.sdk.C0203h8.a, com.contentsquare.android.sdk.InterfaceC0183f8
    @NotNull
    public final String a(int i, int i2, int i3, int i4) {
        return super.a(i, i2 + this.e, i3, i4);
    }
}
