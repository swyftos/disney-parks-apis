package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class KPricingModalPresenter_Factory implements e<KPricingModalPresenter> {
    private final j<k> analyticsHelperProvider;
    private final j<Bus> busProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<PricingModalResourceManager> pricingModalResourceManagerProvider;

    private KPricingModalPresenter_Factory(j<Bus> jVar, j<PricingModalResourceManager> jVar2, j<CommerceCheckoutDataManager> jVar3, j<k> jVar4) {
        this.busProvider = jVar;
        this.pricingModalResourceManagerProvider = jVar2;
        this.commerceCheckoutDataManagerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static KPricingModalPresenter_Factory create(j<Bus> jVar, j<PricingModalResourceManager> jVar2, j<CommerceCheckoutDataManager> jVar3, j<k> jVar4) {
        return new KPricingModalPresenter_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static KPricingModalPresenter newInstance(Bus bus, PricingModalResourceManager pricingModalResourceManager, CommerceCheckoutDataManager commerceCheckoutDataManager, k kVar) {
        return new KPricingModalPresenter(bus, pricingModalResourceManager, commerceCheckoutDataManager, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KPricingModalPresenter m50get() {
        return newInstance((Bus) this.busProvider.get(), (PricingModalResourceManager) this.pricingModalResourceManagerProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
