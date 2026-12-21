package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.AppState;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class EdgeBridgeProperties {
    private static final String LOG_SOURCE = "EdgeBridgeProperties";

    EdgeBridgeProperties() {
    }

    static String getCustomerPerspective() {
        if (ServiceProvider.getInstance().getAppContextService() != null) {
            return ServiceProvider.getInstance().getAppContextService().getAppState() == AppState.BACKGROUND ? AnalyticsConstants.APP_STATE_BACKGROUND : AnalyticsConstants.APP_STATE_FOREGROUND;
        }
        Log.trace("EdgeBridge", LOG_SOURCE, "getCustomerPerspective - Unable to access platform services to retrieve foreground/background state. Defaulting customer perspective to foreground.", new Object[0]);
        return AnalyticsConstants.APP_STATE_FOREGROUND;
    }

    static String getApplicationIdentifier() {
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null) {
            return null;
        }
        String applicationName = deviceInfoService.getApplicationName();
        String applicationVersion = deviceInfoService.getApplicationVersion();
        String applicationVersionCode = deviceInfoService.getApplicationVersionCode();
        return String.format("%s%s%s", applicationName, !StringUtils.isNullOrEmpty(applicationVersion) ? String.format(" %s", applicationVersion) : "", StringUtils.isNullOrEmpty(applicationVersionCode) ? "" : String.format(" (%s)", applicationVersionCode));
    }
}
