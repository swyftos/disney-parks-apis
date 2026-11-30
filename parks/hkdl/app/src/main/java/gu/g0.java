package gu;

import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class g0 implements Serializable {
    private String facilityId;
    private String name;
    private au.a0 property;

    public g0(au.a0 a0Var, String str, String str2) {
        com.google.common.base.p.s(a0Var);
        this.property = a0Var;
        this.name = str;
        this.facilityId = str2;
    }

    public String a() {
        return this.facilityId;
    }

    public au.a0 b() {
        return this.property;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.property.equals(g0Var.b()) && this.facilityId.equals(g0Var.a());
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        au.a0 a0Var = this.property;
        int iHashCode = (a0Var != null ? a0Var.hashCode() : 0) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.facilityId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
