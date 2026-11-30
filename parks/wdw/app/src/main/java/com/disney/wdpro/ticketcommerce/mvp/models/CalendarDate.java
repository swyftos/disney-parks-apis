package com.disney.wdpro.ticketcommerce.mvp.models;

import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarDate implements Comparable<CalendarDate> {
    private boolean available;
    private final Date currentDate;
    private final Date endDate;
    private final boolean fpAvailability;
    private BigDecimal highestPrice;
    private BigDecimal highestPricePerDay;
    private BigDecimal lowestPrice;
    private BigDecimal lowestPricePerDay;
    private final Map<AgeGroup, CalendarPricing> pricePerAgeGroup;
    private final List<CalendarPricing> pricesList;
    private final Date startDate;
    private boolean stopSale;

    public static class Builder {
        private boolean available;
        private Date currentDate;
        private Date endDate;
        private boolean fpAvailability;
        private BigDecimal highestPrice;
        private BigDecimal highestPricePerDay;
        private BigDecimal lowestPrice;
        private BigDecimal lowestPricePerDay;
        private Map<AgeGroup, CalendarPricing> pricePerAgeGroup = t1.t();
        private List<CalendarPricing> pricesList;
        private Date startDate;
        private boolean stopSale;

        public CalendarDate build() {
            return new CalendarDate(this);
        }

        public BigDecimal getHighestPrice() {
            return this.highestPrice;
        }

        public BigDecimal getHighestPricePerDay() {
            return this.highestPricePerDay;
        }

        public BigDecimal getLowestPrice() {
            return this.lowestPrice;
        }

        public BigDecimal getLowestPricePerDay() {
            return this.lowestPricePerDay;
        }

        public Builder setAvailability(boolean z) {
            this.available = z;
            return this;
        }

        public Builder setCurrentDate(Date date) {
            this.currentDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }

        public Builder setEndDate(Date date) {
            this.endDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }

        public Builder setFpAvailability(boolean z) {
            this.fpAvailability = z;
            return this;
        }

        public Builder setHighestPrice(BigDecimal bigDecimal) {
            this.highestPrice = bigDecimal;
            return this;
        }

        public Builder setHighestPricePerDay(BigDecimal bigDecimal) {
            this.highestPricePerDay = bigDecimal;
            return this;
        }

        public Builder setLowestPrice(BigDecimal bigDecimal) {
            this.lowestPrice = bigDecimal;
            return this;
        }

        public Builder setLowestPricePerDay(BigDecimal bigDecimal) {
            this.lowestPricePerDay = bigDecimal;
            return this;
        }

        public Builder setPricePerAgeGroup(Map<AgeGroup, CalendarPricing> map) {
            this.pricePerAgeGroup = map;
            return this;
        }

        public Builder setPricesList(List<CalendarPricing> list) {
            this.pricesList = list;
            return this;
        }

        public Builder setStartDate(Date date) {
            this.startDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }

        public Builder setStopSale(boolean z) {
            this.stopSale = z;
            return this;
        }
    }

    public Date getCurrentDate() {
        Date date = this.currentDate;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public Date getEndDate() {
        Date date = this.endDate;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public BigDecimal getHighestPrice() {
        return this.highestPrice;
    }

    public BigDecimal getHighestPricePerDay() {
        return this.highestPricePerDay;
    }

    public BigDecimal getLowestPrice() {
        return this.lowestPrice;
    }

    public BigDecimal getLowestPricePerDay() {
        return this.lowestPricePerDay;
    }

    public Map<AgeGroup, CalendarPricing> getPricePerAgeGroup() {
        return this.pricePerAgeGroup;
    }

    public List<CalendarPricing> getPricesList() {
        return this.pricesList;
    }

    public Date getStartDate() {
        Date date = this.startDate;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public boolean isAvailable() {
        return this.available;
    }

    public boolean isFpAvailability() {
        return this.fpAvailability;
    }

    public boolean isStopSale() {
        return this.stopSale;
    }

    public void setHighestPrice(BigDecimal bigDecimal) {
        this.highestPrice = bigDecimal;
    }

    public void setHighestPricePerDay(BigDecimal bigDecimal) {
        this.highestPricePerDay = bigDecimal;
    }

    public void setLowestPrice(BigDecimal bigDecimal) {
        this.lowestPrice = bigDecimal;
    }

    public void setLowestPricePerDay(BigDecimal bigDecimal) {
        this.lowestPricePerDay = bigDecimal;
    }

    private CalendarDate(Builder builder) {
        this.currentDate = builder.currentDate;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.pricePerAgeGroup = builder.pricePerAgeGroup;
        this.pricesList = builder.pricesList;
        this.fpAvailability = builder.fpAvailability;
        this.lowestPricePerDay = builder.lowestPricePerDay;
        this.highestPricePerDay = builder.highestPricePerDay;
        this.lowestPrice = builder.lowestPrice;
        this.highestPrice = builder.highestPrice;
        this.available = builder.available;
        this.stopSale = builder.stopSale;
    }

    @Override // java.lang.Comparable
    public int compareTo(CalendarDate calendarDate) {
        return getStartDate().compareTo(calendarDate.getStartDate());
    }
}
