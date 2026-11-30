package np0;

import vp0.i;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class b {
    private fp0.b a = new fp0.b();
    private a b;

    public b(String str) {
        this.b = new a("SHA-256", str);
    }

    byte[] a(String str) {
        return c(this.a.a(str));
    }

    public byte[] b(byte[] bArr, int i, String str, String str2, String str3) {
        return this.b.d(bArr, i, c(i.c(str)), a(str2), a(str3), vp0.a.f(i), vp0.a.a);
    }

    byte[] c(byte[] bArr) {
        if (bArr == null) {
            bArr = vp0.a.a;
        }
        return vp0.a.d(vp0.a.f(bArr.length), bArr);
    }
}
