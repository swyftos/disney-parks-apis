package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class XDMLifecycleApplication {
    private final String LOG_SOURCE = "XDMLifecycleApplication";
    private XDMLifecycleCloseTypeEnum closeType;
    private String id;
    private boolean isClose;
    private boolean isInstall;
    private boolean isLaunch;
    private boolean isUpgrade;
    private XDMLanguage language;
    private String name;
    private int sessionLength;
    private String version;

    XDMLifecycleApplication() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.id;
        if (str != null) {
            map.put("id", str);
        }
        String str2 = this.name;
        if (str2 != null) {
            map.put("name", str2);
        }
        String str3 = this.version;
        if (str3 != null) {
            map.put("version", str3);
        }
        boolean z = this.isClose;
        if (z) {
            map.put("isClose", Boolean.valueOf(z));
        }
        boolean z2 = this.isInstall;
        if (z2) {
            map.put("isInstall", Boolean.valueOf(z2));
        }
        boolean z3 = this.isLaunch;
        if (z3) {
            map.put("isLaunch", Boolean.valueOf(z3));
        }
        boolean z4 = this.isUpgrade;
        if (z4) {
            map.put("isUpgrade", Boolean.valueOf(z4));
        }
        XDMLifecycleCloseTypeEnum xDMLifecycleCloseTypeEnum = this.closeType;
        if (xDMLifecycleCloseTypeEnum != null) {
            map.put("closeType", xDMLifecycleCloseTypeEnum.toString());
        }
        int i = this.sessionLength;
        if (i > 0) {
            map.put("sessionLength", Integer.valueOf(i));
        }
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            map.put("_dc", xDMLanguage.serializeToXdm());
        }
        return map;
    }

    XDMLifecycleCloseTypeEnum getCloseType() {
        return this.closeType;
    }

    void setCloseType(XDMLifecycleCloseTypeEnum xDMLifecycleCloseTypeEnum) {
        this.closeType = xDMLifecycleCloseTypeEnum;
    }

    String getId() {
        return this.id;
    }

    void setId(String str) {
        this.id = str;
    }

    boolean getIsClose() {
        return this.isClose;
    }

    void setIsClose(boolean z) {
        this.isClose = z;
    }

    boolean getIsInstall() {
        return this.isInstall;
    }

    void setIsInstall(boolean z) {
        this.isInstall = z;
    }

    boolean getIsLaunch() {
        return this.isLaunch;
    }

    void setIsLaunch(boolean z) {
        this.isLaunch = z;
    }

    boolean getIsUpgrade() {
        return this.isUpgrade;
    }

    void setIsUpgrade(boolean z) {
        this.isUpgrade = z;
    }

    String getLanguage() {
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            return xDMLanguage.getLanguage();
        }
        return null;
    }

    void setLanguage(String str) {
        try {
            this.language = new XDMLanguage(str);
        } catch (IllegalArgumentException unused) {
            Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, "XDMLifecycleApplication", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'application._dc.language' must conform to BCP 47.", str);
        }
    }

    String getName() {
        return this.name;
    }

    void setName(String str) {
        this.name = str;
    }

    int getSessionLength() {
        return this.sessionLength;
    }

    void setSessionLength(int i) {
        this.sessionLength = i;
    }

    String getVersion() {
        return this.version;
    }

    void setVersion(String str) {
        this.version = str;
    }
}
