package nh;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a<R> implements b<R> {
    static final a<?> a = new a<>();
    private static final c<?> b = new C0224a();

    /* JADX INFO: renamed from: nh.a$a, reason: collision with other inner class name */
    public static class C0224a<R> implements c<R> {
        @Override // nh.c
        public b<R> a(ug.a aVar, boolean z) {
            return a.a;
        }
    }

    public static <R> c<R> b() {
        return (c<R>) b;
    }

    @Override // nh.b
    public boolean a(Object obj, b.a aVar) {
        return false;
    }
}
