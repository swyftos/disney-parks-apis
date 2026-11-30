package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class PartySelectItem implements Serializable {
    private static final long serialVersionUID = 1;
    private String addon;
    private String ageGroup;
    private boolean flex;
    private String id;
    private boolean maxPass;
    private int numberOfDays;
    private String sku;
    private String validityEndDate;
    private p<Boolean> stopSale = p.a();
    private p<Pricing> modificationPrice = p.a();

    public String getAddon() {
        return this.addon;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public String getId() {
        return this.id;
    }

    public p<Pricing> getModificationPrice() {
        p<Pricing> pVar = this.modificationPrice;
        return pVar == null ? p.a() : pVar;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public String getSku() {
        return this.sku;
    }

    public p<Boolean> getStopSale() {
        return this.stopSale;
    }

    public String getValidityEndDate() {
        return this.validityEndDate;
    }

    public boolean isFlex() {
        return this.flex;
    }

    public boolean isMaxPass() {
        return this.maxPass;
    }

    public void setAgeGroup(String str) {
        this.ageGroup = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setModificationPrice(p<Pricing> pVar) {
        this.modificationPrice = pVar;
    }

    public void setStopSale(p<Boolean> pVar) {
        this.stopSale = pVar;
    }
}
