package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterExperienceDetailsActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperienceTrackerActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperiencesSelectionActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleExperienceActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleProductActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchaseAllActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamPurchasePricingActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierPassPurchaseActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierRedeemActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterTripsActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionActivityBuilderModule;", "", "<init>", "()V", "contributeOrionFlutterTripsActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterTripsActivity;", "contributeOrionBaseFlutterFragmentActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionBaseFlutterFragmentActivity;", "contributeOrionFlutterPamExperiencesSelectionActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamExperiencesSelectionActivity;", "contributeOrionFlutterPamExperienceTrackerActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamExperienceTrackerActivity;", "contributeOrionFlutterPamHubActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamHubActivity;", "contributeOrionFlutterPamModifyBundleExperienceActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifyBundleExperienceActivity;", "contributeOrionFlutterPamModifyBundleProductActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifyBundleProductActivity;", "contributeOrionFlutterPamModifySinglePassActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamModifySinglePassActivity;", "contributeOrionFlutterPamPurchaseAllActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchaseAllActivity;", "contributeOrionFlutterPamPurchasePassActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchasePassActivity;", "contributeOrionFlutterPamPurchasePricingActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPamPurchasePricingActivity;", "contributeOrionFlutterPremierModifyActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierModifyActivity;", "contributeOrionFlutterPremierPassPurchaseActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierPassPurchaseActivity;", "contributeOrionFlutterPremierRedeemActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterPremierRedeemActivity;", "contributeOrionFlutterExperienceDetailsActivity", "Lcom/disney/wdpro/ma/orion/ui/pam/activities/OrionFlutterExperienceDetailsActivity;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionActivityBuilderModule {
    public static final int $stable = 0;

    @NotNull
    public abstract OrionBaseFlutterFragmentActivity contributeOrionBaseFlutterFragmentActivity();

    @NotNull
    public abstract OrionFlutterExperienceDetailsActivity contributeOrionFlutterExperienceDetailsActivity();

    @NotNull
    public abstract OrionFlutterPamExperienceTrackerActivity contributeOrionFlutterPamExperienceTrackerActivity();

    @NotNull
    public abstract OrionFlutterPamExperiencesSelectionActivity contributeOrionFlutterPamExperiencesSelectionActivity();

    @NotNull
    public abstract OrionFlutterPamHubActivity contributeOrionFlutterPamHubActivity();

    @NotNull
    public abstract OrionFlutterPamModifyBundleExperienceActivity contributeOrionFlutterPamModifyBundleExperienceActivity();

    @NotNull
    public abstract OrionFlutterPamModifyBundleProductActivity contributeOrionFlutterPamModifyBundleProductActivity();

    @NotNull
    public abstract OrionFlutterPamModifySinglePassActivity contributeOrionFlutterPamModifySinglePassActivity();

    @NotNull
    public abstract OrionFlutterPamPurchaseAllActivity contributeOrionFlutterPamPurchaseAllActivity();

    @NotNull
    public abstract OrionFlutterPamPurchasePassActivity contributeOrionFlutterPamPurchasePassActivity();

    @NotNull
    public abstract OrionFlutterPamPurchasePricingActivity contributeOrionFlutterPamPurchasePricingActivity();

    @NotNull
    public abstract OrionFlutterPremierModifyActivity contributeOrionFlutterPremierModifyActivity();

    @NotNull
    public abstract OrionFlutterPremierPassPurchaseActivity contributeOrionFlutterPremierPassPurchaseActivity();

    @NotNull
    public abstract OrionFlutterPremierRedeemActivity contributeOrionFlutterPremierRedeemActivity();

    @NotNull
    public abstract OrionFlutterTripsActivity contributeOrionFlutterTripsActivity();
}
