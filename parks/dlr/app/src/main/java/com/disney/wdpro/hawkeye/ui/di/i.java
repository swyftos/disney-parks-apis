package com.disney.wdpro.hawkeye.ui.di;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class i implements tk0.e<y70.d> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.validator.a> magicbandLinkingValidatorProvider;
    private final d module;

    private i(d dVar, tk0.j<com.disney.wdpro.hawkeye.ui.validator.a> jVar) {
        this.module = dVar;
        this.magicbandLinkingValidatorProvider = jVar;
    }

    public static i a(d dVar, tk0.j<com.disney.wdpro.hawkeye.ui.validator.a> jVar) {
        return new i(dVar, jVar);
    }

    public static y70.d c(d dVar, com.disney.wdpro.hawkeye.ui.validator.a aVar) {
        return (y70.d) tk0.i.e(dVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y70.d get() {
        return c(this.module, (com.disney.wdpro.hawkeye.ui.validator.a) this.magicbandLinkingValidatorProvider.get());
    }
}
