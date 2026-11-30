package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.activities.SpecialEventTicketsActivity;
import com.disney.wdpro.secommerce.ui.fragments.ImportantDetailsFragment;
import com.disney.wdpro.secommerce.ui.fragments.LearnMoreFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventDisableFeatureFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventTicketsListingFragment;
import com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule {
    abstract ImportantDetailsFragment contributeImportantDetailsFragment();

    abstract LearnMoreFragment contributeLearnMoreFragment();

    abstract SpecialEventCommerceBaseFragment contributeSpecialEventCommerceBaseFragment();

    abstract SpecialEventDisableFeatureFragment contributeSpecialEventDisableFeatureFragment();

    abstract SpecialEventTicketsActivity contributeSpecialEventTicketsActivity();

    abstract SpecialEventTicketsListingFragment contributeSpecialEventTicketsListingFragment();

    abstract SpecialEventsConfigurationFragment contributeSpecialEventsConfigurationFragment();
}
