package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APCommerceCheckoutModule_GetDemographicDataFragmentResultHandlerFactory implements e<APDemographicInfoFragment.DemographicDataResultHandler> {
    private final j<ApPassHolderDemographicDataManager> dataManagerProvider;
    private final APCommerceCheckoutModule module;

    private APCommerceCheckoutModule_GetDemographicDataFragmentResultHandlerFactory(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ApPassHolderDemographicDataManager> jVar) {
        this.module = aPCommerceCheckoutModule;
        this.dataManagerProvider = jVar;
    }

    public static APCommerceCheckoutModule_GetDemographicDataFragmentResultHandlerFactory create(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ApPassHolderDemographicDataManager> jVar) {
        return new APCommerceCheckoutModule_GetDemographicDataFragmentResultHandlerFactory(aPCommerceCheckoutModule, jVar);
    }

    public static APDemographicInfoFragment.DemographicDataResultHandler getDemographicDataFragmentResultHandler(APCommerceCheckoutModule aPCommerceCheckoutModule, ApPassHolderDemographicDataManager apPassHolderDemographicDataManager) {
        return (APDemographicInfoFragment.DemographicDataResultHandler) i.e(aPCommerceCheckoutModule.getDemographicDataFragmentResultHandler(apPassHolderDemographicDataManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APDemographicInfoFragment.DemographicDataResultHandler m8get() {
        return getDemographicDataFragmentResultHandler(this.module, (ApPassHolderDemographicDataManager) this.dataManagerProvider.get());
    }
}
