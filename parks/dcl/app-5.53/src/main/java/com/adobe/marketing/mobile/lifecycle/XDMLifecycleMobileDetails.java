package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
            map.put("eventType", str);
        }
        Date date = this.timestamp;
        if (date != null) {
            map.put(AssuranceConstants.AssuranceEventKeys.TIMESTAMP, LifecycleUtil.dateTimeISO8601String(date));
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
