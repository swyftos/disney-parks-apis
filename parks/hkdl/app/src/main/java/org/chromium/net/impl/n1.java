package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class n1 extends org.chromium.net.t {
    protected final int a;
    protected final int b;

    public n1(String str, int i, int i2) {
        super(str, null);
        this.a = i;
        this.b = i2;
    }

    public int a() {
        return this.b;
    }

    public boolean b() {
        int i = this.a;
        return i == 3 || i == 4 || i == 5 || i == 6 || i == 8;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(super.getMessage());
        sb.append(", ErrorCode=");
        sb.append(this.a);
        if (this.b != 0) {
            sb.append(", InternalErrorCode=");
            sb.append(this.b);
        }
        sb.append(", Retryable=");
        sb.append(b());
        return sb.toString();
    }
}
