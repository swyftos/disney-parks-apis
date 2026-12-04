package i4;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class n {

    /* JADX INFO: compiled from: SendRequest.java */
    public static abstract class a {
        public abstract n a();

        abstract a b(g4.c cVar);

        abstract a c(g4.d<?> dVar);

        abstract a d(g4.g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract g4.c b();

    abstract g4.d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract g4.g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
