package com.disney.wdpro.secommerce.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsInteractor;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class SpecialEventsListingPresenter_Factory implements e<SpecialEventsListingPresenter> {
    private final j<k> analyticsHelperProvider;
    private final j<Bus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<SpecialEventCommerceDataManager> dataManagerProvider;
    private final j<l> facilityRepositoryProvider;
    private final j<OfflineContentInteractor> offlineContentInteractorProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;
    private final j<SpecialEventsInteractor> specialEventsInteractorProvider;

    private SpecialEventsListingPresenter_Factory(j<Bus> jVar, j<SpecialEventCommerceDataManager> jVar2, j<SpecialEventCommerceResourceProvider> jVar3, j<CBCommerceSpecialEventsManager> jVar4, j<SpecialEventCommerceConfiguration> jVar5, j<SpecialEventsInteractor> jVar6, j<OfflineContentInteractor> jVar7, j<k> jVar8, j<l> jVar9, j<o> jVar10) {
        this.busProvider = jVar;
        this.dataManagerProvider = jVar2;
        this.specialEventCommerceResourceProvider = jVar3;
        this.cbCommerceSpecialEventsManagerProvider = jVar4;
        this.specialEventCommerceConfigurationProvider = jVar5;
        this.specialEventsInteractorProvider = jVar6;
        this.offlineContentInteractorProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.facilityRepositoryProvider = jVar9;
        this.crashHelperProvider = jVar10;
    }

    public static SpecialEventsListingPresenter_Factory create(j<Bus> jVar, j<SpecialEventCommerceDataManager> jVar2, j<SpecialEventCommerceResourceProvider> jVar3, j<CBCommerceSpecialEventsManager> jVar4, j<SpecialEventCommerceConfiguration> jVar5, j<SpecialEventsInteractor> jVar6, j<OfflineContentInteractor> jVar7, j<k> jVar8, j<l> jVar9, j<o> jVar10) {
        return new SpecialEventsListingPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static SpecialEventsListingPresenter newInstance(Bus bus, SpecialEventCommerceDataManager specialEventCommerceDataManager, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventsInteractor specialEventsInteractor, OfflineContentInteractor offlineContentInteractor, k kVar, l lVar, o oVar) {
        return new SpecialEventsListingPresenter(bus, specialEventCommerceDataManager, specialEventCommerceResourceProvider, cBCommerceSpecialEventsManager, specialEventCommerceConfiguration, specialEventsInteractor, offlineContentInteractor, kVar, lVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialEventsListingPresenter m27get() {
        return newInstance((Bus) this.busProvider.get(), (SpecialEventCommerceDataManager) this.dataManagerProvider.get(), (SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (SpecialEventsInteractor) this.specialEventsInteractorProvider.get(), (OfflineContentInteractor) this.offlineContentInteractorProvider.get(), (k) this.analyticsHelperProvider.get(), (l) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
