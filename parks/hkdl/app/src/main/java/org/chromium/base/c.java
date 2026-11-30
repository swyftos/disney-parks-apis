package org.chromium.base;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c {
    public static int a(Context context, String str, int i, int i2) {
        try {
            return context.checkPermission(str, i, i2);
        } catch (RuntimeException unused) {
            return -1;
        }
    }
}
