package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface APCommerceCheckoutComponent {
    APCommerceCheckoutManager getAPCommerceCheckoutManager();

    ApPassHolderDemographicDataManager getApPassHolderDemographicDataManager();

    APDemographicInfoFragment.DemographicDataFragmentConfigurator getDemographicDataFragmentConfigurator();

    APDemographicInfoFragment.DemographicDataResultHandler getDemographicDataFragmentResultHandler();

    void inject(APOrderConfirmationFragment aPOrderConfirmationFragment);
}
