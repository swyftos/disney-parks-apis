package com.disney.wdpro.support;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface AppConfiguration {
    String getAppBuildInfo();

    String getAppBuildNumber();

    int getAppName();

    String getAppSupportEmailAddress();

    int getAppVersionCode();

    String getAppVersionName();

    String getContentAuthority();

    int getUpgradeTutorialVersion();

    boolean isLaunchAnimationEnabled();

    boolean shouldSkipTutorial();
}
