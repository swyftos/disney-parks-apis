package com.disney.wdpro.opp.dine.atw.order_limit_reached.di;

import com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedPresenter;
import com.disney.wdpro.opp.dine.atw.order_limit_reached.ArrivalWindowOrderLimitReachedPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ArrivalWindowOrderLimitReachedModule_ProvideArrivalWindowOrderLimitReachedPresenterFactory implements e<ArrivalWindowOrderLimitReachedPresenter> {
    private final j<ArrivalWindowOrderLimitReachedPresenterImpl> implProvider;
    private final ArrivalWindowOrderLimitReachedModule module;

    private ArrivalWindowOrderLimitReachedModule_ProvideArrivalWindowOrderLimitReachedPresenterFactory(ArrivalWindowOrderLimitReachedModule arrivalWindowOrderLimitReachedModule, j<ArrivalWindowOrderLimitReachedPresenterImpl> jVar) {
        this.module = arrivalWindowOrderLimitReachedModule;
        this.implProvider = jVar;
    }

    public static ArrivalWindowOrderLimitReachedModule_ProvideArrivalWindowOrderLimitReachedPresenterFactory create(ArrivalWindowOrderLimitReachedModule arrivalWindowOrderLimitReachedModule, j<ArrivalWindowOrderLimitReachedPresenterImpl> jVar) {
        return new ArrivalWindowOrderLimitReachedModule_ProvideArrivalWindowOrderLimitReachedPresenterFactory(arrivalWindowOrderLimitReachedModule, jVar);
    }

    public static ArrivalWindowOrderLimitReachedPresenter provideArrivalWindowOrderLimitReachedPresenter(ArrivalWindowOrderLimitReachedModule arrivalWindowOrderLimitReachedModule, ArrivalWindowOrderLimitReachedPresenterImpl arrivalWindowOrderLimitReachedPresenterImpl) {
        return (ArrivalWindowOrderLimitReachedPresenter) i.e(arrivalWindowOrderLimitReachedModule.provideArrivalWindowOrderLimitReachedPresenter(arrivalWindowOrderLimitReachedPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowOrderLimitReachedPresenter m992get() {
        return provideArrivalWindowOrderLimitReachedPresenter(this.module, (ArrivalWindowOrderLimitReachedPresenterImpl) this.implProvider.get());
    }
}
