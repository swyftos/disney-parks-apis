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
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.modifications.ListOfModificationsProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeNumberOfDaysInteractorImpl extends TicketModsDataManagerImpl implements ChangeNumberOfDaysInteractor {
    private CouchbaseResourceManager couchbaseResourceManager;
    private CreateTicketOrderInteractor createTicketOrderInteractor;
    private EligibleProduct currentProduct;
    private List<EligibleProduct> eligibleProducts;
    protected boolean isTicketUpgradable;
    private ModsDataContainer modsDataContainer;
    private int numberOfDaysSelected;
    private TicketModsScriptletApiClient ticketModsScriptletApiClient;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    public ChangeNumberOfDaysInteractorImpl(TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, TicketModsScriptletApiClient ticketModsScriptletApiClient, CreateTicketOrderInteractor createTicketOrderInteractor, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.ticketModsScriptletApiClient = ticketModsScriptletApiClient;
        this.createTicketOrderInteractor = createTicketOrderInteractor;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private ThemeParkInformation getParkByFacilityId() {
        if (y.b(this.currentProduct.getFacilityId())) {
            return null;
        }
        return this.modsDataContainer.getParksList().stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.lambda$getParkByFacilityId$0((ThemeParkInformation) obj);
            }
        }).findAny().orElse(null);
    }

    private boolean hasPreviousChanges() {
        return !this.modsDataContainer.getOriginalProduct().equals(this.modsDataContainer.getCurrentProduct());
    }

    private boolean isIotaWithoutParkSelectionFlow() {
        return y.b(this.modsDataContainer.getOriginalProduct().getFacilityId()) && this.modsDataContainer.getOriginalProduct().getNumberOfDays() == 1 && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER) && !this.modsDataContainer.getOriginalProduct().getAddOn().getId().equals(TicketCommerceConstants.WATER_PARK_SPORTS_OPTION) && this.modsDataContainer.getModifiedIotaProduct() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getParkByFacilityId$0(ThemeParkInformation themeParkInformation) {
        return this.currentProduct.getFacilityId().equals(themeParkInformation.getFacilityId());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public CheckoutBody createTicketOrderForCommerceCheckout() {
        return this.createTicketOrderInteractor.createTicketOrderForCommerceCheckout(this.modsDataContainer.getOriginalProduct(), this.currentProduct, this.modsDataContainer.getPartyMixList());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public TicketOrder createTicketOrderForUnifiedCheckout(boolean z) {
        return this.createTicketOrderInteractor.createTicketOrderForUnifiedCheckout(this.modsDataContainer.getOriginalProduct(), this.currentProduct, this.modsDataContainer.getPartyMixList(), z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor
    public EligibleProductsInteractor.EligibleProductResponseEvent fetchData(Date date, Map<String, String> map, boolean z, boolean z2) {
        EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent = new EligibleProductsInteractor.EligibleProductResponseEvent();
        try {
            ListOfModificationsProductsResponse modificationsProductsResponse = this.ticketModsScriptletApiClient.getModificationsProductsResponse(getModificationRequest(this.currentProduct, this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityStartDate(), this.modsDataContainer.getOriginalProduct().getServiceFormattedValidityEndDate(), w2.h(q1.j(this.ticketModsUpgradesDataManager.getGroupingMap().values()))), TicketModsScriptletApiClient.PathType.NUM_OF_DAYS, this.ticketCommerceConfiguration.getTicketSalesSellableDate(), z, z2);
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

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public String getCheckoutButtonText() {
        return this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public int getCurrentNumberOfDays() {
        return this.currentProduct.getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public EligibleProduct getCurrentProduct() {
        return this.currentProduct;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public String getMakeMoreChangesButtonText() {
        return this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public EligibleProduct getModifiedIotaProduct() {
        return this.modsDataContainer.getModifiedIotaProduct();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public ModsDataContainer getModsDataContainer() {
        return this.modsDataContainer;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public int getNumberOfDaysSelected() {
        return this.numberOfDaysSelected;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public int getOriginalNumberOfDays() {
        return this.modsDataContainer.getOriginalProduct().getNumberOfDays();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public List<EligibleProduct> getProducts() {
        return this.eligibleProducts;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public String getScreenTitle() {
        return this.couchbaseResourceManager.getChangeNumOfDaysString("title", this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public String getSubmitButtonText() {
        return this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, this.isTicketUpgradable);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public ProductPricing getUpdatedProductPricing() {
        ProductPricing modificationPricing = this.currentProduct.getModificationPricing();
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.equals(this.currentProduct)) {
                return eligibleProduct.getModificationPricing();
            }
        }
        return modificationPricing;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void init(ModsDataContainer modsDataContainer) {
        this.modsDataContainer = modsDataContainer;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.currentProduct = modsDataContainer.getCurrentProduct().m42clone();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public boolean isCheckoutEnabled() {
        boolean z = !isOriginalSelection();
        if (this.isTicketUpgradable) {
            z = !isOriginalSelection() && this.currentProduct.getModificationPricing().getTotal().compareTo(BigDecimal.ZERO) > 0;
        }
        if (isIotaWithoutParkSelectionFlow() && this.currentProduct.getNumberOfDays() == 1) {
            return false;
        }
        return z;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public boolean isMakeMoreChangesButtonEnabled() {
        return hasPreviousChanges() || !isOriginalSelection();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public boolean isOriginalSelection() {
        return this.modsDataContainer.getOriginalProduct().equals(this.currentProduct);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void setCurrentProduct() {
        this.modsDataContainer.setCurrentProduct(this.currentProduct);
        this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(this.currentProduct);
    }

    protected void setEligibleProducts(List<EligibleProduct> list) {
        this.eligibleProducts = list;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void setNumberOfDaysSelected(int i) {
        this.numberOfDaysSelected = i;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void setPark() {
        ThemeParkInformation parkByFacilityId = getParkByFacilityId();
        if (parkByFacilityId != null) {
            this.currentProduct.setPark(parkByFacilityId.getName());
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void setShouldRefreshHub(boolean z) {
        this.modsDataContainer.setShouldRefreshHub(z);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor
    public void updateCurrentEligibleProduct(int i) {
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (i == eligibleProduct.getNumberOfDays()) {
                this.currentProduct = eligibleProduct.m42clone();
                return;
            }
        }
    }
}
