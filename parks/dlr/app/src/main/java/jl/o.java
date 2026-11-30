package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class o implements tk0.e<kl.g> {
    private final tk0.j<kl.f> dynamicPushNavProvider;
    private final l module;

    private o(l lVar, tk0.j<kl.f> jVar) {
        this.module = lVar;
        this.dynamicPushNavProvider = jVar;
    }

    public static o a(l lVar, tk0.j<kl.f> jVar) {
        return new o(lVar, jVar);
    }

    public static kl.g c(l lVar, kl.f fVar) {
        return (kl.g) tk0.i.e(lVar.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kl.g get() {
        return c(this.module, (kl.f) this.dynamicPushNavProvider.get());
    }
}
