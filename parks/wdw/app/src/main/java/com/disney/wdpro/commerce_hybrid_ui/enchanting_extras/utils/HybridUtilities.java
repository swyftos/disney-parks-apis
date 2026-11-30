package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJz\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005J\"\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!Jn\u0010,\u001a\b\u0012\u0004\u0012\u00020-0#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0016\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0#2\u0006\u0010 \u001a\u00020!J \u00100\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u00010\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020-0#J\u001c\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u0002060#2\u0006\u00107\u001a\u00020\u0005J\u0014\u00108\u001a\u00020\u00192\f\u00105\u001a\b\u0012\u0004\u0012\u00020609R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/utils/HybridUtilities;", "", "<init>", "()V", "SASPA_PLUGIN", "", "SSO_PLUGIN", "EEC_NAVIGATION_PLUGIN", "EEC_DETAIL_PLUGIN", "EEC_WEB_VIEW_LIFECYCLE_PLUGIN", "KEY_NAME_DETAIL_PAGE_BACK_BUTTON", "COMMAND_NAME_DETAIL_PAGE_BACK_BUTTON", "KEY_NAME_DISMISS_BUTTON", "COMMAND_NAME_DISMISS_BUTTON", "KEY_NAME_DETAIL", "REFERRER_DETAIL", "LOADER_NATIVE", "NAVIGATION_ACTION_CLOSE", "EEC_AGE_GROUP", "EEC_QUANTITIES", "EEC_START_DATE", "EEC_END_DATE", "EEC_TIME", "EEC_DEEPLINK", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "targetEntryPoint", "urlFriendlyId", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "plugins", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "presentationType", "ageGroups", "quantities", UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER, "endDate", "time", "deeplink", "createEntryPointsConfig", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "ageGroup", "createPluginConfig", "findEntryPointsConfig", "entryPointId", "entryPointsConfigs", "isCookieInjected", "", "cookieList", "Ljava/net/HttpCookie;", "cookieName", "removeDuplicateJwtCookies", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String COMMAND_NAME_DETAIL_PAGE_BACK_BUTTON = "EECNavigationPlugin.detailPageBackButton";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "EECNavigationPlugin.dismissButton";

    @NotNull
    public static final String EEC_AGE_GROUP = "&ageGroups=%s";

    @NotNull
    public static final String EEC_DEEPLINK = "&deeplink=%s";

    @NotNull
    public static final String EEC_DETAIL_PLUGIN = "EECDetailPlugin";

    @NotNull
    public static final String EEC_END_DATE = "&endDate=%s";

    @NotNull
    public static final String EEC_NAVIGATION_PLUGIN = "EECNavigationPlugin";

    @NotNull
    public static final String EEC_QUANTITIES = "&quantities=%s";

    @NotNull
    public static final String EEC_START_DATE = "&startDate=%s";

    @NotNull
    public static final String EEC_TIME = "&time=%s";

    @NotNull
    public static final String EEC_WEB_VIEW_LIFECYCLE_PLUGIN = "EECWebViewLifecyclePlugin";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_DETAIL = "detail";

    @NotNull
    public static final String KEY_NAME_DETAIL_PAGE_BACK_BUTTON = "detailPageBackButton";

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";

    @NotNull
    public static final String LOADER_NATIVE = "?loader=native";

    @NotNull
    public static final String NAVIGATION_ACTION_CLOSE = "&navigationAction=close";

    @NotNull
    public static final String REFERRER_DETAIL = "&referrer=detail";

    @NotNull
    public static final String SASPA_PLUGIN = "SASpaPlugin";

    @NotNull
    public static final String SSO_PLUGIN = "SSOPlugin";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: pm.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final List<EntryPointsConfig> createEntryPointsConfig(@Nullable String targetEntryPoint, @Nullable String urlFriendlyId, @NotNull CommerceHybridEnvironment environment, @Nullable String presentationType, @Nullable String ageGroup, @Nullable String quantities, @Nullable String startDate, @Nullable String endDate, @Nullable String time, @Nullable String deeplink) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        if (targetEntryPoint != null) {
            int iHashCode = targetEntryPoint.hashCode();
            if (iHashCode != 408208100) {
                if (iHashCode != 1193679880) {
                    if (iHashCode == 1829483609 && targetEntryPoint.equals(EnchantingExtrasConstants.PROFILE_PAGE_ENTRYPOINT)) {
                        entryPointsConfig.setStartUrl(environment.getProfilePageUrl());
                    }
                } else if (targetEntryPoint.equals(EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT) && !y.b(urlFriendlyId)) {
                    StringBuilder sb = new StringBuilder(environment.getConfigPageUrl());
                    sb.append(urlFriendlyId);
                    sb.append("/");
                    sb.append("?loader=native");
                    String str6 = "";
                    if (ageGroup != null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        str = String.format(EEC_AGE_GROUP, Arrays.copyOf(new Object[]{ageGroup}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    if (quantities != null) {
                        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                        str2 = String.format(EEC_QUANTITIES, Arrays.copyOf(new Object[]{quantities}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    } else {
                        str2 = "";
                    }
                    sb.append(str2);
                    if (startDate != null) {
                        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                        str3 = String.format(EEC_START_DATE, Arrays.copyOf(new Object[]{startDate}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    } else {
                        str3 = "";
                    }
                    sb.append(str3);
                    if (endDate != null) {
                        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                        str4 = String.format(EEC_END_DATE, Arrays.copyOf(new Object[]{endDate}, 1));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    } else {
                        str4 = "";
                    }
                    sb.append(str4);
                    if (time != null) {
                        StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                        str5 = String.format(EEC_TIME, Arrays.copyOf(new Object[]{time}, 1));
                        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    } else {
                        str5 = "";
                    }
                    sb.append(str5);
                    if (deeplink != null) {
                        StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                        str6 = String.format(EEC_DEEPLINK, Arrays.copyOf(new Object[]{deeplink}, 1));
                        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    }
                    sb.append(str6);
                    sb.append(REFERRER_DETAIL);
                    if (presentationType != null && Intrinsics.areEqual(EnchantingExtrasConstants.FOUNDATION_PRESENTATION, presentationType)) {
                        sb.append(NAVIGATION_ACTION_CLOSE);
                    }
                    entryPointsConfig.setStartUrl(sb.toString());
                }
            } else if (targetEntryPoint.equals(EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT)) {
                entryPointsConfig.setStartUrl(environment.getListPageUrl() + "?loader=native");
            }
        }
        if (!y.b(entryPointsConfig.getStartUrl())) {
            entryPointsConfig.setId(targetEntryPoint);
            arrayList.add(entryPointsConfig);
        }
        return arrayList;
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @Nullable String urlFriendlyId, @NotNull CommerceHybridEnvironment environment, @Nullable List<? extends PluginConfig> plugins, @Nullable String presentationType, @Nullable String ageGroups, @Nullable String quantities, @Nullable String startDate, @Nullable String endDate, @Nullable String time, @Nullable String deeplink) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, urlFriendlyId, environment, presentationType, ageGroups, quantities, startDate, endDate, time, deeplink));
        hybridWebConfig.setPlugins(plugins);
        return hybridWebConfig;
    }

    @NotNull
    public final List<PluginConfig> createPluginConfig(@NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        arrayListI.add(new PluginConfig("SASpaPlugin", (Map) null));
        arrayListI.add(new PluginConfig("EECNavigationPlugin", (Map) null));
        arrayListI.add(new PluginConfig("EECDetailPlugin", (Map) null));
        arrayListI.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayListI.add(new PluginConfig("EECWebViewLifecyclePlugin", (Map) null));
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

    public final boolean isCookieInjected(@NotNull List<HttpCookie> cookieList, @NotNull String cookieName) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Intrinsics.checkNotNullParameter(cookieName, "cookieName");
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
        while (it.hasNext()) {
            HttpCookie next = it.next();
            if (Intrinsics.areEqual(next.getName(), CommerceHybridConstants.JWT_COOKIE_NAME) || Intrinsics.areEqual(next.getName(), CommerceHybridConstants.TIMEOUT_COOKIE_NAME)) {
                it.remove();
            }
        }
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @Nullable String urlFriendlyId, @NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, urlFriendlyId, environment, null, null, null, null, null, null, null));
        hybridWebConfig.setPlugins(createPluginConfig(environment));
        return hybridWebConfig;
    }
}
