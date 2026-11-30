package com.disney.wdpro.facialpass.ui.activities;

import android.accounts.AuthenticatorException;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facialpass.Utils.FacialUrlManager;
import com.disney.wdpro.facialpass.Utils.RealNameFacialAnalyticsUtils;
import com.disney.wdpro.facialpass.di.FacialPassConfiguration;
import com.disney.wdpro.facialpass.service.manager.FacialPassManager;
import com.disney.wdpro.facialpass.service.models.AnnualPassOptInModel;
import com.disney.wdpro.facialpass.service.models.FacialConfigsData;
import com.disney.wdpro.facialpass.service.models.FacialConfigsResponse;
import com.disney.wdpro.facialpass.service.models.GidTypeListResponse;
import com.disney.wdpro.facialpass.service.models.PassUserInfo;
import com.disney.wdpro.facialpass.service.models.PhotoCheckResponse;
import com.disney.wdpro.facialpass.service.models.ValidateGidResponse;
import com.disney.wdpro.facialpass.service.models.tms.AnnualPassOptInInfo;
import com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.remoteconfig.UpgradeFragment;
import com.fort.andjni.JniLib0;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PrivacyPolicyActivity extends FacialWebViewActivity implements UpgradeFragment.UpgradeActions {
    private static final int AUTO_CLOSE_TIME = 3000;
    private static final String OPT_IN = "OPT_IN";
    private static final int REQUEST_CODE_FINISH = 10001;

    @Inject
    protected ACPUtils acpUtils;
    private AnnualPassOptInInfo annualPassInfo;
    private String confirmationId;
    private FacialOptOutDialog dialog;
    private boolean enableOptIn;
    private FacialConfigsData facialConfigs;

    @Inject
    protected FacialPassConfiguration facialPassConfiguration;

    @Inject
    protected FacialPassManager facialPassManager;

    @Inject
    protected HybridNavigationEntriesProvider hybridNavigationEntriesProvider;
    private boolean idEmptyPermit;
    private boolean isOptOut;
    private String visiualId;
    private boolean isOptedInError = false;
    private boolean configServiceError = false;

    public static /* synthetic */ void $r8$lambda$CVNU7n3mA4NAuw5uAlxfTjlYs30(PrivacyPolicyActivity privacyPolicyActivity, View view) {
        privacyPolicyActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        privacyPolicyActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.disney.wdpro.facialpass.ui.activities.AnnualPassActivationCodeVerifyActivity$Companion] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.activity.ComponentActivity] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context, androidx.fragment.app.FragmentActivity, com.disney.wdpro.commons.BaseActivity, com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void continueFacialRegisteration() {
        Intent intentCreateIntent;
        ?? r2;
        if (this.isOptOut) {
            this.facialPassManager.getGidTypeList();
            FacialOptOutDialog facialOptOutDialog = new FacialOptOutDialog();
            this.dialog = facialOptOutDialog;
            facialOptOutDialog.show(getSupportFragmentManager(), "");
            this.dialog.setOnSubmitClickListener(new FacialOptOutDialog.OnSubmitClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity.2
                @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog.OnSubmitClickListener
                public void onGidCheck(String str, String str2) {
                    PrivacyPolicyActivity.this.facialPassManager.validateGid(str, str2);
                }

                @Override // com.disney.wdpro.facialpass.ui.views.dialog.FacialOptOutDialog.OnSubmitClickListener
                public void onSubmitClick() {
                    RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
                    realNameFacialAnalyticsUtils.trackWithPopupClick(((BaseActivity) PrivacyPolicyActivity.this).analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptOutPhotoInFormMap(), "confirm"), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT_POPUP_NAME));
                    if (!((BaseActivity) PrivacyPolicyActivity.this).authenticationManager.isUserAuthenticated()) {
                        ((BaseActivity) PrivacyPolicyActivity.this).navigator.navigateTo((NavigationEntry) PrivacyPolicyActivity.this.hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(null));
                        return;
                    }
                    PrivacyPolicyActivity privacyPolicyActivity = PrivacyPolicyActivity.this;
                    FacialPassManager facialPassManager = privacyPolicyActivity.facialPassManager;
                    String selectCardNumber = privacyPolicyActivity.dialog.getSelectCardNumber();
                    boolean zIsEmpty = PrivacyPolicyActivity.this.visiualId.isEmpty();
                    PrivacyPolicyActivity privacyPolicyActivity2 = PrivacyPolicyActivity.this;
                    facialPassManager.optOutFacialPass(selectCardNumber, zIsEmpty ? privacyPolicyActivity2.annualPassInfo.getVisualId() : privacyPolicyActivity2.visiualId);
                }
            });
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils.withPopUpName(realNameFacialAnalyticsUtils.createOptOutPhotoInFormMap(), FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_OUT_POPUP_NAME));
            return;
        }
        if (TextUtils.isEmpty(this.confirmationId) && !this.idEmptyPermit) {
            intentCreateIntent = OptInFacialRecognitionActivity.createIntent(this, this.annualPassInfo, this.confirmationId, this.facialConfigs);
            r2 = this;
        } else if (this.configServiceError) {
            showNetworkErrorBanner();
            return;
        } else {
            ?? r3 = this;
            intentCreateIntent = AnnualPassActivationCodeVerifyActivity.INSTANCE.createIntent(r3, this.confirmationId, this.visiualId, this.facialConfigs, this.redeemTarget, this.enableOptIn);
            r2 = r3;
        }
        r2.startActivityForResult(intentCreateIntent, 10001);
    }

    private void countToEnableButton() {
        int privacyButtonEnableTime;
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils == null || aCPUtils.getFacialPassSetting() == null || (privacyButtonEnableTime = this.acpUtils.getFacialPassSetting().getPrivacyButtonEnableTime() * 1000) <= 0) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PrivacyPolicyActivity.this.setRedeemButtonEnable(true);
                PrivacyPolicyActivity.this.resetChildButtonTextColor(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, privacyButtonEnableTime);
    }

    public static Intent createIntent(Context context, String str, String str2, boolean z) {
        Preconditions.checkArgument(str != null, "confirmationId cannot be empty.");
        Preconditions.checkNotNull(str2, "visiualId cannot be null.");
        Intent intent = new Intent(context, (Class<?>) PrivacyPolicyActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID, str);
        intent.putExtra(FacialPassConstants.EXTRA_VISIUAL_ID, str2);
        intent.putExtra(FacialPassConstants.EXTRA_ENABLE_OPTIN, z);
        return intent;
    }

    public static Intent createOptInConfirmationIntent(Context context, String str, boolean z, FacialPassConstants.RedeemTarget redeemTarget) {
        Preconditions.checkArgument(str != null, "confirmationId cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) PrivacyPolicyActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_CONFIRMATION_ID, str);
        intent.putExtra(FacialPassConstants.EXTRA_IS_OPT_IN_CONFIRMATION, z);
        intent.putExtra(FacialPassConstants.EXTRA_REDEEM_TARGET, redeemTarget);
        return intent;
    }

    public static Intent createOptInIntent(Context context, AnnualPassOptInInfo annualPassOptInInfo) {
        Preconditions.checkArgument(annualPassOptInInfo != null, "annual pass cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) PrivacyPolicyActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_OPT_PASS, annualPassOptInInfo);
        return intent;
    }

    public static Intent createOptInOrOutIntent(Context context, String str) {
        AnnualPassOptInModel annualPassOptInModel = (AnnualPassOptInModel) new Gson().fromJson(str, AnnualPassOptInModel.class);
        AnnualPassOptInInfo.Builder builder = new AnnualPassOptInInfo.Builder(annualPassOptInModel.getVisualId(), annualPassOptInModel.getPassName());
        builder.withPassType(annualPassOptInModel.getPassType());
        builder.withAnnualPassUrl(annualPassOptInModel.getAnnualPassUrl());
        builder.withGovernmentId(annualPassOptInModel.getGovernmentId());
        builder.withFullName(annualPassOptInModel.getFullName());
        Intent intent = new Intent(context, (Class<?>) PrivacyPolicyActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_IS_OPT_OUT, !annualPassOptInModel.isOptIn());
        intent.putExtra(FacialPassConstants.EXTRA_OPT_PASS, builder.builder());
        return intent;
    }

    public static Intent createOptOutIntent(Context context, AnnualPassOptInInfo annualPassOptInInfo) {
        Preconditions.checkArgument(annualPassOptInInfo != null, "annual pass cannot be empty.");
        Intent intent = new Intent(context, (Class<?>) PrivacyPolicyActivity.class);
        intent.putExtra(FacialPassConstants.EXTRA_IS_OPT_OUT, true);
        intent.putExtra(FacialPassConstants.EXTRA_OPT_PASS, annualPassOptInInfo);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void finishAndRequestShowDialog() {
        RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
        realNameFacialAnalyticsUtils.trackWithPopView(this.analyticsHelper, realNameFacialAnalyticsUtils.createOptFailedPopupMap(this.isOptOut));
        Intent intent = new Intent();
        intent.putExtra(HybridActionConstants.SHOW_LOW_QUALITY_DIALOG, true);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void finishWithOptedInError() {
        this.isOptedInError = false;
        Intent intent = new Intent();
        intent.putExtra("annualPassOptedIn", true);
        setResult(-1, intent);
        finish();
    }

    private void getFacialConfigs() {
        AnnualPassOptInInfo annualPassOptInInfo;
        String visualId = this.visiualId;
        if (TextUtils.isEmpty(visualId) && (annualPassOptInInfo = this.annualPassInfo) != null) {
            visualId = annualPassOptInInfo.getVisualId();
        }
        this.facialPassManager.getFacialConfigs(this.confirmationId, visualId);
    }

    private PassUserInfo getPassUserData() {
        return new PassUserInfo(this.annualPassInfo.getVisualId(), "mobile", this.authenticationManager.getUserSwid(), "");
    }

    private void getRemoteConfig() {
        if (isNetWorkConnected()) {
            getFacialConfigs();
        } else {
            showNetworkErrorBanner();
        }
    }

    private String getUserSwid() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (!TextUtils.isEmpty(this.confirmationId)) {
            return userSwid;
        }
        return userSwid + OPT_IN;
    }

    private boolean isAnnualPassActivateType() {
        if (this.isOptOut) {
            return false;
        }
        return !TextUtils.isEmpty(this.confirmationId) || this.idEmptyPermit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isNetWorkConnected() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private void resetRedeemSelfButton() {
        LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-1, getResources().getDimensionPixelOffset(R.dimen.margin_32));
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = getResources().getDimensionPixelOffset(R.dimen.margin_normal);
        ((LinearLayout.LayoutParams) layoutParams).topMargin = getResources().getDimensionPixelOffset(R.dimen.margin_middle);
        ((LinearLayout.LayoutParams) layoutParams).leftMargin = getResources().getDimensionPixelOffset(R.dimen.margin_middle);
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = getResources().getDimensionPixelOffset(R.dimen.margin_middle);
        this.redeemSelfButton.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setOptInConfirmationResult() {
        setResult(-1, new Intent());
        finish();
    }

    private void setRedeemButtonText() {
        if (this.isOptOut) {
            this.redeemSelfButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_out_redeem_for_self));
            this.redeemChildrenButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_out_redeem_for_children));
        } else if (TextUtils.isEmpty(this.confirmationId)) {
            this.redeemSelfButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_in_redeem_for_self));
            this.redeemChildrenButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_in_redeem_for_children));
        } else {
            this.redeemSelfButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.online_redeem_for_self));
            this.redeemChildrenButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.online_redeem_for_children));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showNetworkErrorBanner() {
        MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.banner_service_error_right_now), this).withMessageMultiLine().cancelable().setBannerType(MulanBanner.BannerType.ERROR).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startPassActivationFlow() {
        if (!SharedPreferenceUtility.getBoolean(this, getUserSwid(), false)) {
            setFacialWebView();
            return;
        }
        setLoaderVisible(false);
        if (isAnnualPassActivateType()) {
            continueFacialRegisteration();
        } else {
            setLoaderVisible(true);
            this.facialPassManager.checkEntryPhoto(this.annualPassInfo.getVisualId(), this.annualPassInfo.getVisualId(), getPassUserData().getRequestBodyMap());
        }
    }

    private void trackRedeemAction(FacialPassConstants.RedeemTarget redeemTarget) {
        if (this.isOptOut) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptOutInFormMap(), FacialPassConstants.RedeemTarget.CHILDREN == redeemTarget ? FacialPassConstants.ANALYTICS_VALUE_AGREE_OPT_OUT_CHILD : FacialPassConstants.ANALYTICS_VALUE_AGREE_OPT_OUT));
        } else if (TextUtils.isEmpty(this.confirmationId) || this.isOptInConfirm) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils2.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils2.withCTAName(realNameFacialAnalyticsUtils2.createOptInInFormMap(), FacialPassConstants.RedeemTarget.CHILDREN == redeemTarget ? FacialPassConstants.ANALYTICS_VALUE_AGREE_OPT_IN_CHILD : FacialPassConstants.ANALYTICS_VALUE_AGREE_OPT_IN));
        } else {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils3 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils3.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils3.withCTAName(realNameFacialAnalyticsUtils3.createReDeemInformMap(), FacialPassConstants.RedeemTarget.CHILDREN == redeemTarget ? FacialPassConstants.ANALYTICS_VALUE_REDEEM_MY_CHILD_AP : FacialPassConstants.ANALYTICS_VALUE_REDEEM_MY_AP));
        }
    }

    private void trackWithBackAction() {
        if (this.isOptOut) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils.withCTAName(realNameFacialAnalyticsUtils.createOptOutInFormMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        } else if (TextUtils.isEmpty(this.confirmationId) || this.isOptInConfirm) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils2.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils2.withCTAName(realNameFacialAnalyticsUtils2.createOptInInFormMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        } else {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils3 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils3.trackWithCTAClick(this.analyticsHelper, realNameFacialAnalyticsUtils3.withCTAName(realNameFacialAnalyticsUtils3.createReDeemInformMap(), FacialPassConstants.ANALYTICS_VALUE_PREVIOUS_STEP));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String getPrivacyPolicyUrl() {
        String hybridUrlByType;
        String string;
        if (this.isOptOut) {
            hybridUrlByType = FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(FacialUrlManager.Type.OPT_OUT_TC, this.facialPassEnvironment);
            string = getString(com.disney.wdpro.facialpass.R.string.facial_opt_out_privacy_title);
        } else if (TextUtils.isEmpty(this.confirmationId)) {
            hybridUrlByType = FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(FacialUrlManager.Type.OPT_IN_TC, this.facialPassEnvironment);
            string = getString(com.disney.wdpro.facialpass.R.string.facial_opt_in_privacy_title);
        } else {
            hybridUrlByType = FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(FacialUrlManager.Type.ACTIVATION_TC, this.facialPassEnvironment);
            string = getString(com.disney.wdpro.facialpass.R.string.facial_ap_redeem_privacy_title);
        }
        setTitleBarInfo(string);
        return hybridUrlByType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == BaseActivity.REQUEST_SIGNIN.intValue()) {
                getRemoteConfig();
            } else if (i == 10001) {
                if (this.authenticationManager.isUserAuthenticated()) {
                    setResult(-1, intent);
                }
                finish();
            }
        }
    }

    @Override // com.disney.wdpro.support.remoteconfig.UpgradeFragment.UpgradeActions
    public void onAppStoreOpened() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void onBackPressed() {
        trackWithBackAction();
        if (this.isOptedInError) {
            finishWithOptedInError();
        } else {
            finish();
        }
    }

    @Override // com.disney.wdpro.support.remoteconfig.UpgradeFragment.UpgradeActions
    public void onBrowserOpened() {
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        JniLib0.cV(PrivacyPolicyActivity.class, this, bundle, 13);
    }

    @Subscribe
    public void onEntryPhotoCheckQualityEvent(FacialPassManager.EntryPhotoCheckEvent entryPhotoCheckEvent) {
        PhotoCheckResponse payload = entryPhotoCheckEvent.getPayload();
        setLoaderVisible(false);
        if (payload == null) {
            showNetworkErrorBanner();
            return;
        }
        if (payload.isSuccess()) {
            if (FacialPassConstants.PHOTO_LOW_QULITY.equalsIgnoreCase(payload.getData().getQuality())) {
                finishAndRequestShowDialog();
                return;
            } else {
                continueFacialRegisteration();
                return;
            }
        }
        if (3005 == payload.getErrorCode() || 4001 == payload.getErrorCode()) {
            finishAndRequestShowDialog();
        } else {
            showNetworkErrorBanner();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onFacialConfigsEventEvent(FacialPassManager.FacialConfigsEvent facialConfigsEvent) {
        setLoaderVisible(false);
        FacialConfigsResponse payload = facialConfigsEvent.getPayload();
        if (facialConfigsEvent.getThrowable() != null && (facialConfigsEvent.getThrowable().getCause() instanceof AuthenticatorException)) {
            this.navigator.navigateTo((NavigationEntry) this.hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(null));
            return;
        }
        if (payload == null || !payload.isSuccess()) {
            this.configServiceError = true;
            setFacialWebView();
            showNetworkErrorBanner();
            return;
        }
        FacialConfigsData data = payload.getData();
        this.facialConfigs = data;
        if (!data.isBlock()) {
            this.configServiceError = false;
            startPassActivationFlow();
        } else {
            this.configServiceError = true;
            setFacialWebView();
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.order_is_locked), FacialPassConstants.ERROR_FETCH_CONFIG, this).withMessageMultiLine().cancelable().addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public final void onErrorBannerDismiss(String str) {
                    this.f$0.finish();
                }
            }).setBannerType(MulanBanner.BannerType.ERROR).show();
        }
    }

    @Subscribe
    public void onGidTypeListEvent(FacialPassManager.GidTypeListResponseEvent gidTypeListResponseEvent) {
        GidTypeListResponse payload = gidTypeListResponseEvent.getPayload();
        if (!gidTypeListResponseEvent.isSuccess() || payload == null) {
            return;
        }
        payload.getData();
        this.dialog.getFacialErrorSelectItemView().initCardList(payload.getData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onOptOutPassEvent(FacialPassManager.OptOutResponseEvent optOutResponseEvent) {
        if (optOutResponseEvent.getPayload() == null) {
            return;
        }
        if (!optOutResponseEvent.getPayload().isSuccess()) {
            this.dialog.onFacialLabelViewError(this.analyticsHelper, true, getString(com.disney.wdpro.facialpass.R.string.facial_opt_out_validate_error_msg));
            return;
        }
        SharedPreferenceUtility.putBoolean(this, "isForceUpgradeWhenCallMyPlan", true);
        setResult(-1, new Intent());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity
    public void onRedeemButtonClick(FacialPassConstants.RedeemTarget redeemTarget) {
        super.onRedeemButtonClick(redeemTarget);
        this.redeemTarget = redeemTarget;
        FacialConfigsData facialConfigsData = this.facialConfigs;
        if (facialConfigsData != null && facialConfigsData.isOptIn() && !this.isOptOut) {
            this.isOptedInError = true;
            MulanBanner.from(getString(com.disney.wdpro.facialpass.R.string.pass_activated_automatically), FacialPassConstants.ERROR_FETCH_CONFIG, this).withTitle(getString(com.disney.wdpro.facialpass.R.string.toast_title_reminder)).withMessageMultiLine().cancelable().setAutoCancelTimeWithCloseButton(3000).addListener(new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
                public final void onErrorBannerDismiss(String str) {
                    this.f$0.finishWithOptedInError();
                }
            }).setBannerType(MulanBanner.BannerType.WARNING).show();
            return;
        }
        trackRedeemAction(redeemTarget);
        if (this.isOptInConfirm) {
            setOptInConfirmationResult();
            return;
        }
        if (isAnnualPassActivateType()) {
            continueFacialRegisteration();
        } else if (this.isOptOut) {
            continueFacialRegisteration();
        } else {
            setLoaderVisible(true);
            this.facialPassManager.checkEntryPhoto(this.annualPassInfo.getVisualId(), this.annualPassInfo.getVisualId(), getPassUserData().getRequestBodyMap());
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        countToEnableButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void saveUserSwid(String str) {
        SharedPreferenceUtility.putBoolean(this, str, true);
    }

    public void setFacialWebView() {
        setLoaderVisible(false);
        setRedeemButtonText();
        this.facialWebView.load(getPrivacyPolicyUrl(), isAnnualPassActivateType());
        trackScreenLoadState();
    }

    public void setOptInConfirmationWebView() {
        setTitleBarInfo(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_in_redeem_for_self));
        this.redeemSelfButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_in_redeem_for_self));
        this.redeemChildrenButton.setText(getResources().getString(com.disney.wdpro.facialpass.R.string.opt_in_redeem_for_children));
        this.facialWebView.load(FacialUrlManager.INSTANCE.getInstance().getHybridUrlByType(FacialUrlManager.Type.OPT_IN_TC, this.facialPassEnvironment), isAnnualPassActivateType());
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity
    protected void setTitleBarInfo(String str) {
        super.setTitleBarInfo(str);
        this.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.activities.PrivacyPolicyActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacyPolicyActivity.$r8$lambda$CVNU7n3mA4NAuw5uAlxfTjlYs30(this.f$0, view);
            }
        });
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialWebViewActivity
    public void showRedeemButton(boolean z) {
        super.showRedeemButton(z);
        FacialPassConstants.RedeemTarget redeemTarget = FacialPassConstants.RedeemTarget.MYSELF;
        FacialPassConstants.RedeemTarget redeemTarget2 = this.redeemTarget;
        if (redeemTarget == redeemTarget2) {
            this.redeemSelfButton.setVisibility(0);
            this.redeemChildrenButton.setVisibility(8);
            resetRedeemSelfButton();
        } else if (FacialPassConstants.RedeemTarget.CHILDREN != redeemTarget2) {
            this.redeemSelfButton.setVisibility(0);
            this.redeemChildrenButton.setVisibility(0);
        } else {
            this.redeemSelfButton.setVisibility(8);
            this.redeemChildrenButton.setVisibility(0);
            this.redeemChildrenButton.setBackground(getResources().getDrawable(com.disney.wdpro.facialpass.R.drawable.rounded_corner_button_blue_background));
            this.redeemChildrenButton.setTextColor(getResources().getColor(R.color.white));
        }
    }

    @Override // com.disney.wdpro.facialpass.ui.activities.FacialPassConfirmPanelActivity
    public void trackScreenLoadState() {
        if (this.isOptOut) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils.createOptOutInFormMap());
        } else if (TextUtils.isEmpty(this.confirmationId) || this.isOptInConfirm) {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils2 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils2.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils2.withEntryPoint(realNameFacialAnalyticsUtils2.createOptInInFormMap(), this.isOptInConfirm ? FacialPassConstants.ANALYTICS_VALUE_FACIAL_OPT_IN_RIGHT_NOW : FacialPassConstants.ANALYTICS_VALUE_AP_FACIAL_OPT_IN));
        } else {
            RealNameFacialAnalyticsUtils realNameFacialAnalyticsUtils3 = RealNameFacialAnalyticsUtils.INSTANCE;
            realNameFacialAnalyticsUtils3.trackWithPageView(this.analyticsHelper, realNameFacialAnalyticsUtils3.createReDeemInformMap());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void validateGidEvent(FacialPassManager.ValidateGidEvent validateGidEvent) {
        ValidateGidResponse payload = validateGidEvent.getPayload();
        boolean z = validateGidEvent.isSuccess() && payload != null && "0".equals(payload.getCode());
        this.dialog.onFacialLabelViewError(this.analyticsHelper, !z, getString(com.disney.wdpro.facialpass.R.string.facial_opt_out_error_msg));
        this.dialog.changeSubmitButtonStatus(z);
    }
}
