package com.assaabloy.mobilekeys.api.internal.q.d;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    private static int b = 1;
    private static int e;
    private final int a;
    private final byte[] c;

    public d(byte[] bArr, int i) {
        this.c = bArr;
        this.a = i;
    }

    public final byte[] b() {
        int i = b;
        byte[] bArr = this.c;
        e = (i + 79) % 128;
        return bArr;
    }

    public final int e() {
        int i = b + 67;
        e = i % 128;
        if (i % 2 == 0) {
            return this.a;
        }
        throw null;
    }
}
