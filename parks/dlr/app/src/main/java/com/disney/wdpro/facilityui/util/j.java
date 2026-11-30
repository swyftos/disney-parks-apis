package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class j implements tk0.e<i> {
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<ao.a> extraMagicHoursAnalyticsProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private j(tk0.j<ao.a> jVar, tk0.j<yn.i> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.extraMagicHoursAnalyticsProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static j a(tk0.j<ao.a> jVar, tk0.j<yn.i> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(ao.a aVar, yn.i iVar) {
        return new i(aVar, iVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        i iVarC = c((ao.a) this.extraMagicHoursAnalyticsProvider.get(), (yn.i) this.experienceRepositoryProvider.get());
        k.a(iVarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return iVarC;
    }
}
