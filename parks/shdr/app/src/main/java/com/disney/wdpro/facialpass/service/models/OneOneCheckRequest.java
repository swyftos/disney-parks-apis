package com.disney.wdpro.facialpass.service.models;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OneOneCheckRequest extends UploadBasePhotoRequest {
    private String firstComparePhotoType;
    private String secondComparePhotoType;

    public OneOneCheckRequest(PassUserInfo passUserInfo) {
        super(passUserInfo);
        this.firstComparePhotoType = "0";
    }

    public String getFirstComparePhotoType() {
        return this.firstComparePhotoType;
    }

    public String getSecondComparePhotoType() {
        return this.secondComparePhotoType;
    }

    public void setFirstComparePhotoType(String str) {
        this.firstComparePhotoType = str;
    }

    public void setSecondComparePhotoType(String str) {
        this.secondComparePhotoType = str;
    }
}
