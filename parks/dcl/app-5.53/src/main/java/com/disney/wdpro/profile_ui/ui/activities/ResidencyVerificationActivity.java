package com.disney.wdpro.profile_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.FragmentTransaction;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDError;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.utils.WebViewUtils;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.disney.wdpro.support.activities.StackActivity;
import com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import java.net.HttpCookie;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ResidencyVerificationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010(J'\u0010,\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010-J/\u00105\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0005J7\u00109\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00108\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020*2\u0006\u00104\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\nJ\u0017\u0010=\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\nR\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010Z\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010\nR\"\u0010_\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010[\u001a\u0004\b`\u0010]\"\u0004\ba\u0010\nR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "<init>", "()V", "", "accessToken", "", "setAccessTokenCookie", "(Ljava/lang/String;)V", "errorCode", "handleResidencyVerificationError", "setupWebViewLifeCycle", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onBackPressed", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "onLoginEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "accessTokenEvent", "onFetchUserAccessEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;)V", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", "response", "handleResidencyVerificationResponse", "(Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;)V", "Landroid/webkit/WebView;", "webView", Constants.BRAZE_WEBVIEW_URL_EXTRA, "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onFinish", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "timeoutType", "description", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "errorType", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "commandParameters", "didReceiveClose", "didReceiveError", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "commonsEnviromnent", "Lcom/disney/wdpro/commons/CommonsEnvironment;", "getCommonsEnviromnent", "()Lcom/disney/wdpro/commons/CommonsEnvironment;", "setCommonsEnviromnent", "(Lcom/disney/wdpro/commons/CommonsEnvironment;)V", "", "fetchUserAccessInfo", "Z", "getFetchUserAccessInfo", "()Z", "setFetchUserAccessInfo", "(Z)V", "webBaseUrl", "Ljava/lang/String;", "getWebBaseUrl", "()Ljava/lang/String;", "setWebBaseUrl", "swid", "getSwid", "setSwid", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ResidencyVerificationActivity extends StackActivity implements WebViewLifecyclePluginListener, PageEventsPlugin.PageEventsPluginListener {

    @Inject
    public CommonsEnvironment commonsEnviromnent;
    private HybridCoordinator coordinator;
    private boolean fetchUserAccessInfo = true;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;
    public String swid;
    public String webBaseUrl;

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    public final CommonsEnvironment getCommonsEnviromnent() {
        CommonsEnvironment commonsEnvironment = this.commonsEnviromnent;
        if (commonsEnvironment != null) {
            return commonsEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnviromnent");
        return null;
    }

    public final String getWebBaseUrl() {
        String str = this.webBaseUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webBaseUrl");
        return null;
    }

    public final void setWebBaseUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.webBaseUrl = str;
    }

    public final String getSwid() {
        String str = this.swid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.StackActivity, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_residency_verification);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        setTitle(getString(R$string.residency_verification_title));
        String webBaseUrl = getCommonsEnviromnent().getWebBaseUrl();
        if (webBaseUrl == null || StringsKt.isBlank(webBaseUrl)) {
            throw new IllegalStateException("webBaseUrl can not be null, empty, or contain only whitespaces");
        }
        String webBaseUrl2 = getCommonsEnviromnent().getWebBaseUrl();
        Intrinsics.checkNotNullExpressionValue(webBaseUrl2, "commonsEnviromnent.webBaseUrl");
        setWebBaseUrl(webBaseUrl2);
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || StringsKt.isBlank(userSwid)) {
            handleResidencyVerificationError("USER_NOT_LOGGED_IN_ERROR");
        }
        setupWebViewLifeCycle();
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onResume() {
        super.onResume();
        if (this.fetchUserAccessInfo) {
            this.fetchUserAccessInfo = false;
            getProfileManager().fetchUserAccessInfo();
        }
    }

    @Override // com.disney.wdpro.support.activities.StackActivity
    public void onBackPressed() {
        super.onBackPressed();
        if (this.swid != null) {
            getProfileManager().getUpdatedAffiliations(getSwid());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onLoginEvent$profile_ui_release(ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        if (loginEvent.isSuccess()) {
            return;
        }
        setResult(0, new Intent());
        finishActivity(1822);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFetchUserAccessEvent(ProfileManager.FetchUserAccessEvent accessTokenEvent) {
        Intrinsics.checkNotNullParameter(accessTokenEvent, "accessTokenEvent");
        setSwid(accessTokenEvent.getSwid());
        final String accessToken = accessTokenEvent.getAccessToken();
        AccessTokenStatus accessTokenStatus = accessTokenEvent.getAccessTokenStatus();
        int highTrustExpiresIn = accessTokenStatus != null ? accessTokenStatus.getHighTrustExpiresIn() : 0;
        WebViewUtils webViewUtils = WebViewUtils.INSTANCE;
        if (webViewUtils.isWebViewSystemEnable() && highTrustExpiresIn < 600) {
            this.fetchUserAccessInfo = true;
            this.navigator.navigateTo(getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity.onFetchUserAccessEvent.1
                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onCancel() {
                    ResidencyVerificationActivity.this.setResult(0, new Intent());
                    ResidencyVerificationActivity.this.finishActivity(1822);
                    ResidencyVerificationActivity.this.finish();
                    return false;
                }
            }).build2());
            return;
        }
        String swid = getSwid();
        if (swid != null && !StringsKt.isBlank(swid) && accessToken != null && !StringsKt.isBlank(accessToken) && this.swid != null) {
            final HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("swid", URLEncoder.encode(getSwid(), StandardCharsets.UTF_8.toString()))});
            if (webViewUtils.isWebViewSystemEnable()) {
                CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity$$ExternalSyntheticLambda1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        ResidencyVerificationActivity.onFetchUserAccessEvent$lambda$0(this.f$0, accessToken, mapHashMapOf, (Boolean) obj);
                    }
                });
                return;
            }
            setAccessTokenCookie(accessToken);
            HybridCoordinator hybridCoordinator = this.coordinator;
            if (hybridCoordinator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coordinator");
                hybridCoordinator = null;
            }
            hybridCoordinator.load("access", mapHashMapOf);
            return;
        }
        handleResidencyVerificationError("USER_NOT_LOGGED_IN_ERROR");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFetchUserAccessEvent$lambda$0(ResidencyVerificationActivity residencyVerificationActivity, String str, HashMap map, Boolean bool) {
        Intrinsics.checkNotNullParameter(residencyVerificationActivity, "this$0");
        Intrinsics.checkNotNullParameter(map, "$tokens");
        residencyVerificationActivity.setAccessTokenCookie(str);
        HybridCoordinator hybridCoordinator = residencyVerificationActivity.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        hybridCoordinator.load("access", map);
    }

    private final void setAccessTokenCookie(String accessToken) {
        byte[] bytes = accessToken.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        hybridCoordinator.getCookiePlugin().setCookies(CollectionsKt.listOf(new HttpCookie("access_token_flres", strEncodeToString)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleResidencyVerificationResponse(final ResidencyVerificationResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.success()) {
            runOnUiThread(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ResidencyVerificationActivity.handleResidencyVerificationResponse$lambda$1(this.f$0, response);
                }
            });
        }
        Intent intent = new Intent();
        intent.putExtra("ResidencyVerificationResponse", response);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
        finishActivity(1822);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResidencyVerificationResponse$lambda$1(ResidencyVerificationActivity residencyVerificationActivity, ResidencyVerificationResponse residencyVerificationResponse) {
        Intrinsics.checkNotNullParameter(residencyVerificationActivity, "this$0");
        Intrinsics.checkNotNullParameter(residencyVerificationResponse, "$response");
        residencyVerificationActivity.getProfileManager().getUpdatedAffiliations(residencyVerificationResponse.getSwid());
    }

    private final void handleResidencyVerificationError(String errorCode) {
        handleResidencyVerificationResponse(new ResidencyVerificationResponse("", ResidencyVerificationStatus.ERROR, 0, null, errorCode));
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        hideDismissNavigation();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        String str = "ACCESS_TOKEN_EXPIRED_ERROR";
        if (errorCode != 403) {
            if (errorCode == 404) {
                str = "PAGE_LOAD_ERROR";
            } else if (errorCode != 500) {
                if (errorCode == 502 || errorCode == 504) {
                    str = "PAGE_LOAD_ERROR";
                } else {
                    str = OneIDError.UNKNOWN;
                }
            }
        }
        handleResidencyVerificationError(str);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        handleResidencyVerificationResponse(ResidencyVerificationHandler.INSTANCE.jsonDataToResidencyVerificationResponse(commandParameters));
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        handleResidencyVerificationResponse(ResidencyVerificationHandler.INSTANCE.jsonDataToResidencyVerificationResponse(commandParameters));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupWebViewLifeCycle() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(\n       …(), emptyList()\n        )");
        this.coordinator = hybridCoordinatorMakeCoordinator;
        HybridCoordinator hybridCoordinator = null;
        if (hybridCoordinatorMakeCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinatorMakeCoordinator = null;
        }
        hybridCoordinatorMakeCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.web_view_container;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator2 = null;
        }
        fragmentTransactionBeginTransaction.replace(i, hybridCoordinator2.getHybridFragment()).commit();
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        if (hybridCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        } else {
            hybridCoordinator = hybridCoordinator3;
        }
        hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new ParksWebViewLifecyclePluginListener(this, "", this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setId("access-control");
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId("access");
        entryPointsConfig.setStartUrl(getWebBaseUrl() + getString(R$string.residency_verification_url));
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        hybridWebConfig.setPlugins(CollectionsKt.emptyList());
        return hybridWebConfig;
    }
}
