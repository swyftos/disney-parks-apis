package cw;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements jm0.e<com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> mbpAssetRepositoryProvider;
    private final x module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> uploadNewMbpThemeToBandUseCaseProvider;

    private c0(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar2) {
        this.module = xVar;
        this.uploadNewMbpThemeToBandUseCaseProvider = jVar;
        this.mbpAssetRepositoryProvider = jVar2;
    }

    public static c0 a(x xVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.b> jVar, jm0.j<com.disney.wdpro.hawkeye.domain.theme.repository.a> jVar2) {
        return new c0(xVar, jVar, jVar2);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h c(x xVar, com.disney.wdpro.hawkeye.domain.mbp.update.b bVar, com.disney.wdpro.hawkeye.domain.theme.repository.a aVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h) jm0.i.e(xVar.e(bVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.usecase.h get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.mbp.update.b) this.uploadNewMbpThemeToBandUseCaseProvider.get(), (com.disney.wdpro.hawkeye.domain.theme.repository.a) this.mbpAssetRepositoryProvider.get());
    }
}
