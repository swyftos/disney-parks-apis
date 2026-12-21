package com.adobe.marketing.mobile.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class XDMLifecycleDevice {
    private String manufacturer;
    private String model;
    private String modelNumber;
    private int screenHeight;
    private int screenWidth;
    private XDMLifecycleDeviceTypeEnum type;

    XDMLifecycleDevice() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.manufacturer;
        if (str != null) {
            map.put("manufacturer", str);
        }
        String str2 = this.model;
        if (str2 != null) {
            map.put("model", str2);
        }
        String str3 = this.modelNumber;
        if (str3 != null) {
            map.put("modelNumber", str3);
        }
        int i = this.screenHeight;
        if (i > 0) {
            map.put("screenHeight", Integer.valueOf(i));
        }
        int i2 = this.screenWidth;
        if (i2 > 0) {
            map.put("screenWidth", Integer.valueOf(i2));
        }
        XDMLifecycleDeviceTypeEnum xDMLifecycleDeviceTypeEnum = this.type;
        if (xDMLifecycleDeviceTypeEnum != null) {
            map.put("type", xDMLifecycleDeviceTypeEnum.toString());
        }
        return map;
    }

    String getManufacturer() {
        return this.manufacturer;
    }

    void setManufacturer(String str) {
        this.manufacturer = str;
    }

    String getModelNumber() {
        return this.modelNumber;
    }

    void setModelNumber(String str) {
        this.modelNumber = str;
    }

    String getModel() {
        return this.model;
    }

    void setModel(String str) {
        this.model = str;
    }

    int getScreenHeight() {
        return this.screenHeight;
    }

    void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    int getScreenWidth() {
        return this.screenWidth;
    }

    void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    XDMLifecycleDeviceTypeEnum getType() {
        return this.type;
    }

    void setType(XDMLifecycleDeviceTypeEnum xDMLifecycleDeviceTypeEnum) {
        this.type = xDMLifecycleDeviceTypeEnum;
    }
}
