package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApi;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability.ApplicabilityApiImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDinePlanCartFragmentModule_ProvideApplicabilityApiFactory implements e<ApplicabilityApi> {
    private final j<ApplicabilityApiImpl> implProvider;
    private final MobileOrderDinePlanCartFragmentModule module;

    private MobileOrderDinePlanCartFragmentModule_ProvideApplicabilityApiFactory(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<ApplicabilityApiImpl> jVar) {
        this.module = mobileOrderDinePlanCartFragmentModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDinePlanCartFragmentModule_ProvideApplicabilityApiFactory create(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, j<ApplicabilityApiImpl> jVar) {
        return new MobileOrderDinePlanCartFragmentModule_ProvideApplicabilityApiFactory(mobileOrderDinePlanCartFragmentModule, jVar);
    }

    public static ApplicabilityApi provideApplicabilityApi(MobileOrderDinePlanCartFragmentModule mobileOrderDinePlanCartFragmentModule, ApplicabilityApiImpl applicabilityApiImpl) {
        return (ApplicabilityApi) i.e(mobileOrderDinePlanCartFragmentModule.provideApplicabilityApi(applicabilityApiImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ApplicabilityApi m127get() {
        return provideApplicabilityApi(this.module, (ApplicabilityApiImpl) this.implProvider.get());
    }
}
