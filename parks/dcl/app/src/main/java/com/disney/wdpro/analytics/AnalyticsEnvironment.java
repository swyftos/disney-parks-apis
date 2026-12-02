package com.disney.wdpro.analytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface AnalyticsEnvironment {
    String getAppName();

    String getBuildVersion();

    String getSwid();

    String getUniqueAppId();

    String getVersionName();

    default boolean isRelease() {
        return true;
    }
}
