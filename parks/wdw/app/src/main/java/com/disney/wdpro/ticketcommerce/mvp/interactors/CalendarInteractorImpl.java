package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarPricesResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketSalesDataManagerImpl;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.CalendarRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.ListOfCalendarDaysDatesResponse;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarInteractorImpl extends TicketSalesDataManagerImpl implements CalendarInteractor {
    private static final String CATEGORY = "tickets";
    private String addOn;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private String discountGroup;
    private boolean isContentMissing;
    private Calendar maxCalendarDate;
    private Map<Integer, Map<Date, CalendarDate>> numOfDaysCalendarDateMap;
    private RemoteConfiguration remoteConfiguration;
    private SellableProduct sellableProduct;

    @Inject
    public CalendarInteractorImpl(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, oVar);
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    private void addNewNumOfDaysCalendarDateMap(Map<Integer, Map<Date, CalendarDate>> map) {
        for (Map.Entry<Integer, Map<Date, CalendarDate>> entry : map.entrySet()) {
            Map<Date, CalendarDate> value = entry.getValue();
            if (this.numOfDaysCalendarDateMap.containsKey(entry.getKey())) {
                Map<Date, CalendarDate> map2 = this.numOfDaysCalendarDateMap.get(entry.getKey());
                for (Date date : map2.keySet()) {
                    if (!value.containsKey(date) || value.get(date).getEndDate() == null) {
                        value.put(date, map2.get(date));
                    }
                }
            }
            this.numOfDaysCalendarDateMap.put(entry.getKey(), value);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public CalendarInteractor.PriceCalendarResponseEvent fetchPriceCalendarData(String str, boolean z) {
        Calendar calendar = CalendarUtils.getCalendar(this.time);
        return fetchPriceCalendarData(0, str, calendar, getEndDateCalendar(calendar, 1), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public List<CalendarDate> getCalendarDatesForNumberOfDays(int i) {
        Map<Date, CalendarDate> map;
        Map<Integer, Map<Date, CalendarDate>> map2 = this.numOfDaysCalendarDateMap;
        if (map2 == null || (map = map2.get(Integer.valueOf(i))) == null) {
            return null;
        }
        return q1.j(map.values());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public TreeMap<Date, CalendarDate> getCalendarDatesMapForNumberOfDays(int i) {
        Map<Date, CalendarDate> map;
        Map<Integer, Map<Date, CalendarDate>> map2 = this.numOfDaysCalendarDateMap;
        if (map2 == null || (map = map2.get(Integer.valueOf(i))) == null) {
            return null;
        }
        return new TreeMap<>(map);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public int getCalendarWindow(Calendar calendar) {
        return getCalendarWindow((Calendar) calendar.clone(), Calendar.getInstance(calendar.getTimeZone()));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public int getCalendarWindowMod(Date date, Calendar calendar) {
        return CalendarUtils.getNumDaysBetween(date, ((Calendar) calendar.clone()).getTime());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getEndDateCalendar(Calendar calendar, int i) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, i);
        calendar2.set(5, calendar2.getActualMaximum(5));
        if (getMaxCalendarDate().before(calendar2)) {
            calendar2.add(2, -1);
            calendar2.set(5, calendar.getActualMaximum(5));
            if (calendar2.before(calendar)) {
                calendar2.setTime(getMaxCalendarDate().getTime());
            }
        }
        return calendar2;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getMaxCalendarDate() {
        if (this.maxCalendarDate == null) {
            this.maxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(this.time));
        }
        return this.maxCalendarDate;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getNextMonth(Calendar calendar) {
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(this.time);
        nowTrimedCalendar.setTime(calendar.getTime());
        nowTrimedCalendar.add(2, 1);
        return nowTrimedCalendar;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getPreviousMonth(Calendar calendar) {
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(this.time);
        nowTrimedCalendar.setTime(calendar.getTime());
        nowTrimedCalendar.add(2, -1);
        return nowTrimedCalendar;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public String getProductSpecificEndDateFromCalendar(String str, CalendarDate calendarDate) {
        if (calendarDate == null) {
            return null;
        }
        for (int i = 0; i < calendarDate.getPricesList().size(); i++) {
            CalendarPricing calendarPricing = calendarDate.getPricesList().get(i);
            if (calendarPricing.getId().equals(str)) {
                return calendarPricing.getValidityEndDate();
            }
        }
        return calendarDate.getEndDate().toString();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public String getProductSpecificStartDateFromCalendar(String str, CalendarDate calendarDate) {
        for (int i = 0; i < calendarDate.getPricesList().size(); i++) {
            CalendarPricing calendarPricing = calendarDate.getPricesList().get(i);
            if (calendarPricing.getId().equals(str)) {
                return calendarPricing.getValidityStartDate();
            }
        }
        return calendarDate.getEndDate().toString();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getStartDateCalendar(Calendar calendar, int i) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(2, i);
        calendar2.set(5, 1);
        return CalendarUtils.getNowTrimedCalendar(this.time).after(calendar2) ? CalendarUtils.getNowTrimedCalendar(this.time) : calendar2;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public CalendarDate getStartDateInCalendarList(Calendar calendar, int i) {
        Map<Date, CalendarDate> map = this.numOfDaysCalendarDateMap.get(Integer.valueOf(i));
        if (map != null) {
            return map.get(calendar.getTime());
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public void init(SellableProduct sellableProduct, boolean z) {
        if (!z || this.numOfDaysCalendarDateMap == null) {
            this.numOfDaysCalendarDateMap = t1.t();
        }
        this.sellableProduct = sellableProduct;
        this.addOn = sellableProduct.getProductKey().getAddOn();
        this.discountGroup = sellableProduct.getProductKey().getDiscountGroup();
        init();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public boolean isContentMissing() {
        return this.isContentMissing;
    }

    public int getCalendarWindow(Calendar calendar, Calendar calendar2) {
        calendar.set(11, 1);
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        return (int) TimeUnit.DAYS.convert(calendar.getTimeInMillis() - calendar2.getTimeInMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public CalendarInteractor.PriceCalendarResponseEvent fetchPriceCalendarData(int i, String str, Calendar calendar, Calendar calendar2, boolean z) {
        s.t(this.sellableProduct, "Sellable Product is null, call init() method first");
        CalendarInteractor.PriceCalendarResponseEvent priceCalendarResponseEvent = new CalendarInteractor.PriceCalendarResponseEvent();
        DisneyThemePark themePark = this.ticketCommerceConfiguration.getThemePark();
        Calendar ticketSalesSellableDate = this.ticketCommerceConfiguration.getTicketSalesSellableDate();
        if (ticketSalesSellableDate != null && ticketSalesSellableDate.compareTo(calendar) > 0) {
            calendar2.add(2, 1);
            calendar2.set(5, calendar2.getActualMaximum(5));
            calendar = ticketSalesSellableDate;
        }
        try {
            ListOfCalendarDaysDatesResponse listOfCalendarDaysDatesResponse = this.lexvasApiClient.getListOfCalendarDaysDatesResponse(CalendarRequestData.builder().destinationId(themePark.getDisneyStoreId()).category(CATEGORY).urlFriendlyId(str).storeId(themePark.getDisneyMobileStoreId()).discountGroup(this.discountGroup).startDate(calendar).endDate(calendar2).numDays(i).sellableDate(ticketSalesSellableDate).fpAvailability(z).build(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForOrionAndroid", String.class), false));
            CalendarPricesResponse calendarPricesResponse = new CalendarPricesResponse();
            addNewNumOfDaysCalendarDateMap(calendarPricesResponse.buildCalendarPrices(listOfCalendarDaysDatesResponse.getPricingCalendarList()));
            this.isContentMissing = calendarPricesResponse.isContentMissing();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            if (!CalendarUtils.isSameDate(Calendar.getInstance(), this.time.i())) {
                simpleDateFormat.setTimeZone(this.time.F());
            }
            this.maxCalendarDate.setTime(simpleDateFormat.parse(listOfCalendarDaysDatesResponse.getMaxPricingCalendarDate()));
            priceCalendarResponseEvent.setResult(true);
            if (this.isContentMissing) {
                this.crashHelper.logHandledException(new Exception("Error, calendar endpoint service content missing"));
            }
        } catch (Exception e) {
            priceCalendarResponseEvent.setException(e);
            this.crashHelper.logHandledException(e);
        }
        priceCalendarResponseEvent.setNumOfDays(i);
        priceCalendarResponseEvent.setStartDate(calendar);
        priceCalendarResponseEvent.setEndDate(calendar2);
        return priceCalendarResponseEvent;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public void init() {
        this.maxCalendarDate = getMaxCalendarDate();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor
    public Calendar getEndDateCalendar(Calendar calendar, int i, Calendar calendar2) {
        Calendar nowTrimedCalendar = (Calendar) calendar.clone();
        if (CalendarUtils.getNowTrimedCalendar(this.time).after(nowTrimedCalendar)) {
            nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(this.time);
        }
        nowTrimedCalendar.add(2, i);
        nowTrimedCalendar.set(5, nowTrimedCalendar.getActualMaximum(5));
        if (calendar2.before(nowTrimedCalendar)) {
            nowTrimedCalendar.setTime(calendar2.getTime());
        }
        return nowTrimedCalendar;
    }
}
