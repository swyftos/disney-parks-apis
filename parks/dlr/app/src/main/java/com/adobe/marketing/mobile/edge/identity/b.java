package com.adobe.marketing.mobile.edge.identity;

import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import ld.t;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
final class b {
    private final String a;

    b() {
        UUID uuidRandomUUID = UUID.randomUUID();
        long mostSignificantBits = uuidRandomUUID.getMostSignificantBits();
        long leastSignificantBits = uuidRandomUUID.getLeastSignificantBits();
        this.a = String.format(Locale.US, "%019d%019d", Long.valueOf(mostSignificantBits < 0 ? -mostSignificantBits : mostSignificantBits), Long.valueOf(leastSignificantBits < 0 ? -leastSignificantBits : leastSignificantBits));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((b) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public String toString() {
        return this.a;
    }

    b(String str) {
        if (ae.m.a(str)) {
            t.a("EdgeIdentity", "ECID", "Creating an ECID with null or empty ecidString is not allowed, generating a new ECID.", new Object[0]);
            this.a = new b().toString();
        } else {
            this.a = str;
        }
    }
}
