package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum DeviceRememberedStatusType {
    Remembered("remembered"),
    Not_remembered("not_remembered");

    private static final Map enumMap;
    private String value;

    static {
        DeviceRememberedStatusType deviceRememberedStatusType = Remembered;
        DeviceRememberedStatusType deviceRememberedStatusType2 = Not_remembered;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("remembered", deviceRememberedStatusType);
        map.put("not_remembered", deviceRememberedStatusType2);
    }

    DeviceRememberedStatusType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static DeviceRememberedStatusType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map map = enumMap;
        if (map.containsKey(str)) {
            return (DeviceRememberedStatusType) map.get(str);
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }
}
