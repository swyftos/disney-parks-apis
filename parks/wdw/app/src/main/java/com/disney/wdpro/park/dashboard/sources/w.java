package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.c7;

/* JADX INFO: loaded from: classes22.dex */
public final class w implements jm0.e<v> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.h> healthCheckStateHelperProvider;
    private final jm0.j<com.google.common.base.p<c7>> resortItemsProvider;

    private w(jm0.j<Context> jVar, jm0.j<oo.g> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.helpers.h> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.google.common.base.p<c7>> jVar6) {
        this.contextProvider = jVar;
        this.dashboardRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.healthCheckStateHelperProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.resortItemsProvider = jVar6;
    }

    public static w a(jm0.j<Context> jVar, jm0.j<oo.g> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<com.disney.wdpro.park.helpers.h> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.google.common.base.p<c7>> jVar6) {
        return new w(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static v c(Context context, oo.g gVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.helpers.h hVar, AuthenticationManager authenticationManager, com.google.common.base.p<c7> pVar) {
        return new v(context, gVar, aVar, hVar, authenticationManager, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Context) this.contextProvider.get(), (oo.g) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.park.helpers.h) this.healthCheckStateHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.google.common.base.p) this.resortItemsProvider.get());
    }
}
