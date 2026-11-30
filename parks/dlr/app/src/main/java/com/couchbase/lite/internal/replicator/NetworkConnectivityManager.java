package com.couchbase.lite.internal.replicator;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface NetworkConnectivityManager {

    @FunctionalInterface
    public interface Observer {
        void onConnectivityChanged(boolean z);
    }

    boolean isConnected();

    void registerObserver(Observer observer);

    void unregisterObserver(Observer observer);
}
