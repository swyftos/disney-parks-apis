package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.squareup.otto.StickyEventBus;
import java.util.Set;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class DinePlanApplicabilityAsyncInvokerImpl_Factory implements e<DinePlanApplicabilityAsyncInvokerImpl> {
    private final j<StickyEventBus> busProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<DinePlanApplicabilityUseCase> dinePlanApplicabilityUseCaseProvider;
    private final j<b> dispatcherProvider;
    private final j<Set<String>> stickyListenerIdsProvider;

    private DinePlanApplicabilityAsyncInvokerImpl_Factory(j<DinePlanApplicabilityUseCase> jVar, j<MobileOrderCopyProvider> jVar2, j<StickyEventBus> jVar3, j<Set<String>> jVar4, j<b> jVar5) {
        this.dinePlanApplicabilityUseCaseProvider = jVar;
        this.copyProvider = jVar2;
        this.busProvider = jVar3;
        this.stickyListenerIdsProvider = jVar4;
        this.dispatcherProvider = jVar5;
    }

    public static DinePlanApplicabilityAsyncInvokerImpl_Factory create(j<DinePlanApplicabilityUseCase> jVar, j<MobileOrderCopyProvider> jVar2, j<StickyEventBus> jVar3, j<Set<String>> jVar4, j<b> jVar5) {
        return new DinePlanApplicabilityAsyncInvokerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DinePlanApplicabilityAsyncInvokerImpl newInstance(DinePlanApplicabilityUseCase dinePlanApplicabilityUseCase, MobileOrderCopyProvider mobileOrderCopyProvider, StickyEventBus stickyEventBus, Set<String> set, b bVar) {
        return new DinePlanApplicabilityAsyncInvokerImpl(dinePlanApplicabilityUseCase, mobileOrderCopyProvider, stickyEventBus, set, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlanApplicabilityAsyncInvokerImpl m102get() {
        return newInstance((DinePlanApplicabilityUseCase) this.dinePlanApplicabilityUseCaseProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (StickyEventBus) this.busProvider.get(), (Set) this.stickyListenerIdsProvider.get(), (b) this.dispatcherProvider.get());
    }
}
