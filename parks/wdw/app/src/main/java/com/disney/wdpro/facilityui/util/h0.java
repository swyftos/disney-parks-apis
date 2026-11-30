package com.disney.wdpro.facilityui.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class h0 implements Serializable {
    private String facilityId;
    private String name;
    private gp.b0 property;

    public h0(gp.b0 b0Var, String str, String str2) {
        com.google.common.base.s.s(b0Var);
        this.property = b0Var;
        this.name = str;
        this.facilityId = str2;
    }

    public String a() {
        return this.facilityId;
    }

    public gp.b0 b() {
        return this.property;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.property.equals(h0Var.b()) && this.facilityId.equals(h0Var.a());
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        gp.b0 b0Var = this.property;
        int iHashCode = (b0Var != null ? b0Var.hashCode() : 0) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.facilityId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
