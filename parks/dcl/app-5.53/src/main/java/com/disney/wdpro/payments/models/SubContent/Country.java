package com.disney.wdpro.payments.models.SubContent;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public class Country implements Serializable {
    private static final long serialVersionUID = 1;
    private final String iso2;
    private final String name;
    private final String phonePrefix;
    private final boolean postalRequired;

    public String getIso2() {
        return this.iso2;
    }

    public String getName() {
        return this.name;
    }

    public String getPhonePrefix() {
        return this.phonePrefix;
    }

    public String toString() {
        return this.name;
    }

    public boolean isPostalRequired() {
        return this.postalRequired;
    }
}
