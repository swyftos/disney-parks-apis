package com.disney.wdpro.park.analytics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkAppsAnalyticsListener_Factory implements Factory {
    private static final ParkAppsAnalyticsListener_Factory INSTANCE = new ParkAppsAnalyticsListener_Factory();

    public static ParkAppsAnalyticsListener_Factory create() {
        return INSTANCE;
    }

    public static ParkAppsAnalyticsListener newParkAppsAnalyticsListener() {
        return new ParkAppsAnalyticsListener();
    }

    public static ParkAppsAnalyticsListener provideInstance() {
        return new ParkAppsAnalyticsListener();
    }

    @Override // javax.inject.Provider
    public ParkAppsAnalyticsListener get() {
        return provideInstance();
    }
}
