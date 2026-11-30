package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterExperienceDetailsFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperienceTrackerFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperiencesSelectionFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleProductFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchaseAllFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePassFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePricingFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierPassPurchaseFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierRedeemFragment;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterTripsActivity;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionFragmentBuilderModule;", "", "<init>", "()V", "contributeOrionFlutterTripsFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterTripsActivity$OrionFlutterTripsFragment;", "contributeOrionTripsTabFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionTripsTabFragment;", "contributeOrionFlutterExperienceDetailsFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterExperienceDetailsFragment;", "contributeOrionFlutterPamExperiencesSelectionFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamExperiencesSelectionFragment;", "contributeOrionFlutterPamExperienceTrackerFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamExperienceTrackerFragment;", "contributeOrionFlutterPamHubFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamHubFragment;", "contributeOrionFlutterPamModifyBundleExperienceFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifyBundleExperienceFragment;", "contributeOrionFlutterPamModifyBundleProductFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifyBundleProductFragment;", "contributeOrionFlutterPamModifySinglePassFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifySinglePassFragment;", "contributeOrionFlutterPamPurchaseAllFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchaseAllFragment;", "contributeOrionFlutterPamPurchasePassFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchasePassFragment;", "contributeOrionFlutterPamPurchasePricingFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchasePricingFragment;", "contributeOrionFlutterPremierModifyFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierModifyFragment;", "contributeOrionFlutterPremierPassPurchaseFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierPassPurchaseFragment;", "contributeOrionFlutterPremierRedeemFragment", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierRedeemFragment;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFragmentBuilderModule {
    public static final int $stable = 0;

    @NotNull
    public abstract OrionFlutterExperienceDetailsFragment contributeOrionFlutterExperienceDetailsFragment();

    @NotNull
    public abstract OrionFlutterPamExperienceTrackerFragment contributeOrionFlutterPamExperienceTrackerFragment();

    @NotNull
    public abstract OrionFlutterPamExperiencesSelectionFragment contributeOrionFlutterPamExperiencesSelectionFragment();

    @NotNull
    public abstract OrionFlutterPamHubFragment contributeOrionFlutterPamHubFragment();

    @NotNull
    public abstract OrionFlutterPamModifyBundleExperienceFragment contributeOrionFlutterPamModifyBundleExperienceFragment();

    @NotNull
    public abstract OrionFlutterPamModifyBundleProductFragment contributeOrionFlutterPamModifyBundleProductFragment();

    @NotNull
    public abstract OrionFlutterPamModifySinglePassFragment contributeOrionFlutterPamModifySinglePassFragment();

    @NotNull
    public abstract OrionFlutterPamPurchaseAllFragment contributeOrionFlutterPamPurchaseAllFragment();

    @NotNull
    public abstract OrionFlutterPamPurchasePassFragment contributeOrionFlutterPamPurchasePassFragment();

    @NotNull
    public abstract OrionFlutterPamPurchasePricingFragment contributeOrionFlutterPamPurchasePricingFragment();

    @NotNull
    public abstract OrionFlutterPremierModifyFragment contributeOrionFlutterPremierModifyFragment();

    @NotNull
    public abstract OrionFlutterPremierPassPurchaseFragment contributeOrionFlutterPremierPassPurchaseFragment();

    @NotNull
    public abstract OrionFlutterPremierRedeemFragment contributeOrionFlutterPremierRedeemFragment();

    @NotNull
    public abstract OrionFlutterTripsActivity.OrionFlutterTripsFragment contributeOrionFlutterTripsFragment();

    @NotNull
    public abstract OrionTripsTabFragment contributeOrionTripsTabFragment();
}
