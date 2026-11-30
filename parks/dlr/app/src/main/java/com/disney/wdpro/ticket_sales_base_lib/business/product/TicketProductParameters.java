package com.disney.wdpro.ticket_sales_base_lib.business.product;

import com.google.common.base.s;
import com.google.common.collect.e1;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class TicketProductParameters {
    private final e1<AddOnOption> addOnOptionsSet;
    private String discountGroupType;
    private final int numAdultTickets;
    private final int numAllAgesTickets;
    private final int numChildTickets;
    private final int numSeniorTickets;
    private final int numberOfDays;
    private final Calendar selectedDate;
    private final String ticketProductType;
    private final String tier;

    public static class Builder {
        private static final int VALUE_NOT_SET = 0;
        private e1<AddOnOption> addOnOptionsSet;
        private String discountGroupType;
        private Calendar selectedDate;
        private TicketProductType ticketProductType;
        private String tier;
        private int numAdultTickets = 0;
        private int numChildTickets = 0;
        private int numAllAgesTickets = 0;
        private int numSeniorTickets = 0;
        private int numberOfDays = 0;
        private final e1.a<AddOnOption> addOnOptionsBuilder = e1.m();

        public Builder addAddOnOption(AddOnOption addOnOption) {
            s.t(addOnOption, "addOnOption == null");
            this.addOnOptionsBuilder.i(addOnOption);
            return this;
        }

        public TicketProductParameters build() throws IllegalArgumentException, NullPointerException {
            s.t(this.ticketProductType, "ticketProductType == null");
            s.t(this.discountGroupType, "discountGroupType == null");
            s.e(this.numAdultTickets >= 0, "numAdultTickets < 0");
            s.e(this.numChildTickets >= 0, "numChildTickets < 0");
            s.e(this.numSeniorTickets >= 0, "numSeniorTickets < 0");
            s.e(this.numAllAgesTickets >= 0, "numAllAgesTickets < 0");
            this.addOnOptionsSet = this.addOnOptionsBuilder.n();
            return new TicketProductParameters(this);
        }

        public Builder setDiscountGroupType(String str) {
            this.discountGroupType = str;
            return this;
        }

        public Builder setNumAdultTickets(int i) {
            this.numAdultTickets = i;
            return this;
        }

        public Builder setNumAllAgesTickets(int i) {
            this.numAllAgesTickets = i;
            return this;
        }

        public Builder setNumChildTickets(int i) {
            this.numChildTickets = i;
            return this;
        }

        public Builder setNumSeniorTickets(int i) {
            this.numSeniorTickets = i;
            return this;
        }

        public Builder setNumberOfDays(int i) {
            this.numberOfDays = i;
            return this;
        }

        public Builder setSelectedDate(Calendar calendar) {
            this.selectedDate = calendar;
            return this;
        }

        public Builder setTicketProductType(TicketProductType ticketProductType) {
            this.ticketProductType = ticketProductType;
            return this;
        }

        public Builder setTier(String str) {
            this.tier = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public e1<AddOnOption> getAddOnOptions() {
        return this.addOnOptionsSet;
    }

    public String getDiscountGroupType() {
        return this.discountGroupType;
    }

    public int getNumAdultTickets() {
        return this.numAdultTickets;
    }

    public int getNumAllAgesTickets() {
        return this.numAllAgesTickets;
    }

    public int getNumChildTickets() {
        return this.numChildTickets;
    }

    public int getNumSeniorTickets() {
        return this.numSeniorTickets;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public Calendar getSelectedDate() {
        return this.selectedDate;
    }

    public String getTicketProductType() {
        return this.ticketProductType;
    }

    public String getTier() {
        return this.tier;
    }

    public void setDiscountGroupType(String str) {
        this.discountGroupType = str;
    }

    public String toString() {
        return String.format("[DG[%s],c[%d],a[%d],%dD,P[%s],AO[%s],T[%s]", this.discountGroupType, Integer.valueOf(this.numChildTickets), Integer.valueOf(this.numAdultTickets), Integer.valueOf(this.numberOfDays), this.ticketProductType, this.addOnOptionsSet, this.tier);
    }

    private TicketProductParameters(Builder builder) {
        this.ticketProductType = builder.ticketProductType.getProductId();
        this.discountGroupType = builder.discountGroupType;
        this.numAdultTickets = builder.numAdultTickets;
        this.numChildTickets = builder.numChildTickets;
        this.numSeniorTickets = builder.numSeniorTickets;
        this.numAllAgesTickets = builder.numAllAgesTickets;
        this.numberOfDays = builder.numberOfDays;
        this.addOnOptionsSet = builder.addOnOptionsSet;
        this.tier = builder.tier;
        this.selectedDate = builder.selectedDate;
    }
}
