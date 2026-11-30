package com.disney.wdpro.facilityui.util;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<qo.a> extraMagicHoursAnalyticsProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;

    private j(jm0.j<qo.a> jVar, jm0.j<oo.j> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.extraMagicHoursAnalyticsProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static j a(jm0.j<qo.a> jVar, jm0.j<oo.j> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(qo.a aVar, oo.j jVar) {
        return new i(aVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        i iVarC = c((qo.a) this.extraMagicHoursAnalyticsProvider.get(), (oo.j) this.experienceRepositoryProvider.get());
        k.a(iVarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return iVarC;
    }
}
