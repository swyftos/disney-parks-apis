package com.disney.wdpro.payments.models.enums;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public enum IssuerNameEnum {
    AMX,
    MAS,
    VIS,
    DNN,
    JCB,
    DIN,
    SV,
    GC,
    CUP,
    KTTW,
    KTTMCARD;

    public static IssuerNameEnum fromValue(String str) {
        return valueOf(str);
    }
}
