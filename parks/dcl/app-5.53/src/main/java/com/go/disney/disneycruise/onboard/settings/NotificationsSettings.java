package com.go.disney.disneycruise.onboard.settings;

import android.text.TextUtils;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class NotificationsSettings {
    private ParkAppConfiguration parkAppConfiguration;
    private RemoteConfig remoteConfig;

    public NotificationsSettings(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration) {
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
    }

    public boolean pushNotificationsEnabledByServiceToggle() {
        return !TextUtils.isEmpty(this.remoteConfig.getPushNotificationsMinVersion()) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getPushNotificationsMinVersion()) <= 0 && this.remoteConfig.arePushNotificationsEnabled();
    }
}
