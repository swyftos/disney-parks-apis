package qp0;

import yp0.i;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b {
    private ip0.b a = new ip0.b();
    private a b;

    public b(String str) {
        this.b = new a("SHA-256", str);
    }

    byte[] a(String str) {
        return c(this.a.a(str));
    }

    public byte[] b(byte[] bArr, int i, String str, String str2, String str3) {
        return this.b.d(bArr, i, c(i.c(str)), a(str2), a(str3), yp0.a.f(i), yp0.a.a);
    }

    byte[] c(byte[] bArr) {
        if (bArr == null) {
            bArr = yp0.a.a;
        }
        return yp0.a.d(yp0.a.f(bArr.length), bArr);
    }
}
