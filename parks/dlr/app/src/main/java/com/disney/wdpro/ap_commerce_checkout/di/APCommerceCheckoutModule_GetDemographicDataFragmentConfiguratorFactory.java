package com.disney.wdpro.ap_commerce_checkout.di;

import android.content.Context;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APCommerceCheckoutModule_GetDemographicDataFragmentConfiguratorFactory implements e<APDemographicInfoFragment.DemographicDataFragmentConfigurator> {
    private final j<Context> contextProvider;
    private final j<ApPassHolderDemographicDataManager> dataManagerProvider;
    private final APCommerceCheckoutModule module;
    private final j<x> timeProvider;

    private APCommerceCheckoutModule_GetDemographicDataFragmentConfiguratorFactory(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ApPassHolderDemographicDataManager> jVar, j<x> jVar2, j<Context> jVar3) {
        this.module = aPCommerceCheckoutModule;
        this.dataManagerProvider = jVar;
        this.timeProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static APCommerceCheckoutModule_GetDemographicDataFragmentConfiguratorFactory create(APCommerceCheckoutModule aPCommerceCheckoutModule, j<ApPassHolderDemographicDataManager> jVar, j<x> jVar2, j<Context> jVar3) {
        return new APCommerceCheckoutModule_GetDemographicDataFragmentConfiguratorFactory(aPCommerceCheckoutModule, jVar, jVar2, jVar3);
    }

    public static APDemographicInfoFragment.DemographicDataFragmentConfigurator getDemographicDataFragmentConfigurator(APCommerceCheckoutModule aPCommerceCheckoutModule, ApPassHolderDemographicDataManager apPassHolderDemographicDataManager, x xVar, Context context) {
        return (APDemographicInfoFragment.DemographicDataFragmentConfigurator) i.e(aPCommerceCheckoutModule.getDemographicDataFragmentConfigurator(apPassHolderDemographicDataManager, xVar, context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public APDemographicInfoFragment.DemographicDataFragmentConfigurator m7get() {
        return getDemographicDataFragmentConfigurator(this.module, (ApPassHolderDemographicDataManager) this.dataManagerProvider.get(), (x) this.timeProvider.get(), (Context) this.contextProvider.get());
    }
}
