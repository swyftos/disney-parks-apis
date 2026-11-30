package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class XDMLifecycleMobileDetails {
    private XDMLifecycleApplication application;
    private XDMLifecycleDevice device;
    private XDMLifecycleEnvironment environment;
    private String eventType;
    private Date timestamp;

    XDMLifecycleMobileDetails() {
    }

    Map<String, Object> serializeToXdm() {
        Map<String, Object> mapSerializeToXdm;
        Map<String, Object> mapSerializeToXdm2;
        Map<String, Object> mapSerializeToXdm3;
        HashMap map = new HashMap();
        XDMLifecycleApplication xDMLifecycleApplication = this.application;
        if (xDMLifecycleApplication != null && (mapSerializeToXdm3 = xDMLifecycleApplication.serializeToXdm()) != null && !mapSerializeToXdm3.isEmpty()) {
            map.put("application", mapSerializeToXdm3);
        }
        XDMLifecycleDevice xDMLifecycleDevice = this.device;
        if (xDMLifecycleDevice != null && (mapSerializeToXdm2 = xDMLifecycleDevice.serializeToXdm()) != null && !mapSerializeToXdm2.isEmpty()) {
            map.put("device", mapSerializeToXdm2);
        }
        XDMLifecycleEnvironment xDMLifecycleEnvironment = this.environment;
        if (xDMLifecycleEnvironment != null && (mapSerializeToXdm = xDMLifecycleEnvironment.serializeToXdm()) != null && !mapSerializeToXdm.isEmpty()) {
            map.put(AssuranceConstants.DataStoreKeys.ENVIRONMENT, mapSerializeToXdm);
        }
        String str = this.eventType;
        if (str != null) {
            map.put(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, str);
        }
        Date date = this.timestamp;
        if (date != null) {
            map.put("timestamp", LifecycleUtil.dateTimeISO8601String(date));
        }
        return map;
    }

    XDMLifecycleApplication getApplication() {
        return this.application;
    }

    void setApplication(XDMLifecycleApplication xDMLifecycleApplication) {
        this.application = xDMLifecycleApplication;
    }

    XDMLifecycleDevice getDevice() {
        return this.device;
    }

    void setDevice(XDMLifecycleDevice xDMLifecycleDevice) {
        this.device = xDMLifecycleDevice;
    }

    XDMLifecycleEnvironment getEnvironment() {
        return this.environment;
    }

    void setEnvironment(XDMLifecycleEnvironment xDMLifecycleEnvironment) {
        this.environment = xDMLifecycleEnvironment;
    }

    String getEventType() {
        return this.eventType;
    }

    void setEventType(String str) {
        this.eventType = str;
    }

    Date getTimestamp() {
        return this.timestamp;
    }

    void setTimestamp(Date date) {
        this.timestamp = date;
    }
}
