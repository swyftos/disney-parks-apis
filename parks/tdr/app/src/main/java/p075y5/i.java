package p075y5;

import p059u5.m;

/* JADX INFO: compiled from: UnsignedBytes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i {
    public static byte a(long j) {
        m.g((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int b(byte b) {
        return b & 255;
    }
}
