package com.disney.wdpro.ap_commerce_checkout.di;

import android.content.Context;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManagerImpl;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.DemographicDataFragmentConfiguratorImpl;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class APCommerceCheckoutModule {
    @Singleton
    APDemographicInfoFragment.DemographicDataFragmentConfigurator getDemographicDataFragmentConfigurator(ApPassHolderDemographicDataManager apPassHolderDemographicDataManager, x xVar, Context context) {
        return new DemographicDataFragmentConfiguratorImpl(context, apPassHolderDemographicDataManager, xVar);
    }

    @Singleton
    APDemographicInfoFragment.DemographicDataResultHandler getDemographicDataFragmentResultHandler(ApPassHolderDemographicDataManager apPassHolderDemographicDataManager) {
        return apPassHolderDemographicDataManager;
    }

    @Singleton
    APCommerceCheckoutManager provideAPCommerceCheckoutManager(ProxyFactory proxyFactory, APCommerceCheckoutManagerImpl aPCommerceCheckoutManagerImpl) {
        return (APCommerceCheckoutManager) proxyFactory.createProxy(aPCommerceCheckoutManagerImpl);
    }

    @Singleton
    ApPassHolderDemographicDataManager provideApPassHolderDemographicDataManager(APCommerceCheckoutManager aPCommerceCheckoutManager) {
        return new ApPassHolderDemographicDataManager(aPCommerceCheckoutManager);
    }
}
