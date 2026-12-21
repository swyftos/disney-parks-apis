package P8;

/* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class B implements p022b7.d<A> {

    /* JADX INFO: compiled from: ContentTimeSelectRecyclerAdapter_Factory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final B f9895a = new B();
    }

    public static B a() {
        return a.f9895a;
    }

    public static A c() {
        return new A();
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public A get() {
        return c();
    }
}
