package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.dates.PricingCalendar;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ListOfCalendarDaysDatesResponse {
    private String maxPricingCalendarDate;

    @SerializedName("pricingCalendar")
    private List<PricingCalendar> pricingCalendarList;

    public String getMaxPricingCalendarDate() {
        return this.maxPricingCalendarDate;
    }

    public List<PricingCalendar> getPricingCalendarList() {
        return this.pricingCalendarList;
    }
}
