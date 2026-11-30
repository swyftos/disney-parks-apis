package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProductListResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ListOfModificationsProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkInteractorImpl extends TicketModsDataManagerImpl implements ChangeParkInteractor {
    private CouchbaseResourceManager couchbaseResourceManager;
    private final CreateTicketOrderInteractor createTicketOrderInteractor;
    private EligibleProduct currentProduct;
    private List<EligibleProduct> eligibleProducts;
    private boolean isTicketUpgradable;
    private ModsDataContainer modsDataContainer;
    private final TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public ChangeParkInteractorImpl(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, CreateTicketOrderInteractor createTicketOrderInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.authenticationManager = authenticationManager;
        this.createTicketOrderInteractor = createTicketOrderInteractor;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private ThemeParkInformation getParkByFacilityId(final String str) {
        return this.modsDataContainer.getParksList().stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return str.equals(((ThemeParkInformation) obj).getFacilityId());
            }
        }).findAny().orElse(null);
    }

    private boolean hasPreviousChanges() {
        return !this.modsDataContainer.getOriginalProduct().equals(this.modsDataContainer.getCurrentProduct());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(boolean z) {
        return this.createTicketOrderInteractor.createTicketOrderForUnifiedCheckout(this.modsDataContainer.getOriginalProduct(), this.currentProduct, this.modsDataContainer.getPartyMixList(), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor
    public EligibleProductsInteractor.EligibleProductResponseEvent fetchData(Date date, Map<String, String> map, boolean z, boolean z2) {
        EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent = new EligibleProductsInteractor.EligibleProductResponseEvent();
        try {
            this.currentProduct.setValidityStartDate(date);
            ListOfModificationsProductsResponse modificationsProductsResponse = this.ticketModsScriptletApiClient.getModificationsProductsResponse(getModificationRequest(this.currentProduct, this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityStartDate(), this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityEndDate(), w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values()))), TicketModsScriptletApiClient.PathType.PARK_SELECTION, this.ticketCommerceConfiguration.getTicketSalesSellableDate(), z, z2);
            this.eligibleProducts = new EligibleProductListResponse(this.importantDetailsInteractor).buildEligibleProductList(modificationsProductsResponse.getModificationProducts(), modificationsProductsResponse.getValidityStartDate(), this.time, this.modsDataContainer.getDefaultEntitlementId(), buildMobilePolicies(modificationsProductsResponse.getMobilePolicies()), y.e(this.currentProduct.getAffiliationKey()));
            if (modificationsProductsResponse.getContainsPriceFromDPE().d()) {
                this.modsDataContainer.setIsPeachEnabled(((Boolean) modificationsProductsResponse.getContainsPriceFromDPE().c()).booleanValue());
            }
            eligibleProductResponseEvent.setResult(this.eligibleProducts);
            return eligibleProductResponseEvent;
        } catch (Exception e) {
            eligibleProductResponseEvent.setException(e);
            return eligibleProductResponseEvent;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getCancelButtonText() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.BUTTON_CANCEL, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getCheckoutButtonText() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.BUTTON_CHECKOUT, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getCostPerTicket() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.COST_PER_TICKET, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getCostToChange() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.COST_TO_CHANGE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getCostToChangeFromPricingText() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.TOTAL_COST_TO_CHANGE_FROM_TEXT, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public EligibleProduct getCurrentProduct() {
        return this.currentProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getExplanation() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.EXPLANATION, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getMakeMoreChangesButtonText() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public EligibleProduct getModifiedIotaProduct() {
        return this.modsDataContainer.getModifiedIotaProduct();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getNoCostPerTicket() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.NO_COST_PER_TICKET, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public List<ThemeParkInformation> getParksList() {
        return this.modsDataContainer.getParksList();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public List<AgeGroupCount> getPartyMixList() {
        return this.modsDataContainer.getPartyMixList();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public ProductPricing getPricing() {
        return this.currentProduct.getModificationPricing();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumAdultQty() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_ADULT_QTY, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumChildQty() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_CHILD_QTY, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumDetails1Day() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_DETAILS_1_DAY, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumDetailsMultiDay() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_DETAILS_MULTI_DAY, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumSubtotal() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_SUBTOTAL, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumTax() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_TAX, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getPricingSumUSD() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.PRICING_SUM_USD, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getSelectYourParkTitle() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.SELECT_YOUR_PARK_TITLE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getStopSaleExplanation() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.STOP_SALE_EXPLANATION, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getSubmitButtonText() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getTitle() {
        return this.couchbaseResourceManager.getChangeThemeParkString("title", this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public String getUnavailable() {
        return this.couchbaseResourceManager.getChangeThemeParkString(CouchbaseResourceConstants.UNAVAILABLE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public ProductPricing getUpdatedProductPricing() {
        ProductPricing modificationPricing = this.currentProduct.getModificationPricing();
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.equals(this.currentProduct)) {
                return eligibleProduct.getModificationPricing();
            }
        }
        return modificationPricing;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public boolean hasCurrentProductFacilityId() {
        return !y.b(this.modsDataContainer.getCurrentProduct().getFacilityId());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void init(ModsDataContainer modsDataContainer) {
        this.modsDataContainer = modsDataContainer;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.currentProduct = modsDataContainer.getCurrentProduct().m42clone();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public boolean isIotaTicket() {
        return y.b(this.modsDataContainer.getCurrentProduct().getFacilityId()) && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getCurrentProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public boolean isMakeMoreChangesButtonEnabled() {
        return hasPreviousChanges() || !isOriginalSelection();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public boolean isOriginalSelection() {
        return this.modsDataContainer.getOriginalProduct().equals(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void selectProduct(String str) {
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.getProductInstanceId().equals(str)) {
                this.currentProduct = eligibleProduct;
                return;
            }
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void setCurrentProduct() {
        this.modsDataContainer.setCurrentProduct(this.currentProduct);
        this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void setEligibleProducts(List<EligibleProduct> list) {
        this.eligibleProducts = list;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void setModifiedIotaProduct() {
        this.modsDataContainer.setModifiedIotaProduct(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void setShouldRefreshHub(boolean z) {
        this.modsDataContainer.setShouldRefreshHub(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor
    public void updateCurrentEligibleProduct(String str) {
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (str.equals(eligibleProduct.getFacilityId())) {
                ThemeParkInformation parkByFacilityId = getParkByFacilityId(str);
                EligibleProduct eligibleProductM42clone = eligibleProduct.m42clone();
                this.currentProduct = eligibleProductM42clone;
                eligibleProductM42clone.setFacilityId(str);
                this.currentProduct.setPark(parkByFacilityId.getName());
                return;
            }
        }
    }
}
