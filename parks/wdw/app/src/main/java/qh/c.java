package qh;

/* JADX INFO: loaded from: classes13.dex */
public class c<R> implements d<R> {
    static final c<?> a = new c<>();
    private static final e<?> b = new a();

    public static class a<R> implements e<R> {
        @Override // qh.e
        public d<R> a(xg.a aVar, boolean z) {
            return c.a;
        }
    }

    public static <R> d<R> b() {
        return a;
    }

    public static <R> e<R> c() {
        return (e<R>) b;
    }

    @Override // qh.d
    public boolean a(Object obj, d.a aVar) {
        return false;
    }
}
