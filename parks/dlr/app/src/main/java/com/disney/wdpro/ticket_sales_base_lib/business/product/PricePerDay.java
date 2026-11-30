package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.google.common.base.p;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_PARAMETER_MUST_BE_NONNULL_BUT_MARKED_AS_NULLABLE"})
public class PricePerDay implements Serializable {
    private static final long serialVersionUID = 1;
    private final p<Price> adultPricePerDay;
    private final p<Price> childPricePerDay;

    public PricePerDay(Price price, Price price2) {
        this.adultPricePerDay = p.b(price);
        this.childPricePerDay = p.b(price2);
    }

    public p<Price> getAdultPricePerDay() {
        return this.adultPricePerDay;
    }

    public p<Price> getChildPricePerDay() {
        return this.childPricePerDay;
    }

    public String toString() {
        return String.format("adultPricePerDay[%s], childPricePerDay[%s]", this.adultPricePerDay, this.childPricePerDay);
    }
}
