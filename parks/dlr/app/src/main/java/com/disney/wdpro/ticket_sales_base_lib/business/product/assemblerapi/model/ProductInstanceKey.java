package com.disney.wdpro.ticket_sales_base_lib.business.product.assemblerapi.model;

import com.disney.wdpro.ticket_sales_base_lib.business.product.AddOnOption;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.google.common.base.o;
import com.google.common.base.s;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ProductInstanceKey implements Serializable {
    private static final long serialVersionUID = 1;
    private final Set<AddOnOption> addOnOptions;
    private final AgeGroup ageGroup;
    private final String discountGroupType;
    private final int numberOfDays;
    private final String ticketProductType;
    private final String tier;

    public ProductInstanceKey(String str, String str2, AgeGroup ageGroup, int i, Set<AddOnOption> set, String str3) {
        s.s(set);
        this.ticketProductType = str;
        this.discountGroupType = str2;
        this.ageGroup = ageGroup;
        this.numberOfDays = i;
        this.addOnOptions = set;
        this.tier = str3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ProductInstanceKey) {
            ProductInstanceKey productInstanceKey = (ProductInstanceKey) obj;
            if (o.a(this.discountGroupType, productInstanceKey.discountGroupType) && o.a(this.ageGroup, productInstanceKey.ageGroup) && o.a(Integer.valueOf(this.numberOfDays), Integer.valueOf(productInstanceKey.numberOfDays)) && o.a(this.ticketProductType, productInstanceKey.ticketProductType) && o.a(this.addOnOptions, productInstanceKey.addOnOptions) && o.a(this.tier, productInstanceKey.tier)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return o.b(new Object[]{this.discountGroupType, this.ageGroup, Integer.valueOf(this.numberOfDays), this.ticketProductType, this.tier});
    }

    public String toString() {
        return String.format("[DG[%s],AG[%s],%dD,P[%s],AO[%s],T[%s]", this.discountGroupType, this.ageGroup, Integer.valueOf(this.numberOfDays), this.ticketProductType, this.addOnOptions, this.tier);
    }
}
