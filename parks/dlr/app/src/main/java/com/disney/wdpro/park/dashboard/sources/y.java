package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.park.d7;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class y implements tk0.e<x> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.f> dashboardRepositoryProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.h> healthCheckStateHelperProvider;
    private final tk0.j<com.google.common.base.p<d7>> resortItemsProvider;

    private y(tk0.j<Context> jVar, tk0.j<yn.f> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.helpers.h> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<com.google.common.base.p<d7>> jVar6) {
        this.contextProvider = jVar;
        this.dashboardRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.healthCheckStateHelperProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.resortItemsProvider = jVar6;
    }

    public static y a(tk0.j<Context> jVar, tk0.j<yn.f> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.park.helpers.h> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<com.google.common.base.p<d7>> jVar6) {
        return new y(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static x c(Context context, yn.f fVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.helpers.h hVar, com.disney.wdpro.httpclient.authentication.f fVar2, com.google.common.base.p<d7> pVar) {
        return new x(context, fVar, aVar, hVar, fVar2, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (yn.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.helpers.h) this.healthCheckStateHelperProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.google.common.base.p) this.resortItemsProvider.get());
    }
}
