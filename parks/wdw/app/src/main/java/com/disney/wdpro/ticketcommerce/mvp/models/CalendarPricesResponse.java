package com.disney.wdpro.ticketcommerce.mvp.models;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.dates.CalendarDates;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.dates.PriceCalendar;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.dates.PricingCalendar;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.t1;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarPricesResponse {
    private boolean contentMissing;

    private CalendarPricing createCalendarPricing(PriceCalendar priceCalendar, String str, List<CalendarDates> list) {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        decimalFormat.setParseBigDecimal(true);
        AgeGroup ageGroupFromString = AgeGroup.fromString(priceCalendar.getAgeGroup());
        CalendarPricing.Builder builder = new CalendarPricing.Builder();
        BigDecimal bigDecimal = (BigDecimal) decimalFormat.parse(priceCalendar.getPricePerDay(), new ParsePosition(0));
        BigDecimal bigDecimal2 = (BigDecimal) decimalFormat.parse(priceCalendar.getSubtotal(), new ParsePosition(0));
        BigDecimal bigDecimal3 = (BigDecimal) decimalFormat.parse(priceCalendar.getTax(), new ParsePosition(0));
        builder.setId(priceCalendar.getId()).setProductPricing(new ProductPricing.Builder().setSubtotal(bigDecimal2).setTax(bigDecimal3).setTotal(bigDecimal2.add(bigDecimal3)).setCurrency(str).build()).setValidityStartDate(priceCalendar.getValidityStartDate()).setValidityEndDate(priceCalendar.getValidityEndDate()).setPricePerDay(bigDecimal).setAgeGroup(ageGroupFromString).setIsStopsSale(priceCalendar.isStopSale()).setAvailable(determineProductAvailability(priceCalendar, list)).setEnabled(priceCalendar.isEnabled());
        return builder.build();
    }

    private List<CalendarPricing> createCalendarPricingList(List<PriceCalendar> list, String str, List<CalendarDates> list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<PriceCalendar> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(createCalendarPricing(it.next(), str, list2));
            }
        }
        return arrayList;
    }

    private Map<AgeGroup, CalendarPricing> createCalendarPricingMap(List<PriceCalendar> list, String str, List<CalendarDates> list2) {
        HashMap mapT = t1.t();
        if (list != null) {
            for (PriceCalendar priceCalendar : list) {
                mapT.put(AgeGroup.fromString(priceCalendar.getAgeGroup()), createCalendarPricing(priceCalendar, str, list2));
            }
        }
        return mapT;
    }

    private boolean determineProductAvailability(PriceCalendar priceCalendar, List<CalendarDates> list) {
        if (priceCalendar.getValidityStartDate().equals(priceCalendar.getValidityEndDate())) {
            return priceCalendar.isAvailable();
        }
        boolean zIsAvailable = false;
        for (int i = 0; i < list.size(); i++) {
            if (priceCalendar.getValidityEndDate().equals(list.get(i).getValidityStartDate())) {
                CalendarDates calendarDates = list.get(i);
                for (int i2 = 0; i2 < calendarDates.getPriceList().size(); i2++) {
                    PriceCalendar priceCalendar2 = (PriceCalendar) calendarDates.getPriceList().get(i2);
                    if (priceCalendar2.getId().equals(priceCalendar.getId())) {
                        if (!priceCalendar.isAvailable() || !priceCalendar2.isAvailable()) {
                            zIsAvailable = false;
                            break;
                        }
                        zIsAvailable = true;
                        break;
                    }
                }
            } else {
                zIsAvailable = priceCalendar.isAvailable();
            }
        }
        return zIsAvailable;
    }

    private Date parseCalendarDate(String str) throws ParseException {
        if (y.b(str)) {
            return null;
        }
        return new SimpleDateFormat("yyyy-MM-dd").parse(str);
    }

    public Map<Integer, Map<Date, CalendarDate>> buildCalendarPrices(List<PricingCalendar> list) throws ParseException {
        s.s(list);
        HashMap mapT = t1.t();
        for (PricingCalendar pricingCalendar : list) {
            if (com.disney.wdpro.commons.utils.d.a(pricingCalendar.getDateList())) {
                this.contentMissing = true;
            } else {
                HashMap mapT2 = t1.t();
                CalendarDate.Builder builder = new CalendarDate.Builder();
                for (CalendarDates calendarDates : pricingCalendar.getDateList()) {
                    builder.setCurrentDate(parseCalendarDate(calendarDates.getDate())).setStartDate(parseCalendarDate(calendarDates.getValidityStartDate())).setEndDate(parseCalendarDate(calendarDates.getValidityEndDate())).setFpAvailability(calendarDates.isFpAvailability()).setAvailability(calendarDates.isAvailable()).setStopSale(calendarDates.isStopSale());
                    builder.setPricesList(createCalendarPricingList(calendarDates.getPriceList(), calendarDates.getCurrency(), pricingCalendar.getDateList()));
                    builder.setPricePerAgeGroup(createCalendarPricingMap(calendarDates.getPriceList(), calendarDates.getCurrency(), pricingCalendar.getDateList()));
                    if (calendarDates.getLowestPricePerDay() != null) {
                        builder.setLowestPricePerDay(new BigDecimal(calendarDates.getLowestPricePerDay()));
                    }
                    if (calendarDates.getHighestPrice() != null) {
                        builder.setHighestPricePerDay(new BigDecimal(calendarDates.getHighestPricePerDay()));
                    }
                    if (calendarDates.getLowestPrice() != null) {
                        builder.setLowestPrice(new BigDecimal(calendarDates.getLowestPrice()));
                    }
                    if (calendarDates.getHighestPrice() != null) {
                        builder.setHighestPrice(new BigDecimal(calendarDates.getHighestPrice()));
                    }
                    mapT2.put(parseCalendarDate(calendarDates.getValidityStartDate()), builder.build());
                }
                mapT.put(Integer.valueOf(pricingCalendar.getNumDays()), mapT2);
            }
        }
        return mapT;
    }

    public boolean isContentMissing() {
        return this.contentMissing;
    }
}
