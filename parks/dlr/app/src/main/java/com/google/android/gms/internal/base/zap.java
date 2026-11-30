package com.google.android.gms.internal.base;

import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class zap {
    public static final int zaa;

    static {
        zaa = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
