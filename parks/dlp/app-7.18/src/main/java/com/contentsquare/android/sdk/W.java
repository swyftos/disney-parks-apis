package com.contentsquare.android.sdk;

import androidx.collection.LongSparseArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class W {

    @NotNull
    public final LongSparseArray<C0125a0> a;

    @NotNull
    public final LongSparseArray<C0125a0> b;

    public W(int i) {
        LongSparseArray<C0125a0> longSparseArray = new LongSparseArray<>();
        LongSparseArray<C0125a0> longSparseArray2 = new LongSparseArray<>();
        Intrinsics.checkNotNullParameter(longSparseArray, "previousFrameBitmapHashes");
        Intrinsics.checkNotNullParameter(longSparseArray2, "nextFrameBitmapHashes");
        this.a = longSparseArray;
        this.b = longSparseArray2;
    }
}
