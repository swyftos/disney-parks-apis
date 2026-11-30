package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.dash.dao.s0;
import com.disney.wdpro.dash.dash_secure.k;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h implements tk0.e<g> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<d> channelHelperProvider;
    private final j<Optional<k>> dashSecureManagerProvider;
    private final j<s0> themeableHeaderDaoProvider;

    private h(j<s0> jVar, j<Optional<k>> jVar2, j<d> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.themeableHeaderDaoProvider = jVar;
        this.dashSecureManagerProvider = jVar2;
        this.channelHelperProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static h a(j<s0> jVar, j<Optional<k>> jVar2, j<d> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new h(jVar, jVar2, jVar3, jVar4);
    }

    public static g c(s0 s0Var, Optional<k> optional, d dVar, com.disney.wdpro.commons.utils.a aVar) {
        return new g(s0Var, optional, dVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((s0) this.themeableHeaderDaoProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (d) this.channelHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
