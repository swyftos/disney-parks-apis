package com.assaabloy.seos.c.j;

import com.assaabloy.seos.access.domain.SeosTag;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f {
    public static final SeosTag b = new SeosTag(57184);
    public static final byte[] c = new byte[0];
    private static int d = 1;
    private static int e;

    static {
        int i = d;
        int i2 = (i ^ 97) + ((i & 97) << 1);
        e = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }
}
