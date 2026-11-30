package v80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
abstract class n {

    public static abstract class a {
        public abstract n a();

        abstract a b(t80.c cVar);

        abstract a c(t80.d<?> dVar);

        abstract a d(t80.g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract t80.c b();

    abstract t80.d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract t80.g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
