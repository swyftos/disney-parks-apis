package com.onetrust.otpublishers.headless.gpp;

import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import java.util.HashMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f {
    public static String a(HashMap map, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (map.containsKey(str)) {
                sb.append((String) map.get(str));
            } else {
                C0154d.a("encodeToBitString: field not found ", 6, str, "GPPHeader");
            }
        }
        return sb.toString();
    }
}
