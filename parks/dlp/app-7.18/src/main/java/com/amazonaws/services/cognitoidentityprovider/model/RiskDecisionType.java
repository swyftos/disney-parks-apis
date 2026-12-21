package com.amazonaws.services.cognitoidentityprovider.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum RiskDecisionType {
    NoRisk("NoRisk"),
    AccountTakeover("AccountTakeover"),
    Block("Block");

    private static final Map enumMap;
    private String value;

    static {
        RiskDecisionType riskDecisionType = NoRisk;
        RiskDecisionType riskDecisionType2 = AccountTakeover;
        RiskDecisionType riskDecisionType3 = Block;
        HashMap map = new HashMap();
        enumMap = map;
        map.put("NoRisk", riskDecisionType);
        map.put("AccountTakeover", riskDecisionType2);
        map.put("Block", riskDecisionType3);
    }

    RiskDecisionType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static RiskDecisionType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        Map map = enumMap;
        if (map.containsKey(str)) {
            return (RiskDecisionType) map.get(str);
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }
}
