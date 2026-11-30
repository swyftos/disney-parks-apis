package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class UpgradeProduct implements Serializable {
    private static final long serialVersionUID = 1;
    private BigDecimal deposit;
    private String id;
    private boolean isBase;
    private boolean monthlyPaymentEligible;
    private BigDecimal pricePerMonth;
    private p<Map<String, String>> relatedProductInstances = p.a();
    private BigDecimal subTotalPrice;
    private BigDecimal tax;
    private BigDecimal totalPrice;

    public BigDecimal getDeposit() {
        return this.deposit;
    }

    public String getId() {
        return this.id;
    }

    public BigDecimal getPricePerMonth() {
        return this.pricePerMonth;
    }

    public Map<String, String> getRelatedProductInstances() {
        return (Map) this.relatedProductInstances.g(q1.t());
    }

    public BigDecimal getSubTotalPrice() {
        return this.subTotalPrice;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public BigDecimal getTotalPrice() {
        return this.totalPrice;
    }

    public boolean isBase() {
        return this.isBase;
    }

    public boolean isMonthlyPaymentEligible() {
        return this.monthlyPaymentEligible;
    }
}
