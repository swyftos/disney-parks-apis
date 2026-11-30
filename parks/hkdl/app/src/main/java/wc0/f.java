package wc0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class f {

    public static abstract class a {
        public abstract f a();

        public abstract a b(b bVar);

        public abstract a c(String str);

        public abstract a d(long j);
    }

    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public static a a() {
        return new wc0.b.C0052b().d(0L);
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
