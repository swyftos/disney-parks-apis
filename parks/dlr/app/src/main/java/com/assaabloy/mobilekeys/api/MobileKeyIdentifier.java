package com.assaabloy.mobilekeys.api;

import com.assaabloy.seos.access.domain.Oid;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class MobileKeyIdentifier {
    private final Oid oid;

    public MobileKeyIdentifier(Oid oid) {
        this.oid = oid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MobileKeyIdentifier mobileKeyIdentifier = (MobileKeyIdentifier) obj;
            Oid oid = this.oid;
            if (oid == null ? mobileKeyIdentifier.oid == null : oid.equals(mobileKeyIdentifier.oid)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Oid oid = this.oid;
        if (oid != null) {
            return oid.hashCode();
        }
        return 0;
    }

    public Oid oid() {
        return this.oid;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MobileKeyIdentifier{oid='");
        sb.append(this.oid);
        sb.append('\'');
        sb.append('}');
        return sb.toString();
    }

    public String value() {
        return this.oid.dataAsHex();
    }
}
