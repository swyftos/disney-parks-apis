package com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.google.common.base.p;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class GroupingEntitlement {
    private int daysRemaining;
    private ProductInstance.DiscountGroup discountGroups;
    private boolean modifiable;
    private List<Option> options;
    private String productTypeId;
    private boolean upgradeable;
    private String validEndDate;
    private String validStartDate;
    private String visualId;
    private p<String> productInstanceId = p.a();
    private p<String> facilityId = p.a();
    private p<String> parkId = p.a();

    public GroupingEntitlement(String str, String str2, String str3, String str4, ProductInstance.DiscountGroup discountGroup, boolean z, boolean z2, List<Option> list, int i) {
        this.visualId = str;
        this.productTypeId = str2;
        this.validStartDate = str3;
        this.validEndDate = str4;
        this.daysRemaining = i;
        this.discountGroups = discountGroup;
        this.modifiable = z;
        this.upgradeable = z2;
        this.options = list;
    }

    public ProductInstance.DiscountGroup getDiscountGroups() {
        return this.discountGroups;
    }

    public p<String> getFacilityId() {
        p<String> pVar = this.facilityId;
        return pVar == null ? p.a() : pVar;
    }

    public List<Option> getOptions() {
        return this.options;
    }

    public p<String> getParkId() {
        p<String> pVar = this.parkId;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getProductInstanceId() {
        p<String> pVar = this.productInstanceId;
        return pVar == null ? p.a() : pVar;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getVisualId() {
        return this.visualId;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public boolean isUpgradeable() {
        return this.upgradeable;
    }

    public void setFacilityId(p<String> pVar) {
        this.facilityId = pVar;
    }

    public void setParkId(p<String> pVar) {
        this.parkId = pVar;
    }

    public void setProductInstanceId(p<String> pVar) {
        this.productInstanceId = pVar;
    }
}
