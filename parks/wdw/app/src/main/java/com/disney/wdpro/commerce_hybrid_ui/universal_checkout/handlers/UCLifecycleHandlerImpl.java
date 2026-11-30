package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.handlers;

import android.content.Context;
import android.webkit.WebView;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x80.a;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001aJ\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010/\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u001e2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001eH\u0016¢\u0006\u0004\b5\u0010%J\u0017\u00107\u001a\u00020\u00182\u0006\u00106\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010<\u001a\u00020\u001e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0016¢\u0006\u0004\b<\u0010=J1\u0010E\u001a\u00020\u001e2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020'H\u0016¢\u0006\u0004\bE\u0010FJ%\u0010J\u001a\u00020\u001e2\u0014\u0010I\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020H0G09H\u0016¢\u0006\u0004\bJ\u0010=J)\u0010L\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010K\u001a\u00020'H\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010OR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010RR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010SR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010VR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010[¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/handlers/UCLifecycleHandlerImpl;", "Lx80/a;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "", "isConfirmationLoaded", "()Z", "isModalOpened", "Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;", "hybridFragment", "", "sendBackButtonEvent", "(Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;)V", "isToolbarVisible", "canWebViewGoBack", "(Z)Z", "webViewGoBack", "()V", "shouldGoToStartUrl", "", "defaultUrl", "loadStartUrl", "(Ljava/lang/String;)V", "Landroidx/fragment/app/r;", "activity", "Lcom/disney/wdpro/aligator/c;", "navigator", "onCreate", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/aligator/c;)V", "Landroid/webkit/WebView;", "webView", "onFragmentCreated", "(Landroid/webkit/WebView;)V", "onResume", "url", "shouldHideToolbar", "(Ljava/lang/String;)Z", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "pluginConfigs", "registerPluginConfigs", "(Ljava/util/List;)V", "Landroid/content/Context;", "originalContext", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "hybridWebConfig", "entryId", "registerPluginListeners", "(Landroid/content/Context;Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/lang/String;)V", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "registerPlugins", "startUrl", "onBackPressed", "(Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;ZLjava/lang/String;)Z", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutEnvironment;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/config/UniversalCheckoutConfiguration;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Landroid/webkit/WebView;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class UCLifecycleHandlerImpl implements a {

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CommerceHybridSecretConfig commerceHybridSecretConfig;

    @NotNull
    private final UniversalCheckoutConfiguration configuration;

    @NotNull
    private final UniversalCheckoutEnvironment environment;

    @NotNull
    private final GlobalResourceManager globalResourceManager;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private WebView webView;

    @Inject
    public UCLifecycleHandlerImpl(@NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull AuthenticationManager authenticationManager, @NotNull ProfileManager profileManager, @NotNull k kVar, @NotNull UniversalCheckoutEnvironment universalCheckoutEnvironment, @NotNull UniversalCheckoutDataManager universalCheckoutDataManager, @NotNull UniversalCheckoutConfiguration universalCheckoutConfiguration, @NotNull CommerceHybridSecretConfig commerceHybridSecretConfig, @NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(universalCheckoutEnvironment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "universalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(universalCheckoutConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "commerceHybridSecretConfig");
        Intrinsics.checkNotNullParameter(globalResourceManager, "globalResourceManager");
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
        this.analyticsHelper = kVar;
        this.environment = universalCheckoutEnvironment;
        this.universalCheckoutDataManager = universalCheckoutDataManager;
        this.configuration = universalCheckoutConfiguration;
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
        this.globalResourceManager = globalResourceManager;
    }

    private final boolean canWebViewGoBack(boolean isToolbarVisible) {
        WebView webView;
        return (isToolbarVisible || (webView = this.webView) == null || !webView.canGoBack()) ? false : true;
    }

    private final boolean isConfirmationLoaded() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        return universalCheckoutHelper.getIsConfirmationLoaded();
    }

    private final boolean isModalOpened() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        return universalCheckoutHelper.getIsModalOpened();
    }

    private final void loadStartUrl(String defaultUrl) {
        WebView webView = this.webView;
        if (webView != null) {
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(defaultUrl);
        }
    }

    private final void sendBackButtonEvent(HybridFragment hybridFragment) {
        if (hybridFragment != null) {
            hybridFragment.sendBackButtonEvent();
        }
    }

    private final boolean shouldGoToStartUrl() {
        String url;
        WebView webView = this.webView;
        if (webView != null && (url = webView.getUrl()) != null) {
            String checkoutLandingPageUrl = this.environment.getCheckoutLandingPageUrl();
            Intrinsics.checkNotNull(checkoutLandingPageUrl);
            if (StringsKt.contains$default(url, checkoutLandingPageUrl, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    public boolean onBackPressed(@Nullable HybridFragment hybridFragment, boolean isToolbarVisible, @NotNull String startUrl) {
        Intrinsics.checkNotNullParameter(startUrl, "startUrl");
        if (isModalOpened()) {
            sendBackButtonEvent(hybridFragment);
            return true;
        }
        if (isConfirmationLoaded()) {
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                universalCheckoutHelper = null;
            }
            universalCheckoutHelper.dismiss();
            return true;
        }
        if (shouldGoToStartUrl()) {
            loadStartUrl(startUrl);
            return true;
        }
        if (!canWebViewGoBack(isToolbarVisible)) {
            return false;
        }
        webViewGoBack();
        return true;
    }

    public void onCreate(@NotNull r activity, @NotNull c navigator) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.universalCheckoutHelper = new UniversalCheckoutHelper(activity, this.environment, navigator, this.analyticsHelper, this.authenticationManager, this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppVersionForUnifiedCheckoutAndroid"), false), this.profileManager, this.universalCheckoutDataManager, this.configuration, this.remoteConfiguration, this.appVersionUtils, this.commerceHybridSecretConfig, this.globalResourceManager, null, 8192, null);
    }

    public void onFragmentCreated(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.initPopUpBridgeForPayPal();
    }

    public void onResume() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.updateScreenFlag();
    }

    public void registerPluginConfigs(@NotNull List<? extends PluginConfig> pluginConfigs) {
        Intrinsics.checkNotNullParameter(pluginConfigs, "pluginConfigs");
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.addPluginConfigs(TypeIntrinsics.asMutableList(pluginConfigs));
    }

    public void registerPluginListeners(@Nullable Context originalContext, @NotNull HybridCoordinator hybridCoordinator, @NotNull HybridWebConfig hybridWebConfig, @NotNull String entryId) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "hybridCoordinator");
        Intrinsics.checkNotNullParameter(hybridWebConfig, "hybridWebConfig");
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        PrintPlugin plugin = hybridCoordinator.getPlugin("PrintPlugin");
        UniversalCheckoutHelper universalCheckoutHelper = null;
        PrintPlugin printPlugin = plugin instanceof PrintPlugin ? plugin : null;
        if (printPlugin != null) {
            printPlugin.setPrintContext(originalContext);
        }
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
        } else {
            universalCheckoutHelper = universalCheckoutHelper2;
        }
        universalCheckoutHelper.setPluginListeners(hybridCoordinator, hybridWebConfig, entryId, this.remoteConfiguration);
    }

    public void registerPlugins(@NotNull List<? extends Class<? extends Plugin>> pluginClasses) {
        Intrinsics.checkNotNullParameter(pluginClasses, "pluginClasses");
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.addPluginClasses(TypeIntrinsics.asMutableList(pluginClasses));
    }

    public boolean shouldHideToolbar(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String checkoutLandingPageUrl = this.environment.getCheckoutLandingPageUrl();
        Intrinsics.checkNotNull(checkoutLandingPageUrl);
        return StringsKt.contains$default(url, checkoutLandingPageUrl, false, 2, (Object) null);
    }
}
