package com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.google.common.base.y;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rJ$\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rJ\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J6\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\"\u0010\u001f\u001a\u00020\u00162\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J.\u0010\"\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u0014H\u0002J\u0012\u0010$\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/utils/HybridUtilities;", "", "<init>", "()V", "ENTRY_POINT_AP_UPGRADES_UPLIFT", "", "PLUGIN_NAME_AP_UPLIFT_NAVIGATION", "KEY_NAME_DISMISS_BUTTON", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "targetEntryPoint", "url", "plugins", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "createEntryPointsConfig", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "createPluginConfig", "createPluginConfigForAPUplift", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "setCookiesIfJWTNotNullAndNotifySuccess", "jwt", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "config", "entryPoint", "setCookiesForSSO", "cookies", "Ljava/net/HttpCookie;", "notifySuccessToSSOTokenUpdateListeners", "commerceHybridEnvironment", "notifyErrorToSSOTokenUpdateListeners", "ssoErrorType", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String ENTRY_POINT_AP_UPGRADES_UPLIFT = "apUpgradesUplift";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String PLUGIN_NAME_AP_UPLIFT_NAVIGATION = "PassSalesNavigationPlugin";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    private final List<EntryPointsConfig> createEntryPointsConfig(String targetEntryPoint, String url) {
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(targetEntryPoint);
        entryPointsConfig.setStartUrl(url);
        if (!y.b(entryPointsConfig.getStartUrl())) {
            entryPointsConfig.setId(targetEntryPoint);
            arrayList.add(entryPointsConfig);
        }
        return arrayList;
    }

    private final void notifyErrorToSSOTokenUpdateListeners(String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: mm.b
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifyErrorToSSOTokenUpdateListeners$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0() {
    }

    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPoint, final HybridCoordinator coordinator, final HybridWebConfig config, final CommerceHybridEnvironment commerceHybridEnvironment) {
        runOnUIThread(new Runnable() { // from class: mm.a
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifySuccessToSSOTokenUpdateListeners$lambda$0(entryPoint, config, commerceHybridEnvironment, coordinator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(String str, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment, HybridCoordinator hybridCoordinator) {
        SSOPlugin sSOPlugin;
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities hybridUtilities = com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities.INSTANCE;
        Intrinsics.checkNotNull(str);
        List<EntryPointsConfig> entryPoints = hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null;
        Intrinsics.checkNotNull(entryPoints);
        if (hybridUtilities.findEntryPointsConfig(str, entryPoints) == null && Intrinsics.areEqual(ENTRY_POINT_AP_UPGRADES_UPLIFT, str)) {
            EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
            entryPointsConfig.setStartUrl(commerceHybridEnvironment.getApUpgradesUpliftListingPageUrl());
            if (hybridCoordinator != null && (sSOPlugin = hybridCoordinator.getSSOPlugin()) != null) {
                sSOPlugin.setEntryPointsConfig(entryPointsConfig);
            }
        }
        if (hybridCoordinator != null) {
            hybridCoordinator.load(str, (Map) null);
        }
    }

    private final void setCookiesForSSO(List<HttpCookie> cookies, HybridCoordinator coordinator) {
        SSOPlugin sSOPlugin;
        CookiePlugin cookiePlugin;
        List<HttpCookie> cookies2 = (coordinator == null || (cookiePlugin = coordinator.getCookiePlugin()) == null) ? null : cookiePlugin.getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities.INSTANCE.removeDuplicateJwtCookies(cookies2);
        cookies2.addAll(cookies);
        if (coordinator == null || (sSOPlugin = coordinator.getSSOPlugin()) == null) {
            return;
        }
        sSOPlugin.setCookies(cookies2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, HybridCoordinator hybridCoordinator, String str2, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            String str3 = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault()).format(calendar.getTime());
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayList.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            INSTANCE.setCookiesForSSO(arrayList, hybridCoordinator);
        }
        INSTANCE.notifySuccessToSSOTokenUpdateListeners(str2, hybridCoordinator, hybridWebConfig, commerceHybridEnvironment);
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: mm.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @Nullable String url, @Nullable List<PluginConfig> plugins) {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, url));
        hybridWebConfig.setPlugins(plugins);
        return hybridWebConfig;
    }

    @NotNull
    public final List<PluginConfig> createPluginConfig() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayList.add(new PluginConfig("CookiePlugin", (Map) null));
        arrayList.add(new PluginConfig("PassSalesNavigationPlugin", (Map) null));
        return arrayList;
    }

    @NotNull
    public final List<PluginConfig> createPluginConfigForAPUplift(@NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        List<PluginConfig> listCreatePluginConfig = createPluginConfig();
        HashMap map = new HashMap();
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
        listCreatePluginConfig.add(new PluginConfig("SSOPlugin", map));
        return listCreatePluginConfig;
    }

    public final void runOnUIThread(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @Nullable final HybridCoordinator coordinator, @Nullable final HybridWebConfig config, @NotNull final CommerceHybridEnvironment environment, @Nullable final String entryPoint) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        runOnUIThread(new Runnable() { // from class: mm.d
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, coordinator, entryPoint, config, environment);
            }
        });
    }
}
