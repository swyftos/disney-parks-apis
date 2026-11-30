package com.disney.wdpro.opp.dine.mvvm.product.domain.use_case;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl_Factory implements e<MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<ResourceWrapper> resourceWrapperProvider;

    private MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl_Factory(j<ResourceWrapper> jVar, j<MobileOrderCopyProvider> jVar2, j<MobileOrderLiveConfigurations> jVar3) {
        this.resourceWrapperProvider = jVar;
        this.copyProvider = jVar2;
        this.mobileOrderLiveConfigurationsProvider = jVar3;
    }

    public static MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl_Factory create(j<ResourceWrapper> jVar, j<MobileOrderCopyProvider> jVar2, j<MobileOrderLiveConfigurations> jVar3) {
        return new MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl newInstance(ResourceWrapper resourceWrapper, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        return new MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl(resourceWrapper, mobileOrderCopyProvider, mobileOrderLiveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl m277get() {
        return newInstance((ResourceWrapper) this.resourceWrapperProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get());
    }
}
