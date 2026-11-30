package com.disney.wdpro.hawkeye.ui.di;

/* JADX INFO: loaded from: classes37.dex */
public final class j implements jm0.e<com.disney.wdpro.hawkeye.domain.link.repository.a> {
    private final d module;
    private final jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.b> repoProvider;

    private j(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.b> jVar) {
        this.module = dVar;
        this.repoProvider = jVar;
    }

    public static j a(d dVar, jm0.j<com.disney.wdpro.hawkeye.domain.link.repository.b> jVar) {
        return new j(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.domain.link.repository.a c(d dVar, com.disney.wdpro.hawkeye.domain.link.repository.b bVar) {
        return (com.disney.wdpro.hawkeye.domain.link.repository.a) jm0.i.e(dVar.e(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.link.repository.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.link.repository.b) this.repoProvider.get());
    }
}
