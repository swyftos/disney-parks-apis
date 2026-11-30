package com.onetrust.otpublishers.headless.gpp;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g {
    public static final Pattern a = Pattern.compile("^[0-1]*$", 2);

    public static String a(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            if ((i & 1) == 1) {
                sb.insert(0, "1");
            } else {
                sb.insert(0, "0");
            }
            i >>= 1;
        }
        while (sb.length() < i2) {
            sb.insert(0, "0");
        }
        return sb.toString();
    }
}
