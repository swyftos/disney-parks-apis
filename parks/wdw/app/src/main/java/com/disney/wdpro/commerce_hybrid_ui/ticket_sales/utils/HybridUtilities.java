package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J*\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0010\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0018\u00010\u001eJ\u0018\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020!0\u001eJ\u0014\u0010&\u001a\u00020\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(J2\u0010*\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u001e\u00100\u001a\u00020\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020)0\u001e2\u0006\u0010,\u001a\u00020-H\u0002J*\u00102\u001a\u00020\u00152\b\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u0005H\u0002J\u000e\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u000207R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/utils/HybridUtilities;", "", "<init>", "()V", "SASPA_PLUGIN", "", "SSO_PLUGIN", "TICKET_SALES_HYBRID_NAVIGATION_PLUGIN", "TICKET_MODS_HYBRID_NAVIGATION_PLUGIN", "LOGGER_PLUGIN", "TICKET_SALES_HYBRID_WEB_VIEW_LIFECYCLE_PLUGIN", "KEY_NAME_DISMISS_BUTTON", "KEY_NAME_TRIGGER_NAVIGATION_ANALYTICS", "COMMAND_NAME_TICKET_SALES_DISMISS_BUTTON", "COMMAND_NAME_TICKET_MODS_DISMISS_BUTTON", "COMMAND_NAME_TICKET_SALES_TRIGGER_NAVIGATION_ANALYTICS", "LOADER_NATIVE", "LOGIN_DID_FAIL", "NATIVE_BACK_BUTTON_EVENT", "CALLBACK_TIX_SALES", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "targetEntryPoint", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "plugins", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "createEntryPointsConfig", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "createPluginConfig", "findEntryPointsConfig", "entryPointId", "entryPointsConfigs", "removeDuplicateJwtCookies", "cookieList", "", "Ljava/net/HttpCookie;", "setCookiesIfJWTNotNullAndNotifySuccess", "jwt", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "config", "entryPoint", "setCookiesForSSO", "cookies", "notifySuccessToSSOTokenUpdateListeners", "notifyErrorToSSOTokenUpdateListeners", "ssoErrorType", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String CALLBACK_TIX_SALES = "callbackTixSales";

    @NotNull
    public static final String COMMAND_NAME_TICKET_MODS_DISMISS_BUTTON = "TixModsNavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_TICKET_SALES_DISMISS_BUTTON = "TixSalesNavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_TICKET_SALES_TRIGGER_NAVIGATION_ANALYTICS = "TixSalesNavigationPlugin.triggerNavigationAnalytics";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String KEY_NAME_TRIGGER_NAVIGATION_ANALYTICS = "triggerNavigationAnalytics";

    @NotNull
    public static final String LOADER_NATIVE = "?loader=native";

    @NotNull
    public static final String LOGGER_PLUGIN = "LoggerPlugin.log";

    @NotNull
    public static final String LOGIN_DID_FAIL = "{\"callbackType\": \"loginDidFail\"}";

    @NotNull
    public static final String NATIVE_BACK_BUTTON_EVENT = "{\"callbackType\": \"nativeBackButtonEvent\"}";

    @NotNull
    public static final String SASPA_PLUGIN = "SASpaPlugin";

    @NotNull
    public static final String SSO_PLUGIN = "SSOPlugin";

    @NotNull
    public static final String TICKET_MODS_HYBRID_NAVIGATION_PLUGIN = "TixModsNavigationPlugin";

    @NotNull
    public static final String TICKET_SALES_HYBRID_NAVIGATION_PLUGIN = "TixSalesNavigationPlugin";

    @NotNull
    public static final String TICKET_SALES_HYBRID_WEB_VIEW_LIFECYCLE_PLUGIN = "TicketSalesHybridWebViewLifecyclePlugin";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    private final void notifyErrorToSSOTokenUpdateListeners(String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: rm.d
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifyErrorToSSOTokenUpdateListeners$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0() {
    }

    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPoint, final HybridCoordinator coordinator, final HybridWebConfig config, final CommerceHybridEnvironment environment) {
        runOnUIThread(new Runnable() { // from class: rm.a
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifySuccessToSSOTokenUpdateListeners$lambda$0(entryPoint, config, environment, coordinator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(String str, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment, HybridCoordinator hybridCoordinator) {
        HybridUtilities hybridUtilities = INSTANCE;
        List<? extends EntryPointsConfig> entryPoints = hybridWebConfig.getEntryPoints();
        Intrinsics.checkNotNullExpressionValue(entryPoints, "getEntryPoints(...)");
        EntryPointsConfig entryPointsConfigFindEntryPointsConfig = hybridUtilities.findEntryPointsConfig(str, entryPoints);
        if (entryPointsConfigFindEntryPointsConfig == null && Intrinsics.areEqual(TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT, str)) {
            EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
            entryPointsConfig.setStartUrl(commerceHybridEnvironment.getTicketSalesListPageUrl());
            if (hybridCoordinator.getSSOPlugin() != null) {
                hybridCoordinator.getSSOPlugin().setEntryPointsConfig(entryPointsConfig);
            }
        } else if (entryPointsConfigFindEntryPointsConfig == null && Intrinsics.areEqual("TixModsNavigationPlugin", str)) {
            EntryPointsConfig entryPointsConfig2 = new EntryPointsConfig();
            entryPointsConfig2.setStartUrl(commerceHybridEnvironment.getTicketModsPageUrl());
            if (hybridCoordinator.getSSOPlugin() != null) {
                hybridCoordinator.getSSOPlugin().setEntryPointsConfig(entryPointsConfig2);
            }
        }
        hybridCoordinator.load(str, (Map) null);
    }

    private final void setCookiesForSSO(List<HttpCookie> cookies, HybridCoordinator coordinator) {
        List<HttpCookie> cookies2 = coordinator.getCookiePlugin().getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        removeDuplicateJwtCookies(cookies2);
        cookies2.addAll(cookies);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        if (sSOPlugin != null) {
            sSOPlugin.setCookies(cookies2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, HybridCoordinator hybridCoordinator, String str2, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            String str3 = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault()).format(calendar.getTime());
            ArrayList arrayListI = q1.i();
            Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
            arrayListI.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayListI.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            INSTANCE.setCookiesForSSO(arrayListI, hybridCoordinator);
        }
        INSTANCE.notifySuccessToSSOTokenUpdateListeners(str2, hybridCoordinator, hybridWebConfig, commerceHybridEnvironment);
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: rm.c
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final List<EntryPointsConfig> createEntryPointsConfig(@Nullable String targetEntryPoint, @NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        if (Intrinsics.areEqual(targetEntryPoint, TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT)) {
            entryPointsConfig.setStartUrl(environment.getTicketSalesListPageUrl() + "?loader=native");
        } else if (Intrinsics.areEqual(targetEntryPoint, TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT)) {
            entryPointsConfig.setStartUrl(environment.getTicketModsPageUrl());
        }
        if (!y.b(entryPointsConfig.getStartUrl())) {
            entryPointsConfig.setId(targetEntryPoint);
            arrayList.add(entryPointsConfig);
        }
        return arrayList;
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @NotNull CommerceHybridEnvironment environment, @Nullable List<? extends PluginConfig> plugins) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, environment));
        hybridWebConfig.setPlugins(plugins);
        return hybridWebConfig;
    }

    @NotNull
    public final List<PluginConfig> createPluginConfig(@NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        arrayListI.add(new PluginConfig("SASpaPlugin", (Map) null));
        arrayListI.add(new PluginConfig("TixSalesNavigationPlugin", (Map) null));
        arrayListI.add(new PluginConfig("TixModsNavigationPlugin", (Map) null));
        arrayListI.add(new PluginConfig(LOGGER_PLUGIN, (Map) null));
        arrayListI.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayListI.add(new PluginConfig("TicketSalesHybridWebViewLifecyclePlugin", (Map) null));
        HashMap map = new HashMap();
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
        arrayListI.add(new PluginConfig("SSOPlugin", map));
        return arrayListI;
    }

    @Nullable
    public final EntryPointsConfig findEntryPointsConfig(@Nullable String entryPointId, @NotNull List<? extends EntryPointsConfig> entryPointsConfigs) {
        Intrinsics.checkNotNullParameter(entryPointsConfigs, "entryPointsConfigs");
        for (EntryPointsConfig entryPointsConfig : entryPointsConfigs) {
            if (Intrinsics.areEqual(entryPointId, entryPointsConfig.getId())) {
                return entryPointsConfig;
            }
        }
        return null;
    }

    public final void removeDuplicateJwtCookies(@NotNull List<HttpCookie> cookieList) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        while (it.hasNext()) {
            HttpCookie next = it.next();
            if (Intrinsics.areEqual(next.getName(), CommerceHybridConstants.JWT_COOKIE_NAME) || Intrinsics.areEqual(next.getName(), CommerceHybridConstants.TIMEOUT_COOKIE_NAME)) {
                it.remove();
            }
        }
    }

    public final void runOnUIThread(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @NotNull final HybridCoordinator coordinator, @NotNull final HybridWebConfig config, @NotNull final CommerceHybridEnvironment environment, @Nullable final String entryPoint) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        runOnUIThread(new Runnable() { // from class: rm.b
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, coordinator, entryPoint, config, environment);
            }
        });
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, environment));
        hybridWebConfig.setPlugins(createPluginConfig(environment));
        return hybridWebConfig;
    }
}
