package zx;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<ay.e> {
    private final jm0.j<ay.c> implProvider;
    private final f module;

    private m(f fVar, jm0.j<ay.c> jVar) {
        this.module = fVar;
        this.implProvider = jVar;
    }

    public static m a(f fVar, jm0.j<ay.c> jVar) {
        return new m(fVar, jVar);
    }

    public static ay.e c(f fVar, ay.c cVar) {
        return (ay.e) jm0.i.e(fVar.g(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ay.e get() {
        return c(this.module, (ay.c) this.implProvider.get());
    }
}
