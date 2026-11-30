package com.wdpr.ee.ra.rahybrid.plugin;

import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.camera.CameraPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.header.HTTPHeaderPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class RAPluginFactory {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static List<Plugin> makePlugins(List<PluginConfig> list) {
        Object obj;
        PluginConfig pluginConfig = new PluginConfig(CookiePlugin.ID, null);
        PluginConfig pluginConfig2 = new PluginConfig(WebViewLifecyclePlugin.ID, null);
        PluginConfig pluginConfig3 = new PluginConfig(PageEventsPlugin.ID, null);
        PluginConfig pluginConfig4 = new PluginConfig("AnalyticsPlugin", null);
        PluginConfig pluginConfig5 = new PluginConfig(PrintPlugin.ID, null);
        PluginConfig pluginConfig6 = new PluginConfig(HTTPHeaderPlugin.ID, null);
        PluginConfig pluginConfig7 = new PluginConfig(GeoLocationPermissionPlugin.ID, null);
        Object obj2 = PageEventsPlugin.ID;
        List listAsList = Arrays.asList(pluginConfig, pluginConfig2, pluginConfig3, pluginConfig4, pluginConfig5, pluginConfig6, pluginConfig7, new PluginConfig(CameraPermissionPlugin.ID, null));
        ArrayList<PluginConfig> arrayList = new ArrayList();
        arrayList.addAll(listAsList);
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        for (PluginConfig pluginConfig8 : arrayList) {
            String id = pluginConfig8.getId();
            id.getClass();
            byte b = -1;
            switch (id.hashCode()) {
                case -1612469300:
                    obj = obj2;
                    if (id.equals(AccessControlPlugin.ID)) {
                        b = 0;
                    }
                    break;
                case -1578488318:
                    obj = obj2;
                    if (id.equals("SSOPlugin")) {
                        b = 1;
                    }
                    break;
                case -1300962821:
                    obj = obj2;
                    if (id.equals(obj)) {
                        b = 2;
                    }
                    break;
                case -987108860:
                    if (id.equals(WebViewLifecyclePlugin.ID)) {
                        b = 3;
                    }
                    obj = obj2;
                    break;
                case -670952633:
                    if (id.equals(CameraPermissionPlugin.ID)) {
                        b = 4;
                    }
                    obj = obj2;
                    break;
                case -600280519:
                    if (id.equals("AnalyticsPlugin")) {
                        b = 5;
                    }
                    obj = obj2;
                    break;
                case -321053688:
                    if (id.equals(GeoLocationPermissionPlugin.ID)) {
                        b = 6;
                    }
                    obj = obj2;
                    break;
                case 243738824:
                    if (id.equals(HTTPHeaderPlugin.ID)) {
                        b = 7;
                    }
                    obj = obj2;
                    break;
                case 1241399328:
                    if (id.equals(PrintPlugin.ID)) {
                        b = 8;
                    }
                    obj = obj2;
                    break;
                case 2146918103:
                    if (id.equals(CookiePlugin.ID)) {
                        b = 9;
                    }
                    obj = obj2;
                    break;
                default:
                    obj = obj2;
                    break;
            }
            switch (b) {
                case 0:
                    arrayList2.add(new AccessControlPlugin(pluginConfig8));
                    break;
                case 1:
                    arrayList2.add(new SSOPlugin(pluginConfig8));
                    break;
                case 2:
                    arrayList2.add(new PageEventsPlugin(pluginConfig8));
                    break;
                case 3:
                    arrayList2.add(new WebViewLifecyclePlugin(pluginConfig8));
                    break;
                case 4:
                    arrayList2.add(new CameraPermissionPlugin(pluginConfig8));
                    break;
                case 5:
                    arrayList2.add(new WebAnalyticsPlugin(pluginConfig8));
                    break;
                case 6:
                    arrayList2.add(new GeoLocationPermissionPlugin(pluginConfig8));
                    break;
                case 7:
                    arrayList2.add(new HTTPHeaderPlugin(pluginConfig8, null));
                    break;
                case 8:
                    arrayList2.add(new PrintPlugin(pluginConfig8));
                    break;
                case 9:
                    arrayList2.add(new CookiePlugin(pluginConfig8, null));
                    break;
            }
            obj2 = obj;
        }
        return arrayList2;
    }
}
