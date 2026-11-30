package com.disney.wdpro.apcommerce.di;

import com.disney.wdpro.apcommerce.ui.activities.APRenewalActivity;
import com.disney.wdpro.apcommerce.ui.activities.APSalesActivity;
import com.disney.wdpro.apcommerce.ui.activities.APUpgradesActivity;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APRenewalLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APRenewalsDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesGuestSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesPaymentOptionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APSalesReviewImportantDetailsFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesDownFragment;
import com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment;
import com.disney.wdpro.apcommerce.ui.fragments.AffiliationFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApBaseAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApDemographicInfoFragmentExt;
import com.disney.wdpro.apcommerce.ui.fragments.ApRenewalAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApSalesAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradeGuestSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ApUpgradesAddOnSelectionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.BlockoutCalendarFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ChangePassFragment;
import com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPassWithAffiliationFragment;
import com.disney.wdpro.apcommerce.ui.fragments.SelectPaymentOptionFragment;
import com.disney.wdpro.apcommerce.ui.fragments.StaticBlockoutCalendarFragment;
import com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class APCommerceUIBindingModule {
    abstract APSalesLandingFragment contributeAAPSalesLandingFragment();

    abstract APCommerceBaseActivity contributeAPCommerceBaseActivity();

    abstract APCommerceBaseDownFragment contributeAPCommerceBaseDownFragment();

    abstract APCommerceBaseFragment contributeAPCommerceBaseFragment();

    abstract APRenewalActivity contributeAPRenewalActivity();

    abstract APRenewalLandingFragment contributeAPRenewalLandingFragment();

    abstract APRenewalsDownFragment contributeAPRenewalsDownFragment();

    abstract APSalesActivity contributeAPSalesActivity();

    abstract APSalesDownFragment contributeAPSalesDownFragment();

    abstract APSalesGuestSelectionFragment contributeAPSalesGuestSelectionFragment();

    abstract APSalesPaymentOptionFragment contributeAPSalesPaymentOptionFragment();

    abstract APSalesReviewImportantDetailsFragment contributeAPSalesReviewImportantDetailsFragment();

    abstract APUpgradesActivity contributeAPUpgradesActivity();

    abstract APUpgradesDownFragment contributeAPUpgradesDownFragment();

    abstract APUpgradesLandingFragment contributeAPUpgradesLandingFragment();

    abstract AffiliationFragment contributeAffiliationFragment();

    abstract ApBaseAddOnSelectionFragment contributeApBaseAddOnSelectionFragment();

    abstract ApDemographicInfoFragmentExt contributeApDemographicInfoFragmentExt();

    abstract ApRenewalAddOnSelectionFragment contributeApRenewalAddOnSelectionFragment();

    abstract ApSalesAddOnSelectionFragment contributeApSalesAddOnSelectionFragment();

    abstract ApUpgradeGuestSelectionFragment contributeApUpgradeGuestSelectionFragment();

    abstract ApUpgradesAddOnSelectionFragment contributeApUpgradesAddOnSelectionFragment();

    abstract BlockoutCalendarFragment contributeBlockoutCalendarFragment();

    abstract ChangePassFragment contributeChangePassFragment();

    abstract ReservationTransferScreenFragment contributeReservationTransferScreenFragment();

    abstract SelectPassLandingBaseFragment contributeSelectPassLandingBaseFragment();

    abstract SelectPassWithAffiliationFragment contributeSelectPassWithAffiliationFragment();

    abstract SelectPaymentOptionFragment contributeSelectPaymentOptionFragment();

    abstract StaticBlockoutCalendarFragment contributeStaticBlockoutCalendarFragment();

    abstract UpdateAgeFragment contributeUpdateAgeFragment();
}
