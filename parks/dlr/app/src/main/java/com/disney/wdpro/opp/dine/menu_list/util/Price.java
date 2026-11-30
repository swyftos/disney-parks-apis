package com.disney.wdpro.opp.dine.menu_list.util;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class Price {
    private String cents;
    private boolean isAlcoholic;
    private String price;
    private PriceType priceType;

    public enum PriceType {
        ALCOHOLIC_BEVERAGE,
        BOTTLE,
        GLASS,
        SERVING
    }

    public Price(String str, PriceType priceType, boolean z) {
        assignValues(str);
        this.priceType = priceType;
        this.isAlcoholic = z;
    }

    private void assignValues(String str) {
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 2) {
                this.price = strArrSplit[0];
                this.cents = "." + strArrSplit[1];
                return;
            }
        }
        this.price = str;
    }

    public String getCents() {
        String str = this.cents;
        return str == null ? ".00" : str;
    }

    public String getPrice() {
        return this.price;
    }

    public PriceType getPriceType() {
        return this.priceType;
    }

    public boolean isAlcoholic() {
        return this.isAlcoholic;
    }
}
