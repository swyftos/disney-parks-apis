package com.newrelic.agent.android;

/* JADX INFO: loaded from: classes4.dex */
final class NewRelicConfig {
    static final String BUILD_ID = "2e58dbf3-81aa-4490-b819-10b1521fa78d";
    static final String MAP_PROVIDER = "r8";
    static final String METRICS = "[agent:7.7.0, agp:8.13.2, gradle:8.14.3, java:17.0.9, kotlin:2.0.21, configCacheEnabled:false, variants:[debug:[minSdk:29, targetSdk:37], release:[minSdk:29, targetSdk:37], dev:[minSdk:29, targetSdk:37], gqe:[minSdk:29, targetSdk:37], automation:[minSdk:29, targetSdk:37], debugAutomation:[minSdk:29, targetSdk:37], trip:[minSdk:29, targetSdk:37]]]";
    static final Boolean OBFUSCATED = Boolean.TRUE;
    static final String VERSION = "7.7.0";

    NewRelicConfig() {
    }

    public static String getBuildId() {
        return BUILD_ID;
    }
}
