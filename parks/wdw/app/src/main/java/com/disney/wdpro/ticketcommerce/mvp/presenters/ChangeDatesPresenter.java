package com.disney.wdpro.ticketcommerce.mvp.presenters;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.manager.ChangeDatesAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.CalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.ChangeDatesData;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsCalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeDatesView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarItem;
import com.disney.wdpro.ticketcommerce.ui.model.ChangeDatesCalendarDrawerItem;
import com.disney.wdpro.ticketcommerce.ui.model.CheckboxOptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.DisclaimerItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantDetailsTitleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCell;
import com.disney.wdpro.ticketcommerce.ui.model.PriceCellMap;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricingModalOrigin;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.collect.h1;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
@Instrumented
public class ChangeDatesPresenter extends TicketCommercePresenter<ChangeDatesView> {
    private static final int CALENDAR_NUM_DAY_KEY = 9999;
    private static final Set<String> INVALID_PRICE_PER_DAY_SET = h1.A("Unavailable", "NO_PRICE_DATE");
    private com.disney.wdpro.analytics.a abTestingHelper;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private final CalendarInteractor calendarInteractor;
    private final ChangeDatesAnalyticsManager changeDatesAnalyticsManager;
    private ChangeDatesInteractor changeDatesInteractor;
    private com.disney.wdpro.commons.j commonsEnvironment;
    private CouchbaseResourceManager couchbaseResourceManager;
    private TnPClientServicesNewRelicCrashHelper crashHelper;
    private Calendar currentVisibleMonth;
    private Calendar dateNow;
    private final SimpleDateFormat datesMapFormatter;
    private final DisneyThemePark disneyThemePark;
    private final SimpleDateFormat displayDateFormat;
    private boolean displayMonthOfSelectedDate;
    private ProductPricing flexPricing;
    private GlobalResourceManager globalResourceManager;
    private Handler handler;
    private boolean isTicketUpgradable;
    private Calendar lastFpAvailabilityWithPrice;
    private String lastTrackedSelectedDate;
    private Calendar maxCalendarDate;
    private final ModificationsResourceProvider modificationsResourceProvider;
    private ProductPricing pricingBeforeServiceUpdate;
    private boolean pricingModalValidated;
    private RemoteConfiguration remoteConfiguration;
    private Date startDateBeforeServiceUpdate;
    private final TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;
    private final x time;
    private final SimpleDateFormat trayDateFormat;
    private TreeSet<String> unavailableDates;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected ChangeDatesPresenter(Bus bus, ChangeDatesInteractor changeDatesInteractor, CalendarInteractor calendarInteractor, x xVar, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, com.disney.wdpro.commons.j jVar, CouchbaseResourceManager couchbaseResourceManager, GlobalResourceManager globalResourceManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper) {
        super(bus);
        this.pricingModalValidated = false;
        this.changeDatesInteractor = changeDatesInteractor;
        this.time = xVar;
        this.calendarInteractor = calendarInteractor;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.datesMapFormatter = new SimpleDateFormat("yyyy-MM-dd");
        this.displayDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.trayDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.changeDatesAnalyticsManager = new ChangeDatesAnalyticsManager(kVar);
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.commonsEnvironment = jVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.globalResourceManager = globalResourceManager;
        this.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
        this.dateNow = CalendarUtils.getNowTrimedCalendar(xVar);
        this.maxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(xVar));
        this.unavailableDates = w2.o();
        this.handler = new Handler(Looper.getMainLooper());
    }

    private void addCalendar() {
        this.currentVisibleMonth = CalendarUtils.getCalendar(this.time);
        CalendarItem calendarItem = new CalendarItem(CALENDAR_NUM_DAY_KEY, new SimpleDateFormat(CalendarUtils.MONTH_PATTERN), this.changeDatesInteractor.getMaxCalendarDate(), null);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate());
        calendarItem.setSelectedDate(calendar);
        this.currentVisibleMonth.setTime(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate());
        if (!this.changeDatesInteractor.isCurrentSelectedProductFlex()) {
            ((ChangeDatesView) this.view).addCalendar(calendarItem);
            fetchCalendarPrices();
        } else {
            this.flexPricing = this.changeDatesInteractor.getCurrentSelectedProduct().getModificationPricing();
            calendarItem.enableCalendar(false);
            ((ChangeDatesView) this.view).addCalendar(calendarItem);
            refreshScreenWithCalendarView(calendar);
        }
    }

    private void addCheckoutButton(boolean z) {
        String continueButtonText = this.changeDatesInteractor.isIOTATicket() ? this.changeDatesInteractor.getContinueButtonText() : this.changeDatesInteractor.getCheckoutButtonText();
        BigDecimal total = this.changeDatesInteractor.getCurrentSelectedProduct().getModificationPricing().getTotal();
        if (!this.changeDatesInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            continueButtonText = this.changeDatesInteractor.getSubmitButtonText();
        }
        ((ChangeDatesView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, continueButtonText, z));
    }

    private void addDisclaimerMessage() {
        ((ChangeDatesView) this.view).addDisclaimer(new DisclaimerItem(this.changeDatesInteractor.getDisclaimerText()));
    }

    private void addDividingLine() {
        ((ChangeDatesView) this.view).addDividingLine();
    }

    private void addFlexibleDatesOption() {
        CheckboxOptionItem checkboxOptionItem = new CheckboxOptionItem();
        checkboxOptionItem.setViewType(RecyclerViewConstants.MODIFICATIONS_FLEXIBLE_DATES_OPTION_ITEM);
        checkboxOptionItem.setCheckboxTitle(this.modificationsResourceProvider.getChangeDatesFlexibleDatesOptionTitle());
        checkboxOptionItem.setDescription(this.changeDatesInteractor.getFlexDescription());
        checkboxOptionItem.setChecked(this.changeDatesInteractor.isCurrentSelectedProductFlex());
        if (((ChangeDatesView) this.view).isFlexDateSelected()) {
            onFlexibleOptionSelected(true);
            checkboxOptionItem.setChecked(true);
        }
        ((ChangeDatesView) this.view).addFlexibleDatesOption(checkboxOptionItem);
    }

    private void addImportantDetailsTitle() {
        ((ChangeDatesView) this.view).addImportantDetailsTitle(new ImportantDetailsTitleItem(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.IMPORTANT_DETAILS_LINK, this.isTicketUpgradable), true));
    }

    private void addImportantInformation() {
        ((ChangeDatesView) this.view).addImportantInformation(new ImportantInformationSectionItem(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_ICON, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_TITLE, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_DESCRIPTION, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_BUTTON_TEXT, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(this.globalResourceManager.isCmeReservationAvailabilityCalendarEnabled() ? CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_BUTTON_URL : CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_URL, this.isTicketUpgradable), this.commonsEnvironment.getWebBaseUrl(), this.changeDatesInteractor.getCurrentSelectedProduct().getSku(), this.datesMapFormatter.format(this.dateNow.getTime()), this.datesMapFormatter.format(this.calendarInteractor.getMaxCalendarDate().getTime())));
    }

    private void addMakeMoreChangesButton(boolean z) {
        if (this.changeDatesInteractor.isIOTATicket()) {
            return;
        }
        ((ChangeDatesView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.changeDatesInteractor.getMakeMoreChangesButtonText(), z));
    }

    private void addNoMarginDividingLine() {
        ((ChangeDatesView) this.view).addNoMarginDividingLine();
    }

    private void addSelectedTicketPricePerCount() {
        ((ChangeDatesView) this.view).addSelectedTicketPricePerCount(buildPricePerCountItems(this.changeDatesInteractor.getPartyMixList()));
    }

    private void addSubtitle() {
        ((ChangeDatesView) this.view).addSubtitle(new TextItem(this.couchbaseResourceManager.getChangeDateString("description", this.isTicketUpgradable), RecyclerViewConstants.MODS_CHANGE_DATES_DESCRIPTIONS));
    }

    private void addTotalModule(ProductPricing productPricing) {
        TotalModuleItem totalModuleItem;
        ProductPricing productPricing2;
        if (productPricing != null) {
            totalModuleItem = new TotalModuleItem(productPricing, this.disneyThemePark.getLocale());
        } else {
            totalModuleItem = (!this.changeDatesInteractor.isCurrentSelectedProductFlex() || (productPricing2 = this.flexPricing) == null) ? null : new TotalModuleItem(productPricing2, this.disneyThemePark.getLocale());
        }
        if (totalModuleItem != null) {
            totalModuleItem.setSubtotalTitle(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.PRICING_SUM_SUBTOTAL, this.isTicketUpgradable));
            totalModuleItem.setTaxTitle(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.PRICING_SUM_TAX, this.isTicketUpgradable));
            totalModuleItem.setTotalTitle(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.COST_TO_CHANGE, this.isTicketUpgradable));
            totalModuleItem.setTotalCurrencyDescription(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.PRICING_SUM_USD, this.isTicketUpgradable));
            totalModuleItem.setEnableFromPricing(this.changeDatesInteractor.isIOTATicket());
            totalModuleItem.setFromPricingText(this.changeDatesInteractor.getCostToChangeFromPricingText());
            ((ChangeDatesView) this.view).addPrice(totalModuleItem);
        }
    }

    private void addViewsBelowImportantDetailsOrFlexOptions() {
        ((ChangeDatesView) this.view).addSelectedTicketNameAndValidDate(updateSelectedTicketNameAndValidDate());
        addSelectedTicketPricePerCount();
        addDividingLine();
        addNoMarginDividingLine();
    }

    private void buildCalendarPrices(TreeMap<Date, ModsCalendarDate> treeMap) {
        Map mapSynchronizedMap = Collections.synchronizedMap(treeMap);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        PriceCellMap priceCellMap = new PriceCellMap(this.time);
        if (this.dateNow.before(this.maxCalendarDate) || CalendarUtils.isSameDate(this.dateNow, this.maxCalendarDate)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.dateNow.getTime());
            while (true) {
                if (!calendar.before(this.maxCalendarDate) && !calendar.equals(this.maxCalendarDate)) {
                    break;
                }
                Date time = calendar.getTime();
                try {
                    time = simpleDateFormat.parse(simpleDateFormat.format(time));
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Date date = time;
                if (mapSynchronizedMap == null || mapSynchronizedMap.get(date) == null) {
                    priceCellMap.put(date, new PriceCell(date, t1.t(), BigDecimal.ZERO, "Unavailable", false));
                } else {
                    Date validityStartDate = ((ModsCalendarDate) mapSynchronizedMap.get(date)).getValidityStartDate();
                    try {
                        validityStartDate = simpleDateFormat.parse(simpleDateFormat.format(validityStartDate));
                    } catch (ParseException e2) {
                        e2.printStackTrace();
                    }
                    Date date2 = validityStartDate;
                    ProductPricing pricing = ((ModsCalendarDate) mapSynchronizedMap.get(date2)).getPricing();
                    if (pricing != null && date2 != null && (date2.before(this.maxCalendarDate.getTime()) || CalendarUtils.isSameDay(date2, this.maxCalendarDate.getTime()))) {
                        String currencyWithoutDecimals = PriceUtils.formatCurrencyWithoutDecimals(pricing.getSubtotal(), this.disneyThemePark.getLocale());
                        HashMap mapT = t1.t();
                        BigDecimal subtotal = pricing.getSubtotal();
                        if (((ModsCalendarDate) mapSynchronizedMap.get(date2)).isStopSale() && this.changeDatesInteractor.isStopSaleAllowedForDate(date2)) {
                            currencyWithoutDecimals = "Unavailable";
                        }
                        priceCellMap.put(date2, new PriceCell(date2, mapT, subtotal, currencyWithoutDecimals, false));
                        Calendar calendar2 = Calendar.getInstance();
                        this.lastFpAvailabilityWithPrice = calendar2;
                        calendar2.setTime(date2);
                    }
                }
                calendar.add(5, 1);
            }
        }
        ((ChangeDatesView) this.view).getCalendarItem().setPriceCellMap(priceCellMap);
        ((ChangeDatesView) this.view).updateCalendar();
    }

    private List<PricePerCountItem> buildPricePerCountItems(List<AgeGroupCount> list) {
        ArrayList arrayListI = q1.i();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            for (AgeGroupCount ageGroupCount : list) {
                String changeDateString = ageGroupCount.getAgeGroup() == AgeGroup.CHILD ? this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.PRICING_SUM_CHILD_QTY, this.isTicketUpgradable) : this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.PRICING_SUM_ADULT_QTY, this.isTicketUpgradable);
                String strReplace = changeDateString.replace(TicketCommerceConstants.QUANTITY_VARIABLE, String.valueOf(ageGroupCount.getCount()));
                PricePerCountItem pricePerCountItem = new PricePerCountItem();
                pricePerCountItem.setDisplayPrice(false);
                pricePerCountItem.setCount(ageGroupCount.getCount());
                pricePerCountItem.setAgeGroup(ageGroupCount.getAgeGroup());
                pricePerCountItem.setAgeGroupText(changeDateString);
                pricePerCountItem.setPricePerCount(strReplace);
                arrayListI.add(pricePerCountItem);
                pricePerCountItem.setContentDescription(this.ticketCommerceResourceProvider.provideCurrentSelectionCountAccessibilityText(ageGroupCount.getCount(), ((ChangeDatesView) this.view).getAccessibilityAgeGroupText(changeDateString)));
            }
        }
        return arrayListI;
    }

    private boolean calendarHasSixRows() {
        Calendar selectedDate = ((ChangeDatesView) this.view).getCalendarItem().getSelectedDate();
        int actualMaximum = selectedDate.getActualMaximum(5);
        Calendar calendar = (Calendar) selectedDate.clone();
        calendar.set(5, 1);
        int i = calendar.get(7);
        if (i == 7) {
            return actualMaximum >= 30;
        }
        return i == 6 && actualMaximum == 31;
    }

    private ProductPricing getCurrentPricing(EligibleProduct eligibleProduct) {
        ProductPricing modificationPricing = eligibleProduct.getModificationPricing();
        ProductPricing.Builder builder = new ProductPricing.Builder();
        builder.setCurrency(modificationPricing.getCurrency());
        builder.setTax(modificationPricing.getTax());
        builder.setTotal(modificationPricing.getTotal());
        builder.setSubtotal(modificationPricing.getSubtotal());
        builder.setPricePerDay(modificationPricing.getPricePerDay());
        builder.setPartySelectMap(modificationPricing.getPartySelectMap());
        return builder.build();
    }

    private Map<String, MobilePolicy> getMobilePolicyMap() {
        HashMap mapT = t1.t();
        for (String str : this.changeDatesInteractor.getCurrentSelectedProduct().getPolicyIds()) {
            if (this.changeDatesInteractor.getMobilePolicyMaps().containsKey(str)) {
                mapT.put(str, this.changeDatesInteractor.getMobilePolicyMaps().get(str));
            }
        }
        return mapT;
    }

    private String getTicketValidDateDescription() {
        try {
            EligibleProduct currentSelectedProduct = this.changeDatesInteractor.getCurrentSelectedProduct();
            return this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(currentSelectedProduct.isFlex(), this.displayDateFormat.format(currentSelectedProduct.getValidityStartDate()), this.displayDateFormat.format(currentSelectedProduct.getValidityEndDate()), currentSelectedProduct.getNumberOfDays(), 2, currentSelectedProduct.getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private String getTrayTicketValidDateDescription() {
        EligibleProduct currentSelectedProduct = this.changeDatesInteractor.getCurrentSelectedProduct();
        String str = this.trayDateFormat.format(currentSelectedProduct.getValidityStartDate());
        String str2 = this.trayDateFormat.format(currentSelectedProduct.getValidityEndDate());
        if (this.changeDatesInteractor.isParkSpecificTicket()) {
            return this.changeDatesInteractor.getTrayDateParkSpecific(str);
        }
        return this.changeDatesInteractor.getTrayDate(str, str2, currentSelectedProduct.getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
    }

    private void handlePricingModal() {
        EligibleProduct currentProduct = this.changeDatesInteractor.getCurrentProduct();
        BigDecimal total = currentProduct.getModificationPricing().getTotal();
        ModsDataContainer modsDataContainer = getModsDataContainer();
        KPricingModalInfo kPricingModalInfoBuild = new KPricingModalInfo.Builder().setProductName(currentProduct.getName()).setNumberOfDays(Integer.valueOf(currentProduct.getNumberOfDays())).setValidityStartDate(currentProduct.getValidityStartDate()).setValidityEndDate(currentProduct.getValidityEndDate()).setOldPricing(this.pricingBeforeServiceUpdate).setNewPricing(currentProduct.getModificationPricing()).setNagivationLaunchedFrom(TicketCommerceConstants.LAUNCHED_FROM_SPOKE).setPartyMixList(modsDataContainer.getPartyMixList()).setOriginalProduct(modsDataContainer.getOriginalProduct()).setUpdatedProduct(modsDataContainer.getCurrentProduct()).setAffiliationMap(this.ticketModsUpgradesDataManager.getAffiliations()).setUserSwid(this.changeDatesInteractor.getAuthenticationManager().getUserSwid()).setPricingModalOrigin(PricingModalOrigin.CHANGE_DATE).build();
        if (this.pricingBeforeServiceUpdate.getTotal().compareTo(total) == 0 || !this.ticketModsUpgradesDataManager.isPeachEnabled(modsDataContainer) || this.changeDatesInteractor.isOriginalSelection() || kPricingModalInfoBuild.getPricingModalOrigin() == null) {
            return;
        }
        this.changeDatesInteractor.setCurrentProduct();
        this.changeDatesInteractor.setPark();
        ((ChangeDatesView) this.view).navigateToPricingModal(kPricingModalInfoBuild);
    }

    private void handleUIForError() {
        ((ChangeDatesView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.changeDatesInteractor.getCheckoutButtonText(), false));
        ((ChangeDatesView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.changeDatesInteractor.getMakeMoreChangesButtonText(), false));
    }

    private boolean isDateAvailableForPurchase() {
        boolean z;
        boolean zIsFpAvailability;
        this.unavailableDates.clear();
        ((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().clearPriceCellMapHighlighted();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CalendarUtils.DATE_FORMAT);
        TreeMap<Date, ModsCalendarDate> calendarDates = this.changeDatesInteractor.getChangeDatesData().getCalendarDates();
        Date validityStartDate = this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate();
        Date validityEndDate = getModsDataContainer().getCurrentProduct().getValidityEndDate();
        ModsCalendarDate modsCalendarDate = calendarDates != null ? calendarDates.get(validityStartDate) : null;
        if (modsCalendarDate == null) {
            this.unavailableDates.add(simpleDateFormat.format(validityStartDate));
            z = false;
        } else {
            validityStartDate = modsCalendarDate.getValidityStartDate();
            validityEndDate = modsCalendarDate.getValidityEndDate();
            z = true;
        }
        int numDaysBetween = CalendarUtils.getNumDaysBetween(validityEndDate, validityStartDate);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(validityStartDate);
        ((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().setDateHighlighted(calendar, 0);
        calendar.add(5, 1);
        int i = 0;
        while (i < numDaysBetween) {
            ((ChangeDatesView) this.view).getCalendarItem().setChangedMonth(true);
            if (modsCalendarDate != null) {
                ((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().setDateHighlighted(calendar, i == numDaysBetween + (-1) ? 2 : 1);
                if (((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().get(calendar) == null) {
                    ((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().put(calendar.getTime(), new PriceCell(calendar.getTime(), t1.t(), BigDecimal.ZERO, "NO_PRICE_DATE", false));
                }
            }
            if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketsFpAvailability", String.class), false)) {
                zIsFpAvailability = (calendarDates == null || calendarDates.get(calendar.getTime()) == null) ? false : calendarDates.get(calendar.getTime()).isFpAvailability();
                if (zIsFpAvailability && !calendar.after(this.lastFpAvailabilityWithPrice) && (((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().get(calendar) == null || INVALID_PRICE_PER_DAY_SET.contains(((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().get(calendar).getFormattedPricePerDay()))) {
                    this.unavailableDates.add(simpleDateFormat.format(calendar.getTime()));
                    z = false;
                }
            } else {
                zIsFpAvailability = false;
            }
            if (!zIsFpAvailability && ((ChangeDatesView) this.view).getCalendarItem().getPriceCellMap().get(calendar) == null) {
                this.unavailableDates.add(simpleDateFormat.format(calendar.getTime()));
                z = false;
            }
            calendar.add(5, 1);
            i++;
        }
        int iIntValue = this.remoteConfiguration.getAsType("mobileTicketPartialBlockoutThreshold", Integer.class) != null ? ((Integer) this.remoteConfiguration.getAsType("mobileTicketPartialBlockoutThreshold", Integer.class)).intValue() : 0;
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPartialBlockoutAndroid", String.class), false) || iIntValue <= 0 || numDaysBetween <= 0) {
            return z;
        }
        int i2 = numDaysBetween + 1;
        return i2 - this.unavailableDates.size() >= Math.max(i2 - iIntValue, this.changeDatesInteractor.getModsDataContainer().getCurrentProduct().getNumberOfDays());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCalendarDateSelected$0(CalendarItem calendarItem, Calendar calendar, int i) {
        calendarItem.getPriceCellMap().setUnavailableForPurchase(calendar);
        ((ChangeDatesView) this.view).removeViewsBelowCalendar();
        ((ChangeDatesView) this.view).removeCalendarDrawer();
        CalendarErrorDrawerItem calendarErrorDrawerItem = ((ChangeDatesView) this.view).getCalendarErrorDrawerItem();
        if (calendarErrorDrawerItem != null) {
            calendarErrorDrawerItem.setNumDays(i);
            calendarErrorDrawerItem.setUnavailableDates(this.unavailableDates);
            ((ChangeDatesView) this.view).updateCalendarErrorDrawer();
            addDisclaimerMessage();
            addImportantDetailsTitle();
            if (this.changeDatesInteractor.isCurrentSelectedProductFlex() || this.changeDatesInteractor.isFlexOptionAvailable()) {
                addFlexibleDatesOption();
                addDividingLine();
            }
            boolean z = !this.changeDatesInteractor.isOriginalSelection();
            boolean zIsMakeMoreChangesButtonEnabled = this.changeDatesInteractor.isMakeMoreChangesButtonEnabled();
            addCheckoutButton(z);
            addMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled);
            return;
        }
        CalendarErrorDrawerItem calendarErrorDrawerItem2 = new CalendarErrorDrawerItem();
        calendarErrorDrawerItem2.setTitle(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_HEADER, this.isTicketUpgradable));
        calendarErrorDrawerItem2.setDescription(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_MESSAGE, this.isTicketUpgradable));
        calendarErrorDrawerItem2.setNumDays(i);
        calendarErrorDrawerItem2.setUnavailableDates(this.unavailableDates);
        ((ChangeDatesView) this.view).addCalendarErrorDrawer(calendarErrorDrawerItem2);
        addDisclaimerMessage();
        addImportantDetailsTitle();
        if (this.changeDatesInteractor.isCurrentSelectedProductFlex() || this.changeDatesInteractor.isFlexOptionAvailable()) {
            addFlexibleDatesOption();
            addDividingLine();
        }
        boolean z2 = !this.changeDatesInteractor.isOriginalSelection();
        boolean zIsMakeMoreChangesButtonEnabled2 = this.changeDatesInteractor.isMakeMoreChangesButtonEnabled();
        addCheckoutButton(z2);
        addMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshScreenWithCalendarView$1(ProductPricing productPricing) {
        BV bv = this.view;
        if (bv == 0) {
            return;
        }
        ((ChangeDatesView) bv).removeViewsBelowCalendar();
        ((ChangeDatesView) this.view).addCalendarDrawer(updateCalendarDrawer());
        addDisclaimerMessage();
        addImportantDetailsTitle();
        if (this.changeDatesInteractor.isCurrentSelectedProductFlex() || this.changeDatesInteractor.isFlexOptionAvailable()) {
            addFlexibleDatesOption();
            addDividingLine();
        }
        boolean zIsOriginalSelection = this.changeDatesInteractor.isOriginalSelection();
        boolean zIsMakeMoreChangesButtonEnabled = this.changeDatesInteractor.isMakeMoreChangesButtonEnabled();
        addCheckoutButton(!zIsOriginalSelection);
        addMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled);
        if (zIsOriginalSelection) {
            return;
        }
        addViewsBelowImportantDetailsOrFlexOptions();
        addTotalModule(productPricing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshScreenWithCalendarView$2(Calendar calendar) {
        if (calendar != null) {
            updateViewsBelowFlexOptions(calendar.getTime());
            updateCalendarDrawer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$3(String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
                    if (!map.containsKey(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForCommerceCheckout());
                        return;
                    } else {
                        ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(getModsDataContainer())));
                        Objects.toString(map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForCommerceCheckout());
                return;
            }
        }
        ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForCommerceCheckout());
    }

    private void refreshScreenWithCalendarView(final Calendar calendar) {
        ModsCalendarDate modsCalendarDate = calendar != null ? this.changeDatesInteractor.getChangeDatesData().getCalendarDates().get(calendar.getTime()) : null;
        if (!this.changeDatesInteractor.isCurrentSelectedProductFlex()) {
            if (modsCalendarDate == null) {
                return;
            }
            if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPartialBlockoutAndroid", String.class), false) && !this.unavailableDates.isEmpty()) {
                return;
            }
        }
        if (((ChangeDatesView) this.view).getCalendarDrawerItem() == null) {
            Date validityStartDate = this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate();
            final ProductPricing pricing = this.changeDatesInteractor.getPricing(validityStartDate);
            this.changeDatesInteractor.updateCurrentProduct(pricing, validityStartDate);
            this.handler.post(new Runnable() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$refreshScreenWithCalendarView$1(pricing);
                }
            });
            return;
        }
        BV bv = this.view;
        ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem = bv != 0 ? ((ChangeDatesView) bv).getChangeDatesCalendarDrawerItem() : null;
        if (changeDatesCalendarDrawerItem != null) {
            changeDatesCalendarDrawerItem.setRequestAccessibilityFocus(true);
        }
        this.handler.post(new Runnable() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$refreshScreenWithCalendarView$2(calendar);
            }
        });
    }

    private void removeLastDividingLine() {
        ((ChangeDatesView) this.view).removeLastDividingLine();
    }

    private void removeNoMarginDividingLine() {
        ((ChangeDatesView) this.view).removeNoMarginDividingLine();
    }

    private void sendUnifiedCheckoutABTestingRequest() {
        this.abTestingHelper.a(TicketCommerceConstants.MOBILE_MDX_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.a
            public final void processResponse(String str) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$3(str);
            }
        });
    }

    private boolean shouldTrackSelectedDate(String str, Calendar calendar) {
        String str2 = this.lastTrackedSelectedDate;
        if (str2 == null || !str2.equals(str)) {
            this.lastTrackedSelectedDate = str;
            return true;
        }
        this.lastTrackedSelectedDate = str;
        return false;
    }

    private void updateButtons(boolean z, boolean z2) {
        updateCheckoutButton(z);
        ((ChangeDatesView) this.view).updateMakeMoreChangesButton(z2);
    }

    private ChangeDatesCalendarDrawerItem updateCalendarDrawer() {
        String strReplace;
        ChangeDatesCalendarDrawerItem changeDatesCalendarDrawerItem = ((ChangeDatesView) this.view).getChangeDatesCalendarDrawerItem();
        if (changeDatesCalendarDrawerItem == null) {
            changeDatesCalendarDrawerItem = new ChangeDatesCalendarDrawerItem();
        }
        changeDatesCalendarDrawerItem.setNumberOfDays(this.changeDatesInteractor.getModsDataContainer().getCurrentProduct().getNumberOfDays());
        List<Schedule> parkHours = this.ticketModsUpgradesDataManager.getParkHours(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate(), this.changeDatesInteractor.getModsDataContainer().getCurrentProduct().getFacilityId());
        long endDate = 0;
        long startDate = (parkHours == null || parkHours.isEmpty()) ? 0L : parkHours.get(0).getStartDate();
        if (parkHours != null && !parkHours.isEmpty()) {
            endDate = parkHours.get(0).getEndDate();
        }
        changeDatesCalendarDrawerItem.setTicketParkHoursEnabled(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketsParkHours", String.class), false));
        changeDatesCalendarDrawerItem.setStartDate(startDate);
        changeDatesCalendarDrawerItem.setEndDate(endDate);
        if (this.changeDatesInteractor.isOriginalSelection()) {
            changeDatesCalendarDrawerItem.setSelectedTicket(this.changeDatesInteractor.getTraySelectionOriginal());
        } else {
            changeDatesCalendarDrawerItem.setSelectedTicket(this.changeDatesInteractor.getTraySelectionNew());
        }
        String flexCurrentSelectionDescription = this.changeDatesInteractor.isCurrentSelectedProductFlex() ? this.changeDatesInteractor.getFlexCurrentSelectionDescription() : getTrayTicketValidDateDescription();
        changeDatesCalendarDrawerItem.setCostToChangeDescription(this.changeDatesInteractor.getCostToChangeString());
        if (this.changeDatesInteractor.isIOTATicket()) {
            strReplace = this.changeDatesInteractor.getTrayFromPriceString().replace("[price]", this.changeDatesInteractor.getCurrentSelectedProduct().getModificationPricing().getSubtotal().toString());
        } else {
            strReplace = TicketCommerceConstants.DOLLAR_SIGN + this.changeDatesInteractor.getCurrentSelectedProduct().getModificationPricing().getSubtotal().toString();
        }
        changeDatesCalendarDrawerItem.setTrayDisclaimer(this.changeDatesInteractor.getTrayDisclaimer());
        changeDatesCalendarDrawerItem.setFromPriceCost(strReplace);
        changeDatesCalendarDrawerItem.setTicketValidDateDescription(flexCurrentSelectionDescription);
        changeDatesCalendarDrawerItem.setTrayLinkText(this.changeDatesInteractor.getTrayLinkText());
        changeDatesCalendarDrawerItem.setTrayLink(this.changeDatesInteractor.getTrayLink());
        ((ChangeDatesView) this.view).updateCalendarDrawer();
        if (((ChangeDatesView) this.view).getCalendarItem() != null && ((ChangeDatesView) this.view).getCalendarItem().isLoading() && calendarHasSixRows()) {
            ((ChangeDatesView) this.view).updateCalendar();
        }
        return changeDatesCalendarDrawerItem;
    }

    private HeaderTitleAndDescriptionItem updateSelectedTicketNameAndValidDate() {
        HeaderTitleAndDescriptionItem selectedTicketNameAndValidDateItem = ((ChangeDatesView) this.view).getSelectedTicketNameAndValidDateItem();
        if (selectedTicketNameAndValidDateItem == null) {
            selectedTicketNameAndValidDateItem = new HeaderTitleAndDescriptionItem();
        }
        selectedTicketNameAndValidDateItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        selectedTicketNameAndValidDateItem.setTitle(this.changeDatesInteractor.getCurrentSelectedProduct().getName());
        selectedTicketNameAndValidDateItem.setDescription(this.changeDatesInteractor.isCurrentSelectedProductFlex() ? this.changeDatesInteractor.getFlexCurrentSelectionDescription() : getTicketValidDateDescription());
        ((ChangeDatesView) this.view).updateSelectedTicketNameAndValidDate();
        return selectedTicketNameAndValidDateItem;
    }

    private void updateTotalModule(ProductPricing productPricing, Date date) {
        ProductPricing productPricing2;
        TotalModuleItem totalModuleItem = ((ChangeDatesView) this.view).getTotalModuleItem();
        if (totalModuleItem != null) {
            if (productPricing != null) {
                totalModuleItem.update(productPricing, this.disneyThemePark.getLocale());
                ((ChangeDatesView) this.view).updatePrice(totalModuleItem);
                this.changeDatesInteractor.updateCurrentProduct(productPricing, date);
            } else {
                if (!this.changeDatesInteractor.isCurrentSelectedProductFlex() || (productPricing2 = this.flexPricing) == null) {
                    return;
                }
                totalModuleItem.update(productPricing2, this.disneyThemePark.getLocale());
                ((ChangeDatesView) this.view).updatePrice(totalModuleItem);
                this.changeDatesInteractor.updateCurrentProduct(this.flexPricing, date);
            }
        }
    }

    private void updateViewsBelowFlexOptions(Date date) {
        boolean zIsOriginalSelection = this.changeDatesInteractor.isOriginalSelection();
        boolean zIsMakeMoreChangesButtonEnabled = this.changeDatesInteractor.isMakeMoreChangesButtonEnabled();
        ProductPricing pricing = this.changeDatesInteractor.getPricing(date);
        this.changeDatesInteractor.updateCurrentProduct(pricing, date);
        if (zIsOriginalSelection) {
            if (((ChangeDatesView) this.view).getSelectedTicketNameAndValidDateItem() != null) {
                removeNoMarginDividingLine();
                ((ChangeDatesView) this.view).removeSelectedTicketNameAndValidDate();
                ((ChangeDatesView) this.view).removeSelectedTicketPricePerCount();
                removeLastDividingLine();
                ((ChangeDatesView) this.view).removePrice();
            }
        } else if (((ChangeDatesView) this.view).getSelectedTicketNameAndValidDateItem() == null) {
            addViewsBelowImportantDetailsOrFlexOptions();
            addTotalModule(pricing);
        } else {
            updateSelectedTicketNameAndValidDate();
            updateTotalModule(pricing, date);
        }
        updateButtons(!zIsOriginalSelection, zIsMakeMoreChangesButtonEnabled);
    }

    public void fetchCalendarPrices() {
        ((ChangeDatesView) this.view).showCalendarLoading();
        Calendar nowTrimedCalendar = CalendarUtils.getNowTrimedCalendar(this.time);
        nowTrimedCalendar.setTime(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate());
        if (!CalendarUtils.isSameMonth(this.dateNow, nowTrimedCalendar)) {
            this.displayMonthOfSelectedDate = true;
        }
        Calendar startDateCalendar = this.changeDatesInteractor.getStartDateCalendar(nowTrimedCalendar, -1);
        Calendar endDateCalendar = this.changeDatesInteractor.getEndDateCalendar(nowTrimedCalendar, 1);
        CalendarItem calendarItem = ((ChangeDatesView) this.view).getCalendarItem();
        if (endDateCalendar.before(startDateCalendar)) {
            endDateCalendar = (Calendar) startDateCalendar.clone();
            endDateCalendar.add(2, 1);
            endDateCalendar.set(5, endDateCalendar.getActualMaximum(5));
        }
        if (calendarItem != null) {
            calendarItem.setLoadingMonth(CALENDAR_NUM_DAY_KEY, startDateCalendar, endDateCalendar);
        }
        this.changeDatesInteractor.fetchChangeDateOptions(startDateCalendar, endDateCalendar, false, true);
    }

    public ModsDataContainer getModsDataContainer() {
        return this.changeDatesInteractor.getModsDataContainer();
    }

    public String getScreenTitle() {
        return this.changeDatesInteractor.getTitle();
    }

    public void init(ModsDataContainer modsDataContainer) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        CalendarItem calendarItem = ((ChangeDatesView) this.view).getCalendarItem();
        this.pricingBeforeServiceUpdate = getCurrentPricing(modsDataContainer.getCurrentProduct());
        this.startDateBeforeServiceUpdate = modsDataContainer.getCurrentProduct().getValidityStartDate();
        if (calendarItem == null) {
            this.changeDatesInteractor.init(modsDataContainer);
            addSubtitle();
            if (this.ticketModsUpgradesDataManager.isReservationRequired()) {
                addImportantInformation();
            }
            addCalendar();
        }
        this.changeDatesAnalyticsManager.setLinkCategory(((ChangeDatesView) this.view).getLinkCategory());
        trackState(modsDataContainer);
        this.pricingModalValidated = false;
    }

    public boolean isIotaTicket() {
        return this.changeDatesInteractor.isIOTATicket();
    }

    public void onCalendarDateSelected(Calendar calendar) {
        if (calendar == null) {
            return;
        }
        final Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendar.getTime());
        try {
            SimpleDateFormat simpleDateFormat = this.datesMapFormatter;
            calendar2.setTime(CalendarUtils.trimTime(simpleDateFormat.parse(simpleDateFormat.format(calendar.getTime())), TimeZone.getDefault()));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        final int numberOfDays = this.changeDatesInteractor.getModsDataContainer().getCurrentProduct().getNumberOfDays();
        Date validityStartDate = this.changeDatesInteractor.getModsDataContainer().getOriginalProduct().getValidityStartDate();
        String str = this.datesMapFormatter.format(calendar2.getTime());
        this.calendarInteractor.getCalendarWindow(calendar2);
        this.calendarInteractor.getCalendarWindowMod(validityStartDate, calendar2);
        BV bv = this.view;
        final CalendarItem calendarItem = bv != 0 ? ((ChangeDatesView) bv).getCalendarItem() : null;
        this.changeDatesInteractor.updateCurrentProduct(calendar2);
        if (calendarItem != null && calendarItem.getPriceCellMap() != null) {
            calendarItem.setSelectedDate(calendar2);
            if (this.changeDatesInteractor.isCurrentSelectedProductFlex() || isDateAvailableForPurchase()) {
                ((ChangeDatesView) this.view).removeCalendarErrorDrawer();
                refreshScreenWithCalendarView(calendar2);
            } else {
                this.handler.post(new Runnable() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onCalendarDateSelected$0(calendarItem, calendar2, numberOfDays);
                    }
                });
            }
        }
        if (shouldTrackSelectedDate(str, calendar2)) {
            ChangeDatesAnalyticsManager changeDatesAnalyticsManager = this.changeDatesAnalyticsManager;
            EligibleProduct originalProduct = getModsDataContainer().getOriginalProduct();
            EligibleProduct currentSelectedProduct = this.changeDatesInteractor.getCurrentSelectedProduct();
            List<AgeGroupCount> partyMixList = getModsDataContainer().getPartyMixList();
            ChangeDatesInteractor changeDatesInteractor = this.changeDatesInteractor;
            changeDatesAnalyticsManager.trackState(false, originalProduct, currentSelectedProduct, partyMixList, changeDatesInteractor.getPricingPerSku(changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()), this.ticketModsUpgradesDataManager.addChangeGuest());
        }
    }

    @Subscribe
    public void onChangeDatesOptionsResponse(ChangeDatesInteractor.ChangeDateResponseEvent changeDateResponseEvent) {
        this.crashHelper.trackTimedActionEnd("PricingCalendar");
        CalendarItem calendarItem = ((ChangeDatesView) this.view).getCalendarItem();
        Calendar startDate = changeDateResponseEvent.getStartDate();
        Calendar endDate = changeDateResponseEvent.getEndDate();
        if (changeDateResponseEvent.isSuccess() && changeDateResponseEvent.getPayload() != null && this.changeDatesInteractor.getChangeDatesData() != null) {
            TreeMap<Date, ModsCalendarDate> calendarDates = this.changeDatesInteractor.getChangeDatesData().getCalendarDates();
            Calendar selectedDate = calendarItem.getSelectedDate();
            calendarItem.setLoadedMonth(CALENDAR_NUM_DAY_KEY, startDate, endDate);
            if (this.changeDatesInteractor.getMaxCalendarDate() != null && this.dateNow.before(this.changeDatesInteractor.getMaxCalendarDate())) {
                calendarItem.setShouldSetMaxDate(true);
                Calendar maxCalendarDate = this.changeDatesInteractor.getMaxCalendarDate();
                this.maxCalendarDate = maxCalendarDate;
                calendarItem.setMaxCalendarDate(maxCalendarDate);
            }
            if (this.dateNow.after(this.maxCalendarDate)) {
                calendarItem.setFailedMonth(CALENDAR_NUM_DAY_KEY, startDate, endDate);
            } else {
                calendarItem.setLoadedMonth(CALENDAR_NUM_DAY_KEY, startDate, endDate);
            }
            if (selectedDate != null) {
                this.changeDatesInteractor.updateCurrentProduct(selectedDate);
            }
            if (((ChangeDatesData) changeDateResponseEvent.getPayload()).getMobilePolicyMap() != null) {
                this.changeDatesInteractor.setMobilePolicyMap(((ChangeDatesData) changeDateResponseEvent.getPayload()).getMobilePolicyMap());
            }
            buildCalendarPrices(calendarDates);
            if (selectedDate != null) {
                onCalendarDateSelected(selectedDate);
            }
        } else if (calendarItem != null && (!calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, this.currentVisibleMonth.getTime()) || !calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, startDate.getTime()))) {
            if (changeDateResponseEvent.getThrowable() != null && (changeDateResponseEvent.getThrowable() instanceof i0) && changeDateResponseEvent.getThrowable().getStatusCode() == 500) {
                calendarItem.setLoadedMonth(CALENDAR_NUM_DAY_KEY, startDate, endDate);
                calendarItem.endLoading();
                handleUIForError();
                ((ChangeDatesView) this.view).updateCalendar();
            } else {
                calendarItem.setFailedMonth(CALENDAR_NUM_DAY_KEY, startDate, endDate);
                handleUIForError();
                ((ChangeDatesView) this.view).showErrorBanner(changeDateResponseEvent.getThrowable());
            }
        }
        if (this.pricingModalValidated || calendarItem == null || this.startDateBeforeServiceUpdate.getTime() != calendarItem.getSelectedDate().getTime().getTime()) {
            return;
        }
        handlePricingModal();
        this.pricingModalValidated = true;
    }

    public void onChangedMonth(Calendar calendar) {
        this.currentVisibleMonth = calendar;
        if (CalendarUtils.isSameDate(this.dateNow, this.maxCalendarDate) || this.dateNow.after(this.maxCalendarDate)) {
            return;
        }
        BV bv = this.view;
        CalendarItem calendarItem = bv != 0 ? ((ChangeDatesView) bv).getCalendarItem() : null;
        if (calendarItem == null || !calendarItem.isEnable()) {
            return;
        }
        if (calendarItem.getSelectedDate() != null) {
            calendarItem.setShouldSetDate(CalendarUtils.isSameMonth(calendar, calendarItem.getSelectedDate()));
            if (this.displayMonthOfSelectedDate && !CalendarUtils.isSameMonth(calendar, calendarItem.getSelectedDate())) {
                calendarItem.setShouldSetDate(true);
                onCalendarDateSelected(calendarItem.getSelectedDate());
                this.displayMonthOfSelectedDate = false;
            }
        }
        if (!calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, calendar.getTime()) && !calendarItem.isMonthLoading(CALENDAR_NUM_DAY_KEY, calendar.getTime())) {
            Calendar startDateCalendar = this.changeDatesInteractor.getStartDateCalendar(calendar, -1);
            if (calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, startDateCalendar.getTime()) || calendarItem.isMonthLoading(CALENDAR_NUM_DAY_KEY, startDateCalendar.getTime())) {
                startDateCalendar = this.changeDatesInteractor.getStartDateCalendar(calendar, 0);
            }
            Calendar endDateCalendar = this.changeDatesInteractor.getEndDateCalendar(calendar, 1);
            if (calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, endDateCalendar.getTime()) || calendarItem.isMonthLoading(CALENDAR_NUM_DAY_KEY, endDateCalendar.getTime())) {
                endDateCalendar = this.changeDatesInteractor.getEndDateCalendar(calendar, 0);
            }
            this.changeDatesInteractor.fetchChangeDateOptions(startDateCalendar, endDateCalendar, false, true);
            calendarItem.setLoadingMonth(CALENDAR_NUM_DAY_KEY, startDateCalendar, endDateCalendar);
            ((ChangeDatesView) this.view).updateCalendar();
            return;
        }
        Calendar nextMonth = this.changeDatesInteractor.getNextMonth(calendar);
        Calendar previousMonth = this.changeDatesInteractor.getPreviousMonth(calendar);
        if (!this.changeDatesInteractor.getMaxCalendarDate().before(nextMonth) && !calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, nextMonth.getTime()) && !calendarItem.isMonthLoading(CALENDAR_NUM_DAY_KEY, nextMonth.getTime())) {
            Calendar endDateCalendar2 = this.changeDatesInteractor.getEndDateCalendar(nextMonth, 0);
            this.changeDatesInteractor.fetchChangeDateOptions(nextMonth, endDateCalendar2, false, true);
            calendarItem.setLoadingMonth(CALENDAR_NUM_DAY_KEY, nextMonth, endDateCalendar2);
            ((ChangeDatesView) this.view).updateCalendar();
            return;
        }
        if (CalendarUtils.getNowTrimedCalendar(this.time).after(previousMonth) || calendarItem.isMonthLoaded(CALENDAR_NUM_DAY_KEY, previousMonth.getTime()) || calendarItem.isMonthLoading(CALENDAR_NUM_DAY_KEY, previousMonth.getTime())) {
            if (calendarItem.isShouldSetDate()) {
                return;
            }
            calendarItem.endLoading();
            ((ChangeDatesView) this.view).updateCalendar();
            return;
        }
        Calendar startDateCalendar2 = this.changeDatesInteractor.getStartDateCalendar(previousMonth, 0);
        Calendar endDateCalendar3 = this.changeDatesInteractor.getEndDateCalendar(previousMonth, 0);
        this.changeDatesInteractor.fetchChangeDateOptions(startDateCalendar2, endDateCalendar3, false, true);
        calendarItem.setLoadingMonth(CALENDAR_NUM_DAY_KEY, startDateCalendar2, endDateCalendar3);
        ((ChangeDatesView) this.view).updateCalendar();
    }

    public void onCheckoutButtonSelected() {
        if (this.changeDatesInteractor.isIOTATicket()) {
            ((ChangeDatesView) this.view).navigateToChangeParkSpoke(getModsDataContainer(), this.displayDateFormat.format(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()));
            return;
        }
        TicketModsUpgradesDataManager ticketModsUpgradesDataManager = this.ticketModsUpgradesDataManager;
        ChangeDatesInteractor changeDatesInteractor = this.changeDatesInteractor;
        ticketModsUpgradesDataManager.setPricingPerSku(changeDatesInteractor.getPricingPerSku(changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()));
        this.changeDatesAnalyticsManager.trackActionCheckout(TrackActions.CHECKOUT, false, getModsDataContainer().getOriginalProduct(), this.changeDatesInteractor.getCurrentSelectedProduct(), getModsDataContainer().getPartyMixList(), this.ticketModsUpgradesDataManager.getPricingPerSku(), this.ticketModsUpgradesDataManager.addChangeGuest());
        if (!(this.isTicketUpgradable ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))) {
            ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForCommerceCheckout());
        } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest();
        } else {
            ((ChangeDatesView) this.view).navigateToCheckout(this.changeDatesInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(getModsDataContainer())));
        }
    }

    public void onFlexibleOptionSelected(boolean z) {
        Date validityStartDate = this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate();
        this.changeDatesInteractor.updateCurrentProduct(z);
        this.changeDatesAnalyticsManager.trackSelectFlexibleDatesOption(false, this.changeDatesInteractor.getModsDataContainer().getOriginalProduct(), this.changeDatesInteractor.getCurrentSelectedProduct(), getModsDataContainer().getPartyMixList(), this.changeDatesInteractor.getPricingPerSku(validityStartDate), this.ticketModsUpgradesDataManager.addChangeGuest(), z);
        CalendarItem calendarItem = ((ChangeDatesView) this.view).getCalendarItem();
        calendarItem.enableCalendar(!z);
        calendarItem.setClearSelection(z);
        calendarItem.setShouldSetDate(!z);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(validityStartDate);
        calendarItem.setSelectedDate(calendar);
        ((ChangeDatesView) this.view).updateCalendar();
        updateCalendarDrawer();
        updateViewsBelowFlexOptions(validityStartDate);
        if (z || this.changeDatesInteractor.isCurrentProductFlex()) {
            return;
        }
        fetchCalendarPrices();
    }

    public void onImportantDetailsSelected() {
        this.changeDatesAnalyticsManager.trackImportantDetailsAction();
        CalendarDate.Builder endDate = new CalendarDate.Builder().setStartDate(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()).setEndDate(this.changeDatesInteractor.getCurrentSelectedProduct().getValidityEndDate());
        if (((ChangeDatesView) this.view).getCalendarItem() != null && ((ChangeDatesView) this.view).getCalendarItem().getSelectedDate() != null) {
            endDate.setCurrentDate(((ChangeDatesView) this.view).getCalendarItem().getSelectedDate().getTime());
        }
        CalendarDate calendarDateBuild = endDate.build();
        ((ChangeDatesView) this.view).navigateToImportantDetails(this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.IMPORTANT_DETAILS_HEADERS, this.isTicketUpgradable), this.changeDatesInteractor.getImportantDetails(new ImportantDetailsData.Builder().setStartDate(calendarDateBuild.getStartDate()).setEndDate(calendarDateBuild.getEndDate()).setNumberOfDays(getModsDataContainer().getCurrentProduct().getNumberOfDays()).setMobilePolicyMap(getMobilePolicyMap()).build()));
    }

    public void onMakeMoreChangesButtonSelected() {
        this.ticketModsUpgradesDataManager.setUnavailableDates(this.unavailableDates);
        this.changeDatesInteractor.setCurrentProduct();
        this.changeDatesInteractor.setPark();
        if (this.changeDatesInteractor.getModifiedIotaProduct() != null) {
            this.changeDatesInteractor.setModifiedIotaProduct();
        }
        TicketModsUpgradesDataManager ticketModsUpgradesDataManager = this.ticketModsUpgradesDataManager;
        ChangeDatesInteractor changeDatesInteractor = this.changeDatesInteractor;
        ticketModsUpgradesDataManager.setPricingPerSku(changeDatesInteractor.getPricingPerSku(changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()));
        this.changeDatesAnalyticsManager.trackAction(TrackActions.MAKE_MORE_CHANGES, false, getModsDataContainer().getOriginalProduct(), this.changeDatesInteractor.getCurrentSelectedProduct(), getModsDataContainer().getPartyMixList(), this.ticketModsUpgradesDataManager.getPricingPerSku(), this.ticketModsUpgradesDataManager.addChangeGuest(), true);
        this.changeDatesInteractor.setShouldRefreshHub(true);
        ((ChangeDatesView) this.view).navigateBackToHub();
    }

    public void onTrayLinkClick() {
        ((ChangeDatesView) this.view).openLinkOnBrowser(this.changeDatesInteractor.getTrayLink());
    }

    public void retryFetchCalendarPrices() {
        onChangedMonth(this.currentVisibleMonth);
    }

    public void trackState(ModsDataContainer modsDataContainer) {
        ChangeDatesAnalyticsManager changeDatesAnalyticsManager = this.changeDatesAnalyticsManager;
        EligibleProduct originalProduct = modsDataContainer.getOriginalProduct();
        EligibleProduct currentSelectedProduct = this.changeDatesInteractor.getCurrentSelectedProduct();
        List<AgeGroupCount> partyMixList = modsDataContainer.getPartyMixList();
        ChangeDatesInteractor changeDatesInteractor = this.changeDatesInteractor;
        changeDatesAnalyticsManager.trackNewDateRequiredState(false, originalProduct, currentSelectedProduct, partyMixList, changeDatesInteractor.getPricingPerSku(changeDatesInteractor.getCurrentSelectedProduct().getValidityStartDate()), this.ticketModsUpgradesDataManager.addChangeGuest());
    }

    public void trackViewCalendarAction(String str, String str2) {
        this.changeDatesAnalyticsManager.trackViewCalendarAction(str, str2);
    }

    public void updateCheckoutButton() {
        updateCheckoutButton(!this.changeDatesInteractor.isOriginalSelection());
    }

    private void updateCheckoutButton(boolean z) {
        updateCheckoutButton(z, this.changeDatesInteractor.getCurrentSelectedProduct().getModificationPricing());
    }

    private void updateCheckoutButton(boolean z, ProductPricing productPricing) {
        BigDecimal total = productPricing.getTotal();
        String checkoutButtonText = this.changeDatesInteractor.getCheckoutButtonText();
        if (!this.changeDatesInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeDatesInteractor.getSubmitButtonText();
        }
        ((ChangeDatesView) this.view).updateCheckoutButton(z, checkoutButtonText);
    }
}
