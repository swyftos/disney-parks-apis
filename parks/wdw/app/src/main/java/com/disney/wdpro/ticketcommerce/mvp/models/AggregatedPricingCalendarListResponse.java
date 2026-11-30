package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.AggregatedPricingCalendar;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class AggregatedPricingCalendarListResponse {
    private ProductPricing buildProductPricing(Pricing pricing) {
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(pricing.getCurrency());
        builder.setSubtotal(new BigDecimal(pricing.getSubtotal()));
        builder.setTax(new BigDecimal(pricing.getTax()));
        builder.setTotal(new BigDecimal(pricing.getTotal()));
        if (pricing.getPartySelectMap().d()) {
            builder.setPartySelectMap((Map) pricing.getPartySelectMap().c());
        }
        return builder.build();
    }

    private List<PricingPerSku> buildProductPricingPerSku(List<com.disney.wdpro.ticketsandpasses.service.model.evas.PricingPerSku> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        for (com.disney.wdpro.ticketsandpasses.service.model.evas.PricingPerSku pricingPerSku : list) {
            Pricing pricing = pricingPerSku.getPricing();
            ProductPricing.Builder builder2 = new ProductPricing.Builder();
            builder2.setCurrency(pricing.getCurrency());
            builder2.setSubtotal(new BigDecimal(pricing.getSubtotal()));
            builder2.setTax(new BigDecimal(pricing.getTax()));
            builder2.setTotal(new BigDecimal(pricing.getTotal()));
            if (pricing.getPartySelectMap().d()) {
                builder2.setPartySelectMap((Map) pricing.getPartySelectMap().c());
            }
            builder.setSku(pricingPerSku.getSku());
            builder.setAgeGroup(pricingPerSku.getAgeGroup());
            builder.setPricing(builder2.build());
            arrayListI.add(builder.build());
        }
        return arrayListI;
    }

    public Map<Date, ModsCalendarDate> buildPricingCalendarList(List<AggregatedPricingCalendar> list, x xVar) throws ParseException {
        HashMap mapT = t1.t();
        if (list != null) {
            for (AggregatedPricingCalendar aggregatedPricingCalendar : list) {
                if (aggregatedPricingCalendar.getValidityStartDate() != null) {
                    ModsCalendarDate.Builder builder = new ModsCalendarDate.Builder();
                    Date date = new SimpleDateFormat("yyyy-MM-dd").parse(aggregatedPricingCalendar.getValidityStartDate());
                    builder.setValidityStartDate(date);
                    if (aggregatedPricingCalendar.getValidityEndDate() != null) {
                        builder.setValidityEndDate(new SimpleDateFormat("yyyy-MM-dd").parse(aggregatedPricingCalendar.getValidityEndDate()));
                    }
                    builder.setStopSale(aggregatedPricingCalendar.isStopSale());
                    builder.setFpAvailability(aggregatedPricingCalendar.isFpAvailability());
                    if (aggregatedPricingCalendar.getPricing() != null) {
                        builder.setPricing(buildProductPricing(aggregatedPricingCalendar.getPricing()));
                    }
                    builder.setPricingPerSku(buildProductPricingPerSku(aggregatedPricingCalendar.getPricingPerSKU()));
                    mapT.put(date, builder.build());
                }
            }
        }
        return mapT;
    }
}
