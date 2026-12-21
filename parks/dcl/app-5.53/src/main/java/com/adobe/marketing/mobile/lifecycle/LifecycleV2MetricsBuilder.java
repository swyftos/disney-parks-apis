package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class LifecycleV2MetricsBuilder {
    private static final String SELF_LOG_TAG = "LifecycleV2MetricsBuilder";
    private final DeviceInforming deviceInfoService;
    private XDMLifecycleDevice xdmDeviceInfo;
    private XDMLifecycleEnvironment xdmEnvironmentInfo;

    LifecycleV2MetricsBuilder(DeviceInforming deviceInforming) {
        this.deviceInfoService = deviceInforming;
        if (deviceInforming == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "%s (Device Info Services), while creating XDMLifecycleMetricsBuilder.", Log.UNEXPECTED_NULL_VALUE);
        }
    }

    Map<String, Object> buildAppLaunchXDMData(long j, boolean z, boolean z2) {
        XDMLifecycleMobileDetails xDMLifecycleMobileDetails = new XDMLifecycleMobileDetails();
        xDMLifecycleMobileDetails.setApplication(computeAppLaunchData(z, z2));
        xDMLifecycleMobileDetails.setDevice(computeDeviceData());
        xDMLifecycleMobileDetails.setEnvironment(computeEnvironmentData());
        xDMLifecycleMobileDetails.setEventType("application.launch");
        xDMLifecycleMobileDetails.setTimestamp(new Date(j));
        return xDMLifecycleMobileDetails.serializeToXdm();
    }

    Map<String, Object> buildAppCloseXDMData(long j, long j2, long j3, boolean z) {
        XDMLifecycleMobileDetails xDMLifecycleMobileDetails = new XDMLifecycleMobileDetails();
        xDMLifecycleMobileDetails.setApplication(computeAppCloseData(j, j2, z));
        xDMLifecycleMobileDetails.setEventType("application.close");
        xDMLifecycleMobileDetails.setTimestamp(new Date(j2 > 0 ? j2 : j3));
        return xDMLifecycleMobileDetails.serializeToXdm();
    }

    private XDMLifecycleApplication computeAppLaunchData(boolean z, boolean z2) {
        XDMLifecycleApplication xDMLifecycleApplication = new XDMLifecycleApplication();
        xDMLifecycleApplication.setIsLaunch(true);
        if (z) {
            xDMLifecycleApplication.setIsInstall(true);
        } else if (z2) {
            xDMLifecycleApplication.setIsUpgrade(true);
        }
        DeviceInforming deviceInforming = this.deviceInfoService;
        if (deviceInforming == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Unable to add XDM Application data for app launch due to DeviceInfoService being not initialized.", new Object[0]);
            return xDMLifecycleApplication;
        }
        xDMLifecycleApplication.setName(deviceInforming.getApplicationName());
        xDMLifecycleApplication.setId(this.deviceInfoService.getApplicationPackageName());
        xDMLifecycleApplication.setVersion(LifecycleUtil.getV2AppVersion(this.deviceInfoService));
        xDMLifecycleApplication.setLanguage(LifecycleUtil.formatLocaleXDM(this.deviceInfoService.getActiveLocale()));
        return xDMLifecycleApplication;
    }

    private XDMLifecycleApplication computeAppCloseData(long j, long j2, boolean z) {
        XDMLifecycleCloseTypeEnum xDMLifecycleCloseTypeEnum;
        XDMLifecycleApplication xDMLifecycleApplication = new XDMLifecycleApplication();
        xDMLifecycleApplication.setIsClose(true);
        if (z) {
            xDMLifecycleCloseTypeEnum = XDMLifecycleCloseTypeEnum.UNKNOWN;
        } else {
            xDMLifecycleCloseTypeEnum = XDMLifecycleCloseTypeEnum.CLOSE;
        }
        xDMLifecycleApplication.setCloseType(xDMLifecycleCloseTypeEnum);
        xDMLifecycleApplication.setSessionLength(computeSessionLengthSeconds(j, j2));
        return xDMLifecycleApplication;
    }

    private XDMLifecycleEnvironment computeEnvironmentData() {
        XDMLifecycleEnvironment xDMLifecycleEnvironment = this.xdmEnvironmentInfo;
        if (xDMLifecycleEnvironment != null) {
            return xDMLifecycleEnvironment;
        }
        if (this.deviceInfoService == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Unable to add XDM Environment data due to DeviceInfoService being not initialized.", new Object[0]);
            return null;
        }
        XDMLifecycleEnvironment xDMLifecycleEnvironment2 = new XDMLifecycleEnvironment();
        this.xdmEnvironmentInfo = xDMLifecycleEnvironment2;
        xDMLifecycleEnvironment2.setCarrier(this.deviceInfoService.getMobileCarrierName());
        this.xdmEnvironmentInfo.setType(LifecycleV2DataConverter.toEnvironmentTypeEnum(this.deviceInfoService.getRunMode()));
        this.xdmEnvironmentInfo.setOperatingSystem(this.deviceInfoService.getOperatingSystemName());
        this.xdmEnvironmentInfo.setOperatingSystemVersion(this.deviceInfoService.getOperatingSystemVersion());
        this.xdmEnvironmentInfo.setLanguage(LifecycleUtil.formatLocaleXDM(this.deviceInfoService.getSystemLocale()));
        return this.xdmEnvironmentInfo;
    }

    private XDMLifecycleDevice computeDeviceData() {
        XDMLifecycleDevice xDMLifecycleDevice = this.xdmDeviceInfo;
        if (xDMLifecycleDevice != null) {
            return xDMLifecycleDevice;
        }
        if (this.deviceInfoService == null) {
            Log.debug(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, SELF_LOG_TAG, "Unable to add XDM Device data due to DeviceInfoService being not initialized.", new Object[0]);
            return null;
        }
        this.xdmDeviceInfo = new XDMLifecycleDevice();
        DeviceInforming.DisplayInformation displayInformation = this.deviceInfoService.getDisplayInformation();
        if (displayInformation != null) {
            this.xdmDeviceInfo.setScreenWidth(displayInformation.getWidthPixels());
            this.xdmDeviceInfo.setScreenHeight(displayInformation.getHeightPixels());
        }
        this.xdmDeviceInfo.setType(LifecycleV2DataConverter.toDeviceTypeEnum(this.deviceInfoService.getDeviceType()));
        this.xdmDeviceInfo.setModel(this.deviceInfoService.getDeviceName());
        this.xdmDeviceInfo.setModelNumber(this.deviceInfoService.getDeviceBuildId());
        this.xdmDeviceInfo.setManufacturer(this.deviceInfoService.getDeviceManufacturer());
        return this.xdmDeviceInfo;
    }

    private int computeSessionLengthSeconds(long j, long j2) {
        long j3 = 0;
        if (j > 0 && j2 > 0 && j2 > j) {
            j3 = j2 - j;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j3);
        if (seconds <= 2147483647L) {
            return (int) seconds;
        }
        return 0;
    }
}
