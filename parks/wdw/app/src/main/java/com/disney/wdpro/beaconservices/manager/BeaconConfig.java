package com.disney.wdpro.beaconservices.manager;

/* JADX INFO: loaded from: classes34.dex */
public interface BeaconConfig {

    public interface Listener {
        void onHandleConfig(Object obj);
    }

    Object getConfig(String str);

    void loadFrom(String str);

    Listener registerListener(String str, Listener listener);

    Listener unregisterListener(String str);
}
