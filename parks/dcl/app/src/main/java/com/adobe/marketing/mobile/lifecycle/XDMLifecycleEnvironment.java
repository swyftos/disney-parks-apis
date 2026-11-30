package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.services.Log;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class XDMLifecycleEnvironment {
    private final String LOG_SOURCE = "XDMLifecycleEnvironment";
    private String carrier;
    private XDMLanguage language;
    private String operatingSystem;
    private String operatingSystemVersion;
    private XDMLifecycleEnvironmentTypeEnum type;

    XDMLifecycleEnvironment() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.carrier;
        if (str != null) {
            map.put(AnalyticsAttribute.CARRIER_ATTRIBUTE, str);
        }
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            map.put("_dc", xDMLanguage.serializeToXdm());
        }
        String str2 = this.operatingSystem;
        if (str2 != null) {
            map.put("operatingSystem", str2);
        }
        String str3 = this.operatingSystemVersion;
        if (str3 != null) {
            map.put("operatingSystemVersion", str3);
        }
        XDMLifecycleEnvironmentTypeEnum xDMLifecycleEnvironmentTypeEnum = this.type;
        if (xDMLifecycleEnvironmentTypeEnum != null) {
            map.put("type", xDMLifecycleEnvironmentTypeEnum.toString());
        }
        return map;
    }

    String getCarrier() {
        return this.carrier;
    }

    void setCarrier(String str) {
        this.carrier = str;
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
            Log.warning(AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, "XDMLifecycleEnvironment", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'environment._dc.language' must conform to BCP 47.", str);
        }
    }

    String getOperatingSystem() {
        return this.operatingSystem;
    }

    void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }

    String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    void setOperatingSystemVersion(String str) {
        this.operatingSystemVersion = str;
    }

    XDMLifecycleEnvironmentTypeEnum getType() {
        return this.type;
    }

    void setType(XDMLifecycleEnvironmentTypeEnum xDMLifecycleEnvironmentTypeEnum) {
        this.type = xDMLifecycleEnvironmentTypeEnum;
    }
}
