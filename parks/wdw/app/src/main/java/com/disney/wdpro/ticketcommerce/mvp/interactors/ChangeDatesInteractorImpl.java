package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.AggregatedPricingCalendarListResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ChangeDatesData;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProductListResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsCalendarDate;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.ModificationsPricingCalendarResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.EntitlementRequest;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.ModificationsPricingCalendarRequestData;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeDatesInteractorImpl extends TicketModsDataManagerImpl implements ChangeDatesInteractor {
    private static final String FLEX_ADMISSION = "_FLX";
    private static final String FLEX_NON_ADMISSION = "FLX";
    private CalendarInteractor calendarInteractor;
    private ChangeDatesData changeDatesData;
    private CreateTicketOrderInteractor createTicketOrderInteractor;
    private EligibleProduct currentSelectedProduct;
    private List<EligibleProduct> eligibleProducts;
    private boolean isTicketUpgradable;
    private Calendar maxCalendarDate;
    private Map<String, MobilePolicy> mobilePolicyMap;
    private ModsDataContainer modsDataContainer;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public ChangeDatesInteractorImpl(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, CalendarInteractor calendarInteractor, x xVar, CreateTicketOrderInteractor createTicketOrderInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.mobilePolicyMap = t1.t();
        this.calendarInteractor = calendarInteractor;
        this.createTicketOrderInteractor = createTicketOrderInteractor;
        this.maxCalendarDate = getMaxCalendarDate();
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private List<PricingPerSku> buildProductPricingPerSku(Date date) {
        if (this.currentSelectedProduct.getModificationPricing().getPartySelectMap() == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        ProductPricing pricing = getPricing(date);
        if (pricing == null) {
            pricing = this.currentSelectedProduct.getModificationPricing();
        }
        for (Map.Entry<String, PartySelectItem> entry : this.currentSelectedProduct.getModificationPricing().getPartySelectMap().entrySet()) {
            String key = entry.getKey();
            PartySelectItem value = entry.getValue();
            ProductPricing.Builder builder2 = new ProductPricing.Builder();
            if (key.equalsIgnoreCase(this.currentSelectedProduct.getSku())) {
                builder2.setCurrency(pricing.getCurrency());
                builder2.setSubtotal(pricing.getSubtotal());
                builder2.setTotal(pricing.getTotal());
                builder2.setTax(pricing.getTax());
            }
            if (value.getModificationPrice().d() && !y.b(((Pricing) value.getModificationPrice().c()).getTotal())) {
                Pricing pricing2 = (Pricing) value.getModificationPrice().c();
                builder2.setCurrency(pricing2.getCurrency());
                builder2.setTotal(new BigDecimal(pricing2.getTotal()));
                if (!y.b(pricing2.getSubtotal())) {
                    builder2.setSubtotal(new BigDecimal(pricing2.getSubtotal()));
                }
                if (!y.b(pricing2.getTax())) {
                    builder2.setTax(new BigDecimal(pricing2.getTax()));
                }
            }
            builder.setSku(key);
            builder.setAgeGroup(value.getAgeGroup());
            builder.setPricing(builder2.build());
            arrayListI.add(builder.build());
        }
        return arrayListI;
    }

    private TreeMap<String, BigDecimal> findSkuAndSubtotalByAgeGroup(List<PricingPerSku> list, String str) {
        if (com.disney.wdpro.commons.utils.d.a(list)) {
            return null;
        }
        TreeMap<String, BigDecimal> treeMapZ = t1.z();
        for (PricingPerSku pricingPerSku : list) {
            String sku = pricingPerSku.getSku();
            if (str.equalsIgnoreCase(pricingPerSku.getAgeGroup()) && pricingPerSku.getPricing() != null) {
                treeMapZ.put(sku, pricingPerSku.getPricing().getSubtotal() != null ? pricingPerSku.getPricing().getSubtotal() : BigDecimal.ZERO);
                return treeMapZ;
            }
        }
        return null;
    }

    private Date getCurrentProductValidEndDateForFlex() {
        if (this.modsDataContainer.getCurrentProduct().isFlex()) {
            return this.currentSelectedProduct.getValidityEndDate();
        }
        EligibleProduct eligibleProduct = this.changeDatesData.getEligibleProduct(this.currentSelectedProduct, true);
        if (eligibleProduct != null) {
            return eligibleProduct.getValidityEndDate();
        }
        return null;
    }

    private ModificationsPricingCalendarRequestData getModificationPricingCalendarRequest(Calendar calendar, Calendar calendar2, boolean z) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String str = simpleDateFormat.format(CalendarUtils.trimTime(calendar.getTime(), calendar.getTimeZone()));
        String str2 = simpleDateFormat.format(CalendarUtils.trimTime(calendar2.getTime(), calendar2.getTimeZone()));
        String serviceFormattedValidityStartDate = this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityStartDate();
        String serviceFormattedValidityEndDate = this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityEndDate();
        HashSet hashSetH = w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values()));
        ArrayList arrayListI = q1.i();
        for (Map.Entry<String, String> entry : this.currentSelectedProduct.getEntitlementMap().entrySet()) {
            arrayListI.add(new EntitlementRequest(entry.getKey(), entry.getValue()));
        }
        return new ModificationsPricingCalendarRequestData(this.ticketCommerceConfiguration.getThemePark().getDisneyMobileStoreId(), str, str2, arrayListI, z, true, serviceFormattedValidityStartDate, serviceFormattedValidityEndDate, hashSetH);
    }

    private ThemeParkInformation getParkByFacilityId() {
        if (y.b(this.currentSelectedProduct.getFacilityId())) {
            return null;
        }
        return this.modsDataContainer.getParksList().stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.lambda$getParkByFacilityId$0((ThemeParkInformation) obj);
            }
        }).findAny().orElse(null);
    }

    private Date getValidEndDateFromSelectedDate() {
        if (getChangeDatesData().getCalendarDates().get(this.currentSelectedProduct.getValidityStartDate()) != null) {
            return getChangeDatesData().getCalendarDates().get(this.currentSelectedProduct.getValidityStartDate()).getValidityEndDate();
        }
        return null;
    }

    private boolean hasPreviousChanges() {
        return !this.modsDataContainer.getOriginalProduct().equals(this.modsDataContainer.getCurrentProduct());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getParkByFacilityId$0(ThemeParkInformation themeParkInformation) {
        return this.currentSelectedProduct.getFacilityId().equals(themeParkInformation.getFacilityId());
    }

    private String replaceWithEmptyString(String str, String str2) {
        return str.replace(str2, "");
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean areDatesSameMonth(Date date, Date date2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CalendarUtils.MONTH_PATTERN);
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(date2));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout() {
        return this.createTicketOrderInteractor.createTicketOrderForCommerceCheckout(this.modsDataContainer.getOriginalProduct(), this.currentSelectedProduct, this.modsDataContainer.getPartyMixList());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(boolean z) {
        return this.createTicketOrderInteractor.createTicketOrderForUnifiedCheckout(this.modsDataContainer.getOriginalProduct(), this.currentSelectedProduct, this.modsDataContainer.getPartyMixList(), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public ChangeDatesInteractor.ChangeDateResponseEvent fetchChangeDateOptions(Calendar calendar, Calendar calendar2, boolean z, boolean z2) {
        ChangeDatesInteractor.ChangeDateResponseEvent changeDateResponseEvent = new ChangeDatesInteractor.ChangeDateResponseEvent();
        try {
            ModificationsPricingCalendarResponse modificationsPricingCalendarResponse = this.ticketModsScriptletApiClient.getModificationsPricingCalendarResponse(getModificationPricingCalendarRequest(calendar, calendar2, z), this.ticketCommerceConfiguration.getTicketSalesSellableDate(), z2);
            Map<Date, ModsCalendarDate> mapT = t1.t();
            String validityStartDate = modificationsPricingCalendarResponse.getValidityStartDate();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            if (!CalendarUtils.isSameDate(Calendar.getInstance(), this.time.i())) {
                simpleDateFormat.setTimeZone(this.time.F());
            }
            this.maxCalendarDate.setTime(simpleDateFormat.parse(modificationsPricingCalendarResponse.getMaxPricingCalendarDate()));
            if (!this.currentSelectedProduct.isFlex()) {
                mapT = new AggregatedPricingCalendarListResponse().buildPricingCalendarList(modificationsPricingCalendarResponse.getAggregatedPricingCalendarList(), this.time);
                validityStartDate = simpleDateFormat.format(this.time.w());
            }
            Map<String, MobilePolicy> mapBuildMobilePolicies = buildMobilePolicies(modificationsPricingCalendarResponse.getMobilePolicies());
            List<EligibleProduct> listBuildEligibleProductList = new EligibleProductListResponse(this.importantDetailsInteractor).buildEligibleProductList(modificationsPricingCalendarResponse.getModificationProductList(), validityStartDate, this.time, this.modsDataContainer.getDefaultEntitlementId(), mapBuildMobilePolicies, y.e(this.modsDataContainer.getCurrentProduct().getAffiliationKey()));
            this.eligibleProducts = listBuildEligibleProductList;
            this.changeDatesData.addCalendarPrice(mapT, listBuildEligibleProductList, mapBuildMobilePolicies);
            if (modificationsPricingCalendarResponse.getContainsPriceFromDPE().d()) {
                this.modsDataContainer.setIsPeachEnabled(((Boolean) modificationsPricingCalendarResponse.getContainsPriceFromDPE().c()).booleanValue());
            }
            changeDateResponseEvent.setResult(this.changeDatesData);
        } catch (Exception e) {
            changeDateResponseEvent.setException(e);
        }
        changeDateResponseEvent.setStartDate(calendar);
        changeDateResponseEvent.setEndDate(calendar2);
        return changeDateResponseEvent;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public ChangeDatesData getChangeDatesData() {
        return this.changeDatesData;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getCheckoutButtonText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getContinueButtonText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON_CONTINUE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getCostToChangeFromPricingText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TOTAL_COST_TO_CHANGE_FROM_TEXT, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getCostToChangeString() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_COST_TO_CHANGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public int getCurrentNumberOfDays() {
        return this.currentSelectedProduct.getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public EligibleProduct getCurrentProduct() {
        return this.currentSelectedProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Date getCurrentProductValidEndDate() {
        if (this.currentSelectedProduct.isFlex()) {
            return getCurrentProductValidEndDateForFlex();
        }
        if (getChangeDatesData().getCalendarDates() != null) {
            return getValidEndDateFromSelectedDate();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public EligibleProduct getCurrentSelectedProduct() {
        return this.currentSelectedProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getDisclaimerText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.DISCLAIMER_MESSAGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Calendar getEndDateCalendar(Calendar calendar, int i) {
        return this.calendarInteractor.getEndDateCalendar(calendar, i, getMaxCalendarDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getFlexCurrentSelectionDescription() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.FLEX_CURRENT_SELECTION, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getFlexDescription() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.FLEX_DESCRIPTION, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public List<ImportantDetails> getImportantDetails(ImportantDetailsData importantDetailsData) {
        ArrayList arrayListI = q1.i();
        Iterator<Map.Entry<String, MobilePolicy>> it = importantDetailsData.getMobilePolicyMap().entrySet().iterator();
        while (it.hasNext()) {
            arrayListI.add(it.next().getKey());
        }
        return this.importantDetailsInteractor.getImportantDetails(arrayListI, importantDetailsData);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getMakeMoreChangesButtonText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Calendar getMaxCalendarDate() {
        if (this.maxCalendarDate == null) {
            this.maxCalendarDate = CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(this.time));
        }
        return this.maxCalendarDate;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Map<String, MobilePolicy> getMobilePolicyMaps() {
        return this.mobilePolicyMap;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public EligibleProduct getModifiedIotaProduct() {
        return this.modsDataContainer.getModifiedIotaProduct();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public ModsDataContainer getModsDataContainer() {
        return this.modsDataContainer;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Calendar getNextMonth(Calendar calendar) {
        return this.calendarInteractor.getNextMonth(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public List<AgeGroupCount> getPartyMixList() {
        return this.modsDataContainer.getPartyMixList();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Calendar getPreviousMonth(Calendar calendar) {
        return this.calendarInteractor.getPreviousMonth(calendar);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public ProductPricing getPricing(Date date) {
        if (isCurrentSelectedProductFlex()) {
            EligibleProduct eligibleProduct = this.changeDatesData.getEligibleProduct(this.currentSelectedProduct, true);
            if (eligibleProduct != null) {
                return eligibleProduct.getModificationPricing();
            }
            return null;
        }
        if (com.disney.wdpro.commons.utils.d.b(this.changeDatesData.getCalendarDates()) || getChangeDatesData().getCalendarDates().get(date) == null) {
            return null;
        }
        return getChangeDatesData().getCalendarDates().get(date).getPricing();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public List<PricingPerSku> getPricingPerSku(Date date) {
        return (com.disney.wdpro.commons.utils.d.b(this.changeDatesData.getCalendarDates()) || getChangeDatesData().getCalendarDates().get(date) == null || getChangeDatesData().getCalendarDates().get(date).getPricingPerSku() == null) ? buildProductPricingPerSku(date) : getChangeDatesData().getCalendarDates().get(date).getPricingPerSku();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public Calendar getStartDateCalendar(Calendar calendar, int i) {
        return this.calendarInteractor.getStartDateCalendar(calendar, i);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getSubmitButtonText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTitle() {
        return this.couchbaseResourceManager.getChangeDateString("title", this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayDate(String str, String str2, boolean z) {
        int currentNumberOfDays = getCurrentNumberOfDays();
        String changeDateString = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE, this.isTicketUpgradable);
        String changeDateString2 = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE_RANGE_1_DAY, this.isTicketUpgradable);
        String changeDateString3 = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE_RANGE, this.isTicketUpgradable);
        if (!y.b(changeDateString)) {
            changeDateString = changeDateString.replace(TicketCommerceConstants.DATE_VARIABLE, str);
        }
        String strReplace = !y.b(changeDateString2) ? changeDateString2.replace("[from]", str).replace("[to]", str2) : "";
        String strReplace2 = y.b(changeDateString3) ? "" : changeDateString3.replace("[days]", String.valueOf(currentNumberOfDays)).replace("[from]", str).replace("[to]", str2);
        if (currentNumberOfDays > 1) {
            return strReplace2;
        }
        return str.equals(str2) ? changeDateString : strReplace;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayDateParkSpecific(String str) {
        String name = getParkByFacilityId() != null ? getParkByFacilityId().getName() : "";
        String changeDateString = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE_PARK_SPECIFIC, this.isTicketUpgradable);
        return !y.b(changeDateString) ? changeDateString.replace(TicketCommerceConstants.DATE_VARIABLE, str).replace(TicketCommerceConstants.PARK_VARIABLE, name) : "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayDateRange() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE_RANGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayDateRange1Day() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DATE_RANGE_1_DAY, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayDisclaimer() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_DISCLAIMER, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayFromPriceString() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_FROM_PRICE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayLink() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_LINK, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTrayLinkText() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_LINK_TEXT, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTraySelectionNew() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_SELECTION_NEW, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public String getTraySelectionOriginal() {
        return this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.TRAY_SELECTION_ORIGINAL, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public ProductPricing getUpdatedProductPricing() {
        ProductPricing modificationPricing = this.currentSelectedProduct.getModificationPricing();
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.equals(this.currentSelectedProduct)) {
                return eligibleProduct.getModificationPricing();
            }
        }
        return modificationPricing;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void init(ModsDataContainer modsDataContainer) {
        this.modsDataContainer = modsDataContainer;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.currentSelectedProduct = modsDataContainer.getCurrentProduct().m42clone();
        this.calendarInteractor.init();
        this.changeDatesData = new ChangeDatesData(t1.z(), q1.i(), t1.t());
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku(this.currentSelectedProduct.getValidityStartDate()));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isCurrentProductFlex() {
        return this.modsDataContainer.getCurrentProduct().isFlex();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isCurrentSelectedProductFlex() {
        return this.currentSelectedProduct.isFlex();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isFlexOptionAvailable() {
        return this.changeDatesData.getEligibleProduct(this.currentSelectedProduct, true) != null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isIOTATicket() {
        return y.b(this.modsDataContainer.getCurrentProduct().getFacilityId()) && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER) && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().equals(TicketCommerceConstants.WATER_PARK_SPORTS_OPTION);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isMakeMoreChangesButtonEnabled() {
        return hasPreviousChanges() || !isOriginalSelection();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isOriginalSelection() {
        return this.modsDataContainer.getOriginalProduct().equals(this.currentSelectedProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isOriginalSelectionDate(Date date) {
        return this.modsDataContainer.getOriginalProduct().getValidityStartDate().equals(date);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isParkSpecificTicket() {
        return !y.b(this.currentSelectedProduct.getFacilityId());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public boolean isStopSaleAllowedForDate(Date date) {
        return (isOriginalSelectionDate(date) && this.modsDataContainer.getOriginalProduct().isSameEntitlementMap(this.modsDataContainer.getCurrentProduct())) ? false : true;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void resetCurrentSelectedProductStartDate() {
        getCurrentSelectedProduct().setValidityStartDate(this.modsDataContainer.getCurrentProduct().getValidityStartDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void setCurrentProduct() {
        ChangeDatesData changeDatesData = this.changeDatesData;
        if (changeDatesData != null) {
            EligibleProduct eligibleProduct = this.currentSelectedProduct;
            EligibleProduct eligibleProduct2 = changeDatesData.getEligibleProduct(eligibleProduct, eligibleProduct.isFlex());
            if (eligibleProduct2 != null) {
                this.currentSelectedProduct.setImportantDetailsList(eligibleProduct2.getImportantDetailsList());
                this.currentSelectedProduct.setPolicyIds(eligibleProduct2.getPolicyIds());
                this.currentSelectedProduct.setProductInstanceId(eligibleProduct2.getProductInstanceId());
                this.currentSelectedProduct.setEntitlementMap(eligibleProduct2.getEntitlementMap());
                if (this.currentSelectedProduct.isFlex()) {
                    this.currentSelectedProduct.setValidityEndDate(eligibleProduct2.getValidityEndDate());
                }
            }
            this.currentSelectedProduct.setImportantDetailsList(new EligibleProductListResponse(this.importantDetailsInteractor).buildImportantDetailsList(this.currentSelectedProduct, this.changeDatesData.getMobilePolicyMap()));
        }
        this.modsDataContainer.setCurrentProduct(this.currentSelectedProduct);
        this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(this.currentSelectedProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void setMobilePolicyMap(Map<String, MobilePolicy> map) {
        this.mobilePolicyMap = map;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void setModifiedIotaProduct() {
        this.modsDataContainer.setModifiedIotaProduct(this.currentSelectedProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void setPark() {
        ThemeParkInformation parkByFacilityId = getParkByFacilityId();
        if (parkByFacilityId != null) {
            this.currentSelectedProduct.setPark(parkByFacilityId.getName());
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void setShouldRefreshHub(boolean z) {
        this.modsDataContainer.setShouldRefreshHub(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void updateCurrentProduct(Calendar calendar) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            this.currentSelectedProduct.setValidityStartDate(CalendarUtils.trimTime(simpleDateFormat.parse(simpleDateFormat.format(calendar.getTime())), TimeZone.getDefault()));
        } catch (ParseException e) {
            e.printStackTrace();
            this.currentSelectedProduct.setValidityStartDate(calendar.getTime());
        }
        this.currentSelectedProduct.setValidityEndDate(getCurrentProductValidEndDate());
        updateCurrentProduct(false);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void updateCurrentSelectedProductToNonFlex() {
        EligibleProduct eligibleProduct = this.changeDatesData.getEligibleProduct(this.currentSelectedProduct, false);
        if (eligibleProduct != null) {
            this.currentSelectedProduct.setEntitlementMap(eligibleProduct.getEntitlementMap());
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void updateCurrentProduct(boolean z) {
        EligibleProduct eligibleProduct = this.changeDatesData.getEligibleProduct(this.currentSelectedProduct, z);
        if (eligibleProduct != null) {
            this.currentSelectedProduct.setProductInstanceId(eligibleProduct.getProductInstanceId());
            this.currentSelectedProduct.setEntitlementMap(eligibleProduct.getEntitlementMap());
            this.currentSelectedProduct.setName(eligibleProduct.getName());
            this.currentSelectedProduct.setAddOn(eligibleProduct.getAddOn());
            this.currentSelectedProduct.setFlex(z);
            this.currentSelectedProduct.setPolicyIds(eligibleProduct.getPolicyIds());
            this.currentSelectedProduct.setAffiliationKey(eligibleProduct.getAffiliationKey());
            this.currentSelectedProduct.setSku(eligibleProduct.getSku());
            ProductPricing modificationPricing = eligibleProduct.getModificationPricing();
            if (modificationPricing != null && this.currentSelectedProduct.getModificationPricing() != null) {
                Map<String, PartySelectItem> partySelectMap = this.currentSelectedProduct.getModificationPricing().getPartySelectMap();
                if (partySelectMap != null) {
                    for (Map.Entry<String, PartySelectItem> entry : partySelectMap.entrySet()) {
                        Pricing pricing = new Pricing();
                        pricing.setSubtotal(String.valueOf(BigDecimal.ZERO));
                        PartySelectItem value = entry.getValue();
                        TreeMap<String, BigDecimal> treeMapFindSkuAndSubtotalByAgeGroup = findSkuAndSubtotalByAgeGroup(getPricingPerSku(this.currentSelectedProduct.getValidityStartDate()), value.getAgeGroup());
                        if (treeMapFindSkuAndSubtotalByAgeGroup != null) {
                            String strFirstKey = treeMapFindSkuAndSubtotalByAgeGroup.firstKey();
                            BigDecimal value2 = treeMapFindSkuAndSubtotalByAgeGroup.firstEntry().getValue();
                            if (entry.getKey().equals(strFirstKey)) {
                                pricing.setSubtotal(String.valueOf(value2));
                                value.setModificationPrice(p.e(pricing));
                                partySelectMap.put(entry.getKey(), value);
                            }
                        } else {
                            pricing.setSubtotal(String.valueOf(modificationPricing.getSubtotal()));
                            value.setModificationPrice(p.e(pricing));
                            partySelectMap.put(this.currentSelectedProduct.getSku(), value);
                        }
                    }
                } else {
                    partySelectMap = t1.t();
                    Pricing pricing2 = new Pricing();
                    PartySelectItem partySelectItem = new PartySelectItem();
                    pricing2.setSubtotal(String.valueOf(modificationPricing.getSubtotal()));
                    partySelectItem.setAgeGroup(Pattern.compile("_\\d+_C_").matcher(this.currentSelectedProduct.getProductInstanceId()).find() ? TicketCommerceConstants.CHILD : TicketCommerceConstants.ADULT);
                    partySelectItem.setModificationPrice(p.e(pricing2));
                    partySelectMap.put(this.currentSelectedProduct.getSku(), partySelectItem);
                }
                this.currentSelectedProduct.getModificationPricing().setPartySelectMap(partySelectMap);
            } else {
                this.currentSelectedProduct.setModificationPricing(null);
            }
        }
        EligibleProduct eligibleProduct2 = this.currentSelectedProduct;
        if (eligibleProduct2 == null || z || !eligibleProduct2.isFlex()) {
            return;
        }
        this.currentSelectedProduct.setFlex(false);
        String productInstanceId = this.currentSelectedProduct.getProductInstanceId();
        if (productInstanceId != null) {
            if (productInstanceId.contains(FLEX_ADMISSION)) {
                this.currentSelectedProduct.setProductInstanceId(replaceWithEmptyString(productInstanceId, FLEX_ADMISSION));
            } else if (productInstanceId.contains(FLEX_NON_ADMISSION)) {
                this.currentSelectedProduct.setProductInstanceId(replaceWithEmptyString(productInstanceId, FLEX_NON_ADMISSION));
            }
        }
        if (this.currentSelectedProduct.getEntitlementMap() != null) {
            HashMap mapT = t1.t();
            for (Map.Entry<String, String> entry2 : this.currentSelectedProduct.getEntitlementMap().entrySet()) {
                String value3 = entry2.getValue();
                if (value3.contains(FLEX_ADMISSION)) {
                    value3 = replaceWithEmptyString(value3, FLEX_ADMISSION);
                } else if (value3.contains(FLEX_NON_ADMISSION)) {
                    value3 = replaceWithEmptyString(value3, FLEX_NON_ADMISSION);
                }
                mapT.put(entry2.getKey(), value3);
            }
            this.currentSelectedProduct.setEntitlementMap(mapT);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeDatesInteractor
    public void updateCurrentProduct(ProductPricing productPricing, Date date) {
        if (productPricing != null) {
            List<PricingPerSku> pricingPerSku = getPricingPerSku(date);
            if (!com.disney.wdpro.commons.utils.d.a(pricingPerSku)) {
                HashMap mapT = t1.t();
                for (PricingPerSku pricingPerSku2 : pricingPerSku) {
                    Pricing pricing = new Pricing();
                    pricing.setSubtotal(String.valueOf(pricingPerSku2.getPricing().getSubtotal()));
                    PartySelectItem partySelectItem = new PartySelectItem();
                    String sku = pricingPerSku2.getSku();
                    partySelectItem.setAgeGroup(pricingPerSku2.getAgeGroup());
                    partySelectItem.setModificationPrice(p.e(pricing));
                    mapT.put(sku, partySelectItem);
                }
                productPricing.setPartySelectMap(mapT);
            }
            this.currentSelectedProduct.setModificationPricing(productPricing);
        }
    }
}
