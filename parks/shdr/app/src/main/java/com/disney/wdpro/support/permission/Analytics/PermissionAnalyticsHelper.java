package com.disney.wdpro.support.permission.Analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PermissionAnalyticsHelper {
    private static PermissionAnalyticsHelper permissionAnalyticsHelper;

    private PermissionAnalyticsHelper() {
    }

    public static PermissionAnalyticsHelper getInstance() {
        if (permissionAnalyticsHelper == null) {
            permissionAnalyticsHelper = new PermissionAnalyticsHelper();
        }
        return permissionAnalyticsHelper;
    }

    public void trackAction(String str, AnalyticsHelper analyticsHelper, String str2) {
        if (analyticsHelper == null) {
            return;
        }
        Map defaultContext = analyticsHelper.getDefaultContext();
        defaultContext.put("link.category", PermissionAnalyticsConstants.GLOBAL);
        defaultContext.put(PermissionAnalyticsConstants.PERMISSION_TYPE, str2);
        analyticsHelper.trackAction(str, defaultContext);
    }
}
