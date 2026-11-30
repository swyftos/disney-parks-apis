package com.adobe.marketing.mobile;

import com.apptentive.android.sdk.Version;
import java.util.HashMap;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class ImplementationDetails {
    ImplementationDetails() {
    }

    static Map<String, Object> a(Map<String, Object> map) {
        String str;
        if (td.h.a(map)) {
            return null;
        }
        String strB = b(map);
        String strC = c(d(map));
        HashMap map2 = new HashMap();
        map2.put("environment", "app");
        map2.put(Version.TYPE, strB + "+3.0.2");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://ns.adobe.com/experience/mobilesdk/android");
        if (m.a(strC)) {
            str = "";
        } else {
            str = "/" + strC;
        }
        sb2.append(str);
        map2.put("name", sb2.toString());
        return new HashMap<String, Object>(map2) { // from class: com.adobe.marketing.mobile.ImplementationDetails.1
            final /* synthetic */ Map a;

            {
                this.a = map2;
                put("implementationDetails", map2);
            }
        };
    }

    private static String b(Map<String, Object> map) {
        if (map == null) {
            return "unknown";
        }
        String strQ = td.b.q(map, Version.TYPE, null);
        return m.a(strQ) ? "unknown" : strQ;
    }

    private static String c(String str) {
        if (WrapperType.NONE.getWrapperTag().equals(str)) {
            return "";
        }
        WrapperType wrapperTypeFromString = WrapperType.fromString(str);
        if (wrapperTypeFromString == WrapperType.CORDOVA) {
            return "cordova";
        }
        if (wrapperTypeFromString == WrapperType.FLUTTER) {
            return "flutter";
        }
        if (wrapperTypeFromString == WrapperType.REACT_NATIVE) {
            return "reactnative";
        }
        if (wrapperTypeFromString == WrapperType.UNITY) {
            return "unity";
        }
        return wrapperTypeFromString == WrapperType.XAMARIN ? "xamarin" : "unknown";
    }

    private static String d(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return !map.containsKey("wrapper") ? WrapperType.NONE.getWrapperTag() : td.b.q(td.b.v(Object.class, map, "wrapper", null), "type", null);
    }
}
