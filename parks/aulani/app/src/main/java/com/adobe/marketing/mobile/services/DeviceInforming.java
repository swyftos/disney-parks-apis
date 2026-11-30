package com.adobe.marketing.mobile.services;

import java.io.File;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DeviceInforming {

    public enum ConnectionStatus {
        CONNECTED,
        DISCONNECTED,
        UNKNOWN
    }

    public enum DeviceType {
        PHONE,
        TABLET,
        WATCH,
        UNKNOWN
    }

    public interface DisplayInformation {
        int getDensityDpi();

        int getHeightPixels();

        int getWidthPixels();
    }

    public interface NetworkConnectionActiveListener {
        void onActive();
    }

    Locale getActiveLocale();

    File getApplicationBaseDir();

    File getApplicationCacheDir();

    String getApplicationName();

    String getApplicationPackageName();

    String getApplicationVersion();

    String getApplicationVersionCode();

    InputStream getAsset(String str);

    String getCanonicalPlatformName();

    int getCurrentOrientation();

    String getDefaultUserAgent();

    String getDevice();

    String getDeviceBrand();

    String getDeviceBuildId();

    String getDeviceManufacturer();

    String getDeviceName();

    DeviceType getDeviceType();

    String getDeviceUniqueId();

    DisplayInformation getDisplayInformation();

    String getLocaleString();

    String getMobileCarrierName();

    ConnectionStatus getNetworkConnectionStatus();

    String getOperatingSystemName();

    String getOperatingSystemVersion();

    String getPropertyFromManifest(String str);

    String getRunMode();

    Locale getSystemLocale();

    boolean registerOneTimeNetworkConnectionActiveListener(NetworkConnectionActiveListener networkConnectionActiveListener);
}
