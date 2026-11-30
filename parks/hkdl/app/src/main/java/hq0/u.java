package hq0;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class u {
    private static volatile String a = "";
    private static volatile String b = s0.b("Ex~n@nU|ZLZAA_AJmSK");

    public static synchronized String a() {
        return b;
    }

    public static synchronized String b() {
        return a;
    }

    public static synchronized void c() {
        a.a.g(s0.b("bD^JCgOWxL[RBY"), s0.b("sxkjAvHMM\t^FBXIX"), new Throwable[0]);
        b = s0.b("Ex~n@nU|ZLZAA_AJmSK");
        a = "";
    }

    public static synchronized void d(String str) {
        if (str == null) {
            str = s0.b("Ex~n@nU|ZLZAA_AJmSK");
        }
        b = str;
    }

    public static synchronized void e(String str) {
        if (str == null) {
            str = "";
        }
        a = str;
    }
}
