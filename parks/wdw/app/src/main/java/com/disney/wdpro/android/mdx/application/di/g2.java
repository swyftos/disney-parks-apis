package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class g2 {
    @Singleton
    @Named("DashboardCache")
    public com.disney.wdpro.park.dashboard.h a(com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.analytics.o oVar) {
        return new com.disney.wdpro.park.dashboard.b(mVar.e("dashboard.82610").H(), CardItem.Feature.DASHBOARD, oVar);
    }

    @Singleton
    oo.g b(com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.dash.dash_secure.f fVar, AuthenticationManager authenticationManager) {
        return new com.disney.wdpro.dash.dao.p(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.DASHBOARD, aVar);
    }

    @Named("DashboardSources")
    CardSource c(ProxyFactory proxyFactory, com.disney.wdpro.park.dashboard.sources.s sVar) {
        return (CardSource) proxyFactory.createProxy(sVar);
    }

    @Singleton
    com.disney.wdpro.park.dashboard.module.onboarding.g d(com.disney.wdpro.android.mdx.dashboard.commands.a aVar) {
        return new rl.a(aVar);
    }

    @Singleton
    oo.b0 e(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.i0(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.MOBILE_NETWORK);
    }

    @Named("DashboardSources")
    CardSource f(Context context, PhotoPassDashboardManagerImpl photoPassDashboardManagerImpl, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.util.o oVar) {
        return new com.disney.wdpro.park.dashboard.sources.h0(context, photoPassDashboardManagerImpl, com.disney.wdpro.commons.deeplink.h0.SCAN.getLink(), com.disney.wdpro.commons.deeplink.h0.GALLERY.getLink(), uVar, oVar, fVar);
    }

    @Named("DashboardSources")
    CardSource g(com.disney.wdpro.facilityui.manager.a1 a1Var, Context context, com.disney.wdpro.commons.x xVar, oo.m mVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.park.util.o oVar, com.disney.wdpro.park.analytics.f fVar) {
        return new com.disney.wdpro.park.dashboard.sources.p0(a1Var, context, xVar, "parkhours/showtimes", "parkhours", mVar, lVar, y0Var, oVar, fVar);
    }
}
