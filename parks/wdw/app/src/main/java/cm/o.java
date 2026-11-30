package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class o implements jm0.e<dm.g> {
    private final jm0.j<dm.f> dynamicPushNavProvider;
    private final l module;

    private o(l lVar, jm0.j<dm.f> jVar) {
        this.module = lVar;
        this.dynamicPushNavProvider = jVar;
    }

    public static o a(l lVar, jm0.j<dm.f> jVar) {
        return new o(lVar, jVar);
    }

    public static dm.g c(l lVar, dm.f fVar) {
        return (dm.g) jm0.i.e(lVar.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dm.g get() {
        return c(this.module, (dm.f) this.dynamicPushNavProvider.get());
    }
}
