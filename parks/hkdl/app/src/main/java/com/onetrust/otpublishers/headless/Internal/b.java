package com.onetrust.otpublishers.headless.Internal;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b {
    public static boolean a(String str) {
        return Boolean.parseBoolean(str);
    }

    public static boolean b(String str) {
        if (d.v(str)) {
            return false;
        }
        return "true".equalsIgnoreCase(str);
    }
}
