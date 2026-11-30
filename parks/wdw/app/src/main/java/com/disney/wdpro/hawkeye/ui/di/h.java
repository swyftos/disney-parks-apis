package com.disney.wdpro.hawkeye.ui.di;

/* JADX INFO: loaded from: classes37.dex */
public final class h implements jm0.e<com.disney.wdpro.hawkeye.ui.validator.a> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.validator.b> magicBandValidatorProvider;
    private final d module;

    private h(d dVar, jm0.j<com.disney.wdpro.hawkeye.ui.validator.b> jVar) {
        this.module = dVar;
        this.magicBandValidatorProvider = jVar;
    }

    public static h a(d dVar, jm0.j<com.disney.wdpro.hawkeye.ui.validator.b> jVar) {
        return new h(dVar, jVar);
    }

    public static com.disney.wdpro.hawkeye.ui.validator.a c(d dVar, com.disney.wdpro.hawkeye.ui.validator.b bVar) {
        return (com.disney.wdpro.hawkeye.ui.validator.a) jm0.i.e(dVar.c(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.ui.validator.a get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.validator.b) this.magicBandValidatorProvider.get());
    }
}
