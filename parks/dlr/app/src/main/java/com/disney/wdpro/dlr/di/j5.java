package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class j5 {
    @Singleton
    @Named("DashboardCache")
    public com.disney.wdpro.park.dashboard.h a(com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.analytics.o oVar) {
        return new com.disney.wdpro.park.dashboard.b(mVar.e(DLRCouchbaseDBName.DASHBOARD).H(), CardItem.Feature.DASHBOARD, oVar);
    }

    @Singleton
    yn.f b(com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new com.disney.wdpro.dash.dao.p(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.DASHBOARD, aVar);
    }

    @Singleton
    com.disney.wdpro.park.dashboard.module.onboarding.i c(com.disney.wdpro.park.dashboard.manager.a aVar) {
        return new com.disney.wdpro.dlr.dashboard.manager.c(aVar);
    }

    @Singleton
    yn.a0 d(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.i0(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.MOBILE_NETWORK);
    }

    @Named("DashboardSources")
    CardSource e(Context context, PhotoPassDashboardManagerImpl photoPassDashboardManagerImpl, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.park.util.o oVar, com.disney.wdpro.park.analytics.f fVar) {
        return new com.disney.wdpro.park.dashboard.sources.h0(context, photoPassDashboardManagerImpl, com.disney.wdpro.commons.deeplink.f0.LINK.getLink(), com.disney.wdpro.commons.deeplink.f0.GALLERY.getLink(), uVar, oVar, fVar);
    }

    @Named("DashboardSources")
    CardSource f(com.disney.wdpro.facilityui.manager.j0 j0Var, Context context, com.disney.wdpro.commons.x xVar, yn.l lVar, com.disney.wdpro.commons.monitor.l lVar2, com.disney.wdpro.facilityui.fragments.y0 y0Var, com.disney.wdpro.park.analytics.f fVar, com.disney.wdpro.park.util.o oVar) {
        return new com.disney.wdpro.park.dashboard.sources.p0(j0Var, context, xVar, com.disney.wdpro.commons.deeplink.e0.SHOWTIMES.getLink(), com.disney.wdpro.commons.deeplink.e0.PARKHOURS.getLink(), lVar, lVar2, y0Var, oVar, fVar);
    }
}
