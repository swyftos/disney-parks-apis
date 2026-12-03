package p020h6;

/* JADX INFO: compiled from: TokenResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class f {

    /* JADX INFO: compiled from: TokenResult.java */
    public static abstract class a {
        public abstract f a();

        public abstract a b(b bVar);

        public abstract a c(String str);

        public abstract a d(long j);
    }

    /* JADX INFO: compiled from: TokenResult.java */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static a a() {
        return new p020h6.b.C0086b().d(0L);
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
