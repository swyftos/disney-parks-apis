package com.newrelic.agent.android;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class NewRelicConfig {
    static final String BUILD_ID = "18a54074-aeae-40cd-8ac0-170380806b9a";
    static final String MAP_PROVIDER = "r8";
    static final String METRICS = "[agent:7.6.9, agp:8.11.1, gradle:8.13, java:17.0.9, kotlin:2.0.21, configCacheEnabled:false, variants:[debug:[minSdk:34, targetSdk:36], release:[minSdk:34, targetSdk:36], debugProguard:[minSdk:34, targetSdk:36], lab:[minSdk:34, targetSdk:36]]]";
    static final Boolean OBFUSCATED = Boolean.TRUE;
    static final String VERSION = "7.6.9";

    NewRelicConfig() {
    }

    public static String getBuildId() {
        return BUILD_ID;
    }
}
