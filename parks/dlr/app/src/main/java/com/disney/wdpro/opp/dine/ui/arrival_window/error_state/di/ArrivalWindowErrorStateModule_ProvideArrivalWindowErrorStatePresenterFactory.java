package com.disney.wdpro.opp.dine.ui.arrival_window.error_state.di;

import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.ArrivalWindowErrorStatePresenter;
import com.disney.wdpro.opp.dine.ui.arrival_window.error_state.ArrivalWindowErrorStatePresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class ArrivalWindowErrorStateModule_ProvideArrivalWindowErrorStatePresenterFactory implements e<ArrivalWindowErrorStatePresenter> {
    private final j<ArrivalWindowErrorStatePresenterImpl> implProvider;
    private final ArrivalWindowErrorStateModule module;

    private ArrivalWindowErrorStateModule_ProvideArrivalWindowErrorStatePresenterFactory(ArrivalWindowErrorStateModule arrivalWindowErrorStateModule, j<ArrivalWindowErrorStatePresenterImpl> jVar) {
        this.module = arrivalWindowErrorStateModule;
        this.implProvider = jVar;
    }

    public static ArrivalWindowErrorStateModule_ProvideArrivalWindowErrorStatePresenterFactory create(ArrivalWindowErrorStateModule arrivalWindowErrorStateModule, j<ArrivalWindowErrorStatePresenterImpl> jVar) {
        return new ArrivalWindowErrorStateModule_ProvideArrivalWindowErrorStatePresenterFactory(arrivalWindowErrorStateModule, jVar);
    }

    public static ArrivalWindowErrorStatePresenter provideArrivalWindowErrorStatePresenter(ArrivalWindowErrorStateModule arrivalWindowErrorStateModule, ArrivalWindowErrorStatePresenterImpl arrivalWindowErrorStatePresenterImpl) {
        return (ArrivalWindowErrorStatePresenter) i.e(arrivalWindowErrorStateModule.provideArrivalWindowErrorStatePresenter(arrivalWindowErrorStatePresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalWindowErrorStatePresenter m27get() {
        return provideArrivalWindowErrorStatePresenter(this.module, (ArrivalWindowErrorStatePresenterImpl) this.implProvider.get());
    }
}
