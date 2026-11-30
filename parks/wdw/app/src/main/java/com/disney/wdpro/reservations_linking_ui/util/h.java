package com.disney.wdpro.reservations_linking_ui.util;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes26.dex */
public final class h implements jm0.e<g> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> reservationsManagerProvider;

    private h(jm0.j<AuthenticationManager> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<Context> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.reservationsManagerProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static h a(jm0.j<AuthenticationManager> jVar, jm0.j<com.disney.wdpro.reservations_linking_ui.manager.e> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.commons.utils.l> jVar4, jm0.j<Context> jVar5) {
        return new h(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static g c(AuthenticationManager authenticationManager, com.disney.wdpro.reservations_linking_ui.manager.e eVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.commons.utils.l lVar, Context context) {
        return new g(authenticationManager, eVar, kVar, lVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.reservations_linking_ui.manager.e) this.reservationsManagerProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get(), (Context) this.contextProvider.get());
    }
}
