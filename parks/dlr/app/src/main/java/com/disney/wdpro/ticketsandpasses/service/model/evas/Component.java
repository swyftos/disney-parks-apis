package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Component implements Serializable {
    private p<String> parkName = p.a();
    private p<String> facilityId = p.a();
    private p<String> validEndDate = p.a();
    private p<String> validStartDate = p.a();
    private p<Integer> useCount = p.a();
    private p<Integer> remainingUse = p.a();
    private p<String> productTypeId = p.a();
    private p<Category> category = p.a();

    public p<Category> getCategory() {
        return this.category;
    }

    public String getFacilityId() {
        return this.facilityId.d() ? (String) this.facilityId.c() : "";
    }

    public String getParkName() {
        return this.parkName.d() ? (String) this.parkName.c() : "";
    }

    public String getProductTypeId() {
        return this.productTypeId.d() ? (String) this.productTypeId.c() : "";
    }

    public Integer getRemainingUse() {
        return Integer.valueOf(this.remainingUse.d() ? ((Integer) this.remainingUse.c()).intValue() : 0);
    }

    public Integer getUseCount() {
        return Integer.valueOf(this.useCount.d() ? ((Integer) this.useCount.c()).intValue() : 0);
    }

    public String getValidEndDate() {
        return this.validEndDate.d() ? (String) this.validEndDate.c() : "";
    }

    public String getValidStartDate() {
        return this.validStartDate.d() ? (String) this.validStartDate.c() : "";
    }
}
