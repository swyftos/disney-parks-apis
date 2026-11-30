package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProductListResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ListOfModificationsProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ModificationProduct;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.GroupingEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.GroupingRequest;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class HubInteractorImpl extends TicketModsDataManagerImpl implements HubInteractor {
    private static final String ADD_ONS = "addOns";
    private static final String ADD_ON_ID_NONE = "none";
    private static final String NUM_DAYS = "numDays";
    private CouchbaseResourceManager couchbaseResourceManager;
    private CreateTicketOrderInteractor createTicketOrderInteractor;
    private List<EligibleProduct> eligibleProducts;
    private GroupingResponse groupingResponse;
    private boolean isPeachEnabled;
    protected boolean isTicketUpgradable;
    private ListOfEntitlementsResponse listOfEntitlementsResponse;
    private ModsDataContainer modsDataContainer;
    private String selectedEntitlement;
    private SimpleDateFormat simpleDateFormat;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public HubInteractorImpl(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, ImportantDetailsInteractor importantDetailsInteractor, CreateTicketOrderInteractor createTicketOrderInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.isPeachEnabled = false;
        this.simpleDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.createTicketOrderInteractor = createTicketOrderInteractor;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private GroupingEntitlement createGroupingEntitlement(EntitlementData entitlementData) {
        ProductInstance productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementData.getProductInstanceId());
        if (productInstance == null) {
            throw new IllegalArgumentException();
        }
        GroupingEntitlement groupingEntitlement = new GroupingEntitlement(entitlementData.getVisualId(), entitlementData.getProductTypeId(), (String) entitlementData.getValidStartDate().g(""), (String) entitlementData.getValidEndDate().g(""), !productInstance.getDiscountGroups().isEmpty() ? (ProductInstance.DiscountGroup) productInstance.getDiscountGroups().get(0) : null, entitlementData.isModifiable(), entitlementData.isTicketUpgradeable(), (List) productInstance.getOptions().g(q1.i()), Integer.parseInt(y.b(entitlementData.getDaysRemaining()) ? getOptionType((List) productInstance.getOptions().c(), "numDays") : entitlementData.getDaysRemaining()));
        if (entitlementData.getParkId().d()) {
            groupingEntitlement.setParkId(entitlementData.getParkId());
        }
        return groupingEntitlement;
    }

    private GroupingEntitlement createSelectedGroupingEntitlement(EntitlementData entitlementData) {
        ProductInstance productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementData.getProductInstanceId());
        if (productInstance == null) {
            throw new IllegalArgumentException();
        }
        ProductInstance.DiscountGroup discountGroup = !productInstance.getDiscountGroups().isEmpty() ? (ProductInstance.DiscountGroup) productInstance.getDiscountGroups().get(0) : null;
        List<Option> currentProductOptions = getCurrentProductOptions((List) productInstance.getOptions().g(q1.i()));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CalendarUtils.ZULU_TIME_FORMATTER, Locale.US);
        GroupingEntitlement groupingEntitlement = new GroupingEntitlement(entitlementData.getVisualId(), entitlementData.getProductTypeId(), simpleDateFormat.format(this.modsDataContainer.getCurrentProduct().getValidityStartDate()), simpleDateFormat.format(this.modsDataContainer.getCurrentProduct().getValidityEndDate()), discountGroup, entitlementData.isModifiable(), entitlementData.isTicketUpgradeable(), currentProductOptions, this.modsDataContainer.getCurrentProduct().getNumberOfDays());
        if (!y.b(this.modsDataContainer.getCurrentProduct().getFacilityId())) {
            groupingEntitlement.setParkId(p.e(this.modsDataContainer.getCurrentProduct().getFacilityId()));
        }
        return groupingEntitlement;
    }

    private List<Option> getCurrentProductOptions(List<Option> list) {
        ArrayList arrayList = new ArrayList();
        for (Option option : list) {
            Option option2 = new Option();
            option2.setOptionType(option.getOptionType());
            if (option.getOptionType().equals("numDays")) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(String.valueOf(this.modsDataContainer.getCurrentProduct().getNumberOfDays()));
                option2.setOptionValue(arrayList2);
            } else if (option.getOptionType().equals(ADD_ONS)) {
                ArrayList arrayList3 = new ArrayList();
                String id = this.modsDataContainer.getCurrentProduct().getAddOn().getId();
                if (!y.b(id) && !"none".equals(id)) {
                    arrayList3.add(id);
                }
                option2.setOptionValue(arrayList3);
            } else {
                option2.setOptionValue(option.getOptionValue());
            }
            arrayList.add(option2);
        }
        return arrayList;
    }

    private String getOptionType(List<Option> list, String str) {
        for (Option option : list) {
            if (option.getOptionType() != null && option.getOptionType().equalsIgnoreCase(str)) {
                return (String) option.getOptionValue().get(0);
            }
        }
        return "";
    }

    private boolean isIotaWithoutParkSelectionFlow() {
        return y.b(this.modsDataContainer.getOriginalProduct().getFacilityId()) && this.modsDataContainer.getOriginalProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER) && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().equals(TicketCommerceConstants.WATER_PARK_SPORTS_OPTION) && this.modsDataContainer.getModifiedIotaProduct() == null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean canMakeChanges() {
        return getHubConfiguration().isNumDays() || getHubConfiguration().isValidDate() || getHubConfiguration().isTicketType() || ((Boolean) getHubConfiguration().isParkSelectionEnabled().c()).booleanValue();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout() {
        return this.createTicketOrderInteractor.createTicketOrderForCommerceCheckout(this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(boolean z) {
        return this.createTicketOrderInteractor.createTicketOrderForUnifiedCheckout(this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor
    public EligibleProductsInteractor.EligibleProductResponseEvent fetchData(Date date, Map<String, String> map, boolean z, boolean z2) {
        EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent = new EligibleProductsInteractor.EligibleProductResponseEvent();
        try {
            if (this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct() != null) {
                ListOfModificationsProductsResponse modificationsProductsResponse = this.ticketModsScriptletApiClient.getModificationsProductsResponse(getModificationRequest(this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct(), this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityStartDate(), this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityEndDate(), w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values()))), TicketModsScriptletApiClient.PathType.GENIE_PLUS, this.ticketCommerceConfiguration.getTicketSalesSellableDate(), z, z2);
                this.eligibleProducts = new EligibleProductListResponse(this.importantDetailsInteractor).buildEligibleProductList(modificationsProductsResponse.getModificationProducts(), modificationsProductsResponse.getValidityStartDate(), this.time, this.modsDataContainer.getDefaultEntitlementId(), buildMobilePolicies(modificationsProductsResponse.getMobilePolicies()), y.e(this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct().getAffiliationKey()));
                if (modificationsProductsResponse.getContainsPriceFromDPE().d()) {
                    this.modsDataContainer.setIsPeachEnabled(((Boolean) modificationsProductsResponse.getContainsPriceFromDPE().c()).booleanValue());
                }
            }
            eligibleProductResponseEvent.setResult(this.eligibleProducts);
            return eligibleProductResponseEvent;
        } catch (Exception e) {
            eligibleProductResponseEvent.setException(e);
            return eligibleProductResponseEvent;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public HubInteractor.HubConfigurationResponseEvent fetchHubConfiguration(Boolean bool) {
        HubInteractor.HubConfigurationResponseEvent hubConfigurationResponseEvent = new HubInteractor.HubConfigurationResponseEvent();
        ArrayList arrayListI = q1.i();
        try {
            String str = "";
            String str2 = str;
            GroupingEntitlement groupingEntitlementCreateSelectedGroupingEntitlement = null;
            for (EntitlementData entitlementData : this.listOfEntitlementsResponse.getEntitlements()) {
                if (entitlementData.isTicketUpgradeable() && y.b(entitlementData.getDaysRemaining())) {
                    break;
                }
                if (entitlementData.getVisualId().equals(this.selectedEntitlement)) {
                    str = (String) entitlementData.getValidStartDate().g("");
                    str2 = (String) entitlementData.getValidEndDate().g("");
                    groupingEntitlementCreateSelectedGroupingEntitlement = createSelectedGroupingEntitlement(entitlementData);
                }
                if (this.modsDataContainer.getOriginalProduct().getEntitlementMap() != null && this.modsDataContainer.getOriginalProduct().getEntitlementMap().containsKey(entitlementData.getVisualId())) {
                    arrayListI.add(createGroupingEntitlement(entitlementData));
                }
            }
            String userSwid = this.authenticationManager.getUserSwid();
            String disneyMobileStoreId = this.ticketCommerceConfiguration.getThemePark().getDisneyMobileStoreId();
            p pVarE = p.e(w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values())));
            Boolean bool2 = Boolean.FALSE;
            GroupingResponse groupingResponse = this.ticketModsScriptletApiClient.getGroupingResponse(new GroupingRequest(userSwid, disneyMobileStoreId, groupingEntitlementCreateSelectedGroupingEntitlement, arrayListI, str, str2, pVarE, p.e(bool2), p.e(bool2), p.e(2), bool.booleanValue() ? p.e(this.modsDataContainer.getCurrentProduct().getEntitlementMap()) : p.a()), this.ticketCommerceConfiguration.getTicketSalesSellableDate(), this.isTicketUpgradable, true);
            this.groupingResponse = groupingResponse;
            GroupingResponse.Configuration configuration = groupingResponse.getConfiguration();
            this.isPeachEnabled = this.groupingResponse.getContainsPriceFromDPE().d() ? ((Boolean) this.groupingResponse.getContainsPriceFromDPE().c()).booleanValue() : false;
            this.modsDataContainer.setConfiguration(configuration);
            this.modsDataContainer.setIsPeachEnabled(this.isPeachEnabled);
            hubConfigurationResponseEvent.setResult(configuration);
            return hubConfigurationResponseEvent;
        } catch (Exception e) {
            hubConfigurationResponseEvent.setException(e);
            return hubConfigurationResponseEvent;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getChangeParkCurrentSelection() {
        return this.modsDataContainer.getCurrentProduct().getPark();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getChangeParkPreviousSelection() {
        return this.modsDataContainer.getOriginalProduct().getPark();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getChangePartyTitle() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.CHANGE_PARTY_TITLE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getCheckoutButtonText() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public EligibleProduct getCurrentProduct() {
        return getModsDataContainer().getCurrentProduct();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getDisclaimerText() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.DISCLAIMER_MESSAGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public GroupingResponse.Configuration getHubConfiguration() {
        return this.modsDataContainer.getConfiguration();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public ModsDataContainer getModsDataContainer() {
        return this.modsDataContainer;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public int getNumberOfDaysModuleCurrentSelection() {
        return this.modsDataContainer.getCurrentProduct().getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public int getNumberOfDaysModulePreviousSelection() {
        return this.modsDataContainer.getOriginalProduct().getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getOriginalTicketCms() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.ORIGINAL_TICKET, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public ProductPricing getPricingAfterServiceUpdate() {
        ProductPricing.Builder builder = new ProductPricing.Builder();
        if (!this.groupingResponse.getModalTotalPricing().d()) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(((Pricing) this.groupingResponse.getModalTotalPricing().c()).getTotal());
        BigDecimal bigDecimal2 = new BigDecimal(((Pricing) this.groupingResponse.getModalTotalPricing().c()).getSubtotal());
        BigDecimal bigDecimal3 = new BigDecimal(((Pricing) this.groupingResponse.getModalTotalPricing().c()).getTax());
        builder.setTotal(bigDecimal);
        builder.setCurrency(((Pricing) this.groupingResponse.getModalTotalPricing().c()).getCurrency());
        builder.setSubtotal(bigDecimal2);
        builder.setTax(bigDecimal3);
        if (this.groupingResponse.getModificationProducts().d()) {
            List list = (List) this.groupingResponse.getModificationProducts().c();
            if (!list.isEmpty() && ((ModificationProduct) list.get(0)).getPartySelectModificationPrice().getPartySelectMap().d()) {
                builder.setPartySelectMap((Map) ((ModificationProduct) list.get(0)).getPartySelectModificationPrice().getPartySelectMap().c());
            }
        }
        return builder.build();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getRequestedChangeCms() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.REQUESTED_CHANGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getScreenTitle() {
        return this.couchbaseResourceManager.getHubString("title", this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getSubmitButtonText() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.BUTTON_CHECKOUT_NO_COST, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getTicketTypeModuleCurrentSelection() {
        return y.b(this.modsDataContainer.getCurrentProduct().getAddOn().getName()) ? this.modsDataContainer.getCurrentProduct().getName() : this.modsDataContainer.getCurrentProduct().getAddOn().getName();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getTicketTypeModulePreviousSelection() {
        if (this.modsDataContainer.getCurrentProduct().getAddOn().getName().equals(this.modsDataContainer.getOriginalProduct().getAddOn().getName())) {
            return null;
        }
        return this.modsDataContainer.getOriginalProduct().getAddOn().getName();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public ProductPricing getTotalCurrentTicketSelection() {
        return this.modsDataContainer.getCurrentProduct().getModificationPricing();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getUnavailableText() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.UNAVAILABLE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getUndoChangesButtonText() {
        return this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.BUTTON_UNDO, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getValidTicketModuleCurrentEndDate() {
        if (this.modsDataContainer.getCurrentProduct().getValidityEndDate() == null) {
            return null;
        }
        return this.simpleDateFormat.format(this.modsDataContainer.getCurrentProduct().getValidityEndDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getValidTicketModuleCurrentStartDate() {
        if (this.modsDataContainer.getCurrentProduct().getValidityStartDate() == null) {
            return null;
        }
        return this.simpleDateFormat.format(this.modsDataContainer.getCurrentProduct().getValidityStartDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getValidTicketModulePreviousEndDate() {
        if (this.modsDataContainer.getOriginalProduct().getValidityEndDate() == null) {
            return null;
        }
        return this.simpleDateFormat.format(this.modsDataContainer.getOriginalProduct().getValidityEndDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public String getValidTicketModulePreviousStartDate() {
        if (this.modsDataContainer.getOriginalProduct().getValidityStartDate() == null) {
            return null;
        }
        return this.simpleDateFormat.format(this.modsDataContainer.getOriginalProduct().getValidityStartDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedNumberOfDays() {
        return getNumberOfDaysModulePreviousSelection() != getNumberOfDaysModuleCurrentSelection();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedParks() {
        return !y.b(this.modsDataContainer.getOriginalProduct().getPark()) ? !this.modsDataContainer.getOriginalProduct().getPark().equals(this.modsDataContainer.getCurrentProduct().getPark()) : y.b(this.modsDataContainer.getCurrentProduct().getPark());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedTicketType() {
        return !this.modsDataContainer.getOriginalProduct().hasSameAddOnId(this.modsDataContainer.getCurrentProduct());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedToFlexTicket() {
        return !this.modsDataContainer.getOriginalProduct().isFlex() && this.modsDataContainer.getCurrentProduct().isFlex();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedValidityEndDate() {
        return !this.modsDataContainer.getCurrentProduct().getValidityEndDate().equals(this.modsDataContainer.getOriginalProduct().getValidityEndDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasChangedValidityStartDate() {
        return !this.modsDataContainer.getCurrentProduct().getValidityStartDate().equals(this.modsDataContainer.getOriginalProduct().getValidityStartDate());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasCurrentProductFacilityId() {
        return !y.b(this.modsDataContainer.getCurrentProduct().getFacilityId());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasCurrentSelectionFlexibleDates() {
        return this.modsDataContainer.getCurrentProduct().isFlex();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasOriginalProductFacilityId() {
        return !y.b(this.modsDataContainer.getOriginalProduct().getFacilityId());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasSameAddOnId() {
        return this.modsDataContainer.getCurrentProduct().hasSameAddOnId(this.modsDataContainer.getOriginalProduct());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean hasSameEntitlementMap() {
        return this.modsDataContainer.getCurrentProduct().isSameEntitlementMap(this.modsDataContainer.getOriginalProduct());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public void init(ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        this.modsDataContainer = modsDataContainer;
        this.listOfEntitlementsResponse = listOfEntitlementsResponse;
        this.selectedEntitlement = str;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean isCurrentSelectionOneDayTicket() {
        return this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean isIotaTicket() {
        return y.b(this.modsDataContainer.getCurrentProduct().getFacilityId()) && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER) && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().equals(TicketCommerceConstants.WATER_PARK_SPORTS_OPTION);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean isOriginalSelection() {
        return this.modsDataContainer.getCurrentProduct().equals(this.modsDataContainer.getOriginalProduct());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean isPreviousSelectionOneDayTicket() {
        return this.modsDataContainer.getOriginalProduct().getNumberOfDays() == 1;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public void setCurrentProduct(EligibleProduct eligibleProduct) {
        this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(eligibleProduct);
        this.modsDataContainer.setCurrentProduct(eligibleProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public void setShouldRefreshHub(boolean z) {
        this.modsDataContainer.setShouldRefreshHub(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean shouldShowParkSelectionOption() {
        return this.ticketModsUpgradesDataManager.isTicketModifiable() && this.modsDataContainer.getConfiguration().isParkSelectionEnabled().d() && hasCurrentProductFacilityId() && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public boolean shouldUndoChanges() {
        return !isOriginalSelection() && isIotaWithoutParkSelectionFlow() && this.modsDataContainer.getCurrentProduct().getAddOn().getId().equals("none") && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor
    public void undoChanges() {
        setCurrentProduct(this.modsDataContainer.getOriginalProduct());
        this.modsDataContainer.setModifiedIotaProduct(null);
    }
}
