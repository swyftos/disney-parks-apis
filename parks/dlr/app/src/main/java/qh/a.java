package qh;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a<R> implements b<R> {
    static final a<?> a = new a<>();
    private static final c<?> b = new C0292a();

    /* JADX INFO: renamed from: qh.a$a, reason: collision with other inner class name */
    public static class C0292a<R> implements c<R> {
        @Override // qh.c
        public b<R> a(xg.a aVar, boolean z) {
            return a.a;
        }
    }

    public static <R> c<R> b() {
        return (c<R>) b;
    }

    @Override // qh.b
    public boolean a(Object obj, b.a aVar) {
        return false;
    }
}
