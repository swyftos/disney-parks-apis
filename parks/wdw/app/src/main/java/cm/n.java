package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class n implements jm0.e<dm.a> {
    private final l module;

    private n(l lVar) {
        this.module = lVar;
    }

    public static n a(l lVar) {
        return new n(lVar);
    }

    public static dm.a c(l lVar) {
        return (dm.a) jm0.i.e(lVar.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dm.a get() {
        return c(this.module);
    }
}
