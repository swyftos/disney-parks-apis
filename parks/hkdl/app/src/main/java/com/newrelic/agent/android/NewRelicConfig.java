package com.newrelic.agent.android;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
final class NewRelicConfig {
    static final String BUILD_ID = "768b6d60-02ee-45d6-a842-19a6f8127982";
    static final String MAP_PROVIDER = "r8";
    static final String METRICS = "[agent:7.7.0, agp:8.13.2, gradle:8.14.3, java:17.0.9, kotlin:2.0.21, configCacheEnabled:false, variants:[debug:[minSdk:29, targetSdk:37], release:[minSdk:29, targetSdk:37], dev:[minSdk:29, targetSdk:37], gqe:[minSdk:29, targetSdk:37], automation:[minSdk:29, targetSdk:37], debugAutomation:[minSdk:29, targetSdk:37]]]";
    static final Boolean OBFUSCATED = Boolean.TRUE;
    static final String VERSION = "7.7.0";

    NewRelicConfig() {
    }

    public static String getBuildId() {
        return BUILD_ID;
    }
}
