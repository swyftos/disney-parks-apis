package com.bumptech.glide.manager;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ConnectivityMonitor extends LifecycleListener {

    public interface ConnectivityListener {
        void onConnectivityChanged(boolean z);
    }
}
