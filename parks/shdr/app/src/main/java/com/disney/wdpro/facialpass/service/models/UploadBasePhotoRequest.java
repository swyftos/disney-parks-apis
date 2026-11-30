package com.disney.wdpro.facialpass.service.models;

import com.google.common.base.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class UploadBasePhotoRequest {
    private String basePhotoType = "2";
    private PassUserInfo passUser;

    public UploadBasePhotoRequest(PassUserInfo passUserInfo) {
        Preconditions.checkNotNull(passUserInfo, "passUser cannot be null.");
        this.passUser = passUserInfo;
    }

    public String getBasePhotoType() {
        return this.basePhotoType;
    }

    public HashMap getPassUserHashMap() {
        return this.passUser.getRequestBodyMap();
    }
}
