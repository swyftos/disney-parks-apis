package com.disney.wdpro.opp.dine.mvvm.warning.domain;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetAlcoholWarningCopyUseCaseImpl_Factory implements e<GetAlcoholWarningCopyUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;

    private GetAlcoholWarningCopyUseCaseImpl_Factory(j<MobileOrderCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static GetAlcoholWarningCopyUseCaseImpl_Factory create(j<MobileOrderCopyProvider> jVar) {
        return new GetAlcoholWarningCopyUseCaseImpl_Factory(jVar);
    }

    public static GetAlcoholWarningCopyUseCaseImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new GetAlcoholWarningCopyUseCaseImpl(mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetAlcoholWarningCopyUseCaseImpl m325get() {
        return newInstance((MobileOrderCopyProvider) this.copyProvider.get());
    }
}
