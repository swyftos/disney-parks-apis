package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarParams {
    private Calendar calendar;
    private CalendarItem calendarItem;
    private String calendarSectionDescription;
    private String calendarSectionLink;
    private String calendarSectionLinkText;
    private String calendarSectionTitle;
    private DayItem dayItem;
    private String facilityId;
    private boolean fpAvailability;
    private boolean isCalendarItemVisible;
    private String lowestRate;
    private int numberOfDays;
    private List<PartyMixItem> partyMixItemList;
    private SellableProduct sellableProduct;
    private BigDecimal subtotal;
    private BigDecimal tax;

    public static final class Builder {
        private Calendar calendar;
        private CalendarItem calendarItem;
        private String calendarSectionDescription;
        private String calendarSectionLink;
        private String calendarSectionLinkText;
        private String calendarSectionTitle;
        private DayItem dayItem;
        private String facilityId;
        private boolean fpAvailability;
        private boolean isCalendarItemVisible;
        private String lowestRate;
        private int numberOfDays;
        private List<PartyMixItem> partyMixItemList;
        private SellableProduct sellableProduct;
        private BigDecimal subtotal;
        private BigDecimal tax;

        public CalendarParams build() {
            return new CalendarParams(this);
        }

        public Builder setCalendarItemVisible(boolean z) {
            this.isCalendarItemVisible = z;
            return this;
        }

        public Builder withCalendar(Calendar calendar) {
            this.calendar = calendar;
            return this;
        }

        public Builder withCalendarItem(CalendarItem calendarItem) {
            this.calendarItem = calendarItem;
            return this;
        }

        public Builder withCalendarSectionDescription(String str) {
            this.calendarSectionDescription = str;
            return this;
        }

        public Builder withCalendarSectionLink(String str) {
            this.calendarSectionLink = str;
            return this;
        }

        public Builder withCalendarSectionLinkText(String str) {
            this.calendarSectionLinkText = str;
            return this;
        }

        public Builder withCalendarSectionTitle(String str) {
            this.calendarSectionTitle = str;
            return this;
        }

        public Builder withDayItem(DayItem dayItem) {
            this.dayItem = dayItem;
            return this;
        }

        public Builder withFacilityId(String str) {
            this.facilityId = str;
            return this;
        }

        public Builder withFpAvailability(boolean z) {
            this.fpAvailability = z;
            return this;
        }

        public Builder withLowestRate(String str) {
            this.lowestRate = str;
            return this;
        }

        public Builder withNumberOfDays(int i) {
            this.numberOfDays = i;
            return this;
        }

        public Builder withPartyMixItems(List<PartyMixItem> list) {
            this.partyMixItemList = list;
            return this;
        }

        public Builder withSellableProduct(SellableProduct sellableProduct) {
            this.sellableProduct = sellableProduct;
            return this;
        }

        public Builder withSubtotal(BigDecimal bigDecimal) {
            this.subtotal = bigDecimal;
            return this;
        }

        public Builder withTax(BigDecimal bigDecimal) {
            this.tax = bigDecimal;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    public CalendarItem getCalendarItem() {
        return this.calendarItem;
    }

    public String getCalendarSectionDescription() {
        return this.calendarSectionDescription;
    }

    public String getCalendarSectionLink() {
        return this.calendarSectionLink;
    }

    public String getCalendarSectionLinkText() {
        return this.calendarSectionLinkText;
    }

    public String getCalendarSectionTitle() {
        return this.calendarSectionTitle;
    }

    public DayItem getDayItem() {
        return this.dayItem;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public String getLowestRate() {
        return this.lowestRate;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public List<PartyMixItem> getPartyMixItemList() {
        return this.partyMixItemList;
    }

    public SellableProduct getSellableProduct() {
        return this.sellableProduct;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public BigDecimal getTax() {
        return this.tax;
    }

    public boolean isCalendarItemVisible() {
        return this.isCalendarItemVisible;
    }

    public boolean isFpAvailability() {
        return this.fpAvailability;
    }

    private CalendarParams(Builder builder) {
        this.numberOfDays = builder.numberOfDays;
        this.lowestRate = builder.lowestRate;
        this.calendarSectionTitle = builder.calendarSectionTitle;
        this.calendarSectionDescription = builder.calendarSectionDescription;
        this.calendarSectionLinkText = builder.calendarSectionLinkText;
        this.calendarSectionLink = builder.calendarSectionLink;
        this.isCalendarItemVisible = builder.isCalendarItemVisible;
        this.calendar = builder.calendar;
        this.calendarItem = builder.calendarItem;
        this.partyMixItemList = builder.partyMixItemList;
        this.tax = builder.tax;
        this.subtotal = builder.subtotal;
        this.sellableProduct = builder.sellableProduct;
        this.facilityId = builder.facilityId;
        this.dayItem = builder.dayItem;
        this.fpAvailability = builder.fpAvailability;
    }
}
