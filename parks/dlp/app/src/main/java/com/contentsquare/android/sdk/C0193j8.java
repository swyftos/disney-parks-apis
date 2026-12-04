package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0193j8 extends C0173h8.a {
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0193j8(@NotNull Bitmap bitmap, int i) {
        super(bitmap, true);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.e = i;
    }

    @Override // com.contentsquare.android.sdk.C0173h8.a, com.contentsquare.android.sdk.InterfaceC0153f8
    @NotNull
    public final String a(int i, int i2, int i3, int i4) {
        return super.a(i, i2 + this.e, i3, i4);
    }
}
