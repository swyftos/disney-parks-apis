package m90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
abstract class n {

    public static abstract class a {
        public abstract n a();

        abstract a b(k90.c cVar);

        abstract a c(k90.d<?> dVar);

        abstract a d(k90.g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract k90.c b();

    abstract k90.d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract k90.g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
