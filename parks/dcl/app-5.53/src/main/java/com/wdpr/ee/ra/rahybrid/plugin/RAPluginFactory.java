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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RAPluginFactory {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static List<Plugin> makePlugins(List<PluginConfig> list) {
        Object obj;
        Object obj2 = "PageEventsPlugin";
        List listAsList = Arrays.asList(new PluginConfig("CookiePlugin", null), new PluginConfig("WebViewLifecyclePlugin", null), new PluginConfig("PageEventsPlugin", null), new PluginConfig("AnalyticsPlugin", null), new PluginConfig("PrintPlugin", null), new PluginConfig("HTTPHeaderPlugin", null), new PluginConfig("GeoLocationPermissionPlugin", null), new PluginConfig("CameraPermissionPlugin", null));
        ArrayList<PluginConfig> arrayList = new ArrayList();
        arrayList.addAll(listAsList);
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        for (PluginConfig pluginConfig : arrayList) {
            String id = pluginConfig.getId();
            id.getClass();
            byte b = -1;
            switch (id.hashCode()) {
                case -1612469300:
                    obj = obj2;
                    if (id.equals("AccessControlPlugin")) {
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
                    if (id.equals("WebViewLifecyclePlugin")) {
                        b = 3;
                    }
                    obj = obj2;
                    break;
                case -670952633:
                    if (id.equals("CameraPermissionPlugin")) {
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
                    if (id.equals("GeoLocationPermissionPlugin")) {
                        b = 6;
                    }
                    obj = obj2;
                    break;
                case 243738824:
                    if (id.equals("HTTPHeaderPlugin")) {
                        b = 7;
                    }
                    obj = obj2;
                    break;
                case 1241399328:
                    if (id.equals("PrintPlugin")) {
                        b = 8;
                    }
                    obj = obj2;
                    break;
                case 2146918103:
                    if (id.equals("CookiePlugin")) {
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
                    arrayList2.add(new AccessControlPlugin(pluginConfig));
                    break;
                case 1:
                    arrayList2.add(new SSOPlugin(pluginConfig));
                    break;
                case 2:
                    arrayList2.add(new PageEventsPlugin(pluginConfig));
                    break;
                case 3:
                    arrayList2.add(new WebViewLifecyclePlugin(pluginConfig));
                    break;
                case 4:
                    arrayList2.add(new CameraPermissionPlugin(pluginConfig));
                    break;
                case 5:
                    arrayList2.add(new WebAnalyticsPlugin(pluginConfig));
                    break;
                case 6:
                    arrayList2.add(new GeoLocationPermissionPlugin(pluginConfig));
                    break;
                case 7:
                    arrayList2.add(new HTTPHeaderPlugin(pluginConfig, null));
                    break;
                case 8:
                    arrayList2.add(new PrintPlugin(pluginConfig));
                    break;
                case 9:
                    arrayList2.add(new CookiePlugin(pluginConfig, null));
                    break;
            }
            obj2 = obj;
        }
        return arrayList2;
    }
}
