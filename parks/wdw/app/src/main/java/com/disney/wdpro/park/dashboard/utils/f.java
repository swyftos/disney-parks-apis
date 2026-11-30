package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.dash.dao.u0;
import com.disney.wdpro.dash.dash_secure.k;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class f implements jm0.e<e> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<b> channelHelperProvider;
    private final j<Optional<k>> dashSecureManagerProvider;
    private final j<u0> themeableHeaderDaoProvider;

    private f(j<u0> jVar, j<Optional<k>> jVar2, j<b> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.themeableHeaderDaoProvider = jVar;
        this.dashSecureManagerProvider = jVar2;
        this.channelHelperProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static f a(j<u0> jVar, j<Optional<k>> jVar2, j<b> jVar3, j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new f(jVar, jVar2, jVar3, jVar4);
    }

    public static e c(u0 u0Var, Optional<k> optional, b bVar, com.disney.wdpro.commons.utils.a aVar) {
        return new e(u0Var, optional, bVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((u0) this.themeableHeaderDaoProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (b) this.channelHelperProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
