package com.assaabloy.mobilekeys.api;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.domain.Oid;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MobileKeyIdentifier {
    private final Oid oid;

    public MobileKeyIdentifier(Oid oid) {
        this.oid = oid;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MobileKeyIdentifier.class == obj.getClass()) {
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
        return GeneratedOutlineSupport.outline1("MobileKeyIdentifier{oid='").append(this.oid).append('\'').append('}').toString();
    }

    public String value() {
        return this.oid.dataAsHex();
    }
}
