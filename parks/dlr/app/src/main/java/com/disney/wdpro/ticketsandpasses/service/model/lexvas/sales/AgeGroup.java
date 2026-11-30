package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AgeGroup implements Serializable {
    private static final int NO_END_AGE_RETURNED = Integer.MAX_VALUE;
    private String displayName;
    private p<Integer> endAge = p.a();
    private p<Boolean> isDefault = p.a();
    private String key;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AgeGroup) {
            return ((AgeGroup) obj).getKey().equals(this.key);
        }
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getEndAge() {
        p<Integer> pVar = this.endAge;
        return pVar == null ? NO_END_AGE_RETURNED : ((Integer) pVar.g(Integer.valueOf(NO_END_AGE_RETURNED))).intValue();
    }

    public String getKey() {
        return this.key;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    public boolean isDefault() {
        p<Boolean> pVar = this.isDefault;
        if (pVar == null) {
            return false;
        }
        return pVar.d();
    }
}
