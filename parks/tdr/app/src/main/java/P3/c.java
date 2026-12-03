package P3;

/* JADX INFO: compiled from: NoTransition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c<R> implements d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c<?> f3727a = new c<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e<?> f3728b = new a();

    /* JADX INFO: compiled from: NoTransition.java */
    public static class a<R> implements e<R> {
        @Override // P3.e
        public d<R> a(p116x3.a aVar, boolean z4) {
            return c.f3727a;
        }
    }

    public static <R> d<R> b() {
        return f3727a;
    }

    public static <R> e<R> c() {
        return (e<R>) f3728b;
    }

    @Override // P3.d
    public boolean a(Object obj, d.a aVar) {
        return false;
    }
}
