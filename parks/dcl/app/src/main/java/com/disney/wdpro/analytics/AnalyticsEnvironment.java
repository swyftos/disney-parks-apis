package com.disney.wdpro.analytics;

/* JADX INFO: loaded from: classes3.dex */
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
