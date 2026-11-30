package mv;

/* JADX INFO: loaded from: classes37.dex */
public final class e implements jm0.e<mr.c> {
    private final a module;

    private e(a aVar) {
        this.module = aVar;
    }

    public static e a(a aVar) {
        return new e(aVar);
    }

    public static mr.c c(a aVar) {
        return (mr.c) jm0.i.e(aVar.d());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public mr.c get() {
        return c(this.module);
    }
}
