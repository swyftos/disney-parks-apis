package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ConnectivityMonitorFactory {
    ConnectivityMonitor build(Context context, ConnectivityMonitor.ConnectivityListener connectivityListener);
}
