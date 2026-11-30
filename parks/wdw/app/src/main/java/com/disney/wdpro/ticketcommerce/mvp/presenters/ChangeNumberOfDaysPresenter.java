package com.disney.wdpro.ticketcommerce.mvp.presenters;

import android.text.TextUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.manager.ChangeNumberOfDaysAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeNumberOfDaysInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeNumberOfDaysView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.ui.model.PricingModalOrigin;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.DayItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.NumberOfDaysItem;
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
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
@Instrumented
public class ChangeNumberOfDaysPresenter extends TicketCommercePresenter<ChangeNumberOfDaysView> {
    private static final int ONE_DAY_LIST_POSITION = 0;
    private com.disney.wdpro.analytics.a abTestingHelper;
    private com.disney.wdpro.analytics.k analyticsHelper;
    private ChangeNumberOfDaysAnalyticsManager analyticsManager;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private ChangeNumberOfDaysInteractor changeNumberOfDaysInteractor;
    private CouchbaseResourceManager couchbaseResourceManager;
    private TnPClientServicesNewRelicCrashHelper crashHelper;
    private int daysRemaining;
    private final DisneyThemePark disneyThemePark;
    private final SimpleDateFormat displayDateFormat;
    private boolean initialLoad;
    private boolean isTicketUpgradable;
    private final ModificationsResourceProvider modificationsResourceProvider;
    private ModsDataContainer modsDataContainer;
    private List<PricePerCountItem> pricePerCountItemList;
    private ProductPricing pricingBeforeServiceUpdate;
    private boolean pricingModalValidated;
    private RemoteConfiguration remoteConfiguration;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected ChangeNumberOfDaysPresenter(Bus bus, ChangeNumberOfDaysInteractor changeNumberOfDaysInteractor, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, CouchbaseResourceManager couchbaseResourceManager) {
        super(bus);
        this.pricePerCountItemList = q1.i();
        this.initialLoad = true;
        this.pricingModalValidated = false;
        this.changeNumberOfDaysInteractor = changeNumberOfDaysInteractor;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.displayDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.analyticsHelper = kVar;
        this.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private void addCheckoutButton() {
        boolean zIsCheckoutEnabled = this.changeNumberOfDaysInteractor.isCheckoutEnabled();
        BigDecimal total = this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing().getTotal();
        String checkoutButtonText = this.changeNumberOfDaysInteractor.getCheckoutButtonText();
        if (!this.changeNumberOfDaysInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeNumberOfDaysInteractor.getSubmitButtonText();
        }
        ((ChangeNumberOfDaysView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, checkoutButtonText, zIsCheckoutEnabled));
    }

    private void addDividingLine() {
        ((ChangeNumberOfDaysView) this.view).addDividingLine();
    }

    private void addMakeMoreChangesButton() {
        ((ChangeNumberOfDaysView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.changeNumberOfDaysInteractor.getMakeMoreChangesButtonText(), this.changeNumberOfDaysInteractor.isMakeMoreChangesButtonEnabled()));
    }

    private void addNoMarginDividingLine() {
        ((ChangeNumberOfDaysView) this.view).addNoMarginDividingLine();
    }

    private void addNumberOfDays(List<EligibleProduct> list) {
        NumberOfDaysItem numberOfDaysItemBuildNumberOfDaysItem = buildNumberOfDaysItem(list);
        if (this.changeNumberOfDaysInteractor.getNumberOfDaysSelected() != 0) {
            setSelectedDayItemInNumberOfDays(numberOfDaysItemBuildNumberOfDaysItem);
        }
        ((ChangeNumberOfDaysView) this.view).addNumberOfDays(numberOfDaysItemBuildNumberOfDaysItem);
    }

    private void addNumberOfDaysDescription() {
        TextItem textItem;
        if (hasStopSales()) {
            textItem = new TextItem(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.STOP_SALE_EXPLANATION, this.isTicketUpgradable), RecyclerViewConstants.MODS_CHANGE_NUM_OF_DAYS_DESCRIPTION_ITEM);
        } else {
            textItem = y.b(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.EXPLANATION, this.isTicketUpgradable)) ? new TextItem(this.modificationsResourceProvider.getChangeNumberOfDaysDescription(), RecyclerViewConstants.MODS_CHANGE_NUM_OF_DAYS_DESCRIPTION_ITEM) : new TextItem(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.EXPLANATION, this.isTicketUpgradable), RecyclerViewConstants.MODS_CHANGE_NUM_OF_DAYS_DESCRIPTION_ITEM);
        }
        ((ChangeNumberOfDaysView) this.view).addNumberOfDaysDescription(textItem);
    }

    private void addSelectedTicketModule() {
        EligibleProduct currentProduct = this.changeNumberOfDaysInteractor.getCurrentProduct();
        addSelectedTicketNameAndValidDate(currentProduct.getName(), getProductValidityDate(currentProduct));
        addSelectedTicketPricePerCount();
    }

    private void addSelectedTicketNameAndValidDate(String str, String str2) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        headerTitleAndDescriptionItem.setTitle(str);
        headerTitleAndDescriptionItem.setDescription(str2);
        ((ChangeNumberOfDaysView) this.view).addSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    private void addSelectedTicketPricePerCount() {
        ((ChangeNumberOfDaysView) this.view).addSelectedTicketPricePerCount(this.pricePerCountItemList);
    }

    private void addTotalModule() {
        TotalModuleItem totalModuleItem = new TotalModuleItem(this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing(), this.disneyThemePark.getLocale());
        totalModuleItem.setSubtotalTitle(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.PRICING_SUM_SUBTOTAL, this.isTicketUpgradable));
        totalModuleItem.setTaxTitle(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.PRICING_SUM_TAX, this.isTicketUpgradable));
        totalModuleItem.setTotalTitle(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.COST_TO_CHANGE, this.isTicketUpgradable));
        totalModuleItem.setTotalCurrencyDescription(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.PRICING_SUM_USD, this.isTicketUpgradable));
        ProductPricing modificationPricing = this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing();
        totalModuleItem.update(modificationPricing, this.disneyThemePark.getLocale());
        ((ChangeNumberOfDaysView) this.view).addTotalModule(totalModuleItem);
        updateCheckoutButton(this.changeNumberOfDaysInteractor.isCheckoutEnabled(), modificationPricing);
        ((ChangeNumberOfDaysView) this.view).updateMakeMoreChangesButton(this.changeNumberOfDaysInteractor.isMakeMoreChangesButtonEnabled());
    }

    private void addViewsBelowNumberOfDays() {
        addNoMarginDividingLine();
        addSelectedTicketModule();
        addDividingLine();
        addCheckoutButton();
        addMakeMoreChangesButton();
        addTotalModule();
    }

    private boolean allProductsInStopSale() {
        return this.changeNumberOfDaysInteractor.getProducts().stream().allMatch(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.lambda$allProductsInStopSale$1((EligibleProduct) obj);
            }
        });
    }

    private DayItem buildDayItem(EligibleProduct eligibleProduct) {
        ProductPricing modificationPricing = eligibleProduct.getModificationPricing();
        DayItem dayItem = new DayItem(RecyclerViewConstants.MODS_DAY_ITEM);
        dayItem.setNumberOfDays(eligibleProduct.getNumberOfDays());
        if (eligibleProduct.equals(this.modsDataContainer.getOriginalProduct())) {
            dayItem.setStopSale(false);
        } else if (eligibleProduct.isStopSale().d() && ((Boolean) eligibleProduct.isStopSale().c()).booleanValue()) {
            dayItem.setStopSale(((Boolean) eligibleProduct.isStopSale().c()).booleanValue());
            dayItem.setStopSaleItemCaption(this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.STOP_SALE_ITEM_CAPTION, this.isTicketUpgradable));
        }
        dayItem.setVisualPrice(modificationPricing.getSubtotal(), this.disneyThemePark.getLocale());
        if (eligibleProduct.getNumberOfDays() == this.changeNumberOfDaysInteractor.getCurrentNumberOfDays()) {
            dayItem.setSelected(true);
            this.changeNumberOfDaysInteractor.updateCurrentEligibleProduct(eligibleProduct.getNumberOfDays());
        }
        return dayItem;
    }

    private NumberOfDaysItem buildNumberOfDaysItem(List<EligibleProduct> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            Iterator<EligibleProduct> it = list.iterator();
            while (it.hasNext()) {
                arrayListI.add(buildDayItem(it.next()));
            }
            Collections.sort(arrayListI);
        }
        return new NumberOfDaysItem(arrayListI);
    }

    private List<PricePerCountItem> buildPricePerCountItems(List<AgeGroupCount> list) {
        this.pricePerCountItemList.clear();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            for (AgeGroupCount ageGroupCount : list) {
                String changeNumOfDaysString = ageGroupCount.getAgeGroup() == AgeGroup.CHILD ? this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.PRICING_SUM_CHILD_QTY, this.isTicketUpgradable) : this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.PRICING_SUM_ADULT_QTY, this.isTicketUpgradable);
                String strReplace = changeNumOfDaysString.replace(TicketCommerceConstants.QUANTITY_VARIABLE, String.valueOf(ageGroupCount.getCount()));
                String strProvideCurrentSelectionCountAccessibilityText = this.ticketCommerceResourceProvider.provideCurrentSelectionCountAccessibilityText(ageGroupCount.getCount(), ((ChangeNumberOfDaysView) this.view).getAccessibilityAgeGroupText(changeNumOfDaysString));
                PricePerCountItem pricePerCountItem = new PricePerCountItem();
                pricePerCountItem.setDisplayPrice(false);
                pricePerCountItem.setCount(ageGroupCount.getCount());
                pricePerCountItem.setAgeGroup(ageGroupCount.getAgeGroup());
                pricePerCountItem.setAgeGroupText(changeNumOfDaysString);
                pricePerCountItem.setPricePerCount(strReplace);
                pricePerCountItem.setContentDescription(strProvideCurrentSelectionCountAccessibilityText);
                this.pricePerCountItemList.add(pricePerCountItem);
            }
        }
        return this.pricePerCountItemList;
    }

    private List<PricingPerSku> buildProductPricingPerSku() {
        if (this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap() == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        for (Map.Entry<String, PartySelectItem> entry : this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap().entrySet()) {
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

    public static /* synthetic */ boolean c(EligibleProduct eligibleProduct) {
        return eligibleProduct.getNumberOfDays() == 1;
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

    private int getDaysRemaining(int i) {
        int originalDaysRemaining = this.ticketModsUpgradesDataManager.getOriginalDaysRemaining();
        return this.changeNumberOfDaysInteractor.isOriginalSelection() ? originalDaysRemaining : i + originalDaysRemaining;
    }

    private String getProductValidityDate(EligibleProduct eligibleProduct) {
        return this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(eligibleProduct.isFlex(), this.displayDateFormat.format(eligibleProduct.getValidityStartDate()), this.displayDateFormat.format(eligibleProduct.getValidityEndDate()), eligibleProduct.getNumberOfDays(), 3, eligibleProduct.getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
    }

    private void handlePricingModal() {
        EligibleProduct currentProduct = this.changeNumberOfDaysInteractor.getCurrentProduct();
        BigDecimal total = currentProduct.getModificationPricing().getTotal();
        KPricingModalInfo kPricingModalInfoBuild = new KPricingModalInfo.Builder().setProductName(currentProduct.getName()).setNumberOfDays(Integer.valueOf(currentProduct.getNumberOfDays())).setValidityStartDate(currentProduct.getValidityStartDate()).setValidityEndDate(currentProduct.getValidityEndDate()).setOldPricing(this.pricingBeforeServiceUpdate).setNewPricing(currentProduct.getModificationPricing()).setNagivationLaunchedFrom(TicketCommerceConstants.LAUNCHED_FROM_SPOKE).setPartyMixList(this.modsDataContainer.getPartyMixList()).setOriginalProduct(this.modsDataContainer.getOriginalProduct()).setUpdatedProduct(this.modsDataContainer.getCurrentProduct()).setAffiliationMap(this.ticketModsUpgradesDataManager.getAffiliations()).setUserSwid(this.changeNumberOfDaysInteractor.getAuthenticationManager().getUserSwid()).setPricingModalOrigin(PricingModalOrigin.CHANGE_NUMBER_OF_DAYS).build();
        if (this.pricingBeforeServiceUpdate.getTotal().compareTo(total) == 0 || !this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer) || this.changeNumberOfDaysInteractor.isOriginalSelection() || kPricingModalInfoBuild.getPricingModalOrigin() == null) {
            return;
        }
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.ticketModsUpgradesDataManager.setCurrentDaysRemaining(this.daysRemaining);
        this.changeNumberOfDaysInteractor.setCurrentProduct();
        this.changeNumberOfDaysInteractor.setPark();
        this.changeNumberOfDaysInteractor.setShouldRefreshHub(true);
        ((ChangeNumberOfDaysView) this.view).navigateToPricingModal(kPricingModalInfoBuild);
    }

    private void handleUIForError() {
        ((ChangeNumberOfDaysView) this.view).hideLoader();
        ((ChangeNumberOfDaysView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.changeNumberOfDaysInteractor.getCheckoutButtonText(), false));
        ((ChangeNumberOfDaysView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.changeNumberOfDaysInteractor.getMakeMoreChangesButtonText(), false));
    }

    private boolean hasStopSales() {
        for (EligibleProduct eligibleProduct : this.changeNumberOfDaysInteractor.getProducts()) {
            if (eligibleProduct.isStopSale().d() && ((Boolean) eligibleProduct.isStopSale().c()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private void hideSubtotalAndCheckoutButton() {
        removeNoMarginDividingLine();
        removeSelectedTicketModule();
        removeDividingLine();
        removeTotalModule();
        ((ChangeNumberOfDaysView) this.view).removeCheckoutButton();
        ((ChangeNumberOfDaysView) this.view).removeMakeMoreChangesButton();
        ((ChangeNumberOfDaysView) this.view).showButtonLayout(this.changeNumberOfDaysInteractor.isMakeMoreChangesButtonEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$allProductsInStopSale$1(EligibleProduct eligibleProduct) {
        if (eligibleProduct.equals(this.modsDataContainer.getOriginalProduct())) {
            return true;
        }
        if (eligibleProduct.isStopSale().d()) {
            return ((Boolean) eligibleProduct.isStopSale().c()).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$2(String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
                    if (!map.containsKey(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForCommerceCheckout());
                        return;
                    } else {
                        ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
                        Objects.toString(map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForCommerceCheckout());
                return;
            }
        }
        ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForCommerceCheckout());
    }

    private void removeDividingLine() {
        ((ChangeNumberOfDaysView) this.view).removeDividingLine();
    }

    private void removeNoMarginDividingLine() {
        ((ChangeNumberOfDaysView) this.view).removeNoMarginDividingLine();
    }

    private void removeSelectedTicketModule() {
        ((ChangeNumberOfDaysView) this.view).removeSelectedTicketNameAndValidDate();
        ((ChangeNumberOfDaysView) this.view).removeSelectedTicketPricePerCount(this.pricePerCountItemList);
    }

    private void removeTotalModule() {
        ((ChangeNumberOfDaysView) this.view).removeTotalModule();
    }

    private void sendUnifiedCheckoutABTestingRequest() {
        this.abTestingHelper.a(TicketCommerceConstants.MOBILE_MDX_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.e
            public final void processResponse(String str) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$2(str);
            }
        });
    }

    private void setSelectedDayItemInNumberOfDays(NumberOfDaysItem numberOfDaysItem) {
        for (DayItem dayItem : numberOfDaysItem.getDayItemList()) {
            if (dayItem.getNumberOfDays() == this.changeNumberOfDaysInteractor.getNumberOfDaysSelected()) {
                dayItem.setSelected(true);
                this.changeNumberOfDaysInteractor.updateCurrentEligibleProduct(dayItem.getNumberOfDays());
            } else {
                dayItem.setSelected(false);
            }
        }
    }

    private void showContent() {
        EligibleProduct eligibleProductOrElse;
        List<EligibleProduct> products = this.changeNumberOfDaysInteractor.getProducts();
        this.changeNumberOfDaysInteractor.setShouldRefreshHub(allProductsInStopSale());
        addNumberOfDaysDescription();
        if (this.changeNumberOfDaysInteractor.getModifiedIotaProduct() != null && (eligibleProductOrElse = products.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.g
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ChangeNumberOfDaysPresenter.c((EligibleProduct) obj);
            }
        }).findAny().orElse(null)) != null && this.modsDataContainer.getCurrentProduct().getAddOn().getId().equals(TicketCommerceConstants.ONE_PARK_PER_DAY)) {
            products.remove(eligibleProductOrElse);
            products.add(0, this.modsDataContainer.getModifiedIotaProduct());
        }
        addNumberOfDays(products);
        BigDecimal total = this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing().getTotal();
        String checkoutButtonText = this.changeNumberOfDaysInteractor.getCheckoutButtonText();
        if (!this.changeNumberOfDaysInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeNumberOfDaysInteractor.getSubmitButtonText();
        }
        ((ChangeNumberOfDaysView) this.view).initButtonLayout(checkoutButtonText, this.changeNumberOfDaysInteractor.getMakeMoreChangesButtonText());
        if (this.initialLoad) {
            this.initialLoad = false;
            this.daysRemaining = this.changeNumberOfDaysInteractor.isOriginalSelection() ? this.ticketModsUpgradesDataManager.getOriginalDaysRemaining() : this.ticketModsUpgradesDataManager.getCurrentDaysRemaining();
            trackState(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeNumberOfDaysInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList());
            ((ChangeNumberOfDaysView) this.view).updateDaysRemainingStickyBar(this.daysRemaining, !this.changeNumberOfDaysInteractor.isOriginalSelection());
            trackDaysRemainingUserAlertAction();
        }
        if (this.changeNumberOfDaysInteractor.isCheckoutEnabled()) {
            addViewsBelowNumberOfDays();
        } else {
            ((ChangeNumberOfDaysView) this.view).showButtonLayout(this.changeNumberOfDaysInteractor.isMakeMoreChangesButtonEnabled());
        }
    }

    private void trackDaysRemainingUserAlertAction() {
        boolean z = this.isTicketUpgradable;
        if (z) {
            this.analyticsManager.trackUserAlertAction(z, this.modsDataContainer.getOriginalProduct(), this.changeNumberOfDaysInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), this.ticketModsUpgradesDataManager.getDaysRemainingStickyBarText());
        }
    }

    private void updateSelectedTicketModule() {
        EligibleProduct currentProduct = this.changeNumberOfDaysInteractor.getCurrentProduct();
        updateSelectedTicketNameAndValidDate(currentProduct.getName(), getProductValidityDate(currentProduct));
    }

    private void updateSelectedTicketNameAndValidDate(String str, String str2) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setTitle(str);
        headerTitleAndDescriptionItem.setDescription(str2);
        ((ChangeNumberOfDaysView) this.view).updateSelectedTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    private void updateTotalModule() {
        TotalModuleItem modificationsTotalItem = ((ChangeNumberOfDaysView) this.view).getModificationsTotalItem();
        if (modificationsTotalItem != null) {
            ProductPricing modificationPricing = this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing();
            modificationsTotalItem.update(modificationPricing, this.disneyThemePark.getLocale());
            ((ChangeNumberOfDaysView) this.view).updateTotalModule(modificationsTotalItem);
            updateCheckoutButton(this.changeNumberOfDaysInteractor.isCheckoutEnabled(), modificationPricing);
            ((ChangeNumberOfDaysView) this.view).updateMakeMoreChangesButton(this.changeNumberOfDaysInteractor.isMakeMoreChangesButtonEnabled());
        }
    }

    public void fetchData(ModsDataContainer modsDataContainer) {
        ((ChangeNumberOfDaysView) this.view).showLoader();
        EligibleProduct currentProduct = modsDataContainer.getCurrentProduct();
        this.changeNumberOfDaysInteractor.fetchData(currentProduct.getValidityStartDate(), currentProduct.getEntitlementMap(), this.isTicketUpgradable, true);
        this.pricePerCountItemList = buildPricePerCountItems(modsDataContainer.getPartyMixList());
    }

    public String getScreenTitle() {
        return this.changeNumberOfDaysInteractor.getScreenTitle();
    }

    public void init(ModsDataContainer modsDataContainer, int i) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.pricingBeforeServiceUpdate = getCurrentPricing(modsDataContainer.getCurrentProduct());
        this.analyticsManager = new ChangeNumberOfDaysAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
        init(modsDataContainer);
        this.changeNumberOfDaysInteractor.setNumberOfDaysSelected(i);
        this.pricingModalValidated = false;
    }

    public void onCheckoutButtonSelected() {
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.analyticsManager.trackActionCheckout(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeNumberOfDaysInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        this.ticketModsUpgradesDataManager.setCurrentDaysRemaining(this.daysRemaining);
        if (!(this.isTicketUpgradable ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))) {
            ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForCommerceCheckout());
        } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
            sendUnifiedCheckoutABTestingRequest();
        } else {
            ((ChangeNumberOfDaysView) this.view).navigateToCheckout(this.changeNumberOfDaysInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
        }
    }

    @Subscribe
    public void onFetchDataResponse(EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent) {
        this.crashHelper.trackTimedActionEnd(TrackActions.NUMBER_OF_DAYS);
        ((ChangeNumberOfDaysView) this.view).hideLoader();
        if (!eligibleProductResponseEvent.isSuccess() || com.disney.wdpro.commons.utils.d.a((Collection) eligibleProductResponseEvent.getPayload())) {
            handleUIForError();
            ((ChangeNumberOfDaysView) this.view).showErrorBanner(new Throwable("Error fetching number of days"));
        } else {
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
        this.ticketModsUpgradesDataManager.setCurrentDaysRemaining(this.daysRemaining);
        this.changeNumberOfDaysInteractor.setCurrentProduct();
        this.changeNumberOfDaysInteractor.setPark();
        this.analyticsManager.trackAction(TrackActions.MAKE_MORE_CHANGES, this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeNumberOfDaysInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        this.changeNumberOfDaysInteractor.setShouldRefreshHub(true);
        ((ChangeNumberOfDaysView) this.view).navigateBackToHub();
    }

    public void onNumberOfDaysSelected(DayItem dayItem) {
        ((ChangeNumberOfDaysView) this.view).hideErrorBanner();
        this.changeNumberOfDaysInteractor.updateCurrentEligibleProduct(dayItem.getNumberOfDays());
        this.analyticsManager.trackSelectNumberOfDaysAction(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeNumberOfDaysInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), dayItem.getNumberOfDays());
        int daysRemaining = getDaysRemaining(dayItem.getNumberOfDays() - this.changeNumberOfDaysInteractor.getOriginalNumberOfDays());
        this.daysRemaining = daysRemaining;
        ((ChangeNumberOfDaysView) this.view).updateDaysRemainingStickyBar(daysRemaining, !this.changeNumberOfDaysInteractor.isOriginalSelection());
        trackDaysRemainingUserAlertAction();
        if (!this.changeNumberOfDaysInteractor.isCheckoutEnabled()) {
            hideSubtotalAndCheckoutButton();
            updateCheckoutButton();
        } else if (((ChangeNumberOfDaysView) this.view).getModificationsTotalItem() == null) {
            addViewsBelowNumberOfDays();
            ((ChangeNumberOfDaysView) this.view).hideButtonLayout();
        } else {
            updateTotalModule();
            updateSelectedTicketModule();
        }
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list) {
        this.analyticsManager.trackState(z, eligibleProduct, eligibleProduct2, list, this.ticketModsUpgradesDataManager.addChangeGuest(), false);
    }

    public void updateCheckoutButton() {
        updateCheckoutButton(this.changeNumberOfDaysInteractor.isCheckoutEnabled(), this.changeNumberOfDaysInteractor.getCurrentProduct().getModificationPricing());
    }

    public void updateDaysRemainingStickyBar() {
        int originalDaysRemaining = this.changeNumberOfDaysInteractor.isOriginalSelection() ? this.ticketModsUpgradesDataManager.getOriginalDaysRemaining() : this.ticketModsUpgradesDataManager.getCurrentDaysRemaining();
        this.daysRemaining = originalDaysRemaining;
        ((ChangeNumberOfDaysView) this.view).updateDaysRemainingStickyBar(originalDaysRemaining, !this.changeNumberOfDaysInteractor.isOriginalSelection());
    }

    private void updateCheckoutButton(boolean z, ProductPricing productPricing) {
        BigDecimal total = productPricing.getTotal();
        String checkoutButtonText = this.changeNumberOfDaysInteractor.getCheckoutButtonText();
        if (!this.changeNumberOfDaysInteractor.isOriginalSelection() && BigDecimal.ZERO.compareTo(total) == 0) {
            checkoutButtonText = this.changeNumberOfDaysInteractor.getSubmitButtonText();
        }
        ((ChangeNumberOfDaysView) this.view).updateCheckoutButton(z, checkoutButtonText);
    }

    public void init(ModsDataContainer modsDataContainer) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.pricingBeforeServiceUpdate = getCurrentPricing(modsDataContainer.getCurrentProduct());
        ChangeNumberOfDaysAnalyticsManager changeNumberOfDaysAnalyticsManager = new ChangeNumberOfDaysAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
        this.analyticsManager = changeNumberOfDaysAnalyticsManager;
        changeNumberOfDaysAnalyticsManager.setLinkCategory(((ChangeNumberOfDaysView) this.view).getLinkCategory());
        this.modsDataContainer = modsDataContainer;
        this.changeNumberOfDaysInteractor.init(modsDataContainer);
        fetchData(modsDataContainer);
        this.pricingModalValidated = false;
    }
}
