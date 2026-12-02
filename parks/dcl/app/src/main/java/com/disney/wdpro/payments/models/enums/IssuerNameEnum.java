package com.disney.wdpro.payments.models.enums;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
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
