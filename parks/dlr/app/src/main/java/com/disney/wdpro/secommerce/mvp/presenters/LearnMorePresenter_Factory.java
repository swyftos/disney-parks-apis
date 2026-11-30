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
public final class LearnMorePresenter_Factory implements e<LearnMorePresenter> {
    private final j<Bus> busProvider;
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DscribeInteractor> dscribeInteractorProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;

    private LearnMorePresenter_Factory(j<Bus> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<SpecialEventCommerceDataManager> jVar3, j<DscribeInteractor> jVar4, j<o> jVar5, j<CBCommerceSpecialEventsManager> jVar6) {
        this.busProvider = jVar;
        this.specialEventCommerceResourceProvider = jVar2;
        this.specialEventCommerceDataManagerProvider = jVar3;
        this.dscribeInteractorProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.cbCommerceSpecialEventsManagerProvider = jVar6;
    }

    public static LearnMorePresenter_Factory create(j<Bus> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<SpecialEventCommerceDataManager> jVar3, j<DscribeInteractor> jVar4, j<o> jVar5, j<CBCommerceSpecialEventsManager> jVar6) {
        return new LearnMorePresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static LearnMorePresenter newInstance(Bus bus, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceDataManager specialEventCommerceDataManager, DscribeInteractor dscribeInteractor, o oVar, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        return new LearnMorePresenter(bus, specialEventCommerceResourceProvider, specialEventCommerceDataManager, dscribeInteractor, oVar, cBCommerceSpecialEventsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LearnMorePresenter m25get() {
        return newInstance((Bus) this.busProvider.get(), (SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get(), (DscribeInteractor) this.dscribeInteractorProvider.get(), (o) this.crashHelperProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
