package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class ECID {
    private static final String LOG_SOURCE = "ECID";
    private final String ecidString;

    ECID() {
        UUID uuidRandomUUID = UUID.randomUUID();
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        this.ecidString = String.format(Locale.US, "%019d%019d", Long.valueOf(mostSignificantBits < 0 ? -mostSignificantBits : mostSignificantBits), Long.valueOf(leastSignificantBits < 0 ? -leastSignificantBits : leastSignificantBits));
    }

    ECID(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Creating an ECID with null or empty ecidString is not allowed, generating a new ECID.", new Object[0]);
            this.ecidString = new ECID().toString();
        } else {
            this.ecidString = str;
        }
    }

    public String toString() {
        return this.ecidString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ECID.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.ecidString, ((ECID) obj).ecidString);
    }

    public int hashCode() {
        return Objects.hash(this.ecidString);
    }
}
