package org.jxmpp;

import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public enum XmppAddressParttype {
    localpart,
    domainpart,
    resourcepart;

    final String capitalizedName;

    XmppAddressParttype() {
        String strName = name();
        this.capitalizedName = strName.substring(0, 1).toUpperCase(Locale.US) + strName.substring(1);
    }

    public String getCapitalizedName() {
        return this.capitalizedName;
    }
}
