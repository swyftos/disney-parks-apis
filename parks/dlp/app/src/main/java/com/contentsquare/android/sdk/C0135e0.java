package com.contentsquare.android.sdk;

import androidx.annotation.FloatRange;
import com.brentvatne.exoplayer.ReactExoplayerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0135e0 {
    public final int a;
    public final int b;
    public final float c;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.e0$a */
    public static final class a {
    }

    public C0135e0(@NotNull int[] iArr, int i, int i2, @FloatRange(from = 0.0d, to = ReactExoplayerView.DEFAULT_MAX_HEAP_ALLOCATION_PERCENT) float f) {
        Intrinsics.checkNotNullParameter(iArr, "pixels");
        this.a = i;
        this.b = i2;
        this.c = f;
    }
}
