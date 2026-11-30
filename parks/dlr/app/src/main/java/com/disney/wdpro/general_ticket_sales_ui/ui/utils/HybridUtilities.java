package com.disney.wdpro.general_ticket_sales_ui.ui.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.general_ticket_sales_ui.ui.utils.HybridUtilities;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class HybridUtilities {
    public static final String COMMAND_NAME_DISMISS_BUTTON = "AvailCalendarNavigationPlugin.dismissButton";
    public static final String ENTRY_POINT_RESERVATION_AVAIL_CALENDAR = "reservationAvailCalendar";
    public static final String KEY_NAME_DISMISS_BUTTON = "dismissButton";
    public static final String PLUGIN_NAME_AVAIL_CALENDAR_NAVIGATION = "AvailCalendarNavigationPlugin";

    private HybridUtilities() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static /* synthetic */ void a(Boolean bool) {
    }

    public static void clearCookies(CookieManager cookieManager) {
        cookieManager.removeAllCookies(new ValueCallback() { // from class: sq.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                HybridUtilities.a((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    private static List<EntryPointsConfig> createEntryPointsConfig(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(str);
        if (ENTRY_POINT_RESERVATION_AVAIL_CALENDAR.equals(str)) {
            entryPointsConfig.setStartUrl(str2);
        }
        arrayList.add(entryPointsConfig);
        return arrayList;
    }

    public static HybridWebConfig createHybridWebConfig(String str, String str2) {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setEntryPoints(createEntryPointsConfig(str, str2));
        hybridWebConfig.setPlugins(createPluginConfig());
        return hybridWebConfig;
    }

    private static List<PluginConfig> createPluginConfig() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PluginConfig("AnalyticsPlugin", (Map) null));
        arrayList.add(new PluginConfig("CookiePlugin", (Map) null));
        arrayList.add(new PluginConfig("AvailCalendarNavigationPlugin", (Map) null));
        return arrayList;
    }
}
