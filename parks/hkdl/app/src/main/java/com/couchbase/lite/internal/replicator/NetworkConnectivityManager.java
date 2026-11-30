package com.couchbase.lite.internal.replicator;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public interface NetworkConnectivityManager {

    @FunctionalInterface
    public interface Observer {
        void onConnectivityChanged(boolean z);
    }

    boolean isConnected();

    void registerObserver(Observer observer);

    void unregisterObserver(Observer observer);
}
