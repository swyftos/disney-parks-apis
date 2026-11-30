package com.adobe.marketing.mobile.identity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
final class o {
    static ArrayList<Integer> a = new ArrayList<>(Arrays.asList(408, 504, 503));

    static Map<String, String> a(boolean z) {
        return b(z, null);
    }

    static Map<String, String> b(boolean z, String str) {
        HashMap map = new HashMap();
        if (!z) {
            map.put("connection", "close");
        }
        if (td.m.a(str)) {
            str = "application/x-www-form-urlencoded";
        }
        map.put("Content-Type", str);
        return map;
    }
}
