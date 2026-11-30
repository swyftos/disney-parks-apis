package com.disney.wdpro.hybrid_framework.ui.activity;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.model.EasyLoginParamsData;
import com.disney.wdpro.hybrid_framework.utils.HybridLoginAddParamsUtils;
import com.disney.wdpro.hybrid_framework.utils.HybridTrackManager;
import com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil;
import com.disney.wdpro.profile_ui.manager.OneKeyLoginManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.fort.andjni.JniLib0;
import com.mobile.auth.gatewayauth.Constant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\"\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/activity/HybridLoginActivity;", "Lcom/disney/wdpro/hybrid_framework/ui/activity/HybridWebViewActivity;", "<init>", "()V", "authToken", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "initEasyLoginPage", "oneKeyLoginSuccess", "loginSimAuth", "Lcom/disney/wdpro/profile_ui/model/LoginSIMAuthResponse$LoginSIMAuth;", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridLoginActivity extends HybridWebViewActivity {
    private static final String CAPTCHA_PAGE_URL = "/shprofile/captcha-verify";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String authToken;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eJ \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/ui/activity/HybridLoginActivity$Companion;", "", "<init>", "()V", "CAPTCHA_PAGE_URL", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "loginUrl", "data", "businessCode", "nextNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String loginUrl, String businessCode) {
            Intrinsics.checkNotNullParameter(loginUrl, "loginUrl");
            Intrinsics.checkNotNullParameter(businessCode, "businessCode");
            Intent intent = new Intent(context, (Class<?>) HybridLoginActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString(HybridConstant.HYBRID_URL_KEY, Uri.parse(loginUrl).buildUpon().toString());
            bundle.putString(HybridConstant.HYBRID_USER_BUSINESS_CODE, businessCode);
            bundle.putBoolean(HybridConstant.HYBRID_IS_LOGIN, true);
            bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, true);
            bundle.putBoolean("com.disney.wdpro.android.mdx.guest.refresh", true);
            intent.putExtras(bundle);
            return intent;
        }

        public final Intent createIntent(Context context, String loginUrl, String data, String businessCode, NavigationEntry nextNavigationEntry) {
            Intrinsics.checkNotNullParameter(loginUrl, "loginUrl");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(businessCode, "businessCode");
            Intent intent = new Intent(context, (Class<?>) HybridLoginActivity.class);
            Bundle bundle = new Bundle();
            Uri.Builder builderBuildUpon = Uri.parse(loginUrl).buildUpon();
            HybridLoginAddParamsUtils.Companion companion = HybridLoginAddParamsUtils.INSTANCE;
            Intrinsics.checkNotNull(builderBuildUpon);
            companion.appendLoginParams(data, builderBuildUpon);
            bundle.putString(HybridConstant.HYBRID_URL_KEY, builderBuildUpon.toString());
            bundle.putBoolean(HybridConstant.HYBRID_IS_LOGIN, true);
            bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, true);
            bundle.putString(HybridConstant.HYBRID_USER_BUSINESS_CODE, businessCode);
            if (nextNavigationEntry instanceof IntentNavigationEntry) {
                bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY, nextNavigationEntry);
                bundle.putParcelable(HybridConstant.HYBRID_LOGIN_SUCCESS_NAVIGATOR_ENTRY_BUNDLE, ((Intent) ((IntentNavigationEntry) nextNavigationEntry).getTarget()).getExtras());
            }
            intent.putExtras(bundle);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initEasyLoginPage() {
        HybridTrackManager companion = HybridTrackManager.INSTANCE.getInstance();
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        String businessCode = this.businessCode;
        Intrinsics.checkNotNullExpressionValue(businessCode, "businessCode");
        companion.trackWithRegisterAndLogin(analyticsHelper, businessCode);
        OneKeyLoginManager companion2 = OneKeyLoginManager.INSTANCE.getInstance();
        ACPUtils acpUtils = this.acpUtils;
        Intrinsics.checkNotNullExpressionValue(acpUtils, "acpUtils");
        companion2.oneKeyLogin(this, acpUtils, getString(R.string.ALI_AUTH_S_VALUE), new OneKeyLoginManager.OneKeyLoginListener() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridLoginActivity.initEasyLoginPage.1
            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void easyLoginFailed(LoginSIMAuthResponse response, boolean showProfileErrorToast) {
                String msg;
                if (!showProfileErrorToast) {
                    HybridLoginActivity hybridLoginActivity = HybridLoginActivity.this;
                    hybridLoginActivity.initWebViewFragment(hybridLoginActivity.url);
                    return;
                }
                EasyLoginParamsData easyLoginParamsData = new EasyLoginParamsData();
                easyLoginParamsData.setLoginServiceFailed(true);
                if (response == null || TextUtils.isEmpty(response.getMsg())) {
                    easyLoginParamsData.setLoginServiceFailedMsg("");
                    msg = "";
                } else {
                    msg = response.getMsg();
                    easyLoginParamsData.setLoginServiceFailedMsg(response.getMsg());
                }
                easyLoginParamsData.setShowProfileErrorToast(showProfileErrorToast);
                HybridTrackManager companion3 = HybridTrackManager.INSTANCE.getInstance();
                AnalyticsHelper analyticsHelper2 = ((BaseActivity) HybridLoginActivity.this).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "access$getAnalyticsHelper$p$s-1072005924(...)");
                String businessCode2 = HybridLoginActivity.this.businessCode;
                Intrinsics.checkNotNullExpressionValue(businessCode2, "businessCode");
                companion3.trackWithEasyLoginFailed(analyticsHelper2, businessCode2, msg);
                HybridLoginActivity hybridLoginActivity2 = HybridLoginActivity.this;
                hybridLoginActivity2.navigate("", hybridLoginActivity2.navigationEntriesProvider.getHybridWebViewNavigationEntry(hybridLoginActivity2.url, true, easyLoginParamsData, null, hybridLoginActivity2.navigationEntry));
            }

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
            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void easyLoginSuccess(LoginSIMAuthResponse.LoginSIMAuth loginSimAuth) {
                Intrinsics.checkNotNullParameter(loginSimAuth, "loginSimAuth");
                ProfilerUserUtil.INSTANCE.easyLoginSaveInfo(HybridLoginActivity.this, loginSimAuth);
                EasyLoginParamsData easyLoginParamsData = new EasyLoginParamsData();
                HybridTrackManager.Companion companion3 = HybridTrackManager.INSTANCE;
                HybridTrackManager companion4 = companion3.getInstance();
                AnalyticsHelper analyticsHelper2 = ((BaseActivity) HybridLoginActivity.this).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "access$getAnalyticsHelper$p$s-1072005924(...)");
                String businessCode2 = HybridLoginActivity.this.businessCode;
                Intrinsics.checkNotNullExpressionValue(businessCode2, "businessCode");
                companion4.trackWithEasyLoginSuccess(analyticsHelper2, businessCode2, false);
                if (!loginSimAuth.getRegisterDuringLogin()) {
                    if (!loginSimAuth.getBecameMember() || (loginSimAuth.getCountrySet() && loginSimAuth.getDateOfBirthSet())) {
                        HybridLoginActivity.this.oneKeyLoginSuccess(loginSimAuth);
                        return;
                    }
                    OneKeyLoginManager.INSTANCE.getInstance().quitOneKeyLoginPage();
                    easyLoginParamsData.setLoginSuccessCompleteInfoPage(true);
                    HybridLoginActivity hybridLoginActivity = HybridLoginActivity.this;
                    hybridLoginActivity.navigate("", hybridLoginActivity.navigationEntriesProvider.getHybridWebViewNavigationEntry(hybridLoginActivity.url, true, easyLoginParamsData, loginSimAuth, hybridLoginActivity.navigationEntry));
                    return;
                }
                HybridTrackManager companion5 = companion3.getInstance();
                AnalyticsHelper analyticsHelper3 = ((BaseActivity) HybridLoginActivity.this).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper3, "access$getAnalyticsHelper$p$s-1072005924(...)");
                String businessCode3 = HybridLoginActivity.this.businessCode;
                Intrinsics.checkNotNullExpressionValue(businessCode3, "businessCode");
                companion5.trackWithEasyLoginSuccess(analyticsHelper3, businessCode3, true);
                OneKeyLoginManager.INSTANCE.getInstance().quitOneKeyLoginPage();
                easyLoginParamsData.setLoginSuccessRegisterPage(true);
                HybridLoginActivity hybridLoginActivity2 = HybridLoginActivity.this;
                hybridLoginActivity2.navigate("", hybridLoginActivity2.navigationEntriesProvider.getHybridWebViewNavigationEntry(hybridLoginActivity2.url, true, easyLoginParamsData, loginSimAuth, hybridLoginActivity2.navigationEntry));
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void goOtherLoginType() {
                HybridLoginActivity hybridLoginActivity = HybridLoginActivity.this;
                hybridLoginActivity.navigate("", hybridLoginActivity.navigationEntriesProvider.getHybridWebViewNavigationEntry(hybridLoginActivity.url, true, null, null, hybridLoginActivity.navigationEntry));
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void onCaptureCallback(String captureParams) {
                OneKeyLoginManager companion3 = OneKeyLoginManager.INSTANCE.getInstance();
                HybridLoginActivity hybridLoginActivity = HybridLoginActivity.this;
                OAuthApiClient oAuthApiClient = hybridLoginActivity.oAuthApiClient;
                Intrinsics.checkNotNullExpressionValue(oAuthApiClient, "oAuthApiClient");
                ProfileEnvironment profileEnvironment = HybridLoginActivity.this.profileEnvironment;
                Intrinsics.checkNotNullExpressionValue(profileEnvironment, "profileEnvironment");
                HybridLoginActivity hybridLoginActivity2 = HybridLoginActivity.this;
                companion3.handleLoginAuthCheckSuccess(hybridLoginActivity, oAuthApiClient, profileEnvironment, hybridLoginActivity2.businessCode, hybridLoginActivity2.authToken, captureParams);
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void onTokenFailed(boolean launchedOneKeyLoginPage) {
                HybridTrackManager companion3 = HybridTrackManager.INSTANCE.getInstance();
                AnalyticsHelper analyticsHelper2 = ((BaseActivity) HybridLoginActivity.this).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "access$getAnalyticsHelper$p$s-1072005924(...)");
                String businessCode2 = HybridLoginActivity.this.businessCode;
                Intrinsics.checkNotNullExpressionValue(businessCode2, "businessCode");
                companion3.trackWithLoginTokenFailed(analyticsHelper2, businessCode2);
                EasyLoginParamsData easyLoginParamsData = new EasyLoginParamsData();
                easyLoginParamsData.setTokenFailed(true);
                easyLoginParamsData.setLaunchedOneKeyLoginPage(launchedOneKeyLoginPage);
                HybridLoginActivity hybridLoginActivity = HybridLoginActivity.this;
                hybridLoginActivity.navigate("", hybridLoginActivity.navigationEntriesProvider.getHybridWebViewNavigationEntry(hybridLoginActivity.url, false, easyLoginParamsData, null, hybridLoginActivity.navigationEntry));
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void onTokenSuccess(String token) {
                HybridLoginActivity.this.authToken = token;
                Intent intent = new Intent((Context) HybridLoginActivity.this, (Class<?>) HybridCaptchaInfoActivity.class);
                intent.putExtra(HybridConstant.HYBRID_URL_KEY, HybridLoginActivity.this.hybridProvider.getCentralDomain() + HybridLoginActivity.CAPTCHA_PAGE_URL);
                ComponentActivity componentActivity = HybridLoginActivity.this;
                int i = com.disney.wdpro.profile_ui.R.anim.do_nothing;
                HybridLoginActivity.this.startActivity(intent, ActivityOptions.makeCustomAnimation(componentActivity, i, i).toBundle());
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void quitLoginPage() {
                HybridLoginActivity.this.finish();
            }

            @Override // com.disney.wdpro.profile_ui.manager.OneKeyLoginManager.OneKeyLoginListener
            public void startAuthPageSuccess() {
                HybridTrackManager companion3 = HybridTrackManager.INSTANCE.getInstance();
                AnalyticsHelper analyticsHelper2 = ((BaseActivity) HybridLoginActivity.this).analyticsHelper;
                Intrinsics.checkNotNullExpressionValue(analyticsHelper2, "access$getAnalyticsHelper$p$s-1072005924(...)");
                companion3.trackWithStartEasyLoginPage(analyticsHelper2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oneKeyLoginSuccess(LoginSIMAuthResponse.LoginSIMAuth loginSimAuth) {
        if (loginSimAuth == null) {
            return;
        }
        ProfilerUserUtil profilerUserUtil = ProfilerUserUtil.INSTANCE;
        LoginAccountManager loginAccountManager = this.loginAccountManager;
        Intrinsics.checkNotNullExpressionValue(loginAccountManager, "loginAccountManager");
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        HybridZootopiaProvider zootopiaProvider = this.zootopiaProvider;
        Intrinsics.checkNotNullExpressionValue(zootopiaProvider, "zootopiaProvider");
        UserApiClient userApiClient = this.userApiClient;
        Intrinsics.checkNotNullExpressionValue(userApiClient, "userApiClient");
        ProfileManager profileManager = this.profileManager;
        Intrinsics.checkNotNullExpressionValue(profileManager, "profileManager");
        profilerUserUtil.oneKeyLoginSaveUserInfo(this, loginAccountManager, authenticationManager, zootopiaProvider, userApiClient, profileManager, loginSimAuth, new Function0() { // from class: com.disney.wdpro.hybrid_framework.ui.activity.HybridLoginActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HybridLoginActivity.oneKeyLoginSuccess$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit oneKeyLoginSuccess$lambda$0(HybridLoginActivity hybridLoginActivity) {
        hybridLoginActivity.navigateToNext();
        OneKeyLoginManager.INSTANCE.getInstance().quitOneKeyLoginPage();
        hybridLoginActivity.setResult(-1);
        hybridLoginActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = BaseActivity.REQUEST_SIGNIN;
        if (num != null && requestCode == num.intValue()) {
            if (resultCode == -1 || resultCode == 0) {
                setResult(resultCode);
            }
            finish();
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(HybridLoginActivity.class, this, savedInstanceState, 24);
    }
}
