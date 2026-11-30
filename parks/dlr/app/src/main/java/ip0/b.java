package ip0;

import yp0.i;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b {
    private jp0.a a = new jp0.a(-1, null, true);

    public static String g(byte[] bArr) {
        return h().e(bArr);
    }

    private static b h() {
        return new b();
    }

    public byte[] a(String str) {
        return this.a.d(str);
    }

    public String b(String str, String str2) {
        return i.e(a(str), str2);
    }

    public String c(String str) {
        return b(str, "UTF-8");
    }

    public String d(String str, String str2) {
        return e(i.b(str, str2));
    }

    public String e(byte[] bArr) {
        return this.a.h(bArr);
    }

    public String f(String str) {
        return d(str, "UTF-8");
    }
}
