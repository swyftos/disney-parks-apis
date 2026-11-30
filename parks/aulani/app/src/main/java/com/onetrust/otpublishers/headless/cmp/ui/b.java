package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Color;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static final int a(int i) {
        if (i != -1) {
            return (i == 0 || i == 1) ? 0 : 8;
        }
        return 8;
    }

    public static final int a(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            if (str.length() <= 0) {
                str = null;
            }
            return str != null ? Color.parseColor(str) : i;
        } catch (IllegalArgumentException unused) {
            return i;
        }
    }
}
