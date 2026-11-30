package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c> {
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.d> getProductDetailsUseCaseImplProvider;
    private final a module;

    private b(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.d> jVar) {
        this.module = aVar;
        this.getProductDetailsUseCaseImplProvider = jVar;
    }

    public static b a(a aVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.d> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c c(a aVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.d dVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c) tk0.i.e(aVar.a(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.d) this.getProductDetailsUseCaseImplProvider.get());
    }
}
