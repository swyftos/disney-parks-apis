package com.newrelic.agent.android;

/* JADX INFO: loaded from: classes6.dex */
final class NewRelicConfig {
    static final String BUILD_ID = "56ab9345-f878-4cd4-9b37-081cc9031064";
    static final String MAP_PROVIDER = "r8";
    static final String METRICS = "[agent:7.6.9, agp:8.11.1, gradle:8.13, java:17.0.9, kotlin:2.0.21, configCacheEnabled:false, variants:[debug:[minSdk:30, targetSdk:35], release:[minSdk:30, targetSdk:35], debugProguard:[minSdk:30, targetSdk:35], lab:[minSdk:30, targetSdk:35]]]";
    static final Boolean OBFUSCATED = Boolean.TRUE;
    static final String VERSION = "7.6.9";

    NewRelicConfig() {
    }

    public static String getBuildId() {
        return BUILD_ID;
    }
}
