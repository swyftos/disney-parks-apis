package com.google.common.primitives;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c {
    public static char a(long j) {
        char c = (char) j;
        p.i(((long) c) == j, "Out of range: %s", j);
        return c;
    }

    public static boolean b(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public static char c(byte b, byte b2) {
        return (char) ((b << 8) | (b2 & 255));
    }
}
