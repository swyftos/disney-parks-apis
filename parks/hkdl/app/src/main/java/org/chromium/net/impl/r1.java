package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class r1 extends org.chromium.net.c0 {
    private final int a;
    private final int b;
    private final n1 c;

    public r1(String str, int i, int i2, int i3, int i4) {
        super(str, null);
        this.c = new n1(str, i, i2);
        this.a = i3;
        this.b = i4;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c.a();
    }

    public int c() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.c.getMessage() + ", QuicDetailedErrorCode=" + this.a + ", Source=" + this.b;
    }
}
