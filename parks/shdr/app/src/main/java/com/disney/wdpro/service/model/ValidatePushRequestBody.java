package com.disney.wdpro.service.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ValidatePushRequestBody {
    String countryNumber;
    String deviceId;
    String jpushRegistrationId;
    String phoneNo;
    String platform;
    String swid;

    public ValidatePushRequestBody(String str, String str2, String str3, String str4, String str5, String str6) {
        this.swid = str;
        this.jpushRegistrationId = str2;
        this.phoneNo = str3;
        this.platform = str4;
        this.deviceId = str5;
        this.countryNumber = str6;
    }
}
