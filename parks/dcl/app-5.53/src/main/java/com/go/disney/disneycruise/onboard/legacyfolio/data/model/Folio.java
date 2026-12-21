package com.go.disney.disneycruise.onboard.legacyfolio.data.model;

import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Folio {

    @SerializedName("guests")
    private List<Buyer> buyers;

    @SerializedName("creditCardOnFile")
    private boolean creditCardOnFile;

    @SerializedName("payments")
    private List<MonetaryTransaction> payments;

    @SerializedName("totalBalance")
    private String totalBalance;

    @SerializedName("totalCharges")
    private String totalCharges;

    @SerializedName("totalPayment")
    private String totalPayment;

    public BigDecimal getTotalBalance() {
        return new BigDecimal(this.totalBalance);
    }

    public BigDecimal getTotalCharges() {
        return new BigDecimal(this.totalCharges);
    }

    public BigDecimal getTotalPayment() {
        return new BigDecimal(this.totalPayment);
    }

    public boolean hasCreditCardOnFile() {
        return this.creditCardOnFile;
    }

    public boolean hasPayments() {
        return !CollectionsUtils.isNullOrEmpty(this.payments);
    }

    public List<MonetaryTransaction> getPayments() {
        if (this.payments == null) {
            this.payments = new ArrayList();
        }
        return this.payments;
    }

    public boolean hasBuyers() {
        return !CollectionsUtils.isNullOrEmpty(this.buyers);
    }

    public List<Buyer> getBuyers() {
        if (this.buyers == null) {
            this.buyers = new ArrayList();
        }
        return this.buyers;
    }
}
