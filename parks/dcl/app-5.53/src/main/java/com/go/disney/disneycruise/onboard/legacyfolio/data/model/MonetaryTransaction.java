package com.go.disney.disneycruise.onboard.legacyfolio.data.model;

import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.math.BigDecimal;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MonetaryTransaction {

    @SerializedName("amount")
    private String amount;

    @SerializedName(WebConstants.DATE)
    private String dateStr;

    @SerializedName("description")
    private String description;

    @SerializedName("time")
    private String timeStr;

    @SerializedName("type")
    private String type;

    public Type getType() {
        return Type.get(this.type);
    }

    public BigDecimal getAmount() {
        return new BigDecimal(this.amount);
    }

    public Date getDate() {
        return DateUtils.parseLocalDateTime(this.dateStr, this.timeStr);
    }

    public String getDescription() {
        return this.description;
    }

    public enum Type {
        PURCHASE("Purchase"),
        PAYMENT("Payment"),
        DEBIT("Debit"),
        CREDIT("Credit");

        private final String name;

        Type(String type) {
            this.name = type;
        }

        public static Type get(String type) {
            for (Type type2 : values()) {
                if (type.equals(type2.name)) {
                    return type2;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }
}
