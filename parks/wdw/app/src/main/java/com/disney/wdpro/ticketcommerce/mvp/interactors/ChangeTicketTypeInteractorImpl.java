package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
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
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ListOfModificationsProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeTicketTypeInteractorImpl extends TicketModsDataManagerImpl implements ChangeTicketTypeInteractor {
    private CouchbaseResourceManager couchbaseResourceManager;
    private CreateTicketOrderInteractor createTicketOrderInteractor;
    private EligibleProduct currentProduct;
    private DescriptionInteractor descriptionInteractor;
    private List<EligibleProduct> eligibleProducts;
    private GroupingResponse groupingResponse;
    protected boolean isTicketUpgradable;
    private ModsDataContainer modsDataContainer;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public ChangeTicketTypeInteractorImpl(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, CreateTicketOrderInteractor createTicketOrderInteractor, DescriptionInteractor descriptionInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.authenticationManager = authenticationManager;
        this.createTicketOrderInteractor = createTicketOrderInteractor;
        this.descriptionInteractor = descriptionInteractor;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private boolean hasPreviousChanges() {
        return !this.modsDataContainer.getOriginalProduct().equals(this.modsDataContainer.getCurrentProduct());
    }

    private boolean isIotaWithoutParkSelectionFlow() {
        return y.b(this.modsDataContainer.getOriginalProduct().getFacilityId()) && this.modsDataContainer.getOriginalProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER) && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().equals(TicketCommerceConstants.WATER_PARK_SPORTS_OPTION) && this.modsDataContainer.getModifiedIotaProduct() == null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public GeneralDynamicDescription buildViewDetailsDescription(String str) {
        return this.descriptionInteractor.buildViewDetailsDescription(getViewDetailsTitle(), this.couchbaseResourceManager.getChangeTicketTypeViewDetailsModelString("title", this.isTicketUpgradable), this.couchbaseResourceManager.getChangeTicketTypeViewDetailsModelString("description", this.isTicketUpgradable), str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout() {
        return this.createTicketOrderInteractor.createTicketOrderForCommerceCheckout(this.modsDataContainer.getOriginalProduct(), this.currentProduct, this.modsDataContainer.getPartyMixList());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(boolean z) {
        return this.createTicketOrderInteractor.createTicketOrderForUnifiedCheckout(this.modsDataContainer.getOriginalProduct(), this.currentProduct, this.modsDataContainer.getPartyMixList(), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor
    public EligibleProductsInteractor.EligibleProductResponseEvent fetchData(Date date, Map<String, String> map, boolean z, boolean z2) {
        EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent = new EligibleProductsInteractor.EligibleProductResponseEvent();
        try {
            ListOfModificationsProductsResponse modificationsProductsResponse = this.ticketModsScriptletApiClient.getModificationsProductsResponse(getModificationRequest(this.currentProduct, this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityStartDate(), this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityEndDate(), w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values()))), TicketModsScriptletApiClient.PathType.TICKET_TYPE, this.ticketCommerceConfiguration.getTicketSalesSellableDate(), z, z2);
            this.eligibleProducts = new EligibleProductListResponse(this.importantDetailsInteractor).buildEligibleProductList(modificationsProductsResponse.getModificationProducts(), modificationsProductsResponse.getValidityStartDate(), this.time, this.modsDataContainer.getDefaultEntitlementId(), buildMobilePolicies(modificationsProductsResponse.getMobilePolicies()), y.e(this.modsDataContainer.getCurrentProduct().getAffiliationKey()));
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

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getCheckoutButtonText() {
        return this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public EligibleProduct getCurrentProduct() {
        return this.currentProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public List<EligibleProduct> getEligibleProducts() {
        return this.eligibleProducts;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getMakeMoreChangesButtonText() {
        return this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public EligibleProduct getModifiedIotaProduct() {
        return this.modsDataContainer.getModifiedIotaProduct();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public ModsDataContainer getModsDataContainer() {
        return this.modsDataContainer;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getScreenTitle() {
        return this.couchbaseResourceManager.getChangeTicketTypeString("title", this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getStopSaleExplanation() {
        return this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.STOP_SALE_EXPLANATION, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getSubmitButtonText() {
        return this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public ProductPricing getUpdatedProductPricing() {
        ProductPricing modificationPricing = this.currentProduct.getModificationPricing();
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.equals(this.currentProduct)) {
                return eligibleProduct.getModificationPricing();
            }
        }
        return modificationPricing;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public String getViewDetailsTitle() {
        return this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.VIEW_DETAILS_TITLE, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void init(ModsDataContainer modsDataContainer) {
        this.modsDataContainer = modsDataContainer;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.currentProduct = modsDataContainer.getCurrentProduct().m42clone();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public boolean isCheckoutEnabled() {
        boolean z = !isOriginalSelection();
        if (this.isTicketUpgradable) {
            z = !isOriginalSelection() && this.currentProduct.getModificationPricing().getTotal().compareTo(BigDecimal.ZERO) > 0;
        }
        if (isIotaWithoutParkSelectionFlow() && this.currentProduct.getAddOn().getId().equals(TicketCommerceConstants.ONE_PARK_PER_DAY)) {
            return false;
        }
        return z;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public boolean isMakeMoreChangesButtonEnabled() {
        return hasPreviousChanges() || !isOriginalSelection();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public boolean isOriginalSelection() {
        return this.modsDataContainer.getOriginalProduct().equals(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void selectProduct(String str) {
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.hasSameAddOnId(str)) {
                this.currentProduct = eligibleProduct;
                return;
            }
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void setCurrentProduct() {
        this.modsDataContainer.setCurrentProduct(this.currentProduct);
        this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void setEligibleProducts(List<EligibleProduct> list) {
        this.eligibleProducts = list;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void setShouldRefreshHub(boolean z) {
        this.modsDataContainer.setShouldRefreshHub(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor
    public void updateCurrentEligibleProduct(String str) {
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.getTicketTypeName().d() && str.equals(eligibleProduct.getTicketTypeName().h())) {
                this.currentProduct = eligibleProduct.m42clone();
                return;
            }
        }
    }
}
