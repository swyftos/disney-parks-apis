package com.disney.wdpro.commerce_hybrid_ui.calendar.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.google.common.base.y;
import com.wdpr.ee.ra.rahybrid.model.EntryPointDetails;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0005J*\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0002J \u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0+2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(H\u0002J\u0016\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000+2\u0006\u00101\u001a\u00020\u0005J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u000205J,\u00106\u001a\u0002072\u0006\u0010&\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005J \u0010;\u001a\u0004\u0018\u00010,2\u0006\u0010<\u001a\u00020\u00052\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+J\u001e\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u0002000+2\b\u0010A\u001a\u0004\u0018\u00010\u0005J\u0014\u0010B\u001a\u0002032\f\u0010@\u001a\b\u0012\u0004\u0012\u0002000+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/utils/HybridUtilities;", "", "<init>", "()V", "PLUGIN_NAME_TNP_SPA_NAVIGATION", "", "PLUGIN_NAME_PBD_SPA_NAVIGATION", "PLUGIN_NAME_PAC_UI_NAVIGATION", "PLUGIN_NAME_AVAIL_CALENDAR_NAVIGATION", "ENTRY_POINT_VIEW_RESERVATION", "ENTRY_POINT_ADMISSION_CALENDAR", "ENTRY_POINT_ADD_RESERVATION", "ENTRY_POINT_MEP_ACCESS_CALENDAR", "ENTRY_POINT_RESERVATION_AVAIL_CALENDAR", "COMMAND_NAME_BACK_TO_PASSPORT", "COMMAND_NAME_LEGACY_BACK_FROM_ADMISSION_CALENDAR", "COMMAND_NAME_BACK_FROM_ADMISSION_CALENDAR", "COMMAND_NAME_DISMISS_FROM_ADMISSION_CALENDAR", "COMMAND_NAME_DISMISS_BUTTON", "KEY_NAME_BACK_TO_PASSPORT", "KEY_NAME_BACK_FROM_ADMISSION_CALENDAR", "KEY_NAME_DISMISS_BUTTON", "URL_TOKEN_KEY_PRODUCT_TYPE", "URL_TOKEN_KEY_ENTITLEMENT_ID", "URL_TOKEN_KEY_RESERVATION_ID", "HYBRID_SSO_CONFIG_KEY_INJECTION_URL", "COOKIES_KEY_RUBIK_BLOCKOUT_DATES", "COOKIES_KEY_RUBIK_RESERVATIONS", "COOKIES_KEY_FEATURE_TOGGLES", "COOKIES_KEY_ENABLE_AP_LEXVAS", "COOKIES_KEY_ENABLE_ADMISSION_CALENDAR_WDW", "COOKIES_VALUE_RUBIK_BLOCKOUT_DATES", "COOKIES_VALUE_RUBIK_RESERVATIONS", "COOKIES_VALUE_FEATURE_TOGGLES", "COOKIES_VALUE_ENABLE_AP_LEXVAS", "COOKIES_VALUE_ENABLE_ADMISSION_CALENDAR_WDW", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "targetEntryPoint", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "url", "createEntryPointsConfig", "", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "createPluginConfig", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "getCookiesByEntryPoint", "Ljava/net/HttpCookie;", "entryPoint", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "getEntryPointDetails", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointDetails;", HybridUtilities.URL_TOKEN_KEY_PRODUCT_TYPE, HybridUtilities.URL_TOKEN_KEY_RESERVATION_ID, HybridUtilities.URL_TOKEN_KEY_ENTITLEMENT_ID, "findEntryPointsConfig", "entryPointId", "entryPointsConfigs", "isCookieInjected", "", "cookieList", "cookieName", "removeDuplicateJwtCookies", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String COMMAND_NAME_BACK_FROM_ADMISSION_CALENDAR = "pacUINavigationPlugin.backButton";

    @NotNull
    public static final String COMMAND_NAME_BACK_TO_PASSPORT = "TNPSpaPlugin.backToMyPassport";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "AvailCalendarNavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_FROM_ADMISSION_CALENDAR = "pacUINavigationPlugin.dismissButton";

    @NotNull
    public static final String COMMAND_NAME_LEGACY_BACK_FROM_ADMISSION_CALENDAR = "PBDSpaPlugin.backFromAdmissionCalendar";

    @NotNull
    private static final String COOKIES_KEY_ENABLE_ADMISSION_CALENDAR_WDW = "enableAdmissionCalendarWDW";

    @NotNull
    private static final String COOKIES_KEY_ENABLE_AP_LEXVAS = "enableApLexvas";

    @NotNull
    private static final String COOKIES_KEY_FEATURE_TOGGLES = "featureToggles";

    @NotNull
    private static final String COOKIES_KEY_RUBIK_BLOCKOUT_DATES = "rubikBlockoutDates";

    @NotNull
    private static final String COOKIES_KEY_RUBIK_RESERVATIONS = "rubikReservations";

    @NotNull
    private static final String COOKIES_VALUE_ENABLE_ADMISSION_CALENDAR_WDW = "%7B%22enableAdmissionCalendarWDW%22%3Atrue%7D";

    @NotNull
    private static final String COOKIES_VALUE_ENABLE_AP_LEXVAS = "%7B%22enableApLexvas%22%3A%22true%22%7D";

    @NotNull
    private static final String COOKIES_VALUE_FEATURE_TOGGLES = "%7B%22cartPlusDisableChatButton%22%3Atrue%7D";

    @NotNull
    private static final String COOKIES_VALUE_RUBIK_BLOCKOUT_DATES = "%7B%22rubikBlockoutDates%22%3A%22true%22%7D";

    @NotNull
    private static final String COOKIES_VALUE_RUBIK_RESERVATIONS = "%7B%22rubikReservations%22%3A%22true%22%7D";

    @NotNull
    public static final String ENTRY_POINT_ADD_RESERVATION = "addReservation";

    @NotNull
    public static final String ENTRY_POINT_ADMISSION_CALENDAR = "admissionCalendar";

    @NotNull
    public static final String ENTRY_POINT_MEP_ACCESS_CALENDAR = "mepAccessCalendar";

    @NotNull
    public static final String ENTRY_POINT_RESERVATION_AVAIL_CALENDAR = "reservationAvailCalendar";

    @NotNull
    public static final String ENTRY_POINT_VIEW_RESERVATION = "viewReservation";

    @NotNull
    private static final String HYBRID_SSO_CONFIG_KEY_INJECTION_URL = "injectionUrl";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_BACK_FROM_ADMISSION_CALENDAR = "backFromAdmissionCalendar";

    @NotNull
    public static final String KEY_NAME_BACK_TO_PASSPORT = "backToMyPassport";

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String PLUGIN_NAME_AVAIL_CALENDAR_NAVIGATION = "AvailCalendarNavigationPlugin";

    @NotNull
    public static final String PLUGIN_NAME_PAC_UI_NAVIGATION = "pacUINavigationPlugin";

    @NotNull
    public static final String PLUGIN_NAME_PBD_SPA_NAVIGATION = "PBDSpaPlugin";

    @NotNull
    public static final String PLUGIN_NAME_TNP_SPA_NAVIGATION = "TNPSpaPlugin";

    @NotNull
    private static final String URL_TOKEN_KEY_ENTITLEMENT_ID = "entitlementId";

    @NotNull
    private static final String URL_TOKEN_KEY_PRODUCT_TYPE = "productTypeId";

    @NotNull
    private static final String URL_TOKEN_KEY_RESERVATION_ID = "reservationId";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final List<EntryPointsConfig> createEntryPointsConfig(String targetEntryPoint, CommerceHybridEnvironment environment, String url) {
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(targetEntryPoint);
        switch (targetEntryPoint.hashCode()) {
            case -1512932127:
                if (targetEntryPoint.equals(ENTRY_POINT_RESERVATION_AVAIL_CALENDAR)) {
                    entryPointsConfig.setStartUrl(url);
                }
                break;
            case -1029765145:
                if (targetEntryPoint.equals(ENTRY_POINT_VIEW_RESERVATION)) {
                    entryPointsConfig.setStartUrl(environment.getHybridReservationViewCancelUrl());
                }
                break;
            case -941919125:
                if (targetEntryPoint.equals(ENTRY_POINT_ADD_RESERVATION)) {
                    entryPointsConfig.setStartUrl(environment.getHybridReservationReserveDaysUrl());
                }
                break;
            case -643080601:
                if (targetEntryPoint.equals(ENTRY_POINT_ADMISSION_CALENDAR)) {
                    if (!y.b(url)) {
                        entryPointsConfig.setStartUrl(url);
                    } else {
                        entryPointsConfig.setStartUrl(environment.getHybridAdmissionCalendarUrl());
                    }
                }
                break;
            case 1170000058:
                if (targetEntryPoint.equals(ENTRY_POINT_MEP_ACCESS_CALENDAR)) {
                    entryPointsConfig.setStartUrl(url);
                }
                break;
        }
        arrayList.add(entryPointsConfig);
        return arrayList;
    }

    private final List<PluginConfig> createPluginConfig(String targetEntryPoint, CommerceHybridEnvironment environment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PluginConfig("AvailCalendarNavigationPlugin", (Map) null));
        arrayList.add(new PluginConfig("pacUINavigationPlugin", (Map) null));
        arrayList.add(new PluginConfig("PBDSpaPlugin", (Map) null));
        arrayList.add(new PluginConfig("TNPSpaPlugin", (Map) null));
        arrayList.add(new PluginConfig(CommerceCalendarHybridUrlManagerPlugin.ID, (Map) null));
        arrayList.add(new PluginConfig("WebViewLifecyclePlugin", (Map) null));
        arrayList.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayList.add(new PluginConfig("CookiePlugin", (Map) null));
        int iHashCode = targetEntryPoint.hashCode();
        if (iHashCode == -1029765145 ? targetEntryPoint.equals(ENTRY_POINT_VIEW_RESERVATION) : !(iHashCode == -941919125 ? !targetEntryPoint.equals(ENTRY_POINT_ADD_RESERVATION) : !(iHashCode == 1170000058 && targetEntryPoint.equals(ENTRY_POINT_MEP_ACCESS_CALENDAR)))) {
            HashMap map = new HashMap();
            if (Intrinsics.areEqual(targetEntryPoint, ENTRY_POINT_VIEW_RESERVATION) || Intrinsics.areEqual(targetEntryPoint, ENTRY_POINT_ADD_RESERVATION)) {
                map.put(HYBRID_SSO_CONFIG_KEY_INJECTION_URL, environment.getHybridReservationInjectionUrl());
            }
            map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
            map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
            arrayList.add(new PluginConfig("SSOPlugin", map));
        }
        return arrayList;
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: nm.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@NotNull String targetEntryPoint, @NotNull CommerceHybridEnvironment environment, @Nullable String url) {
        Intrinsics.checkNotNullParameter(targetEntryPoint, "targetEntryPoint");
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, environment, url));
        hybridWebConfig.setPlugins(createPluginConfig(targetEntryPoint, environment));
        return hybridWebConfig;
    }

    @Nullable
    public final EntryPointsConfig findEntryPointsConfig(@NotNull String entryPointId, @Nullable List<EntryPointsConfig> entryPointsConfigs) {
        Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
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

    @NotNull
    public final List<HttpCookie> getCookiesByEntryPoint(@NotNull String entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        ArrayList arrayList = new ArrayList();
        if (!Intrinsics.areEqual(ENTRY_POINT_MEP_ACCESS_CALENDAR, entryPoint) && !Intrinsics.areEqual(ENTRY_POINT_RESERVATION_AVAIL_CALENDAR, entryPoint)) {
            arrayList.add(new HttpCookie(COOKIES_KEY_RUBIK_BLOCKOUT_DATES, COOKIES_VALUE_RUBIK_BLOCKOUT_DATES));
            arrayList.add(new HttpCookie(COOKIES_KEY_ENABLE_AP_LEXVAS, COOKIES_VALUE_ENABLE_AP_LEXVAS));
            arrayList.add(new HttpCookie(COOKIES_KEY_ENABLE_ADMISSION_CALENDAR_WDW, COOKIES_VALUE_ENABLE_ADMISSION_CALENDAR_WDW));
        }
        if (!Intrinsics.areEqual(entryPoint, ENTRY_POINT_VIEW_RESERVATION) && !Intrinsics.areEqual(entryPoint, ENTRY_POINT_ADD_RESERVATION)) {
            return arrayList;
        }
        arrayList.add(new HttpCookie(COOKIES_KEY_RUBIK_RESERVATIONS, COOKIES_VALUE_RUBIK_RESERVATIONS));
        arrayList.add(new HttpCookie(COOKIES_KEY_FEATURE_TOGGLES, COOKIES_VALUE_FEATURE_TOGGLES));
        return arrayList;
    }

    @NotNull
    public final EntryPointDetails getEntryPointDetails(@NotNull String targetEntryPoint, @Nullable String productTypeId, @Nullable String reservationId, @Nullable String entitlementId) {
        Intrinsics.checkNotNullParameter(targetEntryPoint, "targetEntryPoint");
        EntryPointDetails entryPointDetails = new EntryPointDetails();
        HashMap map = new HashMap();
        int iHashCode = targetEntryPoint.hashCode();
        if (iHashCode != -1029765145) {
            if (iHashCode != -941919125) {
                if (iHashCode == -643080601 && targetEntryPoint.equals(ENTRY_POINT_ADMISSION_CALENDAR)) {
                    map.put(URL_TOKEN_KEY_PRODUCT_TYPE, productTypeId);
                }
            } else if (targetEntryPoint.equals(ENTRY_POINT_ADD_RESERVATION)) {
                map.put(URL_TOKEN_KEY_ENTITLEMENT_ID, entitlementId);
            }
        } else if (targetEntryPoint.equals(ENTRY_POINT_VIEW_RESERVATION)) {
            map.put(URL_TOKEN_KEY_ENTITLEMENT_ID, entitlementId);
            map.put(URL_TOKEN_KEY_RESERVATION_ID, reservationId);
        }
        entryPointDetails.setUrlTokens(map);
        entryPointDetails.setEntryPointId(targetEntryPoint);
        return entryPointDetails;
    }

    public final boolean isCookieInjected(@NotNull List<HttpCookie> cookieList, @Nullable String cookieName) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getName(), cookieName)) {
                return true;
            }
        }
        return false;
    }

    public final void removeDuplicateJwtCookies(@NotNull List<HttpCookie> cookieList) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<java.net.HttpCookie>");
        Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
        while (itAsMutableIterator.hasNext()) {
            HttpCookie httpCookie = (HttpCookie) itAsMutableIterator.next();
            if (Intrinsics.areEqual(httpCookie.getName(), CommerceHybridConstants.JWT_COOKIE_NAME) || Intrinsics.areEqual(httpCookie.getName(), CommerceHybridConstants.TIMEOUT_COOKIE_NAME)) {
                itAsMutableIterator.remove();
            }
        }
    }
}
