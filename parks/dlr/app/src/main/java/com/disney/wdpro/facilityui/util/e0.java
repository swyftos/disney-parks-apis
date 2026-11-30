package com.disney.wdpro.facilityui.util;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class e0 implements Serializable {
    private String facilityId;
    private String name;
    private ro.a0 property;

    public e0(ro.a0 a0Var, String str, String str2) {
        com.google.common.base.s.s(a0Var);
        this.property = a0Var;
        this.name = str;
        this.facilityId = str2;
    }

    public String a() {
        return this.facilityId;
    }

    public ro.a0 b() {
        return this.property;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.property.equals(e0Var.b()) && this.facilityId.equals(e0Var.a());
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        ro.a0 a0Var = this.property;
        int iHashCode = (a0Var != null ? a0Var.hashCode() : 0) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.facilityId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
