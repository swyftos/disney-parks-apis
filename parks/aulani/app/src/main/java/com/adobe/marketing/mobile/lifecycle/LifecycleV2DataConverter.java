package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.util.StringUtils;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class LifecycleV2DataConverter {
    LifecycleV2DataConverter() {
    }

    static XDMLifecycleDeviceTypeEnum toDeviceTypeEnum(DeviceInforming.DeviceType deviceType) {
        if (deviceType == null) {
            return null;
        }
        if (deviceType == DeviceInforming.DeviceType.TABLET) {
            return XDMLifecycleDeviceTypeEnum.TABLET;
        }
        return XDMLifecycleDeviceTypeEnum.MOBILE;
    }

    static XDMLifecycleEnvironmentTypeEnum toEnvironmentTypeEnum(String str) {
        if (StringUtils.isNullOrEmpty(str) || !"application".equalsIgnoreCase(str)) {
            return null;
        }
        return XDMLifecycleEnvironmentTypeEnum.APPLICATION;
    }
}
