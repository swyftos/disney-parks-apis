package com.onetrust.otpublishers.headless.Internal;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static boolean a(String str) {
        return Boolean.parseBoolean(str);
    }

    public static boolean b(String str) {
        if (d.d(str)) {
            return false;
        }
        return "true".equalsIgnoreCase(str);
    }
}
