package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
