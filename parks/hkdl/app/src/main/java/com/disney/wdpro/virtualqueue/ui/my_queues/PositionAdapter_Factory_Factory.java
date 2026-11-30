package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.graphics.Point;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PositionAdapter_Factory_Factory implements dl0.e<PositionAdapter.Factory> {
    private final dl0.j<com.disney.wdpro.commons.deeplink.f> deepLinkConfigProvider;
    private final dl0.j<FacilityUtils> facilityUtilsProvider;
    private final dl0.j<n> parkAppConfigurationProvider;
    private final dl0.j<PartyListAdapter.Factory> partyListAdapterFactoryProvider;
    private final dl0.j<PicassoUtils> picassoUtilsProvider;
    private final dl0.j<Point> screenSizeProvider;
    private final dl0.j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private PositionAdapter_Factory_Factory(dl0.j<PicassoUtils> jVar, dl0.j<VirtualQueueAnalytics> jVar2, dl0.j<n> jVar3, dl0.j<FacilityUtils> jVar4, dl0.j<Point> jVar5, dl0.j<VirtualQueueThemer> jVar6, dl0.j<com.disney.wdpro.commons.deeplink.f> jVar7, dl0.j<PartyListAdapter.Factory> jVar8) {
        this.picassoUtilsProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.facilityUtilsProvider = jVar4;
        this.screenSizeProvider = jVar5;
        this.vqThemerProvider = jVar6;
        this.deepLinkConfigProvider = jVar7;
        this.partyListAdapterFactoryProvider = jVar8;
    }

    public static PositionAdapter_Factory_Factory create(dl0.j<PicassoUtils> jVar, dl0.j<VirtualQueueAnalytics> jVar2, dl0.j<n> jVar3, dl0.j<FacilityUtils> jVar4, dl0.j<Point> jVar5, dl0.j<VirtualQueueThemer> jVar6, dl0.j<com.disney.wdpro.commons.deeplink.f> jVar7, dl0.j<PartyListAdapter.Factory> jVar8) {
        return new PositionAdapter_Factory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static PositionAdapter.Factory newInstance(PicassoUtils picassoUtils, VirtualQueueAnalytics virtualQueueAnalytics, n nVar, FacilityUtils facilityUtils, Point point, VirtualQueueThemer virtualQueueThemer, com.disney.wdpro.commons.deeplink.f fVar, PartyListAdapter.Factory factory) {
        return new PositionAdapter.Factory(picassoUtils, virtualQueueAnalytics, nVar, facilityUtils, point, virtualQueueThemer, fVar, factory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PositionAdapter.Factory m277get() {
        return newInstance((PicassoUtils) this.picassoUtilsProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (Point) this.screenSizeProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (com.disney.wdpro.commons.deeplink.f) this.deepLinkConfigProvider.get(), (PartyListAdapter.Factory) this.partyListAdapterFactoryProvider.get());
    }
}
