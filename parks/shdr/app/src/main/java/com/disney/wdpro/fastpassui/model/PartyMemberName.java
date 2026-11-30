package com.disney.wdpro.fastpassui.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PartyMemberName implements Serializable {
    private static final long serialVersionUID = 1;
    private final String firstName;
    private final String lastName;
    private final String middleName;
    private final String prefix;
    private final String suffix;

    public PartyMemberName(String str, String str2, String str3, String str4, String str5) {
        this.prefix = str;
        this.firstName = str2;
        this.middleName = str3;
        this.lastName = str4;
        this.suffix = str5;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getSuffix() {
        return this.suffix;
    }
}
