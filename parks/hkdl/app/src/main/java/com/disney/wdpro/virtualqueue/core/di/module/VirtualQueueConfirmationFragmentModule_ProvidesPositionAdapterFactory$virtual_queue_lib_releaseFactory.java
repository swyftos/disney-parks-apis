package com.disney.wdpro.virtualqueue.core.di.module;

import android.graphics.Point;
import com.disney.wdpro.commons.deeplink.f;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.my_queues.PartyListAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueConfirmationFragmentModule_ProvidesPositionAdapterFactory$virtual_queue_lib_releaseFactory implements e<PositionAdapter.Factory> {
    private final j<f> deepLinkConfigProvider;
    private final j<FacilityUtils> facilityUtilsProvider;
    private final VirtualQueueConfirmationFragmentModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<PartyListAdapter.Factory> partyListAdapterFactoryProvider;
    private final j<PicassoUtils> picassoUtilsProvider;
    private final j<Point> screenSizeProvider;
    private final j<VirtualQueueAnalytics> virtualQueueAnalyticsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueConfirmationFragmentModule_ProvidesPositionAdapterFactory$virtual_queue_lib_releaseFactory(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<PicassoUtils> jVar, j<VirtualQueueAnalytics> jVar2, j<n> jVar3, j<FacilityUtils> jVar4, j<Point> jVar5, j<VirtualQueueThemer> jVar6, j<f> jVar7, j<PartyListAdapter.Factory> jVar8) {
        this.module = virtualQueueConfirmationFragmentModule;
        this.picassoUtilsProvider = jVar;
        this.virtualQueueAnalyticsProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.facilityUtilsProvider = jVar4;
        this.screenSizeProvider = jVar5;
        this.vqThemerProvider = jVar6;
        this.deepLinkConfigProvider = jVar7;
        this.partyListAdapterFactoryProvider = jVar8;
    }

    public static VirtualQueueConfirmationFragmentModule_ProvidesPositionAdapterFactory$virtual_queue_lib_releaseFactory create(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, j<PicassoUtils> jVar, j<VirtualQueueAnalytics> jVar2, j<n> jVar3, j<FacilityUtils> jVar4, j<Point> jVar5, j<VirtualQueueThemer> jVar6, j<f> jVar7, j<PartyListAdapter.Factory> jVar8) {
        return new VirtualQueueConfirmationFragmentModule_ProvidesPositionAdapterFactory$virtual_queue_lib_releaseFactory(virtualQueueConfirmationFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static PositionAdapter.Factory providesPositionAdapterFactory$virtual_queue_lib_release(VirtualQueueConfirmationFragmentModule virtualQueueConfirmationFragmentModule, PicassoUtils picassoUtils, VirtualQueueAnalytics virtualQueueAnalytics, n nVar, FacilityUtils facilityUtils, Point point, VirtualQueueThemer virtualQueueThemer, f fVar, PartyListAdapter.Factory factory) {
        return (PositionAdapter.Factory) i.e(virtualQueueConfirmationFragmentModule.providesPositionAdapterFactory$virtual_queue_lib_release(picassoUtils, virtualQueueAnalytics, nVar, facilityUtils, point, virtualQueueThemer, fVar, factory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PositionAdapter.Factory m178get() {
        return providesPositionAdapterFactory$virtual_queue_lib_release(this.module, (PicassoUtils) this.picassoUtilsProvider.get(), (VirtualQueueAnalytics) this.virtualQueueAnalyticsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (Point) this.screenSizeProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (f) this.deepLinkConfigProvider.get(), (PartyListAdapter.Factory) this.partyListAdapterFactoryProvider.get());
    }
}
