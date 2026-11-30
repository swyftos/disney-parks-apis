package com.disney.wdpro.commerce_hybrid_ui.dine.utils;

import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.google.common.collect.q1;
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
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ2\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0010\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u001d\u001a\u00020\u001eJ(\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\"2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002J\"\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\"J\u0014\u0010)\u001a\u00020\u00182\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+J6\u0010-\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005J\u001a\u00102\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u000100J \u00104\u001a\u00020\u00182\f\u00105\u001a\b\u0012\u0004\u0012\u00020,0\"2\b\u0010/\u001a\u0004\u0018\u000100H\u0002J.\u00106\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u00107\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0005H\u0002J\u000e\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020;R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/HybridUtilities;", "", "<init>", "()V", "SSO_PLUGIN", "", "DINE_HYBRID_PLUGIN", "DINE_HYBRID_WEB_VIEW_LIFECYCLE_PLUGIN", "KEY_NAME_BACK_BUTTON", "COMMAND_NAME_BACK_BUTTON", "KEY_NAME_DISMISS_BUTTON", "COMMAND_NAME_DISMISS_BUTTON", "KEY_NAME_DETAIL_PAGE", "COMMAND_NAME_DETAIL_PAGE", "KEY_NAME_PAGE_LOADING", "COMMAND_NAME_PAGE_LOADING", "KEY_NAME_PAGE_READY", "COMMAND_NAME_PAGE_READY", "KEY_NAME_SEND_GUEST_AGE_BAND", "SWID_COOKIE_NAME", "ON_FINISH_TIMEOUT", "", "ON_READY_TIMEOUT", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "entryPointId", "url", "plugins", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "createPluginConfig", "createEntryPointsConfig", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "findEntryPointsConfig", "entryPointsConfigs", "removeDuplicateJwtCookies", "cookieList", "", "Ljava/net/HttpCookie;", "setCookiesIfJWTNotNullAndNotifySuccess", "jwt", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "config", "addSwidCookie", "swid", "setCookiesForSSO", "cookies", "notifySuccessToSSOTokenUpdateListeners", "notifyErrorToSSOTokenUpdateListeners", "ssoErrorType", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHybridUtilities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridUtilities.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/utils/HybridUtilities\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class HybridUtilities {

    @NotNull
    public static final String COMMAND_NAME_BACK_BUTTON = "DineHybridPlugin.backButton";

    @NotNull
    public static final String COMMAND_NAME_DETAIL_PAGE = "DineHybridPlugin.detailPage";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "DineHybridPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_PAGE_LOADING = "DineHybridPlugin.pageLoading";

    @NotNull
    public static final String COMMAND_NAME_PAGE_READY = "DineHybridPlugin.pageReady";

    @NotNull
    public static final String DINE_HYBRID_PLUGIN = "DineHybridPlugin";

    @NotNull
    public static final String DINE_HYBRID_WEB_VIEW_LIFECYCLE_PLUGIN = "DineHybridWebViewLifecyclePlugin";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_BACK_BUTTON = "backButton";

    @NotNull
    public static final String KEY_NAME_DETAIL_PAGE = "detailPage";

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String KEY_NAME_PAGE_LOADING = "pageLoading";

    @NotNull
    public static final String KEY_NAME_PAGE_READY = "pageReady";

    @NotNull
    public static final String KEY_NAME_SEND_GUEST_AGE_BAND = "sendGuestAgeBand";
    private static final int ON_FINISH_TIMEOUT = 30;
    private static final int ON_READY_TIMEOUT = 35;

    @NotNull
    private static final String SSO_PLUGIN = "SSOPlugin";

    @NotNull
    private static final String SWID_COOKIE_NAME = "SWID";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    private final List<EntryPointsConfig> createEntryPointsConfig(CommerceHybridEnvironment environment, String entryPointId, String url) {
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(entryPointId);
        entryPointsConfig.setWebViewFinishTimeoutInSec(30);
        entryPointsConfig.setReadyMessageTimeoutInSec(35);
        int iHashCode = entryPointId.hashCode();
        if (iHashCode != -507404545) {
            if (iHashCode != 177639574) {
                if (iHashCode == 1835310695 && entryPointId.equals(DineHybridConstants.DINE_MODS_HYBRID_ENTRY_POINT) && url != null) {
                    entryPointsConfig.setStartUrl(url);
                }
            } else if (entryPointId.equals(DineHybridConstants.DINE_HYBRID_ENTRY_POINT)) {
                entryPointsConfig.setStartUrl(environment.getDineHybridUrl());
            }
        } else if (entryPointId.equals(DineHybridConstants.DINE_HYBRID_WITH_FACILITY_ENTRY_POINT)) {
            if (url != null) {
                entryPointsConfig.setStartUrl(url);
            } else {
                entryPointsConfig.setStartUrl(environment.getDineHybridUrl());
            }
        }
        arrayList.add(entryPointsConfig);
        return arrayList;
    }

    private final void notifyErrorToSSOTokenUpdateListeners(String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifyErrorToSSOTokenUpdateListeners$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0() {
    }

    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPointId, final HybridCoordinator coordinator, final HybridWebConfig config, final CommerceHybridEnvironment environment) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.utils.c
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.notifySuccessToSSOTokenUpdateListeners$lambda$0(entryPointId, config, environment, coordinator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(String str, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment, HybridCoordinator hybridCoordinator) {
        SSOPlugin sSOPlugin;
        if (INSTANCE.findEntryPointsConfig(str, hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null) == null) {
            EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
            entryPointsConfig.setStartUrl(commerceHybridEnvironment.getDineHybridUrl());
            if (hybridCoordinator != null && (sSOPlugin = hybridCoordinator.getSSOPlugin()) != null) {
                sSOPlugin.setEntryPointsConfig(entryPointsConfig);
            }
        }
        if (hybridCoordinator != null) {
            hybridCoordinator.load(str, MapsKt.emptyMap());
        }
    }

    private final void setCookiesForSSO(List<HttpCookie> cookies, HybridCoordinator coordinator) {
        SSOPlugin sSOPlugin;
        CookiePlugin cookiePlugin;
        List<HttpCookie> cookies2 = (coordinator == null || (cookiePlugin = coordinator.getCookiePlugin()) == null) ? null : cookiePlugin.getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        removeDuplicateJwtCookies(cookies2);
        cookies2.addAll(cookies);
        if (coordinator == null || (sSOPlugin = coordinator.getSSOPlugin()) == null) {
            return;
        }
        sSOPlugin.setCookies(cookies2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, HybridCoordinator hybridCoordinator, String str2, HybridWebConfig hybridWebConfig, CommerceHybridEnvironment commerceHybridEnvironment) {
        if (str != null && str.length() != 0) {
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

    public final void addSwidCookie(@Nullable String swid, @Nullable HybridCoordinator coordinator) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpCookie(SWID_COOKIE_NAME, swid));
        setCookiesForSSO(arrayList, coordinator);
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.utils.d
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@NotNull CommerceHybridEnvironment environment, @NotNull String entryPointId, @Nullable String url, @Nullable List<? extends PluginConfig> plugins) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(environment, entryPointId, url));
        hybridWebConfig.setPlugins(plugins);
        return hybridWebConfig;
    }

    @NotNull
    public final List<PluginConfig> createPluginConfig(@NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        arrayListI.add(new PluginConfig("DineHybridPlugin", (Map) null));
        arrayListI.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayListI.add(new PluginConfig("DineHybridWebViewLifecyclePlugin", (Map) null));
        HashMap map = new HashMap();
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
        arrayListI.add(new PluginConfig("SSOPlugin", map));
        return arrayListI;
    }

    @Nullable
    public final EntryPointsConfig findEntryPointsConfig(@Nullable String entryPointId, @Nullable List<? extends EntryPointsConfig> entryPointsConfigs) {
        if (entryPointsConfigs == null) {
            return null;
        }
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

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @Nullable final HybridCoordinator coordinator, @Nullable final HybridWebConfig config, @NotNull final CommerceHybridEnvironment environment, @Nullable final String entryPointId) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                HybridUtilities.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, coordinator, entryPointId, config, environment);
            }
        });
    }
}
