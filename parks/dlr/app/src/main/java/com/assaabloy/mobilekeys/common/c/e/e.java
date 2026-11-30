package com.assaabloy.mobilekeys.common.c.e;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e {
    @NotNull
    public static final d a(@NotNull ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "");
        return new d(bArrArray, iArrayOffset, i + iArrayOffset);
    }
}
