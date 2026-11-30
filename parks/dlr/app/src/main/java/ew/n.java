package ew;

/* JADX INFO: loaded from: classes32.dex */
public final class n implements tk0.e<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c> {
    private final l module;
    private final tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> repoProvider;

    private n(l lVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        this.module = lVar;
        this.repoProvider = jVar;
    }

    public static n a(l lVar, tk0.j<com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d> jVar) {
        return new n(lVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c c(l lVar, com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d dVar) {
        return (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c) tk0.i.e(lVar.b(dVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.c get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.media.mbp.dlr.repository.d) this.repoProvider.get());
    }
}
