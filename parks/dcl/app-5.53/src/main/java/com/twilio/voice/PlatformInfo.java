package com.twilio.voice;

import android.os.Build;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class PlatformInfo {
    private static final String PLATFORM_NAME = "Android";
    private String platformVersion = Build.VERSION.RELEASE;
    private String hwDeviceManufacturer = Build.MANUFACTURER;
    private String hwDeviceModel = Build.MODEL;
    private String sdkVersion = Voice.getVersion();
    private String hwDeviceArch = System.getProperty("os.arch");

    public String getPlatformName() {
        return PLATFORM_NAME;
    }

    public String getPlatformVersion() {
        return this.platformVersion;
    }

    public String getHwDeviceManufacturer() {
        return this.hwDeviceManufacturer;
    }

    public String getHwDeviceModel() {
        return this.hwDeviceModel;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String getHwDeviceArch() {
        return this.hwDeviceArch;
    }
}
