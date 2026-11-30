package com.disney.wdpro.hawkeye.ui.di;

/* JADX INFO: loaded from: classes37.dex */
public final class i implements jm0.e<y80.d> {
    private final jm0.j<com.disney.wdpro.hawkeye.ui.validator.a> magicbandLinkingValidatorProvider;
    private final d module;

    private i(d dVar, jm0.j<com.disney.wdpro.hawkeye.ui.validator.a> jVar) {
        this.module = dVar;
        this.magicbandLinkingValidatorProvider = jVar;
    }

    public static i a(d dVar, jm0.j<com.disney.wdpro.hawkeye.ui.validator.a> jVar) {
        return new i(dVar, jVar);
    }

    public static y80.d c(d dVar, com.disney.wdpro.hawkeye.ui.validator.a aVar) {
        return (y80.d) jm0.i.e(dVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y80.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.validator.a) this.magicbandLinkingValidatorProvider.get());
    }
}
