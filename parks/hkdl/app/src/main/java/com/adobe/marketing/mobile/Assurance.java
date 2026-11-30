package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.assurance.internal.AssuranceExtension;
import ed.t;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Assurance {
    public static final Class<? extends Extension> a = AssuranceExtension.class;

    public static String a() {
        return "3.0.7";
    }

    public static void b(String str) {
        if (str == null || !str.contains("adb_validation_sessionid")) {
            t.f("Assurance", "Assurance", String.format("Not a valid Assurance deeplink, Ignorning start session API call. URL : %s", str), new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("startSessionURL", str);
        MobileCore.d(new Event.Builder("Assurance Start Session", "com.adobe.eventType.assurance", "com.adobe.eventSource.requestContent").d(map).a());
    }
}
