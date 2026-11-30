package da0;

/* JADX INFO: loaded from: classes30.dex */
abstract class n {

    public static abstract class a {
        public abstract n a();

        abstract a b(ba0.c cVar);

        abstract a c(ba0.d<?> dVar);

        abstract a d(ba0.g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract ba0.c b();

    abstract ba0.d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract ba0.g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
