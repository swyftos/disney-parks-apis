package com.go.disney.disneycruise.onboard.settings;

import android.text.TextUtils;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.VersionUtil;

/* JADX INFO: loaded from: classes5.dex */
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
