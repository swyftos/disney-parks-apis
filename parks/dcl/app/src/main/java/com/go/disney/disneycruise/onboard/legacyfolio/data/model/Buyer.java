package com.go.disney.disneycruise.onboard.legacyfolio.data.model;

import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Buyer {

    @SerializedName("buyerTotal")
    private String buyerTotal;

    @SerializedName("firstName")
    private String firstName;

    @SerializedName("guestId")
    private String guestId;

    @SerializedName("lastName")
    private String lastName;

    @SerializedName("stateroom")
    private String stateroom;

    @SerializedName("transactions")
    private List<MonetaryTransaction> transactions;

    public String getGuestId() {
        return this.guestId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }

    public String getStateroom() {
        return this.stateroom;
    }

    public BigDecimal getBuyerTotal() {
        return new BigDecimal(this.buyerTotal);
    }

    public boolean hasTransactions() {
        return !CollectionsUtils.isNullOrEmpty(this.transactions);
    }

    public List<MonetaryTransaction> getTransactions() {
        if (this.transactions == null) {
            this.transactions = new ArrayList();
        }
        return this.transactions;
    }
}
