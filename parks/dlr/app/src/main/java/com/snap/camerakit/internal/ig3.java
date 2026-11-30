package com.snap.camerakit.internal;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ig3 {
    public final synchronized wq3 a(String str) {
        wq3 wq3Var;
        String strConcat;
        try {
            vc0.j(str, "javaName");
            LinkedHashMap linkedHashMap = wq3.d;
            wq3Var = (wq3) linkedHashMap.get(str);
            if (wq3Var == null) {
                if (rn.r(str, "TLS_", false)) {
                    String strSubstring = str.substring(4);
                    vc0.i(strSubstring, "this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (rn.r(str, "SSL_", false)) {
                    String strSubstring2 = str.substring(4);
                    vc0.i(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = str;
                }
                wq3Var = (wq3) linkedHashMap.get(strConcat);
                if (wq3Var == null) {
                    wq3Var = new wq3(str);
                }
                linkedHashMap.put(str, wq3Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return wq3Var;
    }
}
