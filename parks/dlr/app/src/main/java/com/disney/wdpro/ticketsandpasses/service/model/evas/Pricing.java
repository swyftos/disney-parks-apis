package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Pricing implements Serializable {
    private static final long serialVersionUID = 1;
    private int commission;
    private p<Map<String, PartySelectItem>> partySelectMap;
    private p<String> subtotal = p.a();
    private p<String> currency = p.a();
    private p<String> tax = p.a();
    private p<String> total = p.a();
    private p<String> pricePerDay = p.a();

    public int getCommission() {
        return this.commission;
    }

    public String getCurrency() {
        p<String> pVar = this.currency;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public p<Map<String, PartySelectItem>> getPartySelectMap() {
        p<Map<String, PartySelectItem>> pVar = this.partySelectMap;
        return pVar == null ? p.a() : pVar;
    }

    public p<String> getPricePerDay() {
        p<String> pVar = this.pricePerDay;
        return pVar == null ? p.a() : pVar;
    }

    public String getSubtotal() {
        p<String> pVar = this.subtotal;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getTax() {
        p<String> pVar = this.tax;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getTotal() {
        p<String> pVar = this.total;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public void setSubtotal(String str) {
        this.subtotal = p.e(str);
    }
}
