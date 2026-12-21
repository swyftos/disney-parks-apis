package com.wdpr.ee.ra.rahybrid.util;

import com.wdpr.ee.ra.rahybrid.plugin.capabilities.CookieInjectable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.HTTPHeaderInjectable;
import com.wdpr.ee.ra.rahybrid.pluginStore.PluginStore;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CookiesAndHeadersUtil {
    private static final String TAG = "CookiesAndHeadersUtil";

    public static List<HttpCookie> gatherCookies(PluginStore pluginStore) {
        List<HttpCookie> cookies;
        ArrayList arrayList = new ArrayList();
        for (Object obj : pluginStore.getPlugins()) {
            if ((obj instanceof CookieInjectable) && (cookies = ((CookieInjectable) obj).getCookies()) != null && cookies.size() > 0) {
                for (HttpCookie httpCookie : cookies) {
                    if (httpCookie != null && !arrayList.contains(httpCookie)) {
                        arrayList.add(httpCookie);
                    }
                }
            }
        }
        return arrayList;
    }

    public static Map<String, String> gatherHTTPHeaders(PluginStore pluginStore) {
        Map<String, String> hTTPHeaders;
        HashMap map = new HashMap();
        for (Object obj : pluginStore.getPlugins()) {
            if ((obj instanceof HTTPHeaderInjectable) && (hTTPHeaders = ((HTTPHeaderInjectable) obj).getHTTPHeaders()) != null && hTTPHeaders.size() > 0) {
                map.putAll(hTTPHeaders);
            }
        }
        return map;
    }

    public static String buildCookieString(HttpCookie httpCookie) {
        String str = httpCookie.getName() + "=" + httpCookie.getValue() + "; path=" + httpCookie.getPath() + "; domain=" + httpCookie.getDomain();
        if (!httpCookie.getSecure()) {
            return str;
        }
        return str + "; secure";
    }

    public static List<Cookie> convertHTTPCookieToOKHTTPCookie(HttpUrl httpUrl, List<HttpCookie> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<HttpCookie> it = list.iterator();
        while (it.hasNext()) {
            String strBuildCookieString = buildCookieString(it.next());
            Cookie cookie = Cookie.parse(httpUrl, strBuildCookieString);
            if (cookie != null) {
                arrayList.add(cookie);
            } else {
                RAHybridLog.w(TAG, String.format("convertHTTPCookieToOKHTTPCookie(): Error parsing %s to new okHttpCookie", strBuildCookieString));
            }
        }
        return arrayList;
    }
}
