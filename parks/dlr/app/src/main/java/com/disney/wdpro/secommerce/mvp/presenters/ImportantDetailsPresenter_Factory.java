package com.disney.wdpro.secommerce.mvp.presenters;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class ImportantDetailsPresenter_Factory implements e<ImportantDetailsPresenter> {
    private final j<Bus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DscribeInteractor> dscribeInteractorProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;

    private ImportantDetailsPresenter_Factory(j<Bus> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<DscribeInteractor> jVar3, j<SpecialEventCommerceDataManager> jVar4, j<o> jVar5, j<CBCommerceSpecialEventsManager> jVar6) {
        this.busProvider = jVar;
        this.specialEventCommerceResourceProvider = jVar2;
        this.dscribeInteractorProvider = jVar3;
        this.specialEventCommerceDataManagerProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.cbCommerceSpecialEventsManagerProvider = jVar6;
    }

    public static ImportantDetailsPresenter_Factory create(j<Bus> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<DscribeInteractor> jVar3, j<SpecialEventCommerceDataManager> jVar4, j<o> jVar5, j<CBCommerceSpecialEventsManager> jVar6) {
        return new ImportantDetailsPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ImportantDetailsPresenter newInstance(Bus bus, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, DscribeInteractor dscribeInteractor, SpecialEventCommerceDataManager specialEventCommerceDataManager, o oVar, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        return new ImportantDetailsPresenter(bus, specialEventCommerceResourceProvider, dscribeInteractor, specialEventCommerceDataManager, oVar, cBCommerceSpecialEventsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ImportantDetailsPresenter m24get() {
        return newInstance((Bus) this.busProvider.get(), (SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (DscribeInteractor) this.dscribeInteractorProvider.get(), (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get(), (o) this.crashHelperProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
