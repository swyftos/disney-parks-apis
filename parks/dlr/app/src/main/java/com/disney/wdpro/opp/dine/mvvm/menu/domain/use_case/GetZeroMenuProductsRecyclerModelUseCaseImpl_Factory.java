package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetZeroMenuProductsRecyclerModelUseCaseImpl_Factory implements e<GetZeroMenuProductsRecyclerModelUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;

    private GetZeroMenuProductsRecyclerModelUseCaseImpl_Factory(j<MobileOrderCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static GetZeroMenuProductsRecyclerModelUseCaseImpl_Factory create(j<MobileOrderCopyProvider> jVar) {
        return new GetZeroMenuProductsRecyclerModelUseCaseImpl_Factory(jVar);
    }

    public static GetZeroMenuProductsRecyclerModelUseCaseImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new GetZeroMenuProductsRecyclerModelUseCaseImpl(mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetZeroMenuProductsRecyclerModelUseCaseImpl m223get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get());
    }
}
