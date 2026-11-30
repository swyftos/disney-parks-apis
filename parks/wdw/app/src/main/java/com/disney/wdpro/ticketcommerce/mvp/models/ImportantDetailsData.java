package com.disney.wdpro.ticketcommerce.mvp.models;

import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantDetailsData {
    private Date endDate;
    private Map<String, MobilePolicy> mobilePolicyMap;
    private int numberOfDays;
    private Date startDate;

    public static class Builder {
        private Date endDate;
        private Map<String, MobilePolicy> mobilePolicyMap;
        private int numberOfDays;
        private Date startDate;

        public ImportantDetailsData build() {
            return new ImportantDetailsData(this);
        }

        public Builder setEndDate(Date date) {
            this.endDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }

        public Builder setMobilePolicyMap(Map<String, MobilePolicy> map) {
            this.mobilePolicyMap = map;
            return this;
        }

        public Builder setNumberOfDays(int i) {
            this.numberOfDays = i;
            return this;
        }

        public Builder setStartDate(Date date) {
            this.startDate = date != null ? new Date(date.getTime()) : null;
            return this;
        }
    }

    public ImportantDetailsData(Builder builder) {
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.numberOfDays = builder.numberOfDays;
        this.mobilePolicyMap = builder.mobilePolicyMap;
    }

    public Date getEndDate() {
        Date date = this.endDate;
        return date == null ? date : (Date) date.clone();
    }

    public Map<String, MobilePolicy> getMobilePolicyMap() {
        return this.mobilePolicyMap;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public Date getStartDate() {
        Date date = this.startDate;
        return date == null ? date : (Date) date.clone();
    }
}
