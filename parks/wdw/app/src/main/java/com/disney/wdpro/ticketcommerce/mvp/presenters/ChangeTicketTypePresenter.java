package com.disney.wdpro.ticketcommerce.mvp.presenters;

import android.text.TextUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.manager.ChangeTicketTypeAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeTicketTypeInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeTicketTypeView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.NoAgeGroupAddonItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricingModalOrigin;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
@Instrumented
public class ChangeTicketTypePresenter extends TicketCommercePresenter<ChangeTicketTypeView> {
    private static final int FIRST_POSITION = 0;
    private static final int ONE_PARK_PER_DAY_LIST_POSITION = 0;
    private static final String PARK_HOPPER_PLUS = "park-hopper-plus";
    private static final String PARK_HOPPER_PLUS_V2 = "park-hopper-plus-v2";
    private com.disney.wdpro.analytics.a abTestingHelper;
    private List<NoAgeGroupAddonItem> addonItems;
    private com.disney.wdpro.analytics.k analyticsHelper;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private ChangeTicketTypeAnalyticsManager changeTicketTypeAnalyticsManager;
    private ChangeTicketTypeInteractor changeTicketTypeInteractor;
    private CouchbaseResourceManager couchbaseResourceManager;
    private TnPClientServicesNewRelicCrashHelper crashHelper;
    private EligibleProduct currentProduct;
    private final DisneyThemePark disneyThemePark;
    private final SimpleDateFormat displayDateFormat;
    private List<EligibleProduct> eligibleProducts;
    private boolean hasStopSaleTicketType;
    private boolean isTicketUpgradable;
    private ModificationsResourceProvider modificationsResourceProvider;
    private ModsDataContainer modsDataContainer;
    private EligibleProduct originalProduct;
    private List<PricePerCountItem> pricePerCountItemList;
    private ProductPricing pricingBeforeServiceUpdate;
    private boolean pricingModalValidated;
    private RemoteConfiguration remoteConfiguration;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected ChangeTicketTypePresenter(Bus bus, ModificationsResourceProvider modificationsResourceProvider, x xVar, ChangeTicketTypeInteractor changeTicketTypeInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, CouchbaseResourceManager couchbaseResourceManager) {
        super(bus);
        this.pricePerCountItemList = q1.i();
        this.addonItems = q1.i();
        this.hasStopSaleTicketType = false;
        this.pricingModalValidated = false;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.changeTicketTypeInteractor = changeTicketTypeInteractor;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.displayDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.analyticsHelper = kVar;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private void addSelectedTicketNameAndValidDate() {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        EligibleProduct currentProduct = this.changeTicketTypeInteractor.getCurrentProduct();
        headerTitleAndDescriptionItem.setTitle(currentProduct.getName());
        headerTitleAndDescriptionItem.setDescription(getProductValidityDate(currentProduct));
        ((ChangeTicketTypeView) this.view).addSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    private void addViewsBelowTicketType() {
        ((ChangeTicketTypeView) this.view).addNoMarginDividingLine();
        addSelectedTicketNameAndValidDate();
        ((ChangeTicketTypeView) this.view).addSelectedTicketPricePerCount(this.pricePerCountItemList);
        ((ChangeTicketTypeView) this.view).addDividingLine();
        for (NoAgeGroupAddonItem noAgeGroupAddonItem : this.addonItems) {
            if (noAgeGroupAddonItem.isSelected() && (!this.originalProduct.getProductInstanceId().equals(noAgeGroupAddonItem.getId()) || !isSameDate())) {
                setPrice(noAgeGroupAddonItem);
                return;
            }
        }
    }

    private List<EligibleProduct> buildEligibleProductList(List<EligibleProduct> list) {
        Iterator<EligibleProduct> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(this.currentProduct)) {
                return list;
            }
        }
        ArrayList arrayListI = q1.i();
        EligibleProduct eligibleProduct = new EligibleProduct();
        eligibleProduct.setModificationPricing(this.currentProduct.getModificationPricing());
        eligibleProduct.setName(this.currentProduct.getName());
        eligibleProduct.setAffiliationKey(this.currentProduct.getAffiliationKey());
        eligibleProduct.setFlex(this.currentProduct.isFlex());
        eligibleProduct.setMaxPass(this.currentProduct.isMaxPass());
        eligibleProduct.setNumberOfDays(this.currentProduct.getNumberOfDays());
        eligibleProduct.setProductInstanceId(this.currentProduct.getProductInstanceId());
        eligibleProduct.setEntitlementMap(this.currentProduct.getEntitlementMap());
        eligibleProduct.setValidityStartDate(this.currentProduct.getValidityStartDate());
        eligibleProduct.setValidityEndDate(this.currentProduct.getValidityEndDate());
        eligibleProduct.setStopSale(this.currentProduct.isStopSale());
        eligibleProduct.setFacilityId(this.currentProduct.getFacilityId());
        eligibleProduct.setTicketTypeName(this.currentProduct.getTicketTypeName());
        eligibleProduct.setAddOn(this.currentProduct.getAddOn());
        arrayListI.add(eligibleProduct);
        arrayListI.addAll(list);
        return arrayListI;
    }

    private List<PricePerCountItem> buildPricePerCountItems(List<AgeGroupCount> list) {
        this.pricePerCountItemList.clear();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            for (AgeGroupCount ageGroupCount : list) {
                String changeTicketTypeString = ageGroupCount.getAgeGroup() == AgeGroup.CHILD ? this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.PRICING_SUM_CHILD_QTY, this.isTicketUpgradable) : this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.PRICING_SUM_ADULT_QTY, this.isTicketUpgradable);
                String strReplace = changeTicketTypeString.replace(TicketCommerceConstants.QUANTITY_VARIABLE, String.valueOf(ageGroupCount.getCount()));
                String strProvideCurrentSelectionCountAccessibilityText = this.ticketCommerceResourceProvider.provideCurrentSelectionCountAccessibilityText(ageGroupCount.getCount(), ((ChangeTicketTypeView) this.view).getAccessibilityAgeGroupText(changeTicketTypeString));
                PricePerCountItem pricePerCountItem = new PricePerCountItem();
                pricePerCountItem.setDisplayPrice(false);
                pricePerCountItem.setCount(ageGroupCount.getCount());
                pricePerCountItem.setAgeGroup(ageGroupCount.getAgeGroup());
                pricePerCountItem.setAgeGroupText(changeTicketTypeString);
                pricePerCountItem.setPricePerCount(strReplace);
                pricePerCountItem.setContentDescription(strProvideCurrentSelectionCountAccessibilityText);
                this.pricePerCountItemList.add(pricePerCountItem);
            }
        }
        return this.pricePerCountItemList;
    }

    private List<PricingPerSku> buildProductPricingPerSku() {
        if (this.changeTicketTypeInteractor.getCurrentProduct() == null || this.changeTicketTypeInteractor.getCurrentProduct().getModificationPricing() == null || this.changeTicketTypeInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap() == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        for (Map.Entry<String, PartySelectItem> entry : this.changeTicketTypeInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap().entrySet()) {
            String key = entry.getKey();
            PartySelectItem value = entry.getValue();
            if (value.getModificationPrice().d()) {
                Pricing pricing = (Pricing) value.getModificationPrice().c();
                ProductPricing.Builder builder2 = new ProductPricing.Builder();
                builder2.setCurrency(pricing.getCurrency());
                if (!y.b(pricing.getSubtotal())) {
                    builder2.setSubtotal(new BigDecimal(pricing.getSubtotal()));
                }
                if (!y.b(pricing.getTax())) {
                    builder2.setTax(new BigDecimal(pricing.getTax()));
                }
                if (!y.b(pricing.getTotal())) {
                    builder2.setTotal(new BigDecimal(pricing.getTotal()));
                }
                if (pricing.getPartySelectMap().d()) {
                    builder2.setPartySelectMap((Map) pricing.getPartySelectMap().c());
                }
                builder.setSku(key);
                builder.setAgeGroup(value.getAgeGroup());
                builder.setPricing(builder2.build());
                arrayListI.add(builder.build());
            }
        }
        return arrayListI;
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

    private String getProductValidityDate(EligibleProduct eligibleProduct) {
        return this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(eligibleProduct.isFlex(), this.displayDateFormat.format(eligibleProduct.getValidityStartDate()), this.displayDateFormat.format(eligibleProduct.getValidityEndDate()), eligibleProduct.getNumberOfDays(), 4, eligibleProduct.getAddOn().getId().contains("park-hopper-plus"));
    }

    private void handlePricingModal() {
        EligibleProduct currentProduct = this.changeTicketTypeInteractor.getCurrentProduct();
        BigDecimal total = currentProduct.getModificationPricing().getTotal();
        KPricingModalInfo kPricingModalInfoBuild = new KPricingModalInfo.Builder().setProductName(currentProduct.getName()).setNumberOfDays(Integer.valueOf(currentProduct.getNumberOfDays())).setValidityStartDate(currentProduct.getValidityStartDate()).setValidityEndDate(currentProduct.getValidityEndDate()).setOldPricing(this.pricingBeforeServiceUpdate).setNewPricing(currentProduct.getModificationPricing()).setNagivationLaunchedFrom(TicketCommerceConstants.LAUNCHED_FROM_SPOKE).setPartyMixList(this.modsDataContainer.getPartyMixList()).setOriginalProduct(this.modsDataContainer.getOriginalProduct()).setUpdatedProduct(this.modsDataContainer.getCurrentProduct()).setAffiliationMap(this.ticketModsUpgradesDataManager.getAffiliations()).setUserSwid(this.changeTicketTypeInteractor.getAuthenticationManager().getUserSwid()).setPricingModalOrigin(PricingModalOrigin.CHANGE_TICKET_TYPE).build();
        boolean z = this.pricingBeforeServiceUpdate.getTotal().compareTo(total) != 0;
        boolean zIsPeachEnabled = this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer);
        boolean zIsOriginalSelection = this.changeTicketTypeInteractor.isOriginalSelection();
        boolean z2 = kPricingModalInfoBuild.getPricingModalOrigin() != null;
        if (z && zIsPeachEnabled && !zIsOriginalSelection && z2) {
            this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
            this.changeTicketTypeInteractor.setCurrentProduct();
            this.changeTicketTypeInteractor.setShouldRefreshHub(true);
            ((ChangeTicketTypeView) this.view).navigateToPricingModal(kPricingModalInfoBuild);
        }
    }

    private void handleUIForError() {
        ((ChangeTicketTypeView) this.view).hideLoader();
        ((ChangeTicketTypeView) this.view).addCheckoutButton(false, this.changeTicketTypeInteractor.getCheckoutButtonText());
        ((ChangeTicketTypeView) this.view).addMakeMoreChangesButton(false, this.changeTicketTypeInteractor.getMakeMoreChangesButtonText());
    }

    private boolean isSameDate() {
        return this.originalProduct.isFlex() || this.originalProduct.getValidityStartDate().equals(this.currentProduct.getValidityStartDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$1(String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
                    if (!map.containsKey(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForCommerceCheckout());
                        return;
                    } else {
                        ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
                        Objects.toString(map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForCommerceCheckout());
                return;
            }
        }
        ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForCommerceCheckout());
    }

    private void removeTotalAndCurrentSelectionsModule() {
        ((ChangeTicketTypeView) this.view).removeNoMarginDividingLine();
        ((ChangeTicketTypeView) this.view).removeSelectedTicketTitleAndDescription();
        ((ChangeTicketTypeView) this.view).removeSelectedTicketPricePerCount(this.pricePerCountItemList);
        ((ChangeTicketTypeView) this.view).removePrice(false, true);
        ((ChangeTicketTypeView) this.view).removeDividingLine();
    }

    private void sendUnifiedCheckoutABTestingRequest() {
        this.abTestingHelper.a(TicketCommerceConstants.MOBILE_MDX_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.i
            public final void processResponse(String str) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$1(str);
            }
        });
    }

    private void setPrice(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        if (noAgeGroupAddonItem == null) {
            return;
        }
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.getProductInstanceId() != null && eligibleProduct.getProductInstanceId().equals(noAgeGroupAddonItem.getId())) {
                if (eligibleProduct.equals(this.originalProduct)) {
                    ((ChangeTicketTypeView) this.view).removePrice(false, true);
                    return;
                }
                ProductPricing modificationPricing = eligibleProduct.getModificationPricing();
                TotalModuleItem totalModuleItem = new TotalModuleItem(modificationPricing, this.disneyThemePark.getLocale());
                totalModuleItem.setSubtotalTitle(this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.PRICING_SUM_SUBTOTAL, this.isTicketUpgradable));
                totalModuleItem.setTaxTitle(this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.PRICING_SUM_TAX, this.isTicketUpgradable));
                totalModuleItem.setTotalTitle(this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.COST_TO_CHANGE, this.isTicketUpgradable));
                totalModuleItem.setTotalCurrencyDescription(this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.PRICING_SUM_USD, this.isTicketUpgradable));
                ((ChangeTicketTypeView) this.view).setPrice(totalModuleItem);
                updateCheckoutButton(this.changeTicketTypeInteractor.isCheckoutEnabled(), modificationPricing);
                ((ChangeTicketTypeView) this.view).updateMakeMoreChangesButton(this.changeTicketTypeInteractor.isMakeMoreChangesButtonEnabled(), this.changeTicketTypeInteractor.getMakeMoreChangesButtonText());
                return;
            }
        }
    }

    private void showContent() {
        ((ChangeTicketTypeView) this.view).hideLoader();
        this.addonItems = createAddonList();
        String stopSaleExplanation = this.changeTicketTypeInteractor.getStopSaleExplanation();
        if (this.hasStopSaleTicketType) {
            ((ChangeTicketTypeView) this.view).addChangeTicketTypeDescription(new TextItem(stopSaleExplanation, 210));
        }
        if (this.addonItems.size() > 0) {
            for (int i = 0; i < this.addonItems.size(); i++) {
                if (this.addonItems.get(i).isSelected()) {
                    this.addonItems.get(i).setRequestAccessibilityFocus(true);
                    this.changeTicketTypeInteractor.updateCurrentEligibleProduct(this.addonItems.get(i).getTitle());
                }
            }
        }
        ((ChangeTicketTypeView) this.view).addAddonItems(this.addonItems);
        if (this.changeTicketTypeInteractor.isCheckoutEnabled()) {
            addViewsBelowTicketType();
        }
        boolean zIsCheckoutEnabled = this.changeTicketTypeInteractor.isCheckoutEnabled();
        boolean zIsMakeMoreChangesButtonEnabled = this.changeTicketTypeInteractor.isMakeMoreChangesButtonEnabled();
        BigDecimal total = this.currentProduct.getModificationPricing().getTotal();
        String checkoutButtonText = this.changeTicketTypeInteractor.getCheckoutButtonText();
        if (!this.changeTicketTypeInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeTicketTypeInteractor.getSubmitButtonText();
        }
        ((ChangeTicketTypeView) this.view).addCheckoutButton(zIsCheckoutEnabled, checkoutButtonText);
        ((ChangeTicketTypeView) this.view).addMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled, this.changeTicketTypeInteractor.getMakeMoreChangesButtonText());
        ((ChangeTicketTypeView) this.view).updateDaysRemainingStickyBar(true ^ this.changeTicketTypeInteractor.isOriginalSelection());
        ((ChangeTicketTypeView) this.view).selectAddonSelection();
    }

    private void trackUserAlertAction() {
        boolean z = this.isTicketUpgradable;
        if (z) {
            this.changeTicketTypeAnalyticsManager.trackUserAlertAction(z, this.modsDataContainer.getOriginalProduct(), this.changeTicketTypeInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), this.ticketModsUpgradesDataManager.getDaysRemainingStickyBarText());
        }
    }

    private void updateSelectedTicketNameAndValidDate(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        if (noAgeGroupAddonItem == null) {
            return;
        }
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            if (eligibleProduct.hasSameAddOnId(noAgeGroupAddonItem.getAddOnId())) {
                HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
                headerTitleAndDescriptionItem.setTitle(eligibleProduct.getName());
                headerTitleAndDescriptionItem.setDescription(getProductValidityDate(eligibleProduct));
                ((ChangeTicketTypeView) this.view).updateSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
                return;
            }
        }
    }

    private void updateTotalAndCurrentSelectionsModule(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        boolean zIsMakeMoreChangesButtonEnabled = this.changeTicketTypeInteractor.isMakeMoreChangesButtonEnabled();
        if (!this.changeTicketTypeInteractor.isCheckoutEnabled()) {
            String checkoutButtonText = this.changeTicketTypeInteractor.getCheckoutButtonText();
            removeTotalAndCurrentSelectionsModule();
            ((ChangeTicketTypeView) this.view).updateMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled, this.changeTicketTypeInteractor.getMakeMoreChangesButtonText());
            BigDecimal total = this.currentProduct.getModificationPricing().getTotal();
            if (!this.changeTicketTypeInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
                checkoutButtonText = this.changeTicketTypeInteractor.getSubmitButtonText();
            }
            ((ChangeTicketTypeView) this.view).updateCheckoutButton(false, checkoutButtonText);
        } else if (((ChangeTicketTypeView) this.view).getTotalModuleItem() == null) {
            addViewsBelowTicketType();
        } else {
            this.changeTicketTypeInteractor.selectProduct(noAgeGroupAddonItem.getAddOnId());
            this.currentProduct = this.changeTicketTypeInteractor.getCurrentProduct();
            TotalModuleItem totalModuleItem = ((ChangeTicketTypeView) this.view).getTotalModuleItem();
            ProductPricing modificationPricing = this.changeTicketTypeInteractor.getCurrentProduct().getModificationPricing();
            totalModuleItem.update(modificationPricing, this.disneyThemePark.getLocale());
            ((ChangeTicketTypeView) this.view).updatePrice(totalModuleItem);
            updateCheckoutButton(this.changeTicketTypeInteractor.isCheckoutEnabled(), modificationPricing);
            ((ChangeTicketTypeView) this.view).updateMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled, this.changeTicketTypeInteractor.getMakeMoreChangesButtonText());
            updateSelectedTicketNameAndValidDate(noAgeGroupAddonItem);
        }
        ((ChangeTicketTypeView) this.view).updateDaysRemainingStickyBar(!this.changeTicketTypeInteractor.isOriginalSelection());
    }

    protected List<NoAgeGroupAddonItem> createAddonList() {
        ArrayList arrayListI = q1.i();
        boolean z = true;
        for (EligibleProduct eligibleProduct : this.eligibleProducts) {
            String productInstanceId = eligibleProduct.getProductInstanceId();
            String description = eligibleProduct.getAddOn().getDescription();
            NoAgeGroupAddonItem.Builder builder = new NoAgeGroupAddonItem.Builder(productInstanceId, eligibleProduct.getTicketTypeName().d() ? (String) eligibleProduct.getTicketTypeName().c() : "", description, eligibleProduct.getModificationPricing());
            String id = eligibleProduct.getAddOn().getId();
            if ("park-hopper-plus".equalsIgnoreCase(id) || "park-hopper-plus-v2".equalsIgnoreCase(id)) {
                builder.setGeneralDynamicDescription(this.changeTicketTypeInteractor.buildViewDetailsDescription(description));
            }
            builder.setAddOnId(id);
            builder.setTrackName(eligibleProduct.getAddOn().getTrackName());
            builder.setName(eligibleProduct.getAddOn().getName());
            if (eligibleProduct.equals(this.originalProduct)) {
                builder.setEligible(true);
            } else {
                if (eligibleProduct.isStopSale().d()) {
                    builder.setEligible(!((Boolean) eligibleProduct.isStopSale().c()).booleanValue());
                    if (((Boolean) eligibleProduct.isStopSale().c()).booleanValue()) {
                        this.hasStopSaleTicketType = true;
                    }
                } else {
                    builder.setEligible(true);
                }
                z = z && eligibleProduct.isStopSale().d() && ((Boolean) eligibleProduct.isStopSale().c()).booleanValue();
            }
            if (eligibleProduct.hasSameAddOnId(this.currentProduct)) {
                builder.isSelected();
                arrayListI.add(builder.build());
            } else {
                arrayListI.add(builder.build());
            }
        }
        this.changeTicketTypeInteractor.setShouldRefreshHub(z);
        return arrayListI;
    }

    public void fetchData() {
        if (this.eligibleProducts == null) {
            ((ChangeTicketTypeView) this.view).showLoader();
            this.changeTicketTypeInteractor.fetchData(this.currentProduct.getValidityStartDate(), this.currentProduct.getEntitlementMap(), this.isTicketUpgradable, true);
        }
    }

    public String getScreenTitle() {
        return this.changeTicketTypeInteractor.getScreenTitle();
    }

    public void init(ModsDataContainer modsDataContainer) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.pricingBeforeServiceUpdate = getCurrentPricing(modsDataContainer.getCurrentProduct());
        this.changeTicketTypeAnalyticsManager = new ChangeTicketTypeAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
        this.modsDataContainer = modsDataContainer;
        this.changeTicketTypeInteractor.init(modsDataContainer);
        this.originalProduct = modsDataContainer.getOriginalProduct();
        this.currentProduct = modsDataContainer.getCurrentProduct();
        fetchData();
        this.pricePerCountItemList = buildPricePerCountItems(modsDataContainer.getPartyMixList());
        this.changeTicketTypeAnalyticsManager.setLinkCategory(((ChangeTicketTypeView) this.view).getLinkCategory());
        this.pricingModalValidated = false;
        trackState(modsDataContainer);
        trackUserAlertAction();
    }

    public void onAddonItemSelected(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        ((ChangeTicketTypeView) this.view).hideErrorBanner();
        this.changeTicketTypeInteractor.updateCurrentEligibleProduct(noAgeGroupAddonItem.getName());
        this.changeTicketTypeInteractor.selectProduct(noAgeGroupAddonItem.getAddOnId());
        this.currentProduct = this.changeTicketTypeInteractor.getCurrentProduct();
        Iterator<EligibleProduct> it = this.eligibleProducts.iterator();
        while (it.hasNext()) {
            if (it.next().hasSameAddOnId(noAgeGroupAddonItem.getAddOnId())) {
                updateTotalAndCurrentSelectionsModule(noAgeGroupAddonItem);
            }
        }
        String trackName = noAgeGroupAddonItem.getTrackName();
        if (y.b(trackName)) {
            trackName = TrackActions.DEFAULT_TRACK_ACTION;
        }
        this.changeTicketTypeAnalyticsManager.trackRadioAction(trackName, this.isTicketUpgradable, this.originalProduct, this.changeTicketTypeInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.addonItems, this.ticketModsUpgradesDataManager.addChangeGuest());
        trackUserAlertAction();
    }

    public void onAddonSelectPrevious(NoAgeGroupAddonItem noAgeGroupAddonItem) {
        ((ChangeTicketTypeView) this.view).hideErrorBanner();
        this.changeTicketTypeInteractor.selectProduct(noAgeGroupAddonItem.getAddOnId());
    }

    public void onCheckoutButtonSelected() {
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.changeTicketTypeAnalyticsManager.trackActionCheckout(this.isTicketUpgradable, this.originalProduct, this.currentProduct, this.modsDataContainer.getPartyMixList(), this.addonItems, this.ticketModsUpgradesDataManager.addChangeGuest());
        if (!(this.isTicketUpgradable ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))) {
            ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForCommerceCheckout());
        } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest();
        } else {
            ((ChangeTicketTypeView) this.view).navigateToCheckout(this.changeTicketTypeInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
        }
    }

    @Subscribe
    public void onFetchDataResponse(EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent) {
        EligibleProduct eligibleProductOrElse;
        this.crashHelper.trackTimedActionEnd("TicketTypes");
        if (!eligibleProductResponseEvent.isSuccess() || eligibleProductResponseEvent.getPayload() == null || ((List) eligibleProductResponseEvent.getPayload()).isEmpty()) {
            handleUIForError();
            if (!eligibleProductResponseEvent.isSuccess()) {
                ((ChangeTicketTypeView) this.view).showErrorBanner(eligibleProductResponseEvent.getThrowable());
            }
        } else {
            this.eligibleProducts = buildEligibleProductList((List) eligibleProductResponseEvent.getPayload());
            if (this.changeTicketTypeInteractor.getModifiedIotaProduct() != null && (eligibleProductOrElse = this.eligibleProducts.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.j
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((EligibleProduct) obj).getAddOn().getId().equals(TicketCommerceConstants.ONE_PARK_PER_DAY);
                }
            }).findAny().orElse(null)) != null && this.modsDataContainer.getCurrentProduct().getNumberOfDays() == 1) {
                this.modsDataContainer.getModifiedIotaProduct().setTicketTypeName(eligibleProductOrElse.getTicketTypeName());
                this.eligibleProducts.remove(eligibleProductOrElse);
                this.eligibleProducts.add(0, this.modsDataContainer.getModifiedIotaProduct());
            }
            this.changeTicketTypeInteractor.setEligibleProducts(this.eligibleProducts);
            showContent();
        }
        if (this.pricingModalValidated) {
            return;
        }
        handlePricingModal();
        this.pricingModalValidated = true;
    }

    public void onMakeMoreChangesButtonSelected() {
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.changeTicketTypeAnalyticsManager.trackAction(TrackActions.MAKE_MORE_CHANGES, this.isTicketUpgradable, this.originalProduct, this.currentProduct, this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        this.changeTicketTypeInteractor.setCurrentProduct();
        this.changeTicketTypeInteractor.setShouldRefreshHub(true);
        ((ChangeTicketTypeView) this.view).navigateBackToHub();
    }

    public void trackActionViewDetails() {
        this.changeTicketTypeAnalyticsManager.trackActionViewDetails(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeTicketTypeInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), false);
    }

    public void trackState(ModsDataContainer modsDataContainer) {
        this.changeTicketTypeAnalyticsManager.trackState(this.isTicketUpgradable, modsDataContainer.getOriginalProduct(), modsDataContainer.getCurrentProduct(), modsDataContainer.getPartyMixList(), this.addonItems, this.ticketModsUpgradesDataManager.addChangeGuest(), this.hasStopSaleTicketType);
    }

    public void updateCheckoutButton() {
        updateCheckoutButton(this.changeTicketTypeInteractor.isCheckoutEnabled(), this.currentProduct.getModificationPricing());
    }

    public void updateDaysRemainingStickyBar() {
        ((ChangeTicketTypeView) this.view).updateDaysRemainingStickyBar(!this.changeTicketTypeInteractor.isOriginalSelection());
    }

    private void updateCheckoutButton(boolean z, ProductPricing productPricing) {
        BigDecimal total = productPricing.getTotal();
        String checkoutButtonText = this.changeTicketTypeInteractor.getCheckoutButtonText();
        if (!this.changeTicketTypeInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeTicketTypeInteractor.getSubmitButtonText();
        }
        ((ChangeTicketTypeView) this.view).updateCheckoutButton(z, checkoutButtonText);
    }
}
