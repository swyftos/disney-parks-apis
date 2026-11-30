package com.disney.wdpro.profile_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.util.y;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 e2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010(J'\u0010,\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100J'\u00102\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00101\u001a\u00020*2\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010-J/\u00105\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0005J7\u00109\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u00108\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020*2\u0006\u00104\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\nJ\u0017\u0010=\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\nR\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010Z\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010\nR\"\u0010_\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b_\u0010[\u001a\u0004\b`\u0010]\"\u0004\ba\u0010\nR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "<init>", "()V", "", "accessToken", "", "setAccessTokenCookie", "(Ljava/lang/String;)V", ResidencyVerificationHandler.ERROR_CODE, "handleResidencyVerificationError", "setupWebViewLifeCycle", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onBackPressed", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginEvent", "onLoginEvent$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "onLoginEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;", "accessTokenEvent", "onFetchUserAccessEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$FetchUserAccessEvent;)V", "Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;", "response", "handleResidencyVerificationResponse", "(Lcom/disney/wdpro/profile_ui/utils/ResidencyVerificationResponse;)V", "Landroid/webkit/WebView;", "webView", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onFinish", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "timeoutType", "description", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "errorType", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "commandParameters", "didReceiveClose", "didReceiveError", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnviromnent", "Lcom/disney/wdpro/commons/j;", "getCommonsEnviromnent", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnviromnent", "(Lcom/disney/wdpro/commons/j;)V", "", "fetchUserAccessInfo", "Z", "getFetchUserAccessInfo", "()Z", "setFetchUserAccessInfo", "(Z)V", "webBaseUrl", "Ljava/lang/String;", "getWebBaseUrl", "()Ljava/lang/String;", "setWebBaseUrl", "swid", "getSwid", "setSwid", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResidencyVerificationActivity extends k implements WebViewLifecyclePluginListener, PageEventsPlugin.PageEventsPluginListener {

    @NotNull
    public static final String ACCESS_TOKEN_COOKIE = "access_token_flres";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String ENTRY_ID = "access";
    public static final int HIGH_TRUST_TIME_NEEDED = 600;
    public static final int RESIDENCY_VERIFICATION_REQUEST_CODE = 1822;

    @NotNull
    public static final String RESIDENCY_VERIFICATION_RESPONSE = "ResidencyVerificationResponse";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    public static final String WEB_VIEW_LOAD_PLUGIN = "WebViewLoadPlugin";

    @Inject
    public j commonsEnviromnent;
    private HybridCoordinator coordinator;
    private boolean fetchUserAccessInfo = true;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;
    public String swid;
    public String webBaseUrl;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ResidencyVerificationActivity$Companion;", "", "<init>", "()V", "RESIDENCY_VERIFICATION_REQUEST_CODE", "", "RESIDENCY_VERIFICATION_RESPONSE", "", "WEB_VIEW_LOAD_PLUGIN", "HIGH_TRUST_TIME_NEEDED", "ENTRY_ID", "SWID", "ACCESS_TOKEN_COOKIE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) ResidencyVerificationActivity.class);
        }

        @NotNull
        public final NavigationEntry<?> createNavigationEntry(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent(context)).withLoginCheck().withAnimations(ProfileNavEntriesBuilderProviderImpl.ANIMATIONS).v(ResidencyVerificationActivity.RESIDENCY_VERIFICATION_REQUEST_CODE).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setId("access-control");
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(ENTRY_ID);
        entryPointsConfig.setStartUrl(getWebBaseUrl() + getString(R.string.residency_verification_url));
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        hybridWebConfig.setPlugins(CollectionsKt.emptyList());
        return hybridWebConfig;
    }

    private final void handleResidencyVerificationError(String errorCode) {
        handleResidencyVerificationResponse(new ResidencyVerificationResponse("", ResidencyVerificationStatus.ERROR, 0, null, errorCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleResidencyVerificationResponse$lambda$0(ResidencyVerificationActivity residencyVerificationActivity, ResidencyVerificationResponse residencyVerificationResponse) {
        residencyVerificationActivity.getProfileManager().getUpdatedAffiliations(residencyVerificationResponse.getSwid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFetchUserAccessEvent$lambda$0(ResidencyVerificationActivity residencyVerificationActivity, String str, HashMap map, Boolean bool) {
        residencyVerificationActivity.setAccessTokenCookie(str);
        HybridCoordinator hybridCoordinator = residencyVerificationActivity.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        hybridCoordinator.load(ENTRY_ID, map);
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
        hybridCoordinator.getCookiePlugin().setCookies(CollectionsKt.listOf(new HttpCookie(ACCESS_TOKEN_COOKIE, strEncodeToString)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupWebViewLifeCycle() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        this.coordinator = hybridCoordinatorMakeCoordinator;
        HybridCoordinator hybridCoordinator = null;
        if (hybridCoordinatorMakeCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinatorMakeCoordinator = null;
        }
        hybridCoordinatorMakeCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        n0 n0VarR = getSupportFragmentManager().r();
        int i = R.id.web_view_container;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator2 = null;
        }
        n0VarR.v(i, hybridCoordinator2.getHybridFragment()).k();
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        if (hybridCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        } else {
            hybridCoordinator = hybridCoordinator3;
        }
        hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new y(this, "", this));
    }

    public void didReceiveClose(@NotNull String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        handleResidencyVerificationResponse(ResidencyVerificationHandler.INSTANCE.jsonDataToResidencyVerificationResponse(commandParameters));
    }

    public void didReceiveError(@NotNull String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        handleResidencyVerificationResponse(ResidencyVerificationHandler.INSTANCE.jsonDataToResidencyVerificationResponse(commandParameters));
    }

    @NotNull
    public final j getCommonsEnviromnent() {
        j jVar = this.commonsEnviromnent;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnviromnent");
        return null;
    }

    public final boolean getFetchUserAccessInfo() {
        return this.fetchUserAccessInfo;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @NotNull
    public final String getSwid() {
        String str = this.swid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final String getWebBaseUrl() {
        String str = this.webBaseUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webBaseUrl");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleResidencyVerificationResponse(@NotNull final ResidencyVerificationResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.success()) {
            runOnUiThread(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.activities.g
                @Override // java.lang.Runnable
                public final void run() {
                    ResidencyVerificationActivity.handleResidencyVerificationResponse$lambda$0(this.a, response);
                }
            });
        }
        Intent intent = new Intent();
        intent.putExtra(RESIDENCY_VERIFICATION_RESPONSE, response);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
        finishActivity(RESIDENCY_VERIFICATION_REQUEST_CODE);
        finish();
    }

    public void onBackPressed() {
        super.onBackPressed();
        if (this.swid != null) {
            getProfileManager().getUpdatedAffiliations(getSwid());
        }
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(androidx.activity.e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_residency_verification);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        setTitle(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.residency_verification_title)));
        String webBaseUrl = getCommonsEnviromnent().getWebBaseUrl();
        if (webBaseUrl == null || StringsKt.isBlank(webBaseUrl)) {
            throw new IllegalStateException("webBaseUrl can not be null, empty, or contain only whitespaces");
        }
        String webBaseUrl2 = getCommonsEnviromnent().getWebBaseUrl();
        Intrinsics.checkNotNullExpressionValue(webBaseUrl2, "getWebBaseUrl(...)");
        setWebBaseUrl(webBaseUrl2);
        String userSwid = ((com.disney.wdpro.commons.d) this).authenticationManager.getUserSwid();
        if (userSwid == null || StringsKt.isBlank(userSwid)) {
            handleResidencyVerificationError(ResidencyVerificationResponse.USER_NOT_LOGGED_IN_ERROR);
        }
        setupWebViewLifeCycle();
    }

    public void onDisabled() {
        hideDismissNavigation();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        String str = ResidencyVerificationResponse.ACCESS_TOKEN_EXPIRED_ERROR;
        if (errorCode != 403) {
            if (errorCode == 404) {
                str = ResidencyVerificationResponse.PAGE_LOAD_ERROR;
            } else if (errorCode != 500) {
                if (errorCode == 502 || errorCode == 504) {
                    str = ResidencyVerificationResponse.PAGE_LOAD_ERROR;
                } else {
                    str = ResidencyVerificationResponse.UNKNOWN_ERROR;
                }
            }
        }
        handleResidencyVerificationError(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onFetchUserAccessEvent(@NotNull ProfileManager.FetchUserAccessEvent accessTokenEvent) {
        Intrinsics.checkNotNullParameter(accessTokenEvent, "accessTokenEvent");
        setSwid(accessTokenEvent.getSwid());
        final String accessToken = accessTokenEvent.getAccessToken();
        AccessTokenStatus accessTokenStatus = accessTokenEvent.getAccessTokenStatus();
        int highTrustExpiresIn = accessTokenStatus != null ? accessTokenStatus.getHighTrustExpiresIn() : 0;
        b0 b0Var = b0.INSTANCE;
        if (b0Var.a() && highTrustExpiresIn < 600) {
            this.fetchUserAccessInfo = true;
            ((com.disney.wdpro.commons.d) this).navigator.o(getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity.onFetchUserAccessEvent.1
                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onCancel() {
                    ResidencyVerificationActivity.this.setResult(0, new Intent());
                    ResidencyVerificationActivity.this.finishActivity(ResidencyVerificationActivity.RESIDENCY_VERIFICATION_REQUEST_CODE);
                    ResidencyVerificationActivity.this.finish();
                    return false;
                }

                @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
                public boolean onSuccess() {
                    ResidencyVerificationActivity.this.getProfileManager().fetchUserAccessInfo();
                    return true;
                }
            }).build());
            return;
        }
        String swid = getSwid();
        if (swid == null || StringsKt.isBlank(swid) || accessToken == null || StringsKt.isBlank(accessToken) || this.swid == null) {
            handleResidencyVerificationError(ResidencyVerificationResponse.USER_NOT_LOGGED_IN_ERROR);
            return;
        }
        final HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("swid", URLEncoder.encode(getSwid(), StandardCharsets.UTF_8.toString()))});
        if (b0Var.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.profile_ui.ui.activities.h
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ResidencyVerificationActivity.onFetchUserAccessEvent$lambda$0(this.a, accessToken, mapHashMapOf, (Boolean) obj);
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
        hybridCoordinator.load(ENTRY_ID, mapHashMapOf);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onLoginEvent$profile_ui_release(@NotNull ProfileManager.LoginDataEvent loginEvent) {
        Intrinsics.checkNotNullParameter(loginEvent, "loginEvent");
        if (loginEvent.isSuccess()) {
            return;
        }
        setResult(0, new Intent());
        finishActivity(RESIDENCY_VERIFICATION_REQUEST_CODE);
        finish();
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        if (this.fetchUserAccessInfo) {
            this.fetchUserAccessInfo = false;
            getProfileManager().fetchUserAccessInfo();
        }
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public final void setCommonsEnviromnent(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnviromnent = jVar;
    }

    public final void setFetchUserAccessInfo(boolean z) {
        this.fetchUserAccessInfo = z;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setSwid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }

    public final void setWebBaseUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.webBaseUrl = str;
    }
}
