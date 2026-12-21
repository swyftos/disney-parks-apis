package p097h4;

import p071f4.c;
import p071f4.d;
import p071f4.g;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class n {

    /* JADX INFO: compiled from: SendRequest.java */
    public static abstract class a {
        public abstract n a();

        abstract a b(c cVar);

        abstract a c(d<?> dVar);

        abstract a d(g<?, byte[]> gVar);

        public abstract a e(o oVar);

        public abstract a f(String str);
    }

    n() {
    }

    public static a a() {
        return new c.b();
    }

    public abstract c b();

    abstract d<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract g<?, byte[]> e();

    public abstract o f();

    public abstract String g();
}
