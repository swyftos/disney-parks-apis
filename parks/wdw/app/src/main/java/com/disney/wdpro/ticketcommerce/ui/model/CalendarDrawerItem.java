package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarDrawerItem implements g {
    private AgeGroup ageGroup;
    private BigDecimal bdPricePerDay;
    private BigDecimal bdPricePerTicket;
    private String dateSelectedText;
    private String endDate;
    private int numberOfDays;
    private String pricePerDay;
    private String pricePerTicket;
    private boolean requestAccessibilityFocus;
    private String startDate;
    private String ticketDates;
    private String trayOneDayFromPricing;
    private String validityDatesDisclaimer;

    public CalendarDrawerItem(String str, String str2, String str3, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, String str4, String str5, String str6, AgeGroup ageGroup, String str7) {
        this.pricePerDay = str;
        this.pricePerTicket = str2;
        this.ticketDates = str3;
        this.bdPricePerDay = bigDecimal;
        this.bdPricePerTicket = bigDecimal2;
        this.numberOfDays = i;
        this.dateSelectedText = str4;
        this.startDate = str5;
        this.endDate = str6;
        this.ageGroup = ageGroup;
        this.validityDatesDisclaimer = str7;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public BigDecimal getBdPricePerDay() {
        return this.bdPricePerDay;
    }

    public BigDecimal getBdPricePerTicket() {
        return this.bdPricePerTicket;
    }

    public String getDateSelectedText() {
        return this.dateSelectedText;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public String getPricePerDay() {
        return this.pricePerDay;
    }

    public String getPricePerTicket() {
        return this.pricePerTicket;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getTicketDates() {
        return this.ticketDates;
    }

    public String getTrayOneDayFromPricing() {
        return this.trayOneDayFromPricing;
    }

    public String getValidityDatesDisclaimer() {
        return this.validityDatesDisclaimer;
    }

    public int getViewType() {
        return 9;
    }

    public boolean isRequestAccessibilityFocus() {
        return this.requestAccessibilityFocus;
    }

    public void setAgeGroup(AgeGroup ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void setBdPricePerDay(BigDecimal bigDecimal) {
        this.bdPricePerDay = bigDecimal;
    }

    public void setBdPricePerTicket(BigDecimal bigDecimal) {
        this.bdPricePerTicket = bigDecimal;
    }

    public void setDateSelectedText(String str) {
        this.dateSelectedText = str;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public void setPricePerDay(String str) {
        this.pricePerDay = str;
    }

    public void setPricePerTicket(String str) {
        this.pricePerTicket = str;
    }

    public void setRequestAccessibilityFocus(boolean z) {
        this.requestAccessibilityFocus = z;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public void setTicketDates(String str) {
        this.ticketDates = str;
    }

    public void setTrayOneDayFromPricing(String str) {
        this.trayOneDayFromPricing = str;
    }

    public void setValidityDatesDisclaimer(String str) {
        this.validityDatesDisclaimer = str;
    }
}
