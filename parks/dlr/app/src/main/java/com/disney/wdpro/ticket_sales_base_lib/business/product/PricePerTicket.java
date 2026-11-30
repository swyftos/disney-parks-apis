package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.google.common.base.p;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@SuppressFBWarnings({"NP_PARAMETER_MUST_BE_NONNULL_BUT_MARKED_AS_NULLABLE"})
public class PricePerTicket implements Serializable {
    private static final long serialVersionUID = 1;
    private final p<Price> adultPricePerTicket;
    private final p<Price> allAgesPricePerTicket;
    private final p<Price> childPricePerTicket;
    private final p<Price> seniorPricePerTicket;

    public PricePerTicket(Price price, Price price2, Price price3, Price price4) {
        this.adultPricePerTicket = p.b(price);
        this.childPricePerTicket = p.b(price2);
        this.seniorPricePerTicket = p.b(price3);
        this.allAgesPricePerTicket = p.b(price4);
    }

    public p<Price> getAdultPricePerTicket() {
        return this.adultPricePerTicket;
    }

    public p<Price> getAllAgesPricePerTicket() {
        return this.allAgesPricePerTicket;
    }

    public p<Price> getChildPricePerTicket() {
        return this.childPricePerTicket;
    }

    public p<Price> getSeniorPricePerTicket() {
        return this.seniorPricePerTicket;
    }

    public String toString() {
        return String.format("adultPricePerTicket[%s], childPricePerTicket[%s], seniorPricePerTicket[%s], allAgesPricePerTicket[%s]", this.adultPricePerTicket, this.childPricePerTicket, this.seniorPricePerTicket, this.allAgesPricePerTicket);
    }
}
