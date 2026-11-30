package org.chromium.base;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class b {
    public static int a(Context context, String str, int i, int i2) {
        try {
            return context.checkPermission(str, i, i2);
        } catch (RuntimeException unused) {
            return -1;
        }
    }
}
