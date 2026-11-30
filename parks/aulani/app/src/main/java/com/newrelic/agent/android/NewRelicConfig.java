package com.newrelic.agent.android;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
final class NewRelicConfig {
    static final String BUILD_ID = "dffc4dbb-1fcf-4931-93ec-6c2d3519adb3";
    static final String MAP_PROVIDER = "r8";
    static final String METRICS = "[agent:7.3.1, agp:8.12.2, gradle:8.14.3, java:17.0.18, kotlin:2.0.21, configCacheEnabled:false, variants:[debug:[minSdk:31, targetSdk:36], release:[minSdk:31, targetSdk:36], profile:[minSdk:31, targetSdk:36]]]";
    static final Boolean OBFUSCATED = false;
    static final String VERSION = "7.3.1";

    NewRelicConfig() {
    }

    public static String getBuildId() {
        return BUILD_ID;
    }
}
