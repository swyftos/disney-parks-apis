package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.manager.ChangeParkAnalyticsManager;
import com.disney.wdpro.ticketcommerce.mvp.interactors.ChangeParkInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.ChangeParkView;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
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
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ChangeParkPresenter extends TicketCommercePresenter<ChangeParkView> {
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private final ChangeParkAnalyticsManager changeParkAnalyticsManager;
    private ChangeParkInteractor changeParkInteractor;
    private TnPClientServicesNewRelicCrashHelper crashHelper;
    private EligibleProduct currentProduct;
    private final DisneyThemePark disneyThemePark;
    private final SimpleDateFormat displayDateFormat;
    private List<EligibleProduct> eligibleProducts;
    boolean hasStopSaleProduct;
    private boolean isTicketUpgradable;
    private final ModificationsResourceProvider modificationsResourceProvider;
    private ModsDataContainer modsDataContainer;
    private EligibleProduct originalProduct;
    private ParkHoursScheduleRepository parkHoursScheduleRepository;
    private List<ParkItem> parksList;
    private List<PricePerCountItem> pricePerCountItemList;
    private ProductPricing pricingBeforeServiceUpdate;
    private boolean pricingModalValidated;
    private RemoteConfiguration remoteConfiguration;
    boolean shouldShowFromPricing;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private x time;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;
    private String validityStartDate;

    @Inject
    protected ChangeParkPresenter(Bus bus, ChangeParkInteractor changeParkInteractor, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceResourceProvider ticketCommerceResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.k kVar, ParkHoursScheduleRepository parkHoursScheduleRepository, x xVar) {
        super(bus);
        this.pricePerCountItemList = q1.i();
        this.hasStopSaleProduct = false;
        this.shouldShowFromPricing = false;
        this.pricingModalValidated = false;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.changeParkInteractor = changeParkInteractor;
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.displayDateFormat = new SimpleDateFormat("EEE, MMM d, yyyy");
        this.changeParkAnalyticsManager = new ChangeParkAnalyticsManager(kVar);
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.parkHoursScheduleRepository = parkHoursScheduleRepository;
        this.time = xVar;
    }

    private void addChangeParkDescription() {
        ((ChangeParkView) this.view).addChangeParkDescription(new TextItem(this.hasStopSaleProduct ? this.changeParkInteractor.getStopSaleExplanation() : this.changeParkInteractor.getExplanation(), RecyclerViewConstants.MODS_CHANGE_PARK_DESCRIPTION_ITEM));
    }

    private void addChangeParkItem(ChangeParkItem changeParkItem) {
        ((ChangeParkView) this.view).addChangeParkItem(changeParkItem);
    }

    private void addCheckoutButton(boolean z) {
        String checkoutButtonText = this.changeParkInteractor.getCheckoutButtonText();
        if (!this.changeParkInteractor.hasCurrentProductFacilityId()) {
            checkoutButtonText = this.changeParkInteractor.getSubmitButtonText();
        }
        ((ChangeParkView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, checkoutButtonText, z));
    }

    private void addDividingLine() {
        ((ChangeParkView) this.view).addDividingLine();
    }

    private void addMakeMoreChangesButton(boolean z) {
        String makeMoreChangesButtonText = this.changeParkInteractor.getMakeMoreChangesButtonText();
        if (!this.changeParkInteractor.hasCurrentProductFacilityId()) {
            makeMoreChangesButtonText = this.changeParkInteractor.getCancelButtonText();
        }
        ((ChangeParkView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, makeMoreChangesButtonText, z));
    }

    private void addPrice() {
        TotalModuleItem totalModuleItem;
        ProductPricing pricing = this.changeParkInteractor.getPricing();
        if (this.modsDataContainer.getCurrentProduct().getFacilityId() == null) {
            this.shouldShowFromPricing = true;
        }
        if (pricing != null) {
            totalModuleItem = new TotalModuleItem(pricing, this.disneyThemePark.getLocale());
        } else {
            totalModuleItem = this.changeParkInteractor.getCurrentProduct().getModificationPricing() != null ? new TotalModuleItem(this.changeParkInteractor.getCurrentProduct().getModificationPricing(), this.disneyThemePark.getLocale()) : null;
        }
        if (totalModuleItem != null) {
            totalModuleItem.setSubtotalTitle(this.changeParkInteractor.getPricingSumSubtotal());
            totalModuleItem.setTaxTitle(this.changeParkInteractor.getPricingSumTax());
            totalModuleItem.setTotalTitle(this.changeParkInteractor.getCostToChange());
            totalModuleItem.setTotalCurrencyDescription(this.changeParkInteractor.getPricingSumUSD());
            totalModuleItem.setEnableFromPricing(this.shouldShowFromPricing);
            totalModuleItem.setFromPricingText(this.changeParkInteractor.getCostToChangeFromPricingText());
            ((ChangeParkView) this.view).addPrice(totalModuleItem);
        }
    }

    private void addSelectedTicketAndDividingLines() {
        addDividingLine();
        ((ChangeParkView) this.view).addSelectedTicketNameAndValidDate(updateSelectedTicketNameAndValidDate());
        addSelectedTicketPricePerCount();
        addDividingLine();
    }

    private void addSelectedTicketPricePerCount() {
        ((ChangeParkView) this.view).addSelectedTicketPricePerCount(buildPricePerCountItems(this.changeParkInteractor.getPartyMixList()));
    }

    private void addViewsBelowParksList() {
        if (this.changeParkInteractor.hasCurrentProductFacilityId()) {
            updateViewsBelowParksList();
        } else if (((ChangeParkView) this.view).getSelectedTicketNameAndValidDateItem() == null) {
            addSelectedTicketAndDividingLines();
            addPrice();
        } else {
            updateSelectedTicketNameAndValidDate();
            updatePrice();
        }
    }

    private List<EligibleProduct> buildEligibleProductList(List<EligibleProduct> list) {
        Iterator<EligibleProduct> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isSameFacilityId(this.originalProduct)) {
                return list;
            }
        }
        ArrayList arrayListI = q1.i();
        EligibleProduct eligibleProduct = new EligibleProduct();
        eligibleProduct.setFacilityId(this.originalProduct.getFacilityId());
        eligibleProduct.setModificationPricing(this.originalProduct.getModificationPricing());
        eligibleProduct.setName(this.originalProduct.getName());
        eligibleProduct.setAffiliationKey(this.originalProduct.getAffiliationKey());
        eligibleProduct.setFlex(this.originalProduct.isFlex());
        eligibleProduct.setMaxPass(this.originalProduct.isMaxPass());
        eligibleProduct.setNumberOfDays(this.originalProduct.getNumberOfDays());
        eligibleProduct.setProductInstanceId(this.originalProduct.getProductInstanceId());
        eligibleProduct.setEntitlementMap(this.originalProduct.getEntitlementMap());
        eligibleProduct.setValidityStartDate(this.originalProduct.getValidityStartDate());
        eligibleProduct.setValidityEndDate(this.originalProduct.getValidityEndDate());
        eligibleProduct.setAddOn(this.originalProduct.getAddOn());
        arrayListI.add(eligibleProduct);
        arrayListI.addAll(list);
        return arrayListI;
    }

    private List<ParkItem> buildParkItemsList(List<ThemeParkInformation> list) {
        boolean zBooleanValue;
        ArrayList arrayListI = q1.i();
        boolean z = true;
        for (ThemeParkInformation themeParkInformation : list) {
            String facilityId = themeParkInformation.getFacilityId();
            EligibleProduct eligibleProductByFacilityId = getEligibleProductByFacilityId(facilityId);
            if (eligibleProductByFacilityId == null) {
                this.hasStopSaleProduct = true;
                zBooleanValue = true;
            } else if (eligibleProductByFacilityId.equals(this.modsDataContainer.getOriginalProduct())) {
                zBooleanValue = false;
            } else {
                if (eligibleProductByFacilityId.isStopSale().d()) {
                    zBooleanValue = ((Boolean) eligibleProductByFacilityId.isStopSale().c()).booleanValue();
                    if (((Boolean) eligibleProductByFacilityId.isStopSale().c()).booleanValue()) {
                        this.hasStopSaleProduct = true;
                    }
                } else {
                    zBooleanValue = false;
                }
                z = z && eligibleProductByFacilityId.isStopSale().d() && ((Boolean) eligibleProductByFacilityId.isStopSale().c()).booleanValue();
            }
            str = "";
            String cmsFormattedPrice = !zBooleanValue ? getCmsFormattedPrice(eligibleProductByFacilityId) : "";
            if (themeParkInformation.getImageURLs() != null) {
                for (String str : themeParkInformation.getImageURLs().values()) {
                }
            }
            String str2 = str;
            List<Schedule> parkHours = this.ticketModsUpgradesDataManager.getParkHours(this.currentProduct.getValidityStartDate(), themeParkInformation.getFacilityId());
            long endDate = 0;
            long startDate = (parkHours == null || parkHours.isEmpty()) ? 0L : parkHours.get(0).getStartDate();
            if (parkHours != null && !parkHours.isEmpty()) {
                endDate = parkHours.get(0).getEndDate();
            }
            ParkItem parkItem = new ParkItem(RecyclerViewConstants.PARK_ITEM, themeParkInformation.getName(), str2, themeParkInformation.getFacilityId(), cmsFormattedPrice, startDate, endDate, Integer.parseInt(themeParkInformation.sortOrder()), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketsParkHours", String.class), false));
            if (facilityId.equals(this.currentProduct.getFacilityId())) {
                parkItem.setSelected(true);
                this.changeParkInteractor.updateCurrentEligibleProduct(parkItem.getFacilityId());
            }
            parkItem.setUnavailableText(this.changeParkInteractor.getUnavailable());
            parkItem.setEligible(!zBooleanValue);
            arrayListI.add(parkItem);
        }
        this.changeParkInteractor.setShouldRefreshHub(z);
        Collections.sort(arrayListI);
        return arrayListI;
    }

    private List<PricePerCountItem> buildPricePerCountItems(List<AgeGroupCount> list) {
        this.pricePerCountItemList.clear();
        if (!com.disney.wdpro.commons.utils.d.a(list)) {
            for (AgeGroupCount ageGroupCount : list) {
                String pricingSumChildQty = ageGroupCount.getAgeGroup() == AgeGroup.CHILD ? this.changeParkInteractor.getPricingSumChildQty() : this.changeParkInteractor.getPricingSumAdultQty();
                String strReplace = pricingSumChildQty.replace(TicketCommerceConstants.QUANTITY_VARIABLE, String.valueOf(ageGroupCount.getCount()));
                PricePerCountItem pricePerCountItem = new PricePerCountItem();
                pricePerCountItem.setDisplayPrice(false);
                pricePerCountItem.setCount(ageGroupCount.getCount());
                pricePerCountItem.setAgeGroup(ageGroupCount.getAgeGroup());
                pricePerCountItem.setAgeGroupText(pricingSumChildQty);
                pricePerCountItem.setPricePerCount(strReplace);
                this.pricePerCountItemList.add(pricePerCountItem);
            }
        }
        return this.pricePerCountItemList;
    }

    private List<PricingPerSku> buildProductPricingPerSku() {
        if (this.changeParkInteractor.getCurrentProduct() == null || this.changeParkInteractor.getCurrentProduct().getModificationPricing() == null || this.changeParkInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap() == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        for (Map.Entry<String, PartySelectItem> entry : this.changeParkInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap().entrySet()) {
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

    private String getCmsFormattedPrice(EligibleProduct eligibleProduct) {
        if (eligibleProduct != null) {
            BigDecimal subtotal = eligibleProduct.getModificationPricing().getSubtotal();
            String costPerTicket = this.changeParkInteractor.getCostPerTicket();
            String noCostPerTicket = this.changeParkInteractor.getNoCostPerTicket();
            if (BigDecimal.ZERO.compareTo(subtotal) == 0) {
                return noCostPerTicket != null ? noCostPerTicket : "";
            }
            if (costPerTicket != null) {
                return costPerTicket.replace(TicketCommerceConstants.COST_VARIABLE, subtotal.toString());
            }
        }
        return "";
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

    private EligibleProduct getEligibleProductByFacilityId(final String str) {
        return this.eligibleProducts.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return str.equals(((EligibleProduct) obj).getFacilityId());
            }
        }).findAny().orElse(null);
    }

    private String getTicketValidDateDescription() {
        try {
            EligibleProduct currentProduct = this.changeParkInteractor.getCurrentProduct();
            String str = this.validityStartDate;
            if (str == null) {
                str = this.displayDateFormat.format(currentProduct.getValidityStartDate());
            }
            return this.changeParkInteractor.getPricingSumDetails1Day().replace(TicketCommerceConstants.DATE_VARIABLE, str);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private void handlePricingModal() {
        EligibleProduct currentProduct = this.changeParkInteractor.getCurrentProduct();
        BigDecimal total = currentProduct.getModificationPricing().getTotal();
        KPricingModalInfo kPricingModalInfoBuild = new KPricingModalInfo.Builder().setProductName(currentProduct.getName()).setNumberOfDays(Integer.valueOf(currentProduct.getNumberOfDays())).setValidityStartDate(currentProduct.getValidityStartDate()).setValidityEndDate(currentProduct.getValidityEndDate()).setOldPricing(this.pricingBeforeServiceUpdate).setNewPricing(currentProduct.getModificationPricing()).setNagivationLaunchedFrom(TicketCommerceConstants.LAUNCHED_FROM_SPOKE).setPartyMixList(this.modsDataContainer.getPartyMixList()).setOriginalProduct(this.modsDataContainer.getOriginalProduct()).setUpdatedProduct(this.modsDataContainer.getCurrentProduct()).setAffiliationMap(this.ticketModsUpgradesDataManager.getAffiliations()).setUserSwid(this.changeParkInteractor.getAuthenticationManager().getUserSwid()).setPricingModalOrigin(PricingModalOrigin.CHANGE_PARK).build();
        if (this.pricingBeforeServiceUpdate.getTotal().compareTo(total) == 0 || !this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer) || this.changeParkInteractor.isOriginalSelection() || kPricingModalInfoBuild.getPricingModalOrigin() == null) {
            return;
        }
        setPricingAndCurrentProduct();
        ((ChangeParkView) this.view).navigateToPricingModal(kPricingModalInfoBuild);
    }

    private void handleUIForError() {
        ((ChangeParkView) this.view).hideLoader();
        ((ChangeParkView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, this.changeParkInteractor.getCheckoutButtonText(), false));
        ((ChangeParkView) this.view).addMakeMoreChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_MAKE_MORE_CHANGES, this.changeParkInteractor.getMakeMoreChangesButtonText(), false));
    }

    private void removeLastDividingLine() {
        ((ChangeParkView) this.view).removeLastDividingLine();
    }

    private void removeViewsBelowParksList() {
        removeLastDividingLine();
        ((ChangeParkView) this.view).removeSelectedTicketNameAndValidDate();
        removeLastDividingLine();
        ((ChangeParkView) this.view).removeSelectedTicketPricePerCount();
        ((ChangeParkView) this.view).removePrice();
    }

    private void setPricingAndCurrentProduct() {
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.changeParkInteractor.setCurrentProduct();
    }

    private void showContent() {
        List<ParkItem> listBuildParkItemsList = buildParkItemsList(this.modsDataContainer.getParksList());
        this.parksList = listBuildParkItemsList;
        ChangeParkItem changeParkItem = new ChangeParkItem(listBuildParkItemsList);
        addChangeParkDescription();
        addChangeParkItem(changeParkItem);
        boolean z = (this.changeParkInteractor.isOriginalSelection() || this.changeParkInteractor.isIotaTicket()) ? false : true;
        boolean zIsMakeMoreChangesButtonEnabled = this.changeParkInteractor.isMakeMoreChangesButtonEnabled();
        addCheckoutButton(z);
        addMakeMoreChangesButton(zIsMakeMoreChangesButtonEnabled);
        if (this.changeParkInteractor.isOriginalSelection()) {
            return;
        }
        addViewsBelowParksList();
    }

    private void updateButtons(boolean z, boolean z2) {
        updateCheckoutButton(z);
        ((ChangeParkView) this.view).updateMakeMoreChangesButton(z2);
    }

    private void updatePrice() {
        TotalModuleItem totalModuleItem = ((ChangeParkView) this.view).getTotalModuleItem();
        ProductPricing pricing = this.changeParkInteractor.getPricing();
        if (totalModuleItem != null) {
            totalModuleItem.setEnableFromPricing(this.shouldShowFromPricing);
            if (pricing != null) {
                totalModuleItem.update(pricing, this.disneyThemePark.getLocale());
                ((ChangeParkView) this.view).updatePrice(totalModuleItem);
            } else if (this.changeParkInteractor.getCurrentProduct().getModificationPricing() != null) {
                totalModuleItem.update(this.changeParkInteractor.getCurrentProduct().getModificationPricing(), this.disneyThemePark.getLocale());
                ((ChangeParkView) this.view).updatePrice(totalModuleItem);
            }
        }
    }

    private HeaderTitleAndDescriptionItem updateSelectedTicketNameAndValidDate() {
        HeaderTitleAndDescriptionItem selectedTicketNameAndValidDateItem = ((ChangeParkView) this.view).getSelectedTicketNameAndValidDateItem();
        if (selectedTicketNameAndValidDateItem == null) {
            selectedTicketNameAndValidDateItem = new HeaderTitleAndDescriptionItem();
        }
        selectedTicketNameAndValidDateItem.setViewType(RecyclerViewConstants.SELECTED_TICKET_NAME_AND_VALID_DATE);
        selectedTicketNameAndValidDateItem.setTitle(this.changeParkInteractor.getCurrentProduct().getName());
        selectedTicketNameAndValidDateItem.setDescription(getTicketValidDateDescription());
        ((ChangeParkView) this.view).updateSelectedTicketNameAndDescription();
        return selectedTicketNameAndValidDateItem;
    }

    private void updateViewsBelowParksList() {
        boolean zIsOriginalSelection = this.changeParkInteractor.isOriginalSelection();
        if (zIsOriginalSelection) {
            if (((ChangeParkView) this.view).getSelectedTicketNameAndValidDateItem() != null) {
                removeViewsBelowParksList();
            }
        } else if (((ChangeParkView) this.view).getSelectedTicketNameAndValidDateItem() == null) {
            addSelectedTicketAndDividingLines();
            addPrice();
        } else {
            updateSelectedTicketNameAndValidDate();
            updatePrice();
        }
        updateButtons(!zIsOriginalSelection, this.changeParkInteractor.isMakeMoreChangesButtonEnabled());
    }

    public void fetchData() {
        if (this.eligibleProducts == null) {
            ((ChangeParkView) this.view).showLoader();
            Date validityStartDate = this.currentProduct.getValidityStartDate();
            try {
                String str = this.validityStartDate;
                validityStartDate = str != null ? this.displayDateFormat.parse(str) : this.currentProduct.getValidityStartDate();
            } catch (ParseException e) {
                e.printStackTrace();
            }
            this.changeParkInteractor.fetchData(validityStartDate, this.currentProduct.getEntitlementMap(), this.isTicketUpgradable, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForOrionAndroid", String.class), false));
        }
    }

    public String getScreenTitle() {
        return !this.changeParkInteractor.hasCurrentProductFacilityId() ? this.changeParkInteractor.getSelectYourParkTitle() : this.changeParkInteractor.getTitle();
    }

    public void init(ModsDataContainer modsDataContainer) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.pricingBeforeServiceUpdate = getCurrentPricing(modsDataContainer.getCurrentProduct());
        if (this.eligibleProducts == null) {
            this.modsDataContainer = modsDataContainer;
            this.changeParkInteractor.init(modsDataContainer);
            this.originalProduct = modsDataContainer.getOriginalProduct();
            this.currentProduct = modsDataContainer.getCurrentProduct();
            fetchData();
            this.pricePerCountItemList = buildPricePerCountItems(modsDataContainer.getPartyMixList());
        }
        this.changeParkAnalyticsManager.setLinkCategory(((ChangeParkView) this.view).getLinkCategory());
        this.pricingModalValidated = false;
    }

    public void onCheckoutButtonSelected() {
        boolean zIsIotaTicket = this.changeParkInteractor.isIotaTicket();
        if (zIsIotaTicket) {
            setPricingAndCurrentProduct();
            this.changeParkInteractor.setModifiedIotaProduct();
            this.modsDataContainer.setIotaFlowAfterParkSelection(true);
            this.modsDataContainer.setShouldRefreshHub(true);
            ((ChangeParkView) this.view).navigateBackToHubFromParkFlow();
        } else {
            this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
            ((ChangeParkView) this.view).navigateToCheckout(this.changeParkInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
        }
        this.changeParkAnalyticsManager.trackActionCheckout(this.isTicketUpgradable, this.originalProduct, this.changeParkInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), zIsIotaTicket);
    }

    @Subscribe
    public void onFetchDataResponse(EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent) {
        ((ChangeParkView) this.view).hideLoader();
        if (eligibleProductResponseEvent.isSuccess()) {
            List<EligibleProduct> listBuildEligibleProductList = buildEligibleProductList((List) eligibleProductResponseEvent.getPayload());
            this.eligibleProducts = listBuildEligibleProductList;
            this.changeParkInteractor.setEligibleProducts(listBuildEligibleProductList);
            showContent();
            this.changeParkAnalyticsManager.trackState(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.parksList, this.ticketModsUpgradesDataManager.addChangeGuest(), this.hasStopSaleProduct);
        } else {
            handleUIForError();
            ((ChangeParkView) this.view).showErrorBanner(eligibleProductResponseEvent.getThrowable());
        }
        if (this.pricingModalValidated) {
            return;
        }
        handlePricingModal();
        this.pricingModalValidated = true;
    }

    public void onMakeMoreChangesButtonSelected() {
        boolean zIsIotaTicket = this.changeParkInteractor.isIotaTicket();
        if (zIsIotaTicket) {
            ((ChangeParkView) this.view).navigateBackToHubFromParkFlow();
        } else {
            setPricingAndCurrentProduct();
            this.changeParkInteractor.setShouldRefreshHub(true);
            ((ChangeParkView) this.view).navigateBack();
        }
        if (this.changeParkInteractor.getModifiedIotaProduct() != null) {
            this.changeParkInteractor.setModifiedIotaProduct();
        }
        this.changeParkAnalyticsManager.trackMoreChangesAction(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.changeParkInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), zIsIotaTicket);
    }

    public void onParkSelected(ParkItem parkItem) {
        this.shouldShowFromPricing = false;
        this.changeParkInteractor.updateCurrentEligibleProduct(parkItem.getFacilityId());
        updateViewsBelowParksList();
        this.changeParkAnalyticsManager.trackParkSelection(parkItem.getPark(), this.isTicketUpgradable, this.originalProduct, this.changeParkInteractor.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.parksList, this.ticketModsUpgradesDataManager.addChangeGuest(), this.modsDataContainer.getCurrentProduct().getNumberOfDays());
    }

    public void setValidityStartDate(String str) {
        this.validityStartDate = str;
    }

    public void updateCheckoutButton() {
        updateCheckoutButton(!this.changeParkInteractor.isOriginalSelection());
    }

    private void updateCheckoutButton(boolean z) {
        BigDecimal total = this.changeParkInteractor.getPricing().getTotal();
        String checkoutButtonText = this.changeParkInteractor.getCheckoutButtonText();
        if (!this.changeParkInteractor.hasCurrentProductFacilityId()) {
            checkoutButtonText = this.changeParkInteractor.getSubmitButtonText();
        } else if (BigDecimal.ZERO.compareTo(total) == 0 && !this.changeParkInteractor.isOriginalSelection()) {
            checkoutButtonText = this.changeParkInteractor.getSubmitButtonText();
        }
        ((ChangeParkView) this.view).updateCheckoutButton(z, checkoutButtonText);
    }
}
