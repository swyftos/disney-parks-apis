package com.disney.wdpro.secommerce.mvp.presenters;

import android.text.TextUtils;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.analytics.manager.SpecialEventsConfigurationAnalyticsManager;
import com.disney.wdpro.secommerce.api.lexvas.AffiliationsIdsResponseEvent;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.mvp.interactors.DscribeInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.OfflineContentInteractor;
import com.disney.wdpro.secommerce.mvp.interactors.SpecialEventsConfigurationInteractor;
import com.disney.wdpro.secommerce.mvp.models.AffiliationIdsResponse;
import com.disney.wdpro.secommerce.mvp.models.AgeGroup;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.mvp.models.EventDateInfo;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicket;
import com.disney.wdpro.secommerce.mvp.models.SpecialEventTicketPricing;
import com.disney.wdpro.secommerce.mvp.views.SpecialEventsConfigurationView;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCell;
import com.disney.wdpro.secommerce.ui.calendar.model.PriceCellMap;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.secommerce.ui.model.BrickItem;
import com.disney.wdpro.secommerce.ui.model.CalendarItem;
import com.disney.wdpro.secommerce.ui.model.EventDateItem;
import com.disney.wdpro.secommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.secommerce.ui.model.PricePerAgeGroup;
import com.disney.wdpro.secommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.secommerce.ui.model.PricePerCountListItem;
import com.disney.wdpro.secommerce.ui.model.SingleDateItem;
import com.disney.wdpro.secommerce.ui.model.SpecialEventPartyMixItem;
import com.disney.wdpro.secommerce.ui.model.SubtotalItem;
import com.disney.wdpro.secommerce.util.DateTimeUtil;
import com.disney.wdpro.secommerce.util.price.PriceUtils;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
public class SpecialEventsConfigurationPresenter extends SpecialEventsCommercePresenter<SpecialEventsConfigurationView> {
    private static final int MINIMUM_GUEST_FOR_PARTYMIX = 1;
    private static final int NO_POSITION = -1;
    private com.disney.wdpro.analytics.a abTestingHelper;
    private final SpecialEventsConfigurationAnalyticsManager analyticsManager;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private CalendarItem calendarItem;
    private final CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private final SpecialEventCommerceConfiguration configuration;
    private final SpecialEventsConfigurationInteractor configurationInteractor;
    private o crashHelper;
    private Calendar currentCalendar;
    private String currentSelectedDateString;
    private final SpecialEventCommerceDataManager dataManager;
    private String dateSelectionType;
    private final DscribeInteractor dscribeInteractor;
    private Date eventCanUseStartDate;
    private String eventNameAcronym;
    private final Locale locale;
    private Map<String, Map<AgeGroup, EventDateInfo>> lowestPriceCalendarMap;
    private final OfflineContentInteractor offlineContentInteractor;
    private n parkAppConfiguration;
    private List<SpecialEventPartyMixItem> partyMixItems;
    private int partyMixSum;
    private int partyMixerMaxValue;
    private String previousSelectedAffiliation;
    private String productType;
    private boolean refreshCalendarPrices;
    private final RemoteConfiguration remoteConfiguration;
    private final SpecialEventCommerceResourceProvider resourceProvider;
    private String selectedAffiliation;
    private BrickItem selectedBrickItem;
    private EventDateItem selectedEventDateItem;
    private List<SpecialEventPartyMixItem> selectedPartyMixItems;
    private final TimeZone timeZone;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected SpecialEventsConfigurationPresenter(Bus bus, SpecialEventCommerceDataManager specialEventCommerceDataManager, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, SpecialEventsConfigurationInteractor specialEventsConfigurationInteractor, OfflineContentInteractor offlineContentInteractor, DscribeInteractor dscribeInteractor, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager, k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, o oVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, n nVar, x xVar) {
        super(bus);
        this.currentSelectedDateString = "";
        this.dataManager = specialEventCommerceDataManager;
        this.configuration = specialEventCommerceConfiguration;
        this.configurationInteractor = specialEventsConfigurationInteractor;
        this.offlineContentInteractor = offlineContentInteractor;
        this.dscribeInteractor = dscribeInteractor;
        this.resourceProvider = specialEventCommerceResourceProvider;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.crashHelper = oVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.parkAppConfiguration = nVar;
        this.locale = xVar.r();
        this.timeZone = xVar.F();
        this.analyticsManager = new SpecialEventsConfigurationAnalyticsManager(kVar);
        this.selectedPartyMixItems = q1.i();
    }

    private void addSubtotal() {
        SubtotalItem subtotalItem = new SubtotalItem(BigDecimal.ZERO, ((SpecialEventsConfigurationView) this.view).getSubtotalDisclaimers(), false);
        subtotalItem.setVisible(true);
        ((SpecialEventsConfigurationView) this.view).addSubtotal(subtotalItem);
    }

    private int calculatePartyItemsSum() {
        Iterator<SpecialEventPartyMixItem> it = this.partyMixItems.iterator();
        int value = 0;
        while (it.hasNext()) {
            value += it.next().getValue();
        }
        return value;
    }

    private int calculatePartyMixOffset(SpecialEventPartyMixItem specialEventPartyMixItem) {
        int value = 0;
        for (SpecialEventPartyMixItem specialEventPartyMixItem2 : this.partyMixItems) {
            if (!specialEventPartyMixItem2.equals(specialEventPartyMixItem)) {
                value += specialEventPartyMixItem2.getValue();
            }
        }
        return this.partyMixerMaxValue - value;
    }

    private void calendarEvent(int i) {
        String str = this.dateSelectionType;
        str.getClass();
        switch (str) {
            case "eventListOfDates":
                if (isItemViewVisible(i, ((SpecialEventsConfigurationView) this.view).getEventDatesItemPosition())) {
                    showEventListOfDates();
                    showImportantDetails();
                    EventDateItem eventDateItem = this.selectedEventDateItem;
                    if (eventDateItem != null) {
                        onSelectedEventDate(eventDateItem);
                    }
                    break;
                }
                break;
            case "singleDateDetails":
                if (isItemViewVisible(i, ((SpecialEventsConfigurationView) this.view).getSingleDateItemPosition())) {
                    showSingleDateDetails();
                    showImportantDetails();
                    updateSingleDatePrice();
                    break;
                }
                break;
            case "calendar":
                if (isItemViewVisible(i, ((SpecialEventsConfigurationView) this.view).getCalendarItemPosition())) {
                    showCalendar();
                    showImportantDetails();
                    Calendar calendar = this.currentCalendar;
                    if (calendar != null) {
                        onCalendarDateSelected(calendar);
                    }
                    break;
                }
                break;
        }
        if (i < 1) {
            ((SpecialEventsConfigurationView) this.view).removedCalendarEvents();
        }
    }

    private PricePerCountListItem createPricePerCountItems() {
        PricePerCountListItem.Builder builder = new PricePerCountListItem.Builder();
        ArrayList arrayListI = q1.i();
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            PricePerCountItem pricePerCountItem = new PricePerCountItem();
            pricePerCountItem.setPrice(specialEventPartyMixItem.getVisualPrice());
            pricePerCountItem.setValue(specialEventPartyMixItem.getValue());
            pricePerCountItem.setDisplayTotal(specialEventPartyMixItem.getValue() > 0);
            pricePerCountItem.setSubtotal(specialEventPartyMixItem.getProductPricing().getSubtotal());
            pricePerCountItem.setAgeGroup(specialEventPartyMixItem.getAgeGroup());
            pricePerCountItem.setSubtotalTax(specialEventPartyMixItem.getProductPricing().getTax());
            arrayListI.add(pricePerCountItem);
        }
        builder.setPricePerCountItemList(arrayListI);
        builder.setAdultLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ADULT_AGE_LABEL));
        builder.setChildLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL));
        builder.setChildLabelAccessibilityString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL_ACCESSIBILITY));
        builder.setAllAgesLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ALL_AGES_LABEL));
        builder.setSelectedTicketAgeGroupLabelString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SELECTED_TICKET_AGE_GROUP_LABEL));
        builder.setSelectedTicketAgeGroupLabelAccessibilityString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SELECTED_TICKET_AGE_GROUP_ACCESSIBILITY));
        return builder.build();
    }

    private SpecialEventPartyMixItem getPartyMixItemByPriceAgeGroup(String str) {
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            if (specialEventPartyMixItem.getAgeGroup().equals(str)) {
                return specialEventPartyMixItem;
            }
        }
        return null;
    }

    private String getProductInstanceNameById(String str) {
        if (this.selectedBrickItem.getProductInstanceNamesByIdMap() == null || !this.selectedBrickItem.getProductInstanceNamesByIdMap().containsKey(str)) {
            return "";
        }
        Map<String, Name> map = this.selectedBrickItem.getProductInstanceNamesByIdMap().get(str);
        if (map.containsKey(SpecialEventCommerceConstants.NAME_KEY_WDPRO_SELECTED_NAME)) {
            return map.get(SpecialEventCommerceConstants.NAME_KEY_WDPRO_SELECTED_NAME).getText();
        }
        if (map.containsKey(SpecialEventCommerceConstants.NAME_KEY_WDPRO_MOBILE_NAME)) {
            return map.get(SpecialEventCommerceConstants.NAME_KEY_WDPRO_MOBILE_NAME).getText();
        }
        return map.containsKey(SpecialEventCommerceConstants.NAME_KEY_STANDARD_NAME) ? map.get(SpecialEventCommerceConstants.NAME_KEY_STANDARD_NAME).getText() : "";
    }

    private HeaderTitleAndDescriptionItem getSelectedHeaderItem(String str) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(9);
        headerTitleAndDescriptionItem.setTitle(((SpecialEventsConfigurationView) this.view).getTicketSummaryTitle());
        headerTitleAndDescriptionItem.setDescription(getProductInstanceNameById(str));
        return headerTitleAndDescriptionItem;
    }

    private int getSelectedPartyMixSize() {
        Iterator<SpecialEventPartyMixItem> it = this.partyMixItems.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getValue() > 0) {
                i++;
            }
        }
        return i;
    }

    private boolean isItemViewVisible(int i, int i2) {
        return i > 0 && i2 == -1;
    }

    private boolean isSellable(Date date, Date date2) {
        return DateTimeUtil.areDatesInRange(this.configuration.getTicketSalesSellableDate(), this.timeZone, date, date2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$0(Date date, String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
                    if (!map.containsKey(SpecialEventCommerceConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(SpecialEventCommerceConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForCommerceCheckout(date, this.selectedPartyMixItems, this.selectedBrickItem.getCategory(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)));
                        return;
                    } else {
                        ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForUnifiedCheckout(date, this.selectedPartyMixItems, this.selectedBrickItem.getCategory()));
                        Objects.toString(map.get(SpecialEventCommerceConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForCommerceCheckout(date, this.selectedPartyMixItems, this.selectedBrickItem.getCategory(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)));
                return;
            }
        }
        ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForCommerceCheckout(date, this.selectedPartyMixItems, this.selectedBrickItem.getCategory(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)));
    }

    private void sendUnifiedCheckoutABTestingRequest(final Date date) {
        this.abTestingHelper.a(this.parkAppConfiguration.h().equals(APIConstants.UrlParams.WDW) || this.parkAppConfiguration.h().equals("Walt Disney World") ? SpecialEventCommerceConstants.MOBILE_MDX_UNIFIED_CHECKOUT : SpecialEventCommerceConstants.MOBILE_DLR_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.secommerce.mvp.presenters.a
            public final void processResponse(String str) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$0(date, str);
            }
        });
    }

    private boolean setDisplayTotalVisible(int i, int i2) {
        if (i != 1) {
            return i == 2 && i2 == 1;
        }
        return true;
    }

    private void setEventDatesTitleAndDescription(String str, String str2) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(16);
        headerTitleAndDescriptionItem.setTitle(str);
        headerTitleAndDescriptionItem.setDescription(str2);
        ((SpecialEventsConfigurationView) this.view).setCalendarTitle(headerTitleAndDescriptionItem, true);
    }

    private void setPartyMix() {
        if (d.a(this.partyMixItems)) {
            this.partyMixItems = q1.i();
            Map<String, List<PricePerAgeGroup>> lowestPriceByAffiliation = this.configurationInteractor.getLowestPriceByAffiliation();
            if (!d.b(lowestPriceByAffiliation)) {
                for (PricePerAgeGroup pricePerAgeGroup : lowestPriceByAffiliation.get(this.selectedAffiliation)) {
                    SpecialEventTicketPricing.Builder builder = new SpecialEventTicketPricing.Builder();
                    builder.setTax(pricePerAgeGroup.getPricing().getTax());
                    builder.setSubtotal(pricePerAgeGroup.getPricing().getSubtotal());
                    SpecialEventTicketPricing specialEventTicketPricing = new SpecialEventTicketPricing(builder);
                    SpecialEventPartyMixItem specialEventPartyMixItem = new SpecialEventPartyMixItem(pricePerAgeGroup.getAgeGroup(), pricePerAgeGroup.getAgeGroup(), specialEventTicketPricing.getSubtotal(), specialEventTicketPricing, pricePerAgeGroup.getNumberDays());
                    specialEventPartyMixItem.setProductInstanceId(pricePerAgeGroup.getId());
                    specialEventPartyMixItem.setProductInstanceName(getProductInstanceNameById(pricePerAgeGroup.getId()));
                    specialEventPartyMixItem.setProductSKU(pricePerAgeGroup.getSKU());
                    specialEventPartyMixItem.setProductPricing(specialEventTicketPricing);
                    specialEventPartyMixItem.setAdultLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ADULT_AGE_LABEL));
                    specialEventPartyMixItem.setChildLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL));
                    specialEventPartyMixItem.setChildLabelAccessibilityString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL_ACCESSIBILITY));
                    specialEventPartyMixItem.setAllAgesLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.ALL_AGES_LABEL));
                    this.partyMixItems.add(specialEventPartyMixItem);
                    this.dataManager.setCurrentProductInstanceId(pricePerAgeGroup.getId());
                }
            }
        }
        ((SpecialEventsConfigurationView) this.view).setPartyMix(this.partyMixItems);
    }

    private void setPartyMixTitleAndDescription(String str, String str2) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(12);
        headerTitleAndDescriptionItem.setTitle(str);
        headerTitleAndDescriptionItem.setDescription(str2);
        ((SpecialEventsConfigurationView) this.view).setSelectedTicketTitle(headerTitleAndDescriptionItem);
    }

    private void setSelectedRadio(List<EventDateItem> list) {
        EventDateItem eventDateItem = null;
        for (EventDateItem eventDateItem2 : q1.j(list)) {
            if (eventDateItem == null && !eventDateItem2.isSoldOut()) {
                eventDateItem = eventDateItem2;
            }
            if (this.currentCalendar != null && eventDateItem2.getStartDate().equals(this.currentCalendar.getTime()) && !eventDateItem2.isSoldOut()) {
                updateSelectedEventDate(eventDateItem2);
                return;
            }
        }
        if (eventDateItem == null || eventDateItem.isSoldOut()) {
            return;
        }
        updateSelectedEventDate(eventDateItem);
    }

    private void setSelectedTicketPricePerCount() {
        ((SpecialEventsConfigurationView) this.view).setSelectedTicketPricePerCount(createPricePerCountItems());
    }

    private void setSelectedTicketTitle() {
        if (d.b(this.selectedBrickItem.getLowestPricesByAffiliationMap()) || (this.selectedBrickItem.getLowestPricesByAffiliationMap().get(this.selectedAffiliation) != null && this.selectedBrickItem.getLowestPricesByAffiliationMap().get(this.selectedAffiliation).size() >= 1)) {
            ((SpecialEventsConfigurationView) this.view).setSelectedTicketTitle(getSelectedHeaderItem(getProductInstanceNameById(this.selectedBrickItem.getLowestPricesByAffiliationMap().get(this.selectedAffiliation).get(0).getId())));
        }
    }

    private void showCalendar() {
        boolean zIsSoldOut;
        BigDecimal subtotal;
        EventDateInfo eventDateInfo;
        x xVar = new x();
        PriceCellMap priceCellMap = new PriceCellMap(xVar);
        BV bv = this.view;
        if (bv == 0 || ((SpecialEventsConfigurationView) bv).getCalendarItem() == null) {
            this.calendarItem = new CalendarItem(xVar.b(DateTimeUtil.MONTH_PATTERN));
        } else {
            this.calendarItem = ((SpecialEventsConfigurationView) this.view).getCalendarItem();
        }
        if (!d.b(this.lowestPriceCalendarMap)) {
            for (Map<AgeGroup, EventDateInfo> map : this.lowestPriceCalendarMap.values()) {
                HashMap mapT = t1.t();
                if (this.selectedBrickItem.isAllAges()) {
                    AgeGroup ageGroup = AgeGroup.ALL_AGES;
                    eventDateInfo = map.get(ageGroup);
                    mapT.put(ageGroup, eventDateInfo.getPricing());
                    zIsSoldOut = eventDateInfo.isSoldOut();
                    subtotal = eventDateInfo.getPricing().getSubtotal();
                } else {
                    AgeGroup ageGroup2 = AgeGroup.ADULT;
                    EventDateInfo eventDateInfo2 = map.get(ageGroup2);
                    AgeGroup ageGroup3 = AgeGroup.CHILD;
                    EventDateInfo eventDateInfo3 = map.get(ageGroup3);
                    mapT.put(ageGroup2, eventDateInfo2.getPricing());
                    mapT.put(ageGroup3, eventDateInfo3.getPricing());
                    zIsSoldOut = eventDateInfo2.isSoldOut() || eventDateInfo3.isSoldOut();
                    subtotal = eventDateInfo2.getPricing().getSubtotal();
                    eventDateInfo = eventDateInfo2;
                }
                String configCalendarString = zIsSoldOut ? this.cbCommerceSpecialEventsManager.getConfigCalendarString(CBSpecialEventsConstants.SOLD_OUT_LABEL) : PriceUtils.formatCurrencyWithoutDecimals(subtotal, this.locale);
                Date formattedDate = DateTimeUtil.getFormattedDate(eventDateInfo.getCanUseStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                Date formattedDate2 = DateTimeUtil.getFormattedDate(eventDateInfo.getSellableStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                Date formattedDate3 = DateTimeUtil.getFormattedDate(eventDateInfo.getSellableEndDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                Date formattedDate4 = DateTimeUtil.getFormattedDate(DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale), DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
                if (isSellable(formattedDate2, formattedDate3)) {
                    priceCellMap.put(formattedDate4, new PriceCell(formattedDate, mapT, subtotal, configCalendarString));
                }
            }
            setEventDatesTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.DATE_SELECTION_TITLE), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.DATE_SELECTION_DESCRIPTION) + " " + this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.CALENDAR_DESCRIPTION));
        }
        if (d.a(priceCellMap.getCalendarPrices())) {
            return;
        }
        Date date = priceCellMap.getCalendarPrices().get(priceCellMap.getCalendarPrices().size() - 1).getDate();
        Date date2 = null;
        for (PriceCell priceCell : priceCellMap.getCalendarPrices()) {
            if (!priceCell.getFormattedPricePerDay().isEmpty()) {
                if (date2 == null) {
                    date2 = priceCell.getDate();
                }
                if (!priceCell.getFormattedPricePerDay().contains(this.cbCommerceSpecialEventsManager.getConfigCalendarString(CBSpecialEventsConstants.SOLD_OUT_LABEL))) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(priceCell.getDate());
                    this.calendarItem.setSelectedDate(calendar);
                    this.calendarItem.setPriceCellMap(priceCellMap);
                    Calendar calendar2 = this.currentCalendar;
                    if (calendar2 == null) {
                        this.refreshCalendarPrices = true;
                        this.currentCalendar = calendar;
                        break;
                    }
                    String formattedCalendar = DateTimeUtil.getFormattedCalendar(calendar2, "yyyy-MM-dd", this.locale);
                    if (priceCellMap.get(formattedCalendar) != null && !priceCellMap.get(formattedCalendar).getFormattedPricePerDay().isEmpty() && !priceCellMap.get(formattedCalendar).getFormattedPricePerDay().contains(this.cbCommerceSpecialEventsManager.getConfigCalendarString(CBSpecialEventsConstants.SOLD_OUT_LABEL))) {
                        break;
                    }
                    this.refreshCalendarPrices = true;
                    this.currentCalendar = calendar;
                    break;
                }
            }
        }
        BV bv2 = this.view;
        if (bv2 != 0 && ((SpecialEventsConfigurationView) bv2).getCalendarItem() != null && ((SpecialEventsConfigurationView) this.view).getCalendarItem().getPriceCellMap() != null && ((SpecialEventsConfigurationView) this.view).getCalendarItem().getPriceCellMap().getCalendarPrices().size() != priceCellMap.getCalendarPrices().size()) {
            this.refreshCalendarPrices = true;
        }
        if (!this.selectedAffiliation.equals(this.previousSelectedAffiliation)) {
            this.refreshCalendarPrices = true;
        }
        this.previousSelectedAffiliation = this.selectedAffiliation;
        Calendar calendar3 = this.currentCalendar;
        if (calendar3 != null) {
            this.calendarItem.setSelectedDate(calendar3);
        }
        setCalendarStartEndDate(date2, date);
        ((SpecialEventsConfigurationView) this.view).updateCalendarPrices(priceCellMap, this.refreshCalendarPrices);
        ((SpecialEventsConfigurationView) this.view).addCalendar(this.calendarItem);
        this.refreshCalendarPrices = false;
    }

    private void showError(Throwable th) {
        ((SpecialEventsConfigurationView) this.view).removeProductTypes();
        ((SpecialEventsConfigurationView) this.view).removeErrorLoader();
        ((SpecialEventsConfigurationView) this.view).showErrorBanner(th);
        ((SpecialEventsConfigurationView) this.view).displayErrorLoader();
    }

    private void showEventListOfDates() {
        EventDateInfo eventDateInfo;
        boolean zIsSoldOut;
        ArrayList arrayListI = q1.i();
        if (!d.b(this.lowestPriceCalendarMap)) {
            for (Map<AgeGroup, EventDateInfo> map : this.lowestPriceCalendarMap.values()) {
                if (this.selectedBrickItem.isAllAges()) {
                    eventDateInfo = map.get(AgeGroup.ALL_AGES);
                    zIsSoldOut = eventDateInfo.isSoldOut();
                } else {
                    eventDateInfo = map.get(AgeGroup.ADULT);
                    zIsSoldOut = eventDateInfo.isSoldOut() || map.get(AgeGroup.CHILD).isSoldOut();
                }
                Date formattedDate = DateTimeUtil.getFormattedDate(eventDateInfo.getCanUseStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                Date formattedDate2 = DateTimeUtil.getFormattedDate(eventDateInfo.getCanUseEndDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
                if (isSellable(DateTimeUtil.getFormattedDate(eventDateInfo.getSellableStartDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.getFormattedDate(eventDateInfo.getSellableEndDateTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale))) {
                    EventDateItem eventDateItem = new EventDateItem();
                    eventDateItem.setDescription(zIsSoldOut ? this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.NOT_AVAILABLE_LABEL) : this.configurationInteractor.getTicketPricingDetailsByAgeGroup(map));
                    eventDateItem.setStartDate(formattedDate);
                    eventDateItem.setEndDate(formattedDate2);
                    eventDateItem.setSoldOut(zIsSoldOut);
                    eventDateItem.setLowestPriceCalendarByAgeGroup(map);
                    eventDateItem.setTitle(DateTimeUtil.getFormattedStringDate(DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.DAY_MONTH_DAY_YEAR_FORMAT, this.locale));
                    eventDateItem.setSelectedString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SELECTED_LABEL));
                    eventDateItem.setUnselectedString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.UNSELECTED_LABEL));
                    eventDateItem.setChildLabelString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL));
                    eventDateItem.setChildLabelAccessibilityString(this.cbCommerceSpecialEventsManager.getBrickString(CBSpecialEventsConstants.CHILD_AGE_LABEL_ACCESSIBILITY));
                    eventDateItem.setRadioButtonString(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.RADIO_BUTTON_ACCESSIBILITY));
                    arrayListI.add(eventDateItem);
                }
            }
            Collections.sort(arrayListI, this.configurationInteractor.getEventDateItemComparator());
        }
        setEventDatesTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.DATE_SELECTION_TITLE), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.DATE_SELECTION_DESCRIPTION));
        setSelectedRadio(arrayListI);
        ((SpecialEventsConfigurationView) this.view).addEventDates(arrayListI);
    }

    private void showImportantDetails() {
        ((SpecialEventsConfigurationView) this.view).addImportantDetails();
    }

    private void showSingleDateDetails() {
        Date formattedDate = DateTimeUtil.getFormattedDate(this.lowestPriceCalendarMap.entrySet().iterator().next().getKey(), "yyyy-MM-dd", this.locale);
        this.eventCanUseStartDate = formattedDate;
        String formattedDate2 = DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, this.locale);
        this.currentCalendar = DateTimeUtil.dateToCalendar(DateTimeUtil.getFormattedDate(formattedDate2, DateTimeUtil.DATE_TIME_FORMAT, this.locale), this.timeZone);
        this.currentSelectedDateString = DateTimeUtil.getFormattedStringDate(formattedDate2, DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
        ((SpecialEventsConfigurationView) this.view).addSingleDate(new SingleDateItem(formattedDate2, this.configurationInteractor.getTicketPricingDetailsByAgeGroup(this.lowestPriceCalendarMap.entrySet().iterator().next().getValue()), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SINGLE_DATE_SELECTION_TITLE)));
    }

    private void updatePartyMix(boolean z) {
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            specialEventPartyMixItem.setEnabled(specialEventPartyMixItem.getValue() < this.partyMixerMaxValue && z);
        }
        ((SpecialEventsConfigurationView) this.view).updatePartyMix(this.partyMixItems);
    }

    private void updatePartyMixValues() {
        boolean z = false;
        boolean z2 = (this.view == 0 || this.calendarItem == null) ? false : true;
        Calendar calendar = this.currentCalendar;
        boolean z3 = calendar != null;
        boolean z4 = this.partyMixItems != null;
        String formattedCalendar = z3 ? DateTimeUtil.getFormattedCalendar(calendar, "yyyy-MM-dd", this.locale) : null;
        if (z2 && z3 && this.calendarItem.getPriceCellMap() != null && this.calendarItem.getPriceCellMap().get(formattedCalendar) != null) {
            z = true;
        }
        if (z4 && z) {
            Map<AgeGroup, SpecialEventTicketPricing> productPricingMap = this.calendarItem.getPriceCellMap().get(formattedCalendar).getProductPricingMap();
            if (!d.b(this.lowestPriceCalendarMap) && this.lowestPriceCalendarMap.get(formattedCalendar) != null) {
                Map<AgeGroup, EventDateInfo> map = this.lowestPriceCalendarMap.get(formattedCalendar);
                for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
                    AgeGroup ageGroupFromString = AgeGroup.fromString(specialEventPartyMixItem.getAgeGroup());
                    SpecialEventTicketPricing specialEventTicketPricing = productPricingMap.get(ageGroupFromString);
                    if (specialEventTicketPricing != null) {
                        SpecialEventTicketPricing.Builder builder = new SpecialEventTicketPricing.Builder();
                        builder.setSubtotal(specialEventTicketPricing.getSubtotal());
                        builder.setTax(specialEventTicketPricing.getTax());
                        builder.setCurrency(specialEventTicketPricing.getCurrency());
                        builder.setTotal(specialEventTicketPricing.getTotal());
                        String productInstanceId = map.get(ageGroupFromString).getProductInstanceId();
                        specialEventPartyMixItem.setVisualPrice(specialEventTicketPricing.getSubtotal());
                        specialEventPartyMixItem.setProductInstanceId(productInstanceId);
                        specialEventPartyMixItem.setProductInstanceName(getProductInstanceNameById(productInstanceId));
                        specialEventPartyMixItem.setProductSKU(map.get(ageGroupFromString).getSku());
                        specialEventPartyMixItem.setProductPricing(builder.build());
                        this.dataManager.setCurrentProductInstanceId(productInstanceId);
                        this.dscribeInteractor.buildImportantDetails();
                    }
                }
            }
            ((SpecialEventsConfigurationView) this.view).updatePartyMix(this.partyMixItems);
            updateSelectedTicketPricePerCount();
            updateSelectedPartyMixItems();
            updateSubtotal(this.partyMixSum);
        }
    }

    private void updateSelectedEventDate(EventDateItem eventDateItem) {
        eventDateItem.setSelected(true);
        this.selectedEventDateItem = eventDateItem;
        String formattedDate = DateTimeUtil.getFormattedDate(eventDateItem.getStartDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
        this.currentCalendar = DateTimeUtil.dateToCalendar(DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, this.locale), this.timeZone);
        this.currentSelectedDateString = DateTimeUtil.getFormattedStringDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
    }

    private void updateSelectedPartyMixItems() {
        this.selectedPartyMixItems = q1.i();
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            if (specialEventPartyMixItem.getValue() > 0) {
                this.selectedPartyMixItems.add(specialEventPartyMixItem);
            }
        }
    }

    private void updateSelectedTicketPricePerCount() {
        PricePerCountListItem pricePerCountItems = ((SpecialEventsConfigurationView) this.view).getPricePerCountItems();
        if (d.a(pricePerCountItems.getPricePerCountItemList())) {
            setSelectedTicketTitle();
            setSelectedTicketPricePerCount();
        }
        if (this.partyMixSum == 0) {
            BV bv = this.view;
            ((SpecialEventsConfigurationView) bv).removeItemViewPosition(((SpecialEventsConfigurationView) bv).getSelectedTicketTitleItemPosition());
            ((SpecialEventsConfigurationView) this.view).removeTicketSummary();
            return;
        }
        if (((SpecialEventsConfigurationView) this.view).getSelectedTicketTitleItemPosition() == -1) {
            setSelectedTicketTitle();
        }
        int size = pricePerCountItems.getPricePerCountItemList().size();
        boolean z = getSelectedPartyMixSize() > 1;
        String productInstanceId = "";
        if (size != 0) {
            BigDecimal bigDecimalAdd = BigDecimal.ZERO;
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                PricePerCountItem pricePerCountItem = pricePerCountItems.getPricePerCountItemList().get(i2);
                SpecialEventPartyMixItem partyMixItemByPriceAgeGroup = getPartyMixItemByPriceAgeGroup(pricePerCountItem.getAgeGroup());
                if (!AgeGroup.CHILD.getName().equals(pricePerCountItem.getAgeGroup())) {
                    productInstanceId = partyMixItemByPriceAgeGroup.getProductInstanceId();
                }
                if (partyMixItemByPriceAgeGroup != null) {
                    bigDecimalAdd = bigDecimalAdd.add(partyMixItemByPriceAgeGroup.getProductPricing().getSubtotal().multiply(BigDecimal.valueOf(partyMixItemByPriceAgeGroup.getValue())));
                    pricePerCountItem.setValue(partyMixItemByPriceAgeGroup.getValue());
                    pricePerCountItem.setPrice(partyMixItemByPriceAgeGroup.getVisualPrice());
                    pricePerCountItem.setTax(partyMixItemByPriceAgeGroup.getProductPricing().getTax());
                    pricePerCountItem.setSubtotal(bigDecimalAdd);
                    if (partyMixItemByPriceAgeGroup.getValue() > 0) {
                        i++;
                        if (i == size) {
                            pricePerCountItem.setDisplayTotal(setDisplayTotalVisible(size, i2));
                        } else {
                            pricePerCountItem.setDisplayTotal(!z);
                        }
                    } else {
                        pricePerCountItem.setDisplayTotal(false);
                    }
                }
            }
        }
        ((SpecialEventsConfigurationView) this.view).updateSelectedTicketTitle(getSelectedHeaderItem(productInstanceId));
        ((SpecialEventsConfigurationView) this.view).updateSelectedTicketPricePerCount(pricePerCountItems);
    }

    private void updateSingleDatePrice() {
        Map<AgeGroup, EventDateInfo> value = this.lowestPriceCalendarMap.entrySet().iterator().next().getValue();
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            EventDateInfo eventDateInfo = value.get(AgeGroup.fromString(specialEventPartyMixItem.getAgeGroup()));
            specialEventPartyMixItem.setProductSKU(eventDateInfo.getSku());
            specialEventPartyMixItem.setProductInstanceId(eventDateInfo.getProductInstanceId());
            specialEventPartyMixItem.setProductInstanceName(getProductInstanceNameById(eventDateInfo.getProductInstanceId()));
            this.dataManager.setCurrentProductInstanceId(eventDateInfo.getProductInstanceId());
            SpecialEventTicketPricing pricing = eventDateInfo.getPricing();
            if (pricing != null) {
                SpecialEventTicketPricing.Builder builder = new SpecialEventTicketPricing.Builder();
                builder.setSubtotal(pricing.getSubtotal());
                builder.setTax(pricing.getTax());
                builder.setCurrency(pricing.getCurrency());
                builder.setTotal(pricing.getTotal());
                specialEventPartyMixItem.setProductPricing(builder.build());
                specialEventPartyMixItem.setVisualPrice(pricing.getSubtotal());
                this.dscribeInteractor.buildImportantDetails();
            }
        }
        ((SpecialEventsConfigurationView) this.view).updatePartyMix(this.partyMixItems);
        updateSelectedTicketPricePerCount();
        updateSelectedPartyMixItems();
        updateSubtotal(this.partyMixSum);
    }

    private void updateSubtotal(int i) {
        BigDecimal bigDecimalAdd;
        SubtotalItem subtotalItem = ((SpecialEventsConfigurationView) this.view).getSubtotalItem();
        if (subtotalItem == null || !subtotalItem.isVisible()) {
            addSubtotal();
            ((SpecialEventsConfigurationView) this.view).displayContinueButton();
            subtotalItem = ((SpecialEventsConfigurationView) this.view).getSubtotalItem();
        }
        if (i != 0) {
            BigDecimal bigDecimalAdd2 = BigDecimal.ZERO;
            List<SpecialEventPartyMixItem> list = this.partyMixItems;
            if (list != null) {
                bigDecimalAdd = bigDecimalAdd2;
                for (SpecialEventPartyMixItem specialEventPartyMixItem : list) {
                    BigDecimal subtotal = specialEventPartyMixItem.getProductPricing().getSubtotal();
                    BigDecimal bigDecimal = new BigDecimal(specialEventPartyMixItem.getValue());
                    bigDecimalAdd2 = bigDecimalAdd2.add(subtotal.multiply(bigDecimal));
                    bigDecimalAdd = bigDecimalAdd.add(specialEventPartyMixItem.getProductPricing().getTax().multiply(bigDecimal));
                }
            } else {
                bigDecimalAdd = bigDecimalAdd2;
            }
            subtotalItem.setSubTotal(bigDecimalAdd2);
            subtotalItem.setSubtotalTax(bigDecimalAdd);
            subtotalItem.setTotalDue(bigDecimalAdd.add(bigDecimalAdd2));
            subtotalItem.setTaxLabel(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.TAX_LABEL));
            subtotalItem.setTotalDueLabel(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.TOTAL_DUE_LABEL));
            subtotalItem.setVisible(true);
        } else {
            subtotalItem.setVisible(false);
            ((SpecialEventsConfigurationView) this.view).removeContinueButton();
        }
        ((SpecialEventsConfigurationView) this.view).updateSubtotal(subtotalItem);
    }

    public void clearData() {
        this.configurationInteractor.clearProduct();
    }

    public void clearImportantDetailsMap() {
        this.dataManager.getImportantDetailsItemsMapByEventId().clear();
    }

    public void displayAuthenticationCTA() {
        AuthenticationCTAItem authenticationCTAItem = new AuthenticationCTAItem();
        authenticationCTAItem.setValues(this.configuration, this.resourceProvider, this.cbCommerceSpecialEventsManager, this.dataManager);
        ((SpecialEventsConfigurationView) this.view).displayAuthenticationCTA(authenticationCTAItem);
    }

    public void displayBrickItem(BrickItem brickItem) {
        this.refreshCalendarPrices = true;
        ((SpecialEventsConfigurationView) this.view).removeProductTypes();
        this.selectedBrickItem = brickItem;
        this.eventNameAcronym = com.disney.wdpro.secommerce.util.TextUtils.getAcronym(brickItem.getEventName());
        updateSelectedAffiliation();
        this.lowestPriceCalendarMap = this.selectedBrickItem.getLowestPriceCalendarMap();
        if (!this.configurationInteractor.isUserAuthenticated()) {
            displayAuthenticationCTA();
        }
        ((SpecialEventsConfigurationView) this.view).displaySelectedBrick(brickItem);
        this.partyMixerMaxValue = this.configurationInteractor.getPartyMixMaxValue(this.selectedBrickItem.getMaxNumberOfTickets());
        String ticketStatus = this.selectedBrickItem.getTicketStatus();
        ticketStatus.getClass();
        switch (ticketStatus) {
            case "SOLD_OUT":
                setPartyMixTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SOLD_OUT_LABEL), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.SOLD_OUT_DESCRIPTION));
                break;
            case "NOT_AVAILABLE":
                setPartyMixTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.NOT_AVAILABLE_LABEL), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.NOT_AVAILABLE_DESCRIPTION));
                break;
            case "COMING_SOON":
                setPartyMixTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.COMING_SOON_LABEL), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.COMING_SOON_DESCRIPTION));
                break;
            case "SELLABLE":
                if (!d.b(brickItem.getLowestPricesByAffiliationMap()) && !d.b(this.lowestPriceCalendarMap)) {
                    if (DateTimeUtil.getDaysCountBetween(DateTimeUtil.getFormattedDate(this.selectedBrickItem.getEventStartDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.getFormattedDate(this.selectedBrickItem.getEventEndDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale)) == 0 || this.lowestPriceCalendarMap.size() == 1) {
                        this.dateSelectionType = SpecialEventCommerceConstants.SINGLE_DATE_EVENT;
                    } else if (this.selectedBrickItem.getCalendarThreshold() == 0 || this.lowestPriceCalendarMap.size() > this.selectedBrickItem.getCalendarThreshold()) {
                        this.dateSelectionType = "calendar";
                    } else {
                        this.dateSelectionType = SpecialEventCommerceConstants.EVENT_LIST_DATE;
                    }
                    setPartyMixTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.PARTY_MIX_HEADER_TITLE), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.PARTY_MIX_HEADER_DESCRIPTION));
                    setPartyMix();
                    ((SpecialEventsConfigurationView) this.view).setBufferSpacing(this.partyMixSum == 0);
                    if (!d.a(this.partyMixItems)) {
                        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
                            ((SpecialEventsConfigurationView) this.view).setBufferSpacing(false);
                            onItemPickerValueChanged(specialEventPartyMixItem, specialEventPartyMixItem.getValue());
                        }
                    }
                    break;
                } else {
                    setPartyMixTitleAndDescription(this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.COMING_SOON_LABEL), this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.COMING_SOON_DESCRIPTION));
                    break;
                }
                break;
        }
        this.analyticsManager.trackStateLanding(this.dataManager.getUserAffiliationContextData(), this.selectedBrickItem.getEventName(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false));
    }

    public boolean enableContinueButton() {
        Calendar calendar = this.currentCalendar;
        boolean z = calendar != null;
        if (z) {
            this.analyticsManager.trackContinueAction(this.eventNameAcronym, DateTimeUtil.getFormattedCalendar(calendar, DateTimeUtil.DATE_PATTERN_MM_dd_yyyy, this.locale), DateTimeUtil.getDateDifference(this.currentCalendar.getTime(), Calendar.getInstance(this.currentCalendar.getTimeZone()).getTime()), this.partyMixSum);
        }
        return z;
    }

    public void fetchAllowedAffiliationsList(String str) {
        this.productType = str;
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableSpecialEventTickets", Boolean.class))) {
            this.offlineContentInteractor.fetchAllowedAffiliationsList();
        } else {
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
        }
    }

    public void fetchData(String str, AffiliationIdsResponse affiliationIdsResponse) {
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableSpecialEventTickets", Boolean.class))) {
            this.offlineContentInteractor.fetchSpecialEvents(str, affiliationIdsResponse);
        } else {
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
        }
    }

    public void fetchImportantDetails(String str) {
        if (!this.dscribeInteractor.isDscribePolicyMissing(str)) {
            this.dscribeInteractor.buildImportantDetails();
            return;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        DscribeInteractor dscribeInteractor = this.dscribeInteractor;
        if (!y.b(str)) {
            str2 = str + SpecialEventCommerceConstants.DISCLAIMER_TOKEN;
        }
        dscribeInteractor.fetchData(str2);
    }

    CalendarItem getCalendarItem() {
        return this.calendarItem;
    }

    public String getCurrentSelectedDateString() {
        return this.currentSelectedDateString;
    }

    Date getEventCanUseStartDate() {
        return this.eventCanUseStartDate;
    }

    public String getScreenTitle() {
        return this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.TITLE);
    }

    public String getSelectedAffiliation() {
        return this.configurationInteractor.getSelectedAffiliation();
    }

    EventDateItem getSelectedEventDateItem() {
        return this.selectedEventDateItem;
    }

    public String getSelectedEventNameAcronym() {
        return this.eventNameAcronym;
    }

    public void onCalendarDateSelected(Calendar calendar) {
        BV bv;
        this.currentCalendar = calendar;
        this.currentSelectedDateString = DateTimeUtil.getFormattedStringDate(DateTimeUtil.getFormattedDate(calendar.getTime(), DateTimeUtil.DATE_TIME_FORMAT, this.locale), DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
        updatePartyMixValues();
        updateSelectedPartyMixItems();
        if (this.currentCalendar == null || (bv = this.view) == 0) {
            return;
        }
        if (((SpecialEventsConfigurationView) bv).getCalendarItem() != null) {
            this.calendarItem = ((SpecialEventsConfigurationView) this.view).getCalendarItem();
        } else {
            this.calendarItem = new CalendarItem(new x().b(DateTimeUtil.MONTH_PATTERN));
        }
        this.calendarItem.setSelectedDate(this.currentCalendar);
        ((SpecialEventsConfigurationView) this.view).addCalendar(this.calendarItem);
    }

    public void onContinueToReviewAndPurchase() {
        Date formattedDate = DateTimeUtil.getFormattedDate(this.currentSelectedDateString, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
        if (!UniversalCheckoutToggleUtils.isUnifiedCheckoutSpecialEventsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig)) {
            ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForCommerceCheckout(formattedDate, this.selectedPartyMixItems, this.selectedBrickItem.getCategory(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForSpecialEventsMobileSalesChat", String.class), false)));
        } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest(formattedDate);
        } else {
            ((SpecialEventsConfigurationView) this.view).navigateToReviewAndPurchaseScreen(this.configurationInteractor.createTicketOrderForUnifiedCheckout(formattedDate, this.selectedPartyMixItems, this.selectedBrickItem.getCategory()));
        }
    }

    @Subscribe
    public void onFetchAllowedAffiliationIds(AffiliationsIdsResponseEvent affiliationsIdsResponseEvent) {
        this.crashHelper.trackTimedActionEnd(SpecialEventCommerceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "Affiliations");
        if (affiliationsIdsResponseEvent.isSuccess()) {
            fetchData(this.productType, (AffiliationIdsResponse) affiliationsIdsResponseEvent.getPayload());
        } else {
            fetchData(this.productType, null);
        }
    }

    @Subscribe
    public void onImportantDetailsEvent(DscribeInteractor.DscribeResponseEvent dscribeResponseEvent) {
        this.crashHelper.trackTimedActionEnd(SpecialEventCommerceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, SpecialEventCommerceConstants.ANALYTICS_IMPORTANT_DETAILS);
        if (dscribeResponseEvent.getPayload() == null || !dscribeResponseEvent.isSuccess()) {
            this.dscribeInteractor.buildImportantDetails();
            return;
        }
        try {
            this.dscribeInteractor.buildImportantDetails((DscribeResponse) dscribeResponseEvent.getPayload());
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void onItemPickerValueChanged(SpecialEventPartyMixItem specialEventPartyMixItem, int i) {
        specialEventPartyMixItem.setValue(i);
        try {
            this.partyMixItems = ((SpecialEventsConfigurationView) this.view).getPartyMixItems();
            int iCalculatePartyItemsSum = calculatePartyItemsSum();
            this.partyMixSum = iCalculatePartyItemsSum;
            ((SpecialEventsConfigurationView) this.view).setBufferSpacing(iCalculatePartyItemsSum == 0);
            calendarEvent(this.partyMixSum);
            int partyMixMaxValue = this.configurationInteractor.getPartyMixMaxValue(this.selectedBrickItem.getMaxNumberOfTickets());
            int i2 = this.partyMixSum;
            if (i2 >= partyMixMaxValue) {
                if (i2 > partyMixMaxValue) {
                    specialEventPartyMixItem.setValue(calculatePartyMixOffset(specialEventPartyMixItem));
                }
                updatePartyMix(false);
            }
            if (!specialEventPartyMixItem.isEnabled() && this.partyMixSum < partyMixMaxValue) {
                updatePartyMix(true);
            }
            updateSelectedTicketPricePerCount();
            updateSelectedPartyMixItems();
            updateSubtotal(this.partyMixSum);
        } catch (Exception e) {
            e.getMessage();
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
        }
    }

    public void onSelectedEventDate(EventDateItem eventDateItem) {
        this.selectedEventDateItem = eventDateItem;
        String formattedDate = DateTimeUtil.getFormattedDate(eventDateItem.getStartDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale);
        this.currentCalendar = DateTimeUtil.dateToCalendar(DateTimeUtil.getFormattedDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, this.locale), this.timeZone);
        this.currentSelectedDateString = DateTimeUtil.getFormattedStringDate(formattedDate, DateTimeUtil.DATE_TIME_FORMAT, DateTimeUtil.MONTH_DAY_YEAR_FORMAT, this.locale);
        for (SpecialEventPartyMixItem specialEventPartyMixItem : this.partyMixItems) {
            EventDateInfo eventDateInfo = eventDateItem.getLowestPriceCalendarByAgeGroup().get(AgeGroup.fromString(specialEventPartyMixItem.getAgeGroup()));
            if (eventDateInfo != null) {
                specialEventPartyMixItem.setProductInstanceId(eventDateInfo.getProductInstanceId());
                specialEventPartyMixItem.setProductInstanceName(getProductInstanceNameById(eventDateInfo.getProductInstanceId()));
                specialEventPartyMixItem.setProductSKU(eventDateInfo.getSku());
                this.dataManager.setCurrentProductInstanceId(eventDateInfo.getProductInstanceId());
                if (eventDateInfo.getPricing() != null) {
                    specialEventPartyMixItem.setVisualPrice(eventDateInfo.getPricing().getSubtotal());
                    SpecialEventTicketPricing.Builder builder = new SpecialEventTicketPricing.Builder();
                    builder.setSubtotal(eventDateInfo.getPricing().getSubtotal());
                    builder.setTax(eventDateInfo.getPricing().getTax());
                    builder.setCurrency(eventDateInfo.getPricing().getCurrency());
                    builder.setTotal(eventDateInfo.getPricing().getTotal());
                    specialEventPartyMixItem.setProductPricing(builder.build());
                    this.dscribeInteractor.buildImportantDetails();
                }
            }
        }
        ((SpecialEventsConfigurationView) this.view).updatePartyMix(this.partyMixItems);
        updateSelectedTicketPricePerCount();
        updateSelectedPartyMixItems();
        updateSubtotal(this.partyMixSum);
    }

    @Subscribe
    public void onSpecialEvent(SpecialEventsResponseEvent specialEventsResponseEvent) {
        if (specialEventsResponseEvent == null || !specialEventsResponseEvent.isSuccess()) {
            if (specialEventsResponseEvent == null || specialEventsResponseEvent.getError() == null) {
                showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
                return;
            }
            if (specialEventsResponseEvent.getError().getMessage() != null) {
                specialEventsResponseEvent.getError().getMessage();
            }
            showError(specialEventsResponseEvent.getError());
            return;
        }
        if (specialEventsResponseEvent.getPayload() == null) {
            showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
            return;
        }
        if (specialEventsResponseEvent.getPayload() instanceof SpecialEventTicket) {
            SpecialEventTicket specialEventTicket = (SpecialEventTicket) specialEventsResponseEvent.getPayload();
            if (specialEventTicket == null || !specialEventTicket.isMarketable()) {
                showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
                return;
            }
            BrickItem brickItemCreateBrickItem = this.configurationInteractor.createBrickItem(specialEventTicket);
            if (brickItemCreateBrickItem.getTicketStatus().equals(SpecialEventCommerceConstants.NOT_MARKETABLE)) {
                showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
                return;
            }
            try {
                displayBrickItem(brickItemCreateBrickItem);
                fetchImportantDetails(brickItemCreateBrickItem.getEventID());
            } catch (Exception e) {
                e.getMessage();
                showError(new Throwable(SpecialEventCommerceConstants.EMPTY_LIST));
            }
        }
    }

    public void setCalendarStartEndDate(Date date, Date date2) {
        Date currentTimeByTimeZone = DateTimeUtil.getCurrentTimeByTimeZone(this.configuration.getTicketSalesSellableDate(), this.configuration.getThemePark().getTimeZone());
        Calendar calendar = Calendar.getInstance();
        if (date == null || !currentTimeByTimeZone.before(date)) {
            calendar.setTime(currentTimeByTimeZone);
        } else {
            calendar.setTime(date);
        }
        Calendar calendar2 = Calendar.getInstance();
        if (date2 != null) {
            calendar2.setTime(date2);
        } else {
            calendar2.setTime(DateTimeUtil.getFormattedDate(this.selectedBrickItem.getEventEndDate(), DateTimeUtil.DATE_TIME_FORMAT, this.locale));
        }
        ((SpecialEventsConfigurationView) this.view).setCalendarViewDateRange(calendar, calendar2);
    }

    void setCurrentCalendar(Calendar calendar) {
        this.currentCalendar = calendar;
    }

    void setDateSelectionType(String str) {
        this.dateSelectionType = str;
    }

    void setEventCanUseStartDate(Date date) {
        this.eventCanUseStartDate = date;
    }

    void setLowestPriceCalendarMap(Map<String, Map<AgeGroup, EventDateInfo>> map) {
        this.lowestPriceCalendarMap = map;
    }

    void setPartyMixItems(List<SpecialEventPartyMixItem> list) {
        this.partyMixItems = list;
    }

    public void setScreenTitle() {
        ((SpecialEventsConfigurationView) this.view).setSpecialEventConfigureScreenTitle(getScreenTitle());
    }

    void setSelectedAffiliation(String str) {
        this.selectedAffiliation = str;
    }

    void setSelectedBrickItem(BrickItem brickItem) {
        this.selectedBrickItem = brickItem;
    }

    public void setShouldFetchAffiliationList() {
        this.dataManager.setShouldFetchAffiliation();
    }

    public void trackLearnMoreAction() {
        this.analyticsManager.trackLearnMoreAction(this.eventNameAcronym);
    }

    public void trackSeeAdditionalPricingAction() {
        this.analyticsManager.trackSeeAdditionalPricingAction(this.eventNameAcronym);
    }

    public void trackSeeImportantDetailsAction() {
        this.analyticsManager.trackSeeImportantDetailsAction(this.eventNameAcronym);
    }

    public void updateAffiliation() {
        clearImportantDetailsMap();
        String userDefaultAffiliation = this.configurationInteractor.getUserDefaultAffiliation();
        this.configurationInteractor.updateSelectedAffiliation(userDefaultAffiliation);
        ((SpecialEventsConfigurationView) this.view).updateSelectedAffiliation(userDefaultAffiliation);
    }

    public void updateProductTypes() {
        ((SpecialEventsConfigurationView) this.view).removeProductTypes();
    }

    public void updateSelectedAffiliation() {
        Map<String, List<PricePerAgeGroup>> lowestPricesByAffiliationMap;
        if (!this.configurationInteractor.getSelectedAffiliation().equals(this.selectedAffiliation)) {
            clearImportantDetailsMap();
        }
        BigDecimal price = BigDecimal.ZERO;
        this.selectedAffiliation = this.configurationInteractor.getSelectedAffiliation().replace(Affiliations.Affiliation.AffiliationType.PASSHOLDER.getValue(), SpecialEventCommerceConstants.APH);
        if (!this.selectedBrickItem.getTicketAffiliations().contains(this.selectedAffiliation) && (lowestPricesByAffiliationMap = this.selectedBrickItem.getLowestPricesByAffiliationMap()) != null) {
            for (Map.Entry<String, List<PricePerAgeGroup>> entry : lowestPricesByAffiliationMap.entrySet()) {
                String key = entry.getKey();
                if (!key.equals(this.selectedAffiliation)) {
                    for (PricePerAgeGroup pricePerAgeGroup : entry.getValue()) {
                        if (!pricePerAgeGroup.getAgeGroup().equals(SpecialEventCommerceConstants.CHILD) && (price.equals(BigDecimal.ZERO) || pricePerAgeGroup.getPrice().floatValue() < price.floatValue())) {
                            price = pricePerAgeGroup.getPrice();
                            this.selectedAffiliation = key;
                        }
                    }
                }
            }
        }
        this.configurationInteractor.updateSelectedAffiliation(this.selectedAffiliation);
        ((SpecialEventsConfigurationView) this.view).updateSelectedAffiliation(this.selectedAffiliation);
    }
}
