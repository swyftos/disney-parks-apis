package vb0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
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
        return new vb0.b.C0013b().d(0L);
    }

    public abstract b b();

    public abstract String c();

    public abstract long d();
}
