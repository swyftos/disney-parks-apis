package kw;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements jm0.e<com.disney.wdpro.hawkeye.domain.mbp.update.a> {
    private final jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.repository.c> firmwareRepositoryProvider;
    private final s module;

    private t(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.repository.c> jVar) {
        this.module = sVar;
        this.firmwareRepositoryProvider = jVar;
    }

    public static t a(s sVar, jm0.j<com.disney.wdpro.hawkeye.domain.mbp.update.repository.c> jVar) {
        return new t(sVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.mbp.update.a c(s sVar, com.disney.wdpro.hawkeye.domain.mbp.update.repository.c cVar) {
        return (com.disney.wdpro.hawkeye.domain.mbp.update.a) jm0.i.e(sVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.mbp.update.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.mbp.update.repository.c) this.firmwareRepositoryProvider.get());
    }
}
