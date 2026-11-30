package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInfoHelper;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMixItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.util.CalendarHeaderDateHelper;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarDelegateImpl implements CalendarDelegate {
    protected final com.disney.wdpro.commons.utils.a appVersionUtils;
    protected CalendarInteractor calendarInteractor;
    protected CouchbaseResourceManager couchbaseResourceManager;
    protected Calendar currentCalendar;
    protected Calendar currentVisibleMonth;
    protected SimpleDateFormat datesMapFormatter = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    protected final RemoteConfiguration remoteConfiguration;
    protected TicketCommerceResourceProvider ticketCommerceResourceProvider;
    protected final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup = iArr;
            try {
                iArr[AgeGroup.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[AgeGroup.ADULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface ChangeMonthListener {
        void onChangeMonth();
    }

    public interface ScreenListener {
        void onRefreshWithCalendar();

        void onRefreshWithoutCalendar();
    }

    public interface SelectedTicketListener {
        void onError();

        void onSelectedFlexTicket(ConfigureTicketSelection configureTicketSelection);

        void onSelectedTicket(ConfigureTicketSelection configureTicketSelection);
    }

    public interface SetupCalendarListener {
        void onChangeCalendarTitle(CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem);

        void onContinueFlow();

        void onShowCalendar(CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem, CalendarItem calendarItem);
    }

    @Inject
    public CalendarDelegateImpl(CalendarInteractor calendarInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.calendarInteractor = calendarInteractor;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.time = xVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    private void fetchCalendarData(int i, String str, Calendar calendar, Calendar calendar2, CalendarItem calendarItem, ChangeMonthListener changeMonthListener, boolean z) {
        this.calendarInteractor.fetchPriceCalendarData(i, str, calendar, calendar2, z);
        calendarItem.setLoadingMonth(i, calendar, calendar2);
        changeMonthListener.onChangeMonth();
    }

    private void fetchInitialCalendarData(int i, String str, CalendarItem calendarItem, Calendar calendar, ChangeMonthListener changeMonthListener, boolean z) {
        Calendar startDateCalendar = this.calendarInteractor.getStartDateCalendar(calendar, -1);
        if (calendarItem.isMonthLoaded(i, startDateCalendar.getTime()) || calendarItem.isMonthLoading(i, startDateCalendar.getTime())) {
            startDateCalendar = this.calendarInteractor.getStartDateCalendar(calendar, 0);
        }
        Calendar endDateCalendar = this.calendarInteractor.getEndDateCalendar(calendar, 1);
        if (calendarItem.isMonthLoaded(i, endDateCalendar.getTime()) || calendarItem.isMonthLoading(i, endDateCalendar.getTime())) {
            endDateCalendar = this.calendarInteractor.getEndDateCalendar(calendar, 0);
        }
        fetchCalendarData(i, str, startDateCalendar, endDateCalendar, calendarItem, changeMonthListener, z);
    }

    private CalendarItem getCalendarItem(int i, Calendar calendar) {
        this.currentVisibleMonth = calendar == null ? CalendarUtils.getCalendar(this.time) : calendar;
        return new CalendarItem(i, new SimpleDateFormat(CalendarUtils.MONTH_PATTERN), this.calendarInteractor.getMaxCalendarDate(), calendar);
    }

    private CalendarTitleAndDescriptionItem getCalendarLabels(int i, String str, String str2, String str3, String str4, String str5) {
        CalendarTitleAndDescriptionItem calendarTitleAndDescriptionItem = new CalendarTitleAndDescriptionItem();
        calendarTitleAndDescriptionItem.setTitle(str2);
        calendarTitleAndDescriptionItem.setDescription(str3);
        calendarTitleAndDescriptionItem.setLinkText(str4);
        calendarTitleAndDescriptionItem.setLink(str5);
        calendarTitleAndDescriptionItem.setLowestRate(str);
        calendarTitleAndDescriptionItem.setNumberOfDays(i);
        calendarTitleAndDescriptionItem.setRequestAccessibilityFocus(true);
        return calendarTitleAndDescriptionItem;
    }

    private boolean isNextMonth(int i, Calendar calendar, CalendarItem calendarItem) {
        return (this.calendarInteractor.getMaxCalendarDate().before(calendar) || calendarItem.isMonthLoaded(i, calendar.getTime()) || calendarItem.isMonthLoading(i, calendar.getTime())) ? false : true;
    }

    private boolean isPreviousMonth(int i, Calendar calendar, CalendarItem calendarItem) {
        return (CalendarUtils.getNowTrimedCalendar(this.time).after(calendar) || calendarItem.isMonthLoaded(i, calendar.getTime()) || calendarItem.isMonthLoading(i, calendar.getTime())) ? false : true;
    }

    private Date parseCalendarDate(String str) {
        if (y.b(str)) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void clearCurrentCalendar() {
        this.currentCalendar = null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String dateCurrentCalendarFormat() {
        return getDisplayDateMonthFormat().format(this.currentCalendar.getTime());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String dateCurrentMonthFormat() {
        return getDisplayDateMonthFormat().format(this.currentCalendar.getTime());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String dateFormat(Date date) {
        return getDisplayDateFormat().format(date);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String dateMonthFormat(Date date) {
        return getDisplayDateMonthFormat().format(date);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public List<CalendarDate> getCalendarDatesForNumberOfDays(int i) {
        return this.calendarInteractor.getCalendarDatesForNumberOfDays(i);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public TreeMap<Date, CalendarDate> getCalendarDatesMapForNumberOfDays(int i) {
        return this.calendarInteractor.getCalendarDatesMapForNumberOfDays(i);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public int getCalendarWindow() {
        Calendar calendar = this.currentCalendar;
        if (calendar == null) {
            return 0;
        }
        return this.calendarInteractor.getCalendarWindow(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public Calendar getCurrentCalendar() {
        return this.currentCalendar;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public ProductPricing getCurrentCalendarProductPricing(CalendarItem calendarItem, AgeGroup ageGroup) {
        return calendarItem.getPriceCellMap().get(this.currentCalendar).getProductPricingMap().get(ageGroup);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public Calendar getCurrentVisibleMonth() {
        return this.currentVisibleMonth;
    }

    protected SimpleDateFormat getDisplayDateFormat() {
        return new SimpleDateFormat("EEE, MMM d, yyyy", CalendarHeaderDateHelper.getDisplayLocale(this.remoteConfiguration, this.appVersionUtils));
    }

    protected SimpleDateFormat getDisplayDateMonthFormat() {
        return new SimpleDateFormat(CalendarUtils.DATE_MONTH_PATTERN, CalendarHeaderDateHelper.getDisplayLocale(this.remoteConfiguration, this.appVersionUtils));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public Calendar getMaxCalendarDate() {
        return this.calendarInteractor.getMaxCalendarDate();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public List<PartyMixItem> getPartyMixItems(CalendarParams calendarParams) {
        ArrayList arrayListI = q1.i();
        if (calendarParams.getDayItem() != null) {
            CalendarDate startCalendarDateFromService = getStartCalendarDateFromService(calendarParams.getDayItem().getNumberOfDays());
            for (Map.Entry<AgeGroup, CalendarPricing> entry : startCalendarDateFromService.getPricePerAgeGroup().entrySet()) {
                ProductPricing currentCalendarProductPricing = getCurrentCalendarProductPricing(calendarParams.getCalendarItem(), entry.getKey());
                if (currentCalendarProductPricing != null) {
                    PartyMixItem partyMixItem = new PartyMixItem(entry.getKey(), this.ticketCommerceResourceProvider.provideAgeGroupText(entry.getKey()), currentCalendarProductPricing.getSubtotal(), currentCalendarProductPricing, entry.getKey().getStartAge());
                    partyMixItem.setProductInstanceId(getProductInstanceId(entry.getKey(), startCalendarDateFromService));
                    arrayListI.add(partyMixItem);
                }
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String getProductInstanceId(AgeGroup ageGroup, CalendarDate calendarDate) {
        return AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketcommerce$mvp$models$AgeGroup[ageGroup.ordinal()] != 1 ? calendarDate.getPricePerAgeGroup().get(AgeGroup.ADULT).getId() : calendarDate.getPricePerAgeGroup().get(AgeGroup.CHILD).getId();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public Date getProductSpecificEndDateFromCalendar(String str, int i) {
        return parseCalendarDate(this.calendarInteractor.getProductSpecificEndDateFromCalendar(str, getStartCalendarDateFromService(i)));
    }

    Date getProductSpecificStartDateFromCalendar(String str, int i) {
        return parseCalendarDate(this.calendarInteractor.getProductSpecificStartDateFromCalendar(str, getStartCalendarDateFromService(i)));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public CalendarDate getStartCalendarDate(int i) {
        return getStartCalendarDateFromService(i);
    }

    CalendarDate getStartCalendarDateFromService(int i) {
        return this.calendarInteractor.getStartDateInCalendarList(this.currentCalendar, i);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String getStringCurrentCalendar() {
        Calendar calendar = this.currentCalendar;
        if (calendar == null) {
            return null;
        }
        return this.datesMapFormatter.format(calendar.getTime());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public String getValidDateTextCalendar(DayItem dayItem, String str) {
        String strDateFormat = dateFormat(getProductSpecificStartDateFromCalendar(str, dayItem.getNumberOfDays()));
        String strDateFormat2 = dateFormat(getProductSpecificEndDateFromCalendar(str, dayItem.getNumberOfDays()));
        return strDateFormat.equals(strDateFormat2) ? this.couchbaseResourceManager.getPriceSummaryString(CouchbaseResourceConstants.DESCRIPTION_ONE_DAY).replace(TicketCommerceConstants.DATE_VARIABLE, strDateFormat) : this.couchbaseResourceManager.getPriceSummaryString("description").replace("[numDays]", String.valueOf(dayItem.getNumberOfDays())).replace("[from]", strDateFormat).replace("[to]", strDateFormat2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void init(SellableProduct sellableProduct, boolean z) {
        this.calendarInteractor.init(sellableProduct, z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public boolean isContentMissing() {
        return this.calendarInteractor.isContentMissing();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void loadMonthData(CalendarParams calendarParams, ChangeMonthListener changeMonthListener) {
        this.currentVisibleMonth = calendarParams.getCalendar();
        int numberOfDays = calendarParams.getNumberOfDays();
        CalendarItem calendarItem = calendarParams.getCalendarItem();
        String productType = calendarParams.getSellableProduct().getProductKey().getProductType();
        boolean zIsFpAvailability = calendarParams.isFpAvailability();
        if (!calendarItem.isMonthLoaded(numberOfDays, calendarParams.getCalendar().getTime()) && !calendarItem.isMonthLoading(numberOfDays, calendarParams.getCalendar().getTime())) {
            fetchInitialCalendarData(calendarParams.getNumberOfDays(), productType, calendarParams.getCalendarItem(), calendarParams.getCalendar(), changeMonthListener, zIsFpAvailability);
            return;
        }
        Calendar nextMonth = this.calendarInteractor.getNextMonth(calendarParams.getCalendar());
        Calendar previousMonth = this.calendarInteractor.getPreviousMonth(calendarParams.getCalendar());
        if (isNextMonth(numberOfDays, nextMonth, calendarParams.getCalendarItem())) {
            fetchCalendarData(numberOfDays, productType, nextMonth, this.calendarInteractor.getEndDateCalendar(nextMonth, 0), calendarItem, changeMonthListener, zIsFpAvailability);
        } else if (isPreviousMonth(numberOfDays, previousMonth, calendarParams.getCalendarItem())) {
            fetchCalendarData(numberOfDays, productType, this.calendarInteractor.getStartDateCalendar(previousMonth, 0), this.calendarInteractor.getEndDateCalendar(previousMonth, 0), calendarItem, changeMonthListener, zIsFpAvailability);
        } else if (changeMonthListener != null) {
            changeMonthListener.onChangeMonth();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void onCalendarDateSelected(Calendar calendar, ScreenListener screenListener) {
        updateCurrentCalendar(calendar);
        screenListener.onRefreshWithCalendar();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void setupCalendar(CalendarParams calendarParams, SetupCalendarListener setupCalendarListener) {
        CalendarTitleAndDescriptionItem calendarLabels = getCalendarLabels(calendarParams.getNumberOfDays(), calendarParams.getLowestRate(), calendarParams.getCalendarSectionTitle(), calendarParams.getCalendarSectionDescription(), calendarParams.getCalendarSectionLinkText(), calendarParams.getCalendarSectionLink());
        if (calendarParams.isCalendarItemVisible()) {
            setupCalendarListener.onChangeCalendarTitle(calendarLabels);
        } else {
            setupCalendarListener.onShowCalendar(calendarLabels, getCalendarItem(calendarParams.getNumberOfDays(), calendarParams.getCalendar()));
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public void setupSelectedTicket(CalendarParams calendarParams, SelectedTicketListener selectedTicketListener, DisneyThemePark disneyThemePark, ProductInfoHelper productInfoHelper) {
        ConfigureTicketSelection.Builder productInfoHelper2 = new ConfigureTicketSelection.Builder().setNumberOfDays(calendarParams.getNumberOfDays()).setPartyMixItemList(calendarParams.getPartyMixItemList()).setTax(calendarParams.getTax()).setPrice(calendarParams.getSubtotal()).setSellableProduct(calendarParams.getSellableProduct()).setProductInfoHelper(productInfoHelper);
        if (!productInfoHelper.isNonVariablePricing()) {
            productInfoHelper2.setSpecialOffer();
        } else if (getStartCalendarDateFromService(calendarParams.getNumberOfDays()) == null) {
            selectedTicketListener.onError();
            return;
        } else {
            Date productSpecificStartDateFromCalendar = getProductSpecificStartDateFromCalendar(productInfoHelper.getProductInstanceId(), calendarParams.getNumberOfDays());
            productInfoHelper2.setValidFrom(productSpecificStartDateFromCalendar).setValidTo(getProductSpecificEndDateFromCalendar(productInfoHelper.getProductInstanceId(), calendarParams.getNumberOfDays()));
        }
        selectedTicketListener.onSelectedTicket(productInfoHelper2.build());
    }

    public void updateCurrentCalendar(Calendar calendar) {
        if (calendar != null) {
            Calendar calendar2 = (Calendar) calendar.clone();
            this.currentCalendar = calendar2;
            try {
                SimpleDateFormat simpleDateFormat = this.datesMapFormatter;
                calendar2.setTime(CalendarUtils.trimTime(simpleDateFormat.parse(simpleDateFormat.format(calendar2.getTime())), TimeZone.getDefault()));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate
    public List<PartyMixItem> updatePartyMixItems(CalendarParams calendarParams) {
        List<PartyMixItem> partyMixItemList = calendarParams.getPartyMixItemList();
        CalendarDate startCalendarDateFromService = getStartCalendarDateFromService(calendarParams.getNumberOfDays());
        for (PartyMixItem partyMixItem : partyMixItemList) {
            ProductPricing currentCalendarProductPricing = getCurrentCalendarProductPricing(calendarParams.getCalendarItem(), partyMixItem.getAgeGroup());
            if (currentCalendarProductPricing != null) {
                partyMixItem.setVisualPrice(currentCalendarProductPricing.getSubtotal());
                partyMixItem.setProductPricing(currentCalendarProductPricing);
                partyMixItem.setProductInstanceId(getProductInstanceId(partyMixItem.getAgeGroup(), startCalendarDateFromService));
            }
        }
        return partyMixItemList;
    }
}
