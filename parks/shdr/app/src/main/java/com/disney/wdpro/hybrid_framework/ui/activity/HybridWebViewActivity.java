package com.disney.wdpro.hybrid_framework.ui.activity;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponentProvider;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AliPayFetcher;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.AuthCodeFetcher;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.WeChatFetcher;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.WeiboFetcher;
import com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart.NavigationToMyPlanAction;
import com.disney.wdpro.hybrid_framework.model.EasyLoginParamsData;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.PassRenewData;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.CouponPaymentResponse;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.BackKeyListener;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.hybrid_framework.ui.HybridProvider;
import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment;
import com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragment;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.hybrid_framework.ui.util.BannerUtil;
import com.disney.wdpro.hybrid_framework.ui.util.LanguageUtil;
import com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import com.disney.wdpro.profile_ui.utils.ProfileUIUtil;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.WeiboShareUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridWebViewActivity extends BaseActivity implements HybridCommonAction, PaymentPopupFragment.PaymentPopupAction {
    private static final String PAYMENT_TYPE = "payment_type";
    public static final String SP_ACCESS_TOKEN_KEY = "access_token";
    public static final String SP_REFRESH_TTL = "refresh_ttl";
    public static final String SP_SCREENSHOT_ENABLED_KEY = "screenshot_enabled";
    public static final String SP_TOKEN_START_TIME_KEY = "token_start_time_key";
    public static final String SP_TTL = "ttl";

    @Inject
    ACPUtils acpUtils;
    private Boolean appUseH5Title;
    protected String businessCode;
    private String cookie;
    private PaymentType currentPaymentType;
    private EasyLoginParamsData easyLoginParamsData;

    @Inject
    HybridWebViewEnvironment environment;
    private String getHeaderData;

    @Inject
    HybridProvider hybridProvider;

    @Inject
    HybridWebViewApiClient hybridWebViewApiClient;

    @Inject
    HybridWebViewManager hybridWebViewManager;
    private boolean isFromRightAnimation;
    private boolean isLogin;
    private boolean isOrderHistoryDetail;
    private boolean isPullDownVisible;
    private boolean isTokenExpire;
    private long lastLaunchPaymentTime = 0;
    private long lastLaunchTAndCTime = 0;

    @Inject
    LoginAccountManager loginAccountManager;
    private LoginSIMAuthResponse.LoginSIMAuth loginSimAuth;
    private Boolean loginStatus;
    private NavigationToMyPlanAction.NavigationToMyPlanModel myPlanModel;

    @Inject
    HybridNavigationEntriesProvider navigationEntriesProvider;
    protected NavigationEntry navigationEntry;
    private Bundle navigationEntryBundle;

    @Inject
    OAuthApiClient oAuthApiClient;
    private PassRenewData passRenewData;
    private HashMap<PaymentType, PaymentTypeRes> paymentResMap;
    private String postHeaderData;
    private ProductInfoModel productInfo;

    @Inject
    ProfileEnvironment profileEnvironment;

    @Inject
    ProfileManager profileManager;
    private ProgressDialog progressDialog;
    private String refreshToken;
    private Boolean refreshTokenExpired;
    private ArrayList<PaymentType> supportedPaymentTypes;
    private String title;
    protected String url;

    @Inject
    UserApiClient userApiClient;
    private HybridWebViewFragment webViewFragment;

    @Inject
    HybridZootopiaProvider zootopiaProvider;

    /* JADX INFO: renamed from: $r8$lambda$EJ8dC1blg-a6ELP4_nB4WO_j1yQ, reason: not valid java name */
    public static /* synthetic */ Unit m2283$r8$lambda$EJ8dC1blga6ELP4_nB4WO_j1yQ(HybridWebViewActivity hybridWebViewActivity, String str) {
        hybridWebViewActivity.navigate("", hybridWebViewActivity.navigationEntriesProvider.getHybridWebViewNavigationEntry(str, false));
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$WJG63tpqbBnfawEEiiAlfj3618s(HybridWebViewActivity hybridWebViewActivity, String str) {
        hybridWebViewActivity.initWebViewFragment(str);
        hybridWebViewActivity.webViewFragment.setLoginSuccessStatus(hybridWebViewActivity.loginStatus.booleanValue());
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$fbV9EZVNbYLfwPmSDHbxfwtXldY() {
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$s8boMEWbH3T6H3Hy7vCk1V7n7Eg() {
        return null;
    }

    public static /* synthetic */ Unit $r8$lambda$unoybdejZrsrXFBchFzbyFgxhkA() {
        return null;
    }

    public HybridWebViewActivity() {
        Boolean bool = Boolean.FALSE;
        this.appUseH5Title = bool;
        this.isOrderHistoryDetail = false;
        this.isPullDownVisible = true;
        this.isFromRightAnimation = false;
        this.isLogin = false;
        this.isTokenExpire = false;
        this.navigationEntry = null;
        this.navigationEntryBundle = null;
        this.refreshTokenExpired = bool;
        this.loginStatus = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void beforeSettingContentView() {
        if (SharedPreferenceUtility.getBoolean(this, SP_SCREENSHOT_ENABLED_KEY, false)) {
            return;
        }
        getWindow().setFlags(8192, 8192);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cancelLogin() {
        HybridWebViewFragment hybridWebViewFragment;
        if (!this.isLogin || (hybridWebViewFragment = this.webViewFragment) == null) {
            return;
        }
        if (hybridWebViewFragment.isLoginSuccess()) {
            setResult(-1);
        } else {
            cancelSignIn();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void cancelSignIn() {
        NavigationEntry navigationEntry;
        Intent intent = new Intent();
        intent.putExtra("com.disney.wdpro.android.mdx.guest.refresh", this.refreshTokenExpired);
        setResult(0, intent);
        this.authenticationManager.removePendingRequests();
        if (getIntent() == null || getIntent().getExtras() == null || (navigationEntry = (NavigationEntry) getIntent().getExtras().getParcelable(HybridConstant.HYBRID_CANCEL_NAVIGATION_KEY)) == null) {
            return;
        }
        this.navigator.navigateTo(navigationEntry);
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public String getLocalLanguage() {
        return LanguageUtil.INSTANCE.getLocalLanguage(this);
    }

    private void handleActivityResultOnFragment(int i, int i2, Intent intent) {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment != null) {
            currentFragment.onActivityResult(i, i2, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.disney.wdpro.profile_ui.utils.ProfileUIUtil] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.commons.BaseActivity, com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil] */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.fragment.app.FragmentActivity] */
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
    private void handleEasyLoginParamsData() {
        ?? r2;
        ?? r3;
        EasyLoginParamsData easyLoginParamsData = this.easyLoginParamsData;
        if (easyLoginParamsData == null) {
            initWebViewFragment(this.url);
            return;
        }
        if (easyLoginParamsData.getIsTokenFailed()) {
            initWebViewFragment(this.url);
            if (this.easyLoginParamsData.getLaunchedOneKeyLoginPage()) {
                showEasyLoginSDKVerifyErrorToast();
            }
        }
        if (this.easyLoginParamsData.getIsLoginServiceFailed()) {
            String loginServiceFailedMsg = this.easyLoginParamsData.getLoginServiceFailedMsg();
            if (TextUtils.isEmpty(loginServiceFailedMsg)) {
                if (this.easyLoginParamsData.getShowProfileErrorToast()) {
                    showEasyLoginErrorToast();
                }
                r3 = this;
            } else {
                ?? r4 = this;
                ProfileUIUtil.INSTANCE.showEasyLoginFailDialog(r4, loginServiceFailedMsg, this.acpUtils, new Function0() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return HybridWebViewActivity.$r8$lambda$s8boMEWbH3T6H3Hy7vCk1V7n7Eg();
                    }
                }, new Function1() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HybridWebViewActivity.m2283$r8$lambda$EJ8dC1blga6ELP4_nB4WO_j1yQ(this.f$0, (String) obj);
                    }
                });
                r3 = r4;
            }
            r3.initWebViewFragment(r3.url);
            r2 = r3;
        } else {
            r2 = this;
        }
        if (r2.easyLoginParamsData.getLoginSuccessRegisterPage()) {
            ProfilerUserUtil.INSTANCE.updateUserTokenInfo(r2, r2.loginAccountManager, r2.authenticationManager, r2.zootopiaProvider, r2.loginSimAuth, new Function0() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return HybridWebViewActivity.$r8$lambda$unoybdejZrsrXFBchFzbyFgxhkA();
                }
            });
            r2.loginStatus = Boolean.TRUE;
            r2.showCouponHintDialog();
        }
        if (r2.easyLoginParamsData.getLoginSuccessCompleteInfoPage()) {
            String strBuildCompleteInfoUrl = ProfileUIUtil.INSTANCE.buildCompleteInfoUrl(true, null, r2.profileEnvironment.getDomain(), "SHDR_APP_Android", r2.businessCode, r2.getLocalLanguage());
            r2.loginStatus = Boolean.TRUE;
            r2.navigateToCompleteInfoPage(strBuildCompleteInfoUrl, r2.loginSimAuth);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isFragmentBackKeyHandled() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        boolean zOnBackPressed = false;
        if (supportFragmentManager.getFragments() != null) {
            for (Fragment fragment : supportFragmentManager.getFragments()) {
                if ((fragment instanceof BackKeyListener) && fragment.isResumed()) {
                    zOnBackPressed = ((BackKeyListener) fragment).onBackPressed();
                }
            }
        }
        return zOnBackPressed;
    }

    private void navigateToCompleteInfoPage(final String str, LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth) {
        ProfilerUserUtil.INSTANCE.updateUserTokenInfo(this, this.loginAccountManager, this.authenticationManager, this.zootopiaProvider, loginSIMAuth, new Function0() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HybridWebViewActivity.$r8$lambda$WJG63tpqbBnfawEEiiAlfj3618s(this.f$0, str);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showCouponHintDialog() {
        this.analyticsHelper.trackEvent("popup_view", Maps.immutableEntry("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), Maps.immutableEntry("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), Maps.immutableEntry("popup_name", "tnc"));
        ProfileUIUtil.INSTANCE.showCouponHintDialog(this, this.acpUtils, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
                ((BaseActivity) HybridWebViewActivity.this).analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), Maps.immutableEntry("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), Maps.immutableEntry("popup_name", "tnc"), Maps.immutableEntry("cta_name", "later"));
                ProfileUIUtil profileUIUtil = ProfileUIUtil.INSTANCE;
                Boolean bool = Boolean.FALSE;
                String domain = HybridWebViewActivity.this.profileEnvironment.getDomain();
                HybridWebViewActivity hybridWebViewActivity = HybridWebViewActivity.this;
                HybridWebViewActivity.this.initWebViewFragment(profileUIUtil.buildCompleteInfoUrl(true, bool, domain, "SHDR_APP_Android", hybridWebViewActivity.businessCode, hybridWebViewActivity.getLocalLanguage()));
                HybridWebViewActivity.this.webViewFragment.setLoginSuccessStatus(HybridWebViewActivity.this.loginStatus.booleanValue());
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                ((BaseActivity) HybridWebViewActivity.this).analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", EasyLoginConstants.REGISTER_AND_LOGIN), Maps.immutableEntry("page_name", EasyLoginConstants.TOOL_EASY_LOGIN), Maps.immutableEntry("popup_name", "tnc"), Maps.immutableEntry("cta_name", EasyLoginConstants.AGREE));
                ProfileUIUtil profileUIUtil = ProfileUIUtil.INSTANCE;
                Boolean bool = Boolean.TRUE;
                String domain = HybridWebViewActivity.this.profileEnvironment.getDomain();
                HybridWebViewActivity hybridWebViewActivity = HybridWebViewActivity.this;
                HybridWebViewActivity.this.initWebViewFragment(profileUIUtil.buildCompleteInfoUrl(true, bool, domain, "SHDR_APP_Android", hybridWebViewActivity.businessCode, hybridWebViewActivity.getLocalLanguage()));
                HybridWebViewActivity.this.webViewFragment.setLoginSuccessStatus(HybridWebViewActivity.this.loginStatus.booleanValue());
            }
        });
    }

    private void showEasyLoginErrorToast() {
        MulanBanner.from(this.acpUtils.getEasyLoginErrors().getCommonError(), this).setBannerType(MulanBanner.BannerType.ERROR).cancelable().transactional().setHierarchy(MulanBanner.Hierarchy.SERVICE_ERROR).show();
    }

    private void showEasyLoginSDKVerifyErrorToast() {
        MulanBanner.from(this.acpUtils.getEasyLoginErrors().getSdkError(), this).setBannerType(MulanBanner.BannerType.ERROR).setAutoCancelTime(3000).cancelable().transactional().setHierarchy(MulanBanner.Hierarchy.SERVICE_ERROR).show();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void callPayment(PaymentType paymentType, String str, boolean z) {
        this.currentPaymentType = paymentType;
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getPaymentNavigationEntry(str, paymentType, z));
    }

    public void callUpdateNetwork(NetworkInfo networkInfo, boolean z) {
        HybridWebViewFragment hybridWebViewFragment = this.webViewFragment;
        if (hybridWebViewFragment != null) {
            hybridWebViewFragment.setUpdateNetwork(networkInfo, z);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void callWebPayment(PaymentType paymentType, WebPaymentSession webPaymentSession) {
        this.currentPaymentType = paymentType;
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getWebPaymentNavigationEntry(webPaymentSession, paymentType));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridBaseAction
    public void closeActivity(boolean z) {
        cancelLogin();
        super/*android.app.Activity*/.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        NavigationToMyPlanAction.NavigationToMyPlanModel navigationToMyPlanModel = this.myPlanModel;
        if (navigationToMyPlanModel != null && !this.isOrderHistoryDetail) {
            SharedPreferenceUtility.putBoolean(this, "isForceUpgradeWhenCallMyPlan", navigationToMyPlanModel.getIsForceUpgrade().booleanValue());
            navigateToMyPlanPage(this.myPlanModel.getType(), this.myPlanModel.getIsForceUpgrade().booleanValue());
        }
        cancelLogin();
        super/*android.app.Activity*/.finish();
    }

    public String getForceUpgradeUrl() {
        return this.acpUtils.getForceUpgradeUrl();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public HashMap<PaymentType, PaymentTypeRes> getPaymentResMap() {
        return this.paymentResMap;
    }

    public ProductInfoModel getProductInfo() {
        return this.productInfo;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void handleCompleteInfoH5Callback(HybridResponse hybridResponse) {
        ProfilerUserUtil.INSTANCE.updateUserInfo(this, this.loginAccountManager, this.authenticationManager, this.userApiClient, this.profileManager, new Function0() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HybridWebViewActivity.$r8$lambda$fbV9EZVNbYLfwPmSDHbxfwtXldY();
            }
        });
    }

    public void hideProgress() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.progressDialog.hide();
    }

    protected void initWebViewFragment(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HybridWebViewFragment hybridWebViewFragmentNewInstance = HybridWebViewFragment.newInstance(str, this.title, this.appUseH5Title, this.postHeaderData, this.getHeaderData, this.cookie, this.passRenewData, this.isOrderHistoryDetail, this.refreshToken);
        this.webViewFragment = hybridWebViewFragmentNewInstance;
        this.navigator.to(hybridWebViewFragmentNewInstance).noPush().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void loginSuccess(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        SharedPreferenceUtility.putLong(this, SP_TOKEN_START_TIME_KEY, System.currentTimeMillis());
        SharedPreferenceUtility.putInt(this, SP_REFRESH_TTL, userProfileModel.getRefreshTtl());
        SharedPreferenceUtility.putInt(this, SP_TTL, userProfileModel.getTtl());
        SharedPreferenceUtility.putString(this, SP_ACCESS_TOKEN_KEY, loginResponse.getAccessToken());
        this.webViewFragment.handleLoginResponse(loginResponse, userProfileModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void loginSuccessV2(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        loginSuccess(loginResponse, userProfileModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void logoutSuccess() {
        signout();
        finish();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigatePartyToDSP(String str) {
        IntentNavigationEntry partyToDSPNavigationEntry = this.navigationEntriesProvider.getPartyToDSPNavigationEntry(str);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) partyToDSPNavigationEntry.getTarget()).withAnimations(partyToDSPNavigationEntry.getAnimations())).withRequestCode(10004).withLoginCheck()).build());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigatePartyToSmed(String str) {
        IntentNavigationEntry partyToSmedNavigationEntry = this.navigationEntriesProvider.getPartyToSmedNavigationEntry(str);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) partyToSmedNavigationEntry.getTarget()).withAnimations(partyToSmedNavigationEntry.getAnimations())).withRequestCode(10003).withLoginCheck()).build());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToDashboard() {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getDashboardNavigationEntry());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToLoginPageWithBusinessCode(String str, String str2) {
        this.businessCode = str2;
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getHybridLoginNavigationEntry(str, str2, null));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToMapPage(ShowMapViewModel showMapViewModel) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getDCSViewMapNavigationEntry(showMapViewModel));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToMyPlanPage(String str, boolean z) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getMyPlanNavigationEntry(str, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void navigateToNext() {
        if (this.navigationEntry != null) {
            boolean z = SharedPreferenceUtility.getBoolean(this, HybridActionConstants.NEED_TRANSFER_BUNDLE, true);
            NavigationEntry navigationEntry = this.navigationEntry;
            boolean booleanExtra = false;
            if ((navigationEntry instanceof IntentNavigationEntry) && z) {
                Intent intent = (Intent) ((IntentNavigationEntry) navigationEntry).getTarget();
                Bundle bundle = this.navigationEntryBundle;
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                booleanExtra = ((Intent) ((IntentNavigationEntry) this.navigationEntry).getTarget()).getBooleanExtra(HybridConstant.HYBRID_NAVIGATOR_ENTRY_IS_EDIT_PROFILE, false);
            }
            SharedPreferenceUtility.putBoolean(this, HybridActionConstants.NEED_TRANSFER_BUNDLE, true);
            if (booleanExtra) {
                return;
            }
            this.navigator.navigateTo(this.navigationEntry);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToOptInOrOut(String str) {
        IntentNavigationEntry optInOrOutNavigationEntry = this.navigationEntriesProvider.getOptInOrOutNavigationEntry(str);
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) optInOrOutNavigationEntry.getTarget()).withAnimations(optInOrOutNavigationEntry.getAnimations())).withRequestCode(HybridActionConstants.REQUEST_CODE_OPT_IN_OR_OUT).withLoginCheck()).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToPassActive(String str, String str2, boolean z) {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) this.navigationEntriesProvider.getPassActiveNavigationEntry(str, str2).getTarget()).withLoginCheck()).build());
        if (z) {
            int i = com.disney.wdpro.support.R.anim.do_nothing;
            overridePendingTransition(i, i);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToPayPage(HybridPaymentModel hybridPaymentModel) {
        ArrayList<PaymentType> arrayList = this.supportedPaymentTypes;
        if (arrayList == null || arrayList.size() <= 0) {
            BannerUtil.showGenericErrorBanner(this, null, getString(R.string.hybrid_error_no_support_payment_list), Banner.Hierarchy.VALIDATION_ALERT);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastLaunchPaymentTime > 2000) {
            this.lastLaunchPaymentTime = jCurrentTimeMillis;
            PaymentPopupFragment.newInstance(this.supportedPaymentTypes, this.paymentResMap, hybridPaymentModel, this.productInfo, this).show(getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigateToScanView(String str) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getScanNavigationEntry(str));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigationZootopiaARCamera(String str) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getZootopiaARCameraActivityEntry(str));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigationZootopiaARGame(String str) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getZootopiaARGameActivityEntry(str));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigationZootopiaMailBox() {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getZootopiaMailBoxActivityEntry());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigationZootopiaSharePage(String str) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getZootopiaShareActivityEntry(str));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void navigationZootopiaTicketLinking(String str) {
        this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getZootopiaTicketLinkingEntry(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int i, int i2, Intent intent) {
        ShareUIUtils.onActivityResult(i, i2, intent);
        WeiboShareUtils.Companion companion = WeiboShareUtils.INSTANCE;
        if (companion.getInstance().getWeiBoApi() != null) {
            companion.getInstance().getWeiBoApi().authorizeCallback(this, i, i2, intent);
        }
        if (i == BaseActivity.REQUEST_SIGNIN.intValue()) {
            if (i2 == -1) {
                handleActivityResultOnFragment(i, i2, intent);
            } else {
                Class<?> glimmerPageClass = this.hybridProvider.getGlimmerPageClass();
                if (glimmerPageClass != null) {
                    ActivityManager.getInstance().clearTop(glimmerPageClass, false);
                    this.navigator.navigateTo((NavigationEntry) this.navigationEntriesProvider.getHybridWebViewNavigationEntry(this.acpUtils.getGlimmerH5Links().getKnowMoreAbout10thCelebration(), false));
                }
                handleActivityResultOnFragment(i, i2, intent);
                String.format("Get result %s From login", Integer.valueOf(i2));
            }
        } else if (i == 56) {
            if (i2 == -1) {
                intent.putExtra(PAYMENT_TYPE, this.currentPaymentType);
                handleActivityResultOnFragment(i, i2, intent);
            } else {
                String.format("Get result %s From Payment Lib", Integer.valueOf(i2));
            }
        } else if (i == 20001) {
            if (i2 == -1 || i2 == 0) {
                handleActivityResultOnFragment(i, i2, intent);
            } else {
                String.format("Get result %s From Hybrid Scan", Integer.valueOf(i2));
            }
        } else if (i == 10002) {
            if (i2 == -1) {
                handleActivityResultOnFragment(i, i2, intent);
            }
        } else if (i == 102401 || i == 10003 || i == 10004 || i == 10005 || i == 10006) {
            if (i2 == -1) {
                handleActivityResultOnFragment(i, i2, intent);
            } else {
                String.format("Get result %s From Hybrid Navigation", Integer.valueOf(i2));
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    public void onBackPressed() {
        if (this.webViewFragment.isHybridBackPress() || this.webViewFragment.getWebView().canGoBack()) {
            isFragmentBackKeyHandled();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        ((HybridWebViewComponentProvider) getApplication()).getHybridWebViewComponent().inject(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_hybrid_webview);
        beforeSettingContentView();
        if (bundle != null) {
            this.title = bundle.getString(HybridConstant.HYBRID_TITLE_KEY);
            this.appUseH5Title = Boolean.valueOf(bundle.getBoolean(HybridConstant.HYBRID_APP_USE_H5_TITLE_KEY));
            this.url = bundle.getString(HybridConstant.HYBRID_URL_KEY);
            this.postHeaderData = bundle.getString(HybridConstant.HYBRID_POST_HEADER_DATA_KEY);
            this.getHeaderData = bundle.getString(HybridConstant.HYBRID_GET_HEADER_DATA_KEY);
            this.cookie = bundle.getString(HybridConstant.HYBRID_COOKIE_KEY);
            this.passRenewData = (PassRenewData) bundle.getParcelable(HybridConstant.HYBRID_COOKIE_KEY);
            this.isOrderHistoryDetail = bundle.getBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL);
            this.isPullDownVisible = bundle.getBoolean(HybridConstant.HYBRID_PULL_DOWN_VISIBLE);
            this.isFromRightAnimation = bundle.getBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION);
            this.refreshTokenExpired = Boolean.valueOf(bundle.getBoolean("com.disney.wdpro.android.mdx.guest.refresh"));
            this.isLogin = bundle.getBoolean(HybridConstant.HYBRID_IS_LOGIN);
            this.isTokenExpire = bundle.getBoolean(HybridConstant.HYBRID_IS_TOKEN_EXPIRE);
            this.navigationEntry = (NavigationEntry) bundle.getParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY);
            this.navigationEntryBundle = (Bundle) bundle.getParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY_BUNDLE);
            this.refreshToken = bundle.getString(HybridConstant.HYBRID_USER_REFRESH_TOKEN);
            this.businessCode = bundle.getString(HybridConstant.HYBRID_USER_BUSINESS_CODE);
            this.easyLoginParamsData = (EasyLoginParamsData) bundle.getParcelable(HybridConstant.HYBRID_EASY_LOGIN_PARAMS);
            this.loginSimAuth = (LoginSIMAuthResponse.LoginSIMAuth) bundle.getParcelable(HybridConstant.HYBRID_AUTH_SIM);
        } else if (getIntent().getExtras() != null) {
            this.title = getIntent().getExtras().getString(HybridConstant.HYBRID_TITLE_KEY);
            this.appUseH5Title = Boolean.valueOf(getIntent().getExtras().getBoolean(HybridConstant.HYBRID_APP_USE_H5_TITLE_KEY));
            this.url = getIntent().getExtras().getString(HybridConstant.HYBRID_URL_KEY);
            this.postHeaderData = getIntent().getExtras().getString(HybridConstant.HYBRID_POST_HEADER_DATA_KEY);
            this.getHeaderData = getIntent().getExtras().getString(HybridConstant.HYBRID_GET_HEADER_DATA_KEY);
            this.cookie = getIntent().getExtras().getString(HybridConstant.HYBRID_COOKIE_KEY);
            this.passRenewData = (PassRenewData) getIntent().getExtras().getParcelable(HybridConstant.HYBRID_PASS_RENEW_DATA_KEY);
            this.isOrderHistoryDetail = getIntent().getExtras().getBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL);
            this.isPullDownVisible = getIntent().getExtras().getBoolean(HybridConstant.HYBRID_PULL_DOWN_VISIBLE);
            this.isFromRightAnimation = getIntent().getExtras().getBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION);
            this.refreshTokenExpired = Boolean.valueOf(getIntent().getExtras().getBoolean("com.disney.wdpro.android.mdx.guest.refresh"));
            this.isLogin = getIntent().getExtras().getBoolean(HybridConstant.HYBRID_IS_LOGIN);
            this.isTokenExpire = getIntent().getExtras().getBoolean(HybridConstant.HYBRID_IS_TOKEN_EXPIRE);
            this.navigationEntry = (NavigationEntry) getIntent().getExtras().getParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY);
            this.navigationEntryBundle = (Bundle) getIntent().getExtras().getParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY_BUNDLE);
            this.refreshToken = getIntent().getExtras().getString(HybridConstant.HYBRID_USER_REFRESH_TOKEN);
            this.businessCode = getIntent().getExtras().getString(HybridConstant.HYBRID_USER_BUSINESS_CODE);
            this.easyLoginParamsData = (EasyLoginParamsData) getIntent().getExtras().getParcelable(HybridConstant.HYBRID_EASY_LOGIN_PARAMS);
            this.loginSimAuth = (LoginSIMAuthResponse.LoginSIMAuth) getIntent().getExtras().getSerializable(HybridConstant.HYBRID_AUTH_SIM);
        }
        this.paymentResMap = (HashMap) getIntent().getExtras().getSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES);
        setTitle(this.title);
        if ((!this.isPullDownVisible && this.acpUtils.isUsingDrawerForH5()) || (this.isPullDownVisible && !this.acpUtils.isUsingDrawerForH5())) {
            this.isPullDownVisible = false;
        }
        if (!(this instanceof HybridLoginActivity)) {
            handleEasyLoginParamsData();
        }
        AuthCodeFetcher.Companion companion = AuthCodeFetcher.INSTANCE;
        companion.register(new WeiboFetcher());
        companion.register(new WeChatFetcher(this, this.navigationEntriesProvider));
        companion.register(new AliPayFetcher(this.hybridWebViewApiClient));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void onHybridCallBack(String str, String str2, int i, String str3) {
        CouponPaymentResponse couponPaymentResponse = new CouponPaymentResponse(str2);
        couponPaymentResponse.setResultCode(i);
        couponPaymentResponse.setMessage(str3);
        this.webViewFragment.onHybridCallBack(str, couponPaymentResponse);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(HybridConstant.HYBRID_TITLE_KEY, this.title);
        bundle.putBoolean(HybridConstant.HYBRID_APP_USE_H5_TITLE_KEY, this.appUseH5Title.booleanValue());
        bundle.putString(HybridConstant.HYBRID_URL_KEY, this.url);
        bundle.putString(HybridConstant.HYBRID_POST_HEADER_DATA_KEY, this.postHeaderData);
        bundle.putString(HybridConstant.HYBRID_GET_HEADER_DATA_KEY, this.getHeaderData);
        bundle.putString(HybridConstant.HYBRID_COOKIE_KEY, this.cookie);
        bundle.putParcelable(HybridConstant.HYBRID_PASS_RENEW_DATA_KEY, this.passRenewData);
        bundle.putBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL, this.isOrderHistoryDetail);
        bundle.putBoolean(HybridConstant.HYBRID_PULL_DOWN_VISIBLE, this.isPullDownVisible);
        bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, this.isFromRightAnimation);
        bundle.putBoolean("com.disney.wdpro.android.mdx.guest.refresh", this.refreshTokenExpired.booleanValue());
        bundle.putBoolean(HybridConstant.HYBRID_IS_LOGIN, this.isLogin);
        bundle.putBoolean(HybridConstant.HYBRID_IS_TOKEN_EXPIRE, this.isTokenExpire);
        bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY, this.navigationEntry);
        bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY_BUNDLE, this.navigationEntryBundle);
        bundle.putString(HybridConstant.HYBRID_USER_REFRESH_TOKEN, this.refreshToken);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void saveUserSwid(String str) {
        this.authenticationManager.setExternalValue("com.disney.wdpro.android.mdx.guest.swid", str);
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(0);
        this.webViewFragment.onHybridCallBack(HybridActionConstants.ACTION_SAVE_SWID, hybridResponse);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setIsCheckout() {
        this.webViewFragment.fetchPaymentMethods(this.productInfo);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setMyPlanModel(NavigationToMyPlanAction.NavigationToMyPlanModel navigationToMyPlanModel) {
        this.myPlanModel = navigationToMyPlanModel;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setProductInfo(ProductInfoModel productInfoModel) {
        this.productInfo = productInfoModel;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void setSupportedPaymentTypeList(ArrayList<PaymentType> arrayList) {
        this.supportedPaymentTypes = arrayList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.currentPaymentType = this.supportedPaymentTypes.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showProgress(String str) {
        if (this.progressDialog == null) {
            this.progressDialog = new ProgressDialog(this);
        }
        if (this.progressDialog.isShowing()) {
            return;
        }
        this.progressDialog.setMessage(str);
        this.progressDialog.show();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.PaymentPopupAction
    public void showTermsAndConditionsScreen(Fragment fragment, boolean z, String str, String str2, ArrayList<Map<String, String>> arrayList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastLaunchTAndCTime > 1000) {
            this.lastLaunchTAndCTime = jCurrentTimeMillis;
            TermsAndConditionsFragment termsAndConditionsFragmentNewInstance = TermsAndConditionsFragment.newInstance(z, str, str2, arrayList);
            termsAndConditionsFragmentNewInstance.setTargetFragment(fragment, 0);
            termsAndConditionsFragmentNewInstance.show(getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void showToast(String str) {
        Toast.makeText((Context) this, (CharSequence) str, 0).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction
    public void signout() {
        this.webViewFragment.unBindPush();
        this.authenticationManager.logout();
        this.webViewFragment.handleLogout();
        SharedPreferenceUtility.putBoolean(this, HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGOUT, true);
        SharedPreferenceUtility.putBoolean(this, HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGIN, false);
    }
}
