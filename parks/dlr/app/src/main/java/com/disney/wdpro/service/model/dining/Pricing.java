package com.disney.wdpro.service.model.dining;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class Pricing implements Serializable {
    private static final long serialVersionUID = 1;
    private String currency;
    private String gratuity;
    private String subtotal;
    private String tax;
    private boolean taxIncluded;
    private String total;

    public String getCurrency() {
        return this.currency;
    }

    public String getGratuity() {
        return this.gratuity;
    }

    public String getSubtotal() {
        return this.subtotal;
    }

    public String getTax() {
        return this.tax;
    }

    public String getTotal() {
        return this.total;
    }

    public boolean isTaxIncluded() {
        return this.taxIncluded;
    }
}
