package com.disney.wdpro.service.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UserBaseInfoRequest {
    private String businessCode;
    private String channelCode;

    public UserBaseInfoRequest(String str, String str2) {
        this.channelCode = str;
        this.businessCode = str2;
    }

    public String getBusinessCode() {
        return this.businessCode;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public void setBusinessCode(String str) {
        this.businessCode = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }
}
