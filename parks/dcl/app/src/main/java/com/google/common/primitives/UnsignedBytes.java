package com.google.common.primitives;

import com.google.common.base.Preconditions;
import kotlin.UByte;

/* JADX INFO: loaded from: classes6.dex */
public final class UnsignedBytes {
    public static int toInt(byte value) {
        return value & UByte.MAX_VALUE;
    }

    private UnsignedBytes() {
    }

    public static byte checkedCast(long value) {
        Preconditions.checkArgument((value >> 8) == 0, "out of range: %s", value);
        return (byte) value;
    }
}
