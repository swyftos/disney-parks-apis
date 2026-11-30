package com.disney.wdpro.facility.dto;

import com.disney.wdpro.facility.model.CouponDescription;
import com.disney.wdpro.facility.model.CouponTagGroup;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CouponDTO implements Serializable {
    private int availableCount;
    private String categoryId;
    private CouponDescription descriptions;
    private int displayOrder;
    private String itemlink;
    private String price;
    private String productTypeId;
    private List<CouponTagGroup> tagGroups;

    public int getAvailableCount() {
        return this.availableCount;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public CouponDescription getDescriptions() {
        return this.descriptions;
    }

    public int getDisplayOrder() {
        return this.displayOrder;
    }

    public String getItemlink() {
        return this.itemlink;
    }

    public String getPrice() {
        return this.price;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public List<CouponTagGroup> getTagGroups() {
        return this.tagGroups;
    }

    public String toString() {
        return this.availableCount + this.price + this.descriptions.toString() + this.tagGroups.toString() + this.categoryId + this.productTypeId + this.displayOrder + this.itemlink;
    }
}
