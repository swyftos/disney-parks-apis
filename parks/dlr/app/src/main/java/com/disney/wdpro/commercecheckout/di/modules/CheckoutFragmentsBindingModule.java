package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.FriendsAndFamilyFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.KPricingModalFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.KeySectionFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.SalesLegalCopyBaseFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.StringLegalCopyFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.StrictTermsAndConditionsFragment;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule {
    abstract CommerceAPDemographicInfoFragment contributeCommerceAPDemographicInfoFragment();

    abstract ConfirmationFragment contributeConfirmationFragment();

    abstract FriendsAndFamilyFragment contributeFriendsAndFamilyFragment();

    abstract KPricingModalFragment contributeKPricingModalFragment();

    abstract KeySectionFragment contributeKeySectionFragment();

    abstract ReviewAndPurchaseFragment contributeReviewAndPurchaseFragment();

    abstract SalesLegalCopyBaseFragment contributeSalesLegalCopyBaseFragment();

    abstract StrictTermsAndConditionsFragment contributeStrictTermsAndConditionsFragment();

    abstract StringLegalCopyFragment contributeStringLegalCopyFragment();

    abstract ViewAndSignAgreementFragment contributeViewAndSignAgreementFragment();
}
