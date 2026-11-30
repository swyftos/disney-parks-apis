package com.disney.wdpro.opp.dine.dine_plan_options.di;

import com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsPresenter;
import com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsPresenterImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DinePlanOptionsModule_ProvideEditDinePlanOptionsPresenterFactory implements e<DinePlanOptionsPresenter> {
    private final j<DinePlanOptionsPresenterImpl> implProvider;
    private final DinePlanOptionsModule module;

    private DinePlanOptionsModule_ProvideEditDinePlanOptionsPresenterFactory(DinePlanOptionsModule dinePlanOptionsModule, j<DinePlanOptionsPresenterImpl> jVar) {
        this.module = dinePlanOptionsModule;
        this.implProvider = jVar;
    }

    public static DinePlanOptionsModule_ProvideEditDinePlanOptionsPresenterFactory create(DinePlanOptionsModule dinePlanOptionsModule, j<DinePlanOptionsPresenterImpl> jVar) {
        return new DinePlanOptionsModule_ProvideEditDinePlanOptionsPresenterFactory(dinePlanOptionsModule, jVar);
    }

    public static DinePlanOptionsPresenter provideEditDinePlanOptionsPresenter(DinePlanOptionsModule dinePlanOptionsModule, DinePlanOptionsPresenterImpl dinePlanOptionsPresenterImpl) {
        return (DinePlanOptionsPresenter) i.e(dinePlanOptionsModule.provideEditDinePlanOptionsPresenter(dinePlanOptionsPresenterImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DinePlanOptionsPresenter m1279get() {
        return provideEditDinePlanOptionsPresenter(this.module, (DinePlanOptionsPresenterImpl) this.implProvider.get());
    }
}
