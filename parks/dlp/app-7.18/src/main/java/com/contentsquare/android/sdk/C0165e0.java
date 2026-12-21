package com.contentsquare.android.sdk;

import androidx.annotation.FloatRange;
import com.brentvatne.exoplayer.ReactExoplayerView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0165e0 {
    public final int a;
    public final int b;
    public final float c;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.e0$a */
    public static final class a {
    }

    public C0165e0(@NotNull int[] iArr, int i, int i2, @FloatRange(from = 0.0d, to = ReactExoplayerView.DEFAULT_MAX_HEAP_ALLOCATION_PERCENT) float f) {
        Intrinsics.checkNotNullParameter(iArr, "pixels");
        this.a = i;
        this.b = i2;
        this.c = f;
    }
}
