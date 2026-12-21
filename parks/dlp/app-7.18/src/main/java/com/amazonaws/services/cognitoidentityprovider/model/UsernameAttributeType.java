package com.amazonaws.services.cognitoidentityprovider.model;

import com.amazonaws.regions.ServiceAbbreviations;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum UsernameAttributeType {
    Phone_number("phone_number"),
    Email(ServiceAbbreviations.Email);

    private static final Map enumMap;
    private String value;

    static {
        UsernameAttributeType usernameAttributeType = Phone_number;
        UsernameAttributeType usernameAttributeType2 = Email;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("phone_number", usernameAttributeType);
        map.put(ServiceAbbreviations.Email, usernameAttributeType2);
    }

    UsernameAttributeType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static UsernameAttributeType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map map = enumMap;
        if (map.containsKey(str)) {
            return (UsernameAttributeType) map.get(str);
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }
}
