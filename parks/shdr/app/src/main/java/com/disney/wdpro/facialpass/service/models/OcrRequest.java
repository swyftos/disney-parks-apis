package com.disney.wdpro.facialpass.service.models;

import android.util.Base64;
import com.google.common.base.Preconditions;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class OcrRequest {
    private String countryCode;
    private String documentType;
    private byte[] imageData;
    private boolean needPIInfo;
    private PassUserInfo passUser;

    public OcrRequest(String str, byte[] bArr, PassUserInfo passUserInfo) {
        Preconditions.checkNotNull(str, "documentType cannot be null.");
        Preconditions.checkNotNull(bArr, "imageData cannot be null.");
        Preconditions.checkNotNull(passUserInfo, "passUser cannot be null.");
        this.documentType = str;
        this.imageData = bArr;
        this.passUser = passUserInfo;
    }

    public OcrRequest(String str, byte[] bArr, boolean z) {
        this.documentType = str;
        this.imageData = bArr;
        this.needPIInfo = z;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDocumentType() {
        return this.documentType;
    }

    public String getImageData() {
        return Base64.encodeToString(this.imageData, 3);
    }

    public HashMap getPassUserHashMap() {
        return this.passUser.getRequestBodyMap();
    }

    public PassUserInfo getPassUserInfo() {
        return this.passUser;
    }

    public boolean isNeedPIInfo() {
        return this.needPIInfo;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }
}
