package gr0;

import or0.i;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private yq0.b a = new yq0.b();
    private a b;

    public b(String str) {
        this.b = new a("SHA-256", str);
    }

    byte[] a(String str) {
        return c(this.a.a(str));
    }

    public byte[] b(byte[] bArr, int i, String str, String str2, String str3) {
        return this.b.d(bArr, i, c(i.c(str)), a(str2), a(str3), or0.a.f(i), or0.a.a);
    }

    byte[] c(byte[] bArr) {
        if (bArr == null) {
            bArr = or0.a.a;
        }
        return or0.a.d(or0.a.f(bArr.length), bArr);
    }
}
