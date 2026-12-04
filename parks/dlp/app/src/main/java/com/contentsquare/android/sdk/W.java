package com.contentsquare.android.sdk;

import androidx.collection.LongSparseArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class W {

    @NotNull
    public final LongSparseArray<C0095a0> a;

    @NotNull
    public final LongSparseArray<C0095a0> b;

    public W(int i) {
        LongSparseArray<C0095a0> longSparseArray = new LongSparseArray<>();
        LongSparseArray<C0095a0> longSparseArray2 = new LongSparseArray<>();
        Intrinsics.checkNotNullParameter(longSparseArray, "previousFrameBitmapHashes");
        Intrinsics.checkNotNullParameter(longSparseArray2, "nextFrameBitmapHashes");
        this.a = longSparseArray;
        this.b = longSparseArray2;
    }
}
