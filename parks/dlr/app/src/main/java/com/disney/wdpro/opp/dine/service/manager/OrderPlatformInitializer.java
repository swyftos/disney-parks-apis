package com.disney.wdpro.opp.dine.service.manager;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface OrderPlatformInitializer {

    public interface InitializationListener {
        void onPlatformInitializationFailed(int i);

        void onPlatformInitialized();
    }

    Void initializeSDK(InitializationListener initializationListener);

    void preWarm();

    void registerForBusEvent();

    void unregisterForBusEvent();
}
