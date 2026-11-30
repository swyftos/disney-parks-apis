package com.disney.wdpro.commerce_hybrid_ui.park_reservations.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eJ,\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0010J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/utils/HybridUtilities;", "", "<init>", "()V", "PLUGIN_NAME_PARK_RESERVATIONS_NAVIGATION", "", "COMMAND_NAME_DISMISS_BUTTON", "KEY_NAME_DISMISS_BUTTON", "ENTRY_POINT_PARK_RESERVATIONS", "createHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "targetEntryPoint", "id", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "createEntryPointsConfig", "", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "createPluginConfig", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "clearCookies", "", "cookieManager", "Landroid/webkit/CookieManager;", "removeDuplicateJwtCookies", "cookieList", "Ljava/net/HttpCookie;", "findEntryPointsConfig", "entryPointId", "entryPointsConfigs", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridUtilities {

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "comHeaderPlugin.back";

    @NotNull
    public static final String ENTRY_POINT_PARK_RESERVATIONS = "parkReservations";

    @NotNull
    public static final HybridUtilities INSTANCE = new HybridUtilities();

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "back";

    @NotNull
    public static final String PLUGIN_NAME_PARK_RESERVATIONS_NAVIGATION = "comHeaderPlugin";

    private HybridUtilities() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCookies$lambda$0(Boolean bool) {
    }

    private final List<EntryPointsConfig> createEntryPointsConfig(String targetEntryPoint, String id, CommerceHybridEnvironment environment) {
        String str;
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(targetEntryPoint);
        if (Intrinsics.areEqual(ENTRY_POINT_PARK_RESERVATIONS, targetEntryPoint)) {
            String cmeParkReservationsHybridUrl = environment.getCmeParkReservationsHybridUrl();
            if (id == null || id.length() == 0) {
                str = "";
            } else {
                str = id + "/";
            }
            entryPointsConfig.setStartUrl(cmeParkReservationsHybridUrl + str);
        }
        arrayList.add(entryPointsConfig);
        return arrayList;
    }

    private final List<PluginConfig> createPluginConfig(CommerceHybridEnvironment environment) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayList.add(new PluginConfig("CookiePlugin", (Map) null));
        arrayList.add(new PluginConfig("comHeaderPlugin", (Map) null));
        arrayList.add(new PluginConfig(ParkReservationsUrlManagerPlugin.ID, (Map) null));
        HashMap map = new HashMap();
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_LOGIN_URL_REG_EX, environment.getHybridLoginUrlRegEx());
        map.put(CommerceHybridConstants.HYBRID_SSO_CONFIG_KEY_RETURN_URL, CommerceHybridConstants.RETURN_URL);
        arrayList.add(new PluginConfig("SSOPlugin", map));
        return arrayList;
    }

    public final void clearCookies(@NotNull CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: qm.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.clearCookies$lambda$0((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    @NotNull
    public final HybridWebConfig createHybridWebConfig(@Nullable String targetEntryPoint, @Nullable String id, @NotNull CommerceHybridEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(targetEntryPoint, id, environment));
        hybridWebConfig.setPlugins(createPluginConfig(environment));
        return hybridWebConfig;
    }

    @Nullable
    public final EntryPointsConfig findEntryPointsConfig(@Nullable String entryPointId, @Nullable List<EntryPointsConfig> entryPointsConfigs) {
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
