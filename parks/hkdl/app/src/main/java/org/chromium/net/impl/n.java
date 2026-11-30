package org.chromium.net.impl;

import android.os.SystemProperties;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class n {
    private static Map<String, String> a;

    public static String a(String str, String str2) {
        Map<String, String> map = a;
        if (map == null) {
            return SystemProperties.get(str, str2);
        }
        String str3 = map.get(str);
        return str3 != null ? str3 : str2;
    }
}
