package com.assaabloy.mobilekeys.api.internal.f;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class i {
    public final c.e b;
    public final String d;
    public final String e;

    public i(String str, String str2, c.e eVar) {
        this.d = str;
        this.e = str2;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.d, iVar.d) && this.b == iVar.b && Objects.equals(this.e, iVar.e);
    }

    public final int hashCode() {
        String str = this.d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        c.e eVar = this.b;
        return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
    }
}
