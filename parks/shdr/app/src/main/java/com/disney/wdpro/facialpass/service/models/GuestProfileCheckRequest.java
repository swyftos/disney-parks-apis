package com.disney.wdpro.facialpass.service.models;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestProfileCheckRequest {
    private String documentType;
    private String guestNumber;
    private String name;

    public GuestProfileCheckRequest(String str, String str2, String str3) {
        Preconditions.checkNotNull(str, "IdCardCheckRequest documentType cannot be null.");
        Preconditions.checkNotNull(str2, "IdCardCheckRequest name cannot be null.");
        Preconditions.checkNotNull(str3, "IdCardCheckRequest guestNumber cannot be null.");
        this.documentType = str;
        this.guestNumber = str3;
        this.name = str2;
    }

    public String getDocumentType() {
        return this.documentType;
    }

    public String getGuestNumber() {
        return this.guestNumber;
    }

    public String getName() {
        return this.name;
    }
}
