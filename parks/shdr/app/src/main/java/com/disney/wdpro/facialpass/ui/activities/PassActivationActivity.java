package com.disney.wdpro.facialpass.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.FacialAnalyticsUtils;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.FacialPassEnvironment;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AnnualPass;
import com.disney.wdpro.facialpass.service.models.PassActivateResult;
import com.disney.wdpro.facialpass.service.models.PassUpdateFailureResponse;
import com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment;
import com.fort.andjni.JniLib0;
import com.google.common.base.Preconditions;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PassActivationActivity extends FacialPassConfirmPanelActivity implements PassActivationBaseFragment.ActivationActionCallback {
    private static final String SERVICE_URL_ACTION_PARAM = "bind";
    private PassActivateResult activateResult;
    private String cardFootBackgroundUrl;
    private String cardHeadBackgroundUrl;
    private String contentColor;
    private int currentPassPosition;

    @Inject
    public FacialPassEnvironment environment;

    @Inject
    protected FacialPassConfiguration facialPassConfiguration;
    public FacialPassManager facialPassManager;
    private int originalOrderSize;
    private String selectedPassType;
    private int totalPassesSize;
    private PassUpdateFailureResponse updateFailure;

    public static Intent createIntent(Context context, PassActivateResult passActivateResult, PassUpdateFailureResponse passUpdateFailureResponse, int i, int i2, int i3, String str, String str2, String str3, String str4) {
        Preconditions.checkArgument(passActivateResult != null, "tickets cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) PassActivationActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_ACTIVATE_RESULT, passActivateResult);
        intent.putExtra(FacialPassConstants.EXTRA_UPDATE_FAILURE, passUpdateFailureResponse);
        intent.putExtra(FacialPassConstants.EXTRA_TOTAL_PASSES_SIZE, i);
        intent.putExtra(FacialPassConstants.EXTRA_CURRENT_PASS_POSITION, i2);
        intent.putExtra(FacialPassConstants.EXTRA_ORIGINAL_ORDER_SIZE, i3);
        intent.putExtra(FacialPassConstants.EXTRA_SELECTED_PASS_TYPE, str);
        intent.putExtra(FacialPassConstants.EXTRA_CARD_HEAD_BACKGROUND_URL, str2);
        intent.putExtra(FacialPassConstants.EXTRA_CARD_FOOT_BACKGROUND_URL, str3);
        intent.putExtra(FacialPassConstants.EXTRA_CONTENT_COLOR, str4);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.fragments.PassActivationBaseFragment.ActivationActionCallback
    public void activationButtonClick(boolean z, boolean z2) {
        if (!this.activateResult.isLastPass() || !z) {
            this.analyticsHelper.trackAction(z ? FacialAnalyticsUtils.ACTION_ACTIVATE_NEXT_PASS : FacialAnalyticsUtils.ACTION_ACTIVATE_AGAIN, z ? FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION_SUCCESS : FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION_FAILURE);
            setActivationResult(z);
            return;
        }
        this.analyticsHelper.trackAction(FacialAnalyticsUtils.ACTION_GO_TO_MY_TICKETS, FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION_SUCCESS);
        AnnualPass annualPass = this.activateResult.getAnnualPass();
        if (annualPass == null || TextUtils.isEmpty(annualPass.getVisualId())) {
            return;
        }
        String str = String.format(this.environment.getRedeemSuccessBindingServiceUrl(), "bind", annualPass.getVisualId(), "UTF-8") + "&type=AnnualPass&backNativeUrl=closeHybridView";
        if (!z2) {
            RealNamePassSelectActivity.backToMyPlanAndDetail(this, annualPass.getVisualId(), FacialPassConstants.ReturnAction.BACK_TO_MY_PLAN_DETAIL);
        }
        this.navigator.navigateTo((NavigationEntry) this.facialPassConfiguration.getHybridBindEntry(str, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void backToMyPlan() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createRedeemSuccessMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        RealNamePassSelectActivity.backToMyPlanAndDetail(this, null, FacialPassConstants.ReturnAction.BACK_TO_MY_PLAN);
    }

    public int getCurrentPassPosition() {
        return this.currentPassPosition;
    }

    public int getTotalPassesSize() {
        return this.totalPassesSize;
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(PassActivationActivity.class, this, bundle, 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setActivationResult(boolean z) {
        setResult(z ? -1 : 0, new Intent());
        finish();
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    protected void trackDismiss() {
        this.analyticsHelper.trackAction("Dismiss", FacialAnalyticsUtils.LINK_CATEGORY_APACTIVATION);
    }
}
