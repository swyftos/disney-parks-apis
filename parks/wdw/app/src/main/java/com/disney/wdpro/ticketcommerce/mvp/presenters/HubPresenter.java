package com.disney.wdpro.ticketcommerce.mvp.presenters;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UnifiedCheckoutSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutToggleUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.analytics.manager.HubAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.interactors.EligibleProductsInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.HubInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.mvp.views.HubView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.ButtonItem;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.HubModuleItem;
import com.disney.wdpro.ticketcommerce.ui.model.ImportantInformationSectionItem;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItemList;
import com.disney.wdpro.ticketcommerce.ui.model.PricingModalOrigin;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.google.common.base.y;
import com.google.common.collect.k1;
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
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
@Instrumented
public class HubPresenter extends TicketCommercePresenter<HubView> {
    private com.disney.wdpro.analytics.a abTestingHelper;
    private com.disney.wdpro.analytics.k analyticsHelper;
    private HubAnalyticsManager analyticsManager;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private com.disney.wdpro.commons.j commonsEnvironment;
    private CouchbaseResourceManager couchbaseResourceManager;
    private Calendar dateNow;
    private SimpleDateFormat datesMapFormatter;
    private final DisneyThemePark disneyThemePark;
    private GlobalResourceManager globalResourceManager;
    private HubInteractor hubInteractor;
    private boolean isTicketUpgradable;
    private ModificationsResourceProvider modificationsResourceProvider;
    private ModsDataContainer modsDataContainer;
    private List<PartyMemberItem> partyMemberItems;
    private ProductPricing pricingAfterServiceUpdate;
    private boolean pricingModalValidated;
    private RemoteConfiguration remoteConfiguration;
    private TicketCommerceConfiguration ticketCommerceConfiguration;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;
    private x time;
    private UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig;

    @Inject
    protected HubPresenter(Bus bus, ModificationsResourceProvider modificationsResourceProvider, TicketCommerceConfiguration ticketCommerceConfiguration, HubInteractor hubInteractor, com.disney.wdpro.analytics.k kVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UnifiedCheckoutSecretConfig unifiedCheckoutSecretConfig, com.disney.wdpro.analytics.a aVar2, x xVar, com.disney.wdpro.commons.j jVar, CouchbaseResourceManager couchbaseResourceManager, GlobalResourceManager globalResourceManager) {
        super(bus);
        this.pricingModalValidated = false;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.ticketCommerceConfiguration = ticketCommerceConfiguration;
        this.hubInteractor = hubInteractor;
        this.analyticsHelper = kVar;
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.unifiedCheckoutSecretConfig = unifiedCheckoutSecretConfig;
        this.abTestingHelper = aVar2;
        this.commonsEnvironment = jVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
        this.globalResourceManager = globalResourceManager;
        this.time = xVar;
        this.dateNow = CalendarUtils.getNowTrimedCalendar(xVar);
        this.datesMapFormatter = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    }

    private void addAnnualPassesModule() {
        HubModuleItem hubModuleItem = new HubModuleItem();
        hubModuleItem.setTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.ANNUAL_PASSES_TITLE, this.isTicketUpgradable));
        hubModuleItem.setCurrentSelection(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.ANNUAL_PASSES_DESCRIPTION, this.isTicketUpgradable));
        hubModuleItem.setOptionUnavailable(this.hubInteractor.getUnavailableText());
        Boolean bool = Boolean.TRUE;
        hubModuleItem.setOptionUnavailableVisible((bool.equals(this.remoteConfiguration.getAsType("enableAnnualPassportUpgrades", Boolean.class)) && this.modsDataContainer.getConfiguration().isAnnualPasses()) ? false : true);
        hubModuleItem.setEditButtonVisible(bool.equals(this.remoteConfiguration.getAsType("enableAnnualPassportUpgrades", Boolean.class)) && this.modsDataContainer.getConfiguration().isAnnualPasses());
        hubModuleItem.setEditButtonIcon(this.modificationsResourceProvider.getPencilEnabledIcon());
        hubModuleItem.setViewType(RecyclerViewConstants.HUB_ANNUAL_PASSES_ITEM);
        hubModuleItem.setHubModuleIcon(this.modificationsResourceProvider.getAnnualPassesHubIcon());
        ((HubView) this.view).addAnnualPassesModule(hubModuleItem);
    }

    private void addChangeParkModule() {
        String str;
        String str2;
        String str3;
        String str4;
        HubModuleItem hubModuleItem = new HubModuleItem();
        hubModuleItem.setTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.PARK_SELECTION_TITLE, this.isTicketUpgradable));
        hubModuleItem.setCurrentSelectionTitle(this.hubInteractor.getRequestedChangeCms());
        hubModuleItem.setPreviousSelectionTitle(this.hubInteractor.getOriginalTicketCms());
        hubModuleItem.setOptionUnavailable(this.hubInteractor.getUnavailableText());
        boolean zBooleanValue = ((Boolean) this.modsDataContainer.getConfiguration().isParkSelectionEnabled().c()).booleanValue();
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketsParkHours", String.class), false)) {
            List<Schedule> parkHours = this.ticketModsUpgradesDataManager.getParkHours(this.modsDataContainer.getCurrentProduct().getValidityStartDate(), this.modsDataContainer.getCurrentProduct().getFacilityId());
            List<Schedule> parkHours2 = this.ticketModsUpgradesDataManager.getParkHours(this.modsDataContainer.getOriginalProduct().getValidityStartDate(), this.modsDataContainer.getOriginalProduct().getFacilityId());
            long startDate = (parkHours == null || parkHours.isEmpty()) ? 0L : parkHours.get(0).getStartDate();
            long endDate = (parkHours == null || parkHours.isEmpty()) ? 0L : parkHours.get(0).getEndDate();
            long startDate2 = (parkHours2 == null || parkHours2.isEmpty()) ? 0L : parkHours2.get(0).getStartDate();
            long endDate2 = (parkHours2 == null || parkHours2.isEmpty()) ? 0L : parkHours2.get(0).getEndDate();
            if (startDate == 0 && endDate == 0) {
                str4 = "";
                str3 = str4;
            } else {
                str3 = "";
                str4 = DescriptionInteractorImpl.LINE_SEPARATOR + String.format("%1$s - %2$s", this.time.h(new Date(startDate), "h:mm a"), this.time.h(new Date(endDate), "h:mm a"));
            }
            if (startDate2 == 0 && endDate2 == 0) {
                str2 = str4;
                str = str3;
            } else {
                str2 = str4;
                str = DescriptionInteractorImpl.LINE_SEPARATOR + String.format("%1$s - %2$s", this.time.h(new Date(startDate2), "h:mm a"), this.time.h(new Date(endDate2), "h:mm a"));
            }
        } else {
            str = "";
            str2 = str;
        }
        hubModuleItem.setCurrentSelection(this.hubInteractor.getChangeParkCurrentSelection() + str2);
        if (this.hubInteractor.hasChangedParks()) {
            hubModuleItem.setPreviousSelection(this.hubInteractor.getChangeParkPreviousSelection() + str);
        }
        boolean z = !this.hubInteractor.hasOriginalProductFacilityId();
        hubModuleItem.setEditButtonVisible(zBooleanValue);
        hubModuleItem.setOptionUnavailableVisible(!zBooleanValue);
        hubModuleItem.setEditButtonIcon(this.modificationsResourceProvider.getPencilEnabledIcon());
        hubModuleItem.setViewType(RecyclerViewConstants.HUB_CHANGE_PARK_ITEM);
        hubModuleItem.setCurrentSelectionTitleVisible(z);
        hubModuleItem.setHubModuleIcon(this.modificationsResourceProvider.getChangeParkHubIcon());
        ((HubView) this.view).addChangeParkModule(hubModuleItem);
    }

    private void addCheckoutButton() {
        boolean z = (this.hubInteractor.isOriginalSelection() && this.hubInteractor.hasSameAddOnId()) ? false : true;
        String checkoutButtonText = this.hubInteractor.getCheckoutButtonText();
        ProductPricing modificationPricing = this.modsDataContainer.getCurrentProduct().getModificationPricing();
        if (this.isTicketUpgradable) {
            z = modificationPricing.getTotal().compareTo(BigDecimal.ZERO) > 0;
        }
        if (modificationPricing != null && BigDecimal.ZERO.compareTo(modificationPricing.getTotal()) == 0) {
            checkoutButtonText = this.hubInteractor.getSubmitButtonText();
        }
        ((HubView) this.view).addCheckoutButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_CHECKOUT, checkoutButtonText, z));
    }

    private void addDividingLine() {
        ((HubView) this.view).addDividingLine();
    }

    private void addDividingLineSubTotalModule() {
        ((HubView) this.view).addNoMarginDividingLine();
    }

    private void addImportantInformation() {
        ((HubView) this.view).addImportantInformation(new ImportantInformationSectionItem(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_ICON, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_TITLE, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_DESCRIPTION, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_BUTTON_TEXT, this.isTicketUpgradable), this.couchbaseResourceManager.getBlockoutConfigurationString(this.globalResourceManager.isCmeReservationAvailabilityCalendarEnabled() ? CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_BUTTON_URL : CouchbaseResourceConstants.BLOCKOUT_NOTIFICATION_URL, this.isTicketUpgradable), this.commonsEnvironment.getWebBaseUrl(), this.hubInteractor.getCurrentProduct().getSku(), this.datesMapFormatter.format(this.dateNow.getTime()), this.datesMapFormatter.format(CalendarUtils.getDefaultMaxCalendarDate(CalendarUtils.getNowTrimedCalendar(this.time)).getTime())));
    }

    private void addNumberOfDaysModule() {
        String hubNumberOfDaysModifiedText;
        int numberOfDaysModulePreviousSelection = this.hubInteractor.getNumberOfDaysModulePreviousSelection();
        int numberOfDaysModuleCurrentSelection = this.hubInteractor.getNumberOfDaysModuleCurrentSelection();
        HubModuleItem hubModuleItem = new HubModuleItem();
        String hubNumberOfDaysModifiedText2 = this.modificationsResourceProvider.getHubNumberOfDaysModifiedText(numberOfDaysModuleCurrentSelection);
        boolean z = false;
        if (((Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class)) && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false) && this.isTicketUpgradable) || this.ticketModsUpgradesDataManager.isTicketModifiable()) && this.modsDataContainer.getConfiguration().isNumDays()) {
            z = true;
        }
        if (numberOfDaysModulePreviousSelection != numberOfDaysModuleCurrentSelection) {
            hubModuleItem.setCurrentSelectionTitle(this.hubInteractor.getRequestedChangeCms());
            hubNumberOfDaysModifiedText2 = this.modificationsResourceProvider.getHubNumberOfDaysModifiedText(numberOfDaysModuleCurrentSelection);
            hubModuleItem.setPreviousSelectionTitle(this.hubInteractor.getOriginalTicketCms());
            hubNumberOfDaysModifiedText = this.modificationsResourceProvider.getHubNumberOfDaysModifiedText(numberOfDaysModulePreviousSelection);
        } else {
            hubNumberOfDaysModifiedText = null;
        }
        hubModuleItem.setTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.NUM_DAYS_TITLE, this.isTicketUpgradable));
        hubModuleItem.setCurrentSelection(hubNumberOfDaysModifiedText2);
        hubModuleItem.setPreviousSelection(hubNumberOfDaysModifiedText);
        hubModuleItem.setOptionUnavailable(this.hubInteractor.getUnavailableText());
        hubModuleItem.setOptionUnavailableVisible(!z);
        boolean zIsNumDaysEnabled = isNumDaysEnabled();
        hubModuleItem.setEditButtonVisible(z);
        hubModuleItem.setEditButtonEnabled(zIsNumDaysEnabled);
        hubModuleItem.setEditButtonIcon(this.modificationsResourceProvider.getPencilEnabledIcon());
        hubModuleItem.setViewType(RecyclerViewConstants.HUB_NUMBER_OF_DAYS_ITEM);
        hubModuleItem.setHubModuleIcon(this.modificationsResourceProvider.getChangeDaysHubIcon());
        ((HubView) this.view).addNumberOfDaysModule(hubModuleItem);
    }

    private void addTicketTypeModule() {
        boolean z = false;
        if (((Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class)) && this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false) && this.isTicketUpgradable) || this.ticketModsUpgradesDataManager.isTicketModifiable()) && this.modsDataContainer.getConfiguration().isTicketType()) {
            z = true;
        }
        HubModuleItem hubModuleItem = new HubModuleItem();
        hubModuleItem.setTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.TICKET_TYPE_TITLE, this.isTicketUpgradable));
        if (this.hubInteractor.hasChangedTicketType()) {
            hubModuleItem.setCurrentSelectionTitle(this.hubInteractor.getRequestedChangeCms());
            hubModuleItem.setPreviousSelectionTitle(this.hubInteractor.getOriginalTicketCms());
            hubModuleItem.setCurrentSelection(this.hubInteractor.getTicketTypeModuleCurrentSelection());
            hubModuleItem.setPreviousSelection(this.hubInteractor.getModsDataContainer().getOriginalProduct().getAddOn().getName());
        } else {
            hubModuleItem.setCurrentSelection(this.hubInteractor.getModsDataContainer().getOriginalProduct().getAddOn().getName());
        }
        hubModuleItem.setOptionUnavailable(this.hubInteractor.getUnavailableText());
        hubModuleItem.setEditButtonVisible(z);
        hubModuleItem.setOptionUnavailableVisible(true ^ z);
        hubModuleItem.setEditButtonIcon(this.modificationsResourceProvider.getPencilEnabledIcon());
        hubModuleItem.setViewType(RecyclerViewConstants.HUB_TICKET_TYPE_ITEM);
        hubModuleItem.setHubModuleIcon(this.modificationsResourceProvider.getChangeTicketTypeHubIcon());
        ((HubView) this.view).addTicketTypeModule(hubModuleItem);
    }

    private void addTotalModule() {
        TotalModuleItem totalModuleItem = new TotalModuleItem(this.hubInteractor.getTotalCurrentTicketSelection(), this.disneyThemePark.getLocale());
        totalModuleItem.setSubtotalTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.PRICING_SUM_SUBTOTAL, this.isTicketUpgradable));
        totalModuleItem.setTaxTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.PRICING_SUM_TAX, this.isTicketUpgradable));
        totalModuleItem.setTotalTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.COST_TO_CHANGE, this.isTicketUpgradable));
        totalModuleItem.setTotalCurrencyDescription(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.PRICING_SUM_USD, this.isTicketUpgradable));
        ((HubView) this.view).addTotalModule(totalModuleItem);
    }

    private void addUndoChangesButton() {
        ((HubView) this.view).addUndoChangesButton(new ButtonItem(RecyclerViewConstants.MODIFICATIONS_UNDO_CHANGES, this.hubInteractor.getUndoChangesButtonText(), (this.hubInteractor.isOriginalSelection() && this.hubInteractor.hasSameAddOnId()) ? false : true));
    }

    private void addValidTicketDatesModule() {
        String strBuildProductValidityDates;
        boolean z = false;
        String strBuildProductValidityDates2 = this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(this.hubInteractor.hasCurrentSelectionFlexibleDates(), this.hubInteractor.getValidTicketModuleCurrentStartDate(), this.hubInteractor.getValidTicketModuleCurrentEndDate(), this.hubInteractor.getNumberOfDaysModuleCurrentSelection(), 1, (this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct() == null || this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct().getAddOn() == null || this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct().getAddOn().getId() == null) ? false : this.ticketModsUpgradesDataManager.getCurrentSelectedEligibleProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
        if ((this.isTicketUpgradable || this.hubInteractor.getHubConfiguration().isValidDate()) && (this.hubInteractor.hasChangedValidityStartDate() || this.hubInteractor.hasChangedNumberOfDays() || this.hubInteractor.hasChangedToFlexTicket() || this.hubInteractor.hasChangedValidityEndDate())) {
            strBuildProductValidityDates = this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(this.hubInteractor.getModsDataContainer().getOriginalProduct().isFlex(), this.hubInteractor.getValidTicketModulePreviousStartDate(), this.hubInteractor.getValidTicketModulePreviousEndDate(), this.hubInteractor.getNumberOfDaysModulePreviousSelection(), 1, this.hubInteractor.getModsDataContainer().getOriginalProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
        } else {
            strBuildProductValidityDates = "";
        }
        if (this.ticketModsUpgradesDataManager.isTicketModifiable() && this.modsDataContainer.getConfiguration().isValidDate()) {
            z = true;
        }
        HubModuleItem hubModuleItem = new HubModuleItem();
        hubModuleItem.setTitle(this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.VALID_DATES_TITLE, this.isTicketUpgradable));
        hubModuleItem.setCurrentSelectionTitle(this.hubInteractor.getRequestedChangeCms());
        hubModuleItem.setPreviousSelectionTitle(this.hubInteractor.getOriginalTicketCms());
        hubModuleItem.setPreviousSelection(strBuildProductValidityDates);
        hubModuleItem.setCurrentSelection(strBuildProductValidityDates2);
        hubModuleItem.setOptionUnavailable(this.hubInteractor.getUnavailableText());
        hubModuleItem.setOptionUnavailableVisible(!z);
        hubModuleItem.setEditButtonVisible(z);
        hubModuleItem.setEditButtonIcon(this.modificationsResourceProvider.getPencilEnabledIcon());
        hubModuleItem.setViewType(RecyclerViewConstants.HUB_VALID_TICKET_DATES_ITEM);
        hubModuleItem.setHubModuleIcon(this.modificationsResourceProvider.getChangeDateHubIcon());
        ((HubView) this.view).addValidTicketDatesModule(hubModuleItem);
    }

    private void addWarningText() {
        if (y.b(this.hubInteractor.getDisclaimerText())) {
            return;
        }
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setTitle(this.hubInteractor.getDisclaimerText().replace(DescriptionInteractorImpl.LINE_SEPARATOR, "<br/>"));
        headerTitleAndDescriptionItem.setViewType(RecyclerViewConstants.HUB_WARNING_ITEM);
        ((HubView) this.view).addWarningText(headerTitleAndDescriptionItem);
    }

    private List<PricingPerSku> buildProductPricingPerSku() {
        if (this.hubInteractor.getCurrentProduct() == null || this.hubInteractor.getCurrentProduct().getModificationPricing() == null || this.hubInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap() == null) {
            return null;
        }
        ArrayList arrayListI = q1.i();
        PricingPerSku.Builder builder = new PricingPerSku.Builder();
        for (Map.Entry<String, PartySelectItem> entry : this.hubInteractor.getCurrentProduct().getModificationPricing().getPartySelectMap().entrySet()) {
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

    private void enableCheckoutAndUndoChangesButtons() {
        boolean z = true;
        boolean z2 = !this.hubInteractor.isOriginalSelection();
        if (!this.isTicketUpgradable) {
            z = z2;
        } else if (this.modsDataContainer.getCurrentProduct().getModificationPricing().getTotal().compareTo(BigDecimal.ZERO) <= 0) {
            z = false;
        }
        ((HubView) this.view).updateCheckoutButton(z);
        ((HubView) this.view).updateUndoChangesButton(z2);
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

    private String getTrackState(boolean z, boolean z2, boolean z3, boolean z4) {
        if (!z) {
            return TrackStates.HUB_STEM_UNABLE_TO_CHANGE;
        }
        if (z3) {
            return z2 ? TrackStates.HUB_STEM_UPGRADE : TrackStates.HUB_STEM;
        }
        return z4 ? TrackStates.HUB_STEM_PARK_SELECTED : TrackStates.HUB_STEM;
    }

    private void handleChangeParkModuleVisibility() {
        if (this.hubInteractor.hasSameEntitlementMap()) {
            resetCurrentProductPark();
        }
        if (!this.hubInteractor.shouldShowParkSelectionOption()) {
            ((HubView) this.view).removeChangeParkDividingLine();
            ((HubView) this.view).removeChangeParkModule();
        } else if (((HubView) this.view).getChangeParkModule() == null) {
            ((HubView) this.view).addChangeParkDividingLine();
            addChangeParkModule();
        }
    }

    private void handlePricingModal() {
        this.pricingAfterServiceUpdate = this.hubInteractor.getPricingAfterServiceUpdate();
        ProductPricing currentPricing = getCurrentPricing(this.modsDataContainer.getCurrentProduct());
        EligibleProduct currentProduct = this.hubInteractor.getCurrentProduct();
        BigDecimal total = currentProduct.getModificationPricing().getTotal();
        ProductPricing productPricing = this.pricingAfterServiceUpdate;
        if (productPricing == null || productPricing.getTotal().equals(total) || !this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer) || this.hubInteractor.isOriginalSelection()) {
            return;
        }
        currentProduct.setModificationPricing(this.pricingAfterServiceUpdate);
        this.hubInteractor.setCurrentProduct(currentProduct);
        this.ticketModsUpgradesDataManager.setPricingPerSku(buildProductPricingPerSku());
        this.hubInteractor.setShouldRefreshHub(true);
        ((HubView) this.view).navigateToPricingModal(new KPricingModalInfo.Builder().setProductName(currentProduct.getName()).setNumberOfDays(Integer.valueOf(currentProduct.getNumberOfDays())).setValidityStartDate(currentProduct.getValidityStartDate()).setValidityEndDate(currentProduct.getValidityEndDate()).setOldPricing(currentPricing).setNewPricing(currentProduct.getModificationPricing()).setNagivationLaunchedFrom(TicketCommerceConstants.LAUNCHED_FROM_HUB).setPartyMixList(this.modsDataContainer.getPartyMixList()).setOriginalProduct(this.modsDataContainer.getOriginalProduct()).setUpdatedProduct(this.modsDataContainer.getCurrentProduct()).setAffiliationMap(this.ticketModsUpgradesDataManager.getAffiliations()).setUserSwid(this.hubInteractor.getAuthenticationManager().getUserSwid()).setPricingModalOrigin(PricingModalOrigin.HUB).build());
    }

    private boolean isCheckoutAllowed() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.modsDataContainer.getCurrentProduct().getValidityStartDate());
        return this.modsDataContainer.getCurrentProduct().getProductInstanceId().contains(TicketCommerceConstants.MASK_2020) || calendar.get(1) != 2020;
    }

    private boolean isDateAvailableForPurchase() {
        ModsDataContainer modsDataContainer = this.modsDataContainer;
        if (modsDataContainer == null) {
            return true;
        }
        int numDaysBetween = CalendarUtils.getNumDaysBetween(this.modsDataContainer.getCurrentProduct().getValidityEndDate(), modsDataContainer.getCurrentProduct().getValidityStartDate());
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForModsBlockoutDates", String.class), false)) {
            return true;
        }
        boolean z = com.disney.wdpro.commons.utils.d.a(this.ticketModsUpgradesDataManager.getUnavailableDates()) || this.ticketModsUpgradesDataManager.getUnavailableDates().size() <= 0;
        int iIntValue = this.remoteConfiguration.getAsType("mobileTicketPartialBlockoutThreshold", Integer.class) != null ? ((Integer) this.remoteConfiguration.getAsType("mobileTicketPartialBlockoutThreshold", Integer.class)).intValue() : 0;
        if (!this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForPartialBlockoutAndroid", String.class), false) || iIntValue <= 0 || numDaysBetween <= 0) {
            return z;
        }
        int i = numDaysBetween + 1;
        return i - this.ticketModsUpgradesDataManager.getUnavailableDates().size() >= Math.max(i - iIntValue, this.modsDataContainer.getCurrentProduct().getNumberOfDays());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendUnifiedCheckoutABTestingRequest$0(String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
                    if (!map.containsKey(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT) || !((Boolean) map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT)).booleanValue()) {
                        ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForCommerceCheckout());
                        return;
                    } else {
                        ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
                        Objects.toString(map.get(TicketCommerceConstants.ENABLE_UNIFIED_CHECKOUT));
                        return;
                    }
                }
            } catch (JsonSyntaxException unused) {
                ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForCommerceCheckout());
                return;
            }
        }
        ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForCommerceCheckout());
    }

    private void resetCurrentProductPark() {
        String facilityId = this.modsDataContainer.getOriginalProduct().getFacilityId();
        String park = this.modsDataContainer.getOriginalProduct().getPark();
        this.modsDataContainer.getCurrentProduct().setFacilityId(facilityId);
        this.modsDataContainer.getCurrentProduct().setPark(park);
    }

    private void sendUnifiedCheckoutABTestingRequest() {
        this.abTestingHelper.a(TicketCommerceConstants.MOBILE_MDX_UNIFIED_CHECKOUT, "", new HashMap(), new com.disney.wdpro.analytics.a.a() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.k
            public final void processResponse(String str) {
                this.a.lambda$sendUnifiedCheckoutABTestingRequest$0(str);
            }
        });
    }

    private void showContent() {
        addWarningText();
        if (this.ticketModsUpgradesDataManager.isReservationRequired()) {
            addImportantInformation();
        } else if (!y.b(this.hubInteractor.getDisclaimerText())) {
            ((HubView) this.view).addDividingLine();
        }
        ArrayList arrayListI = q1.i();
        arrayListI.addAll(this.partyMemberItems);
        ((HubView) this.view).addChangeForPartyModule(new PartyMemberItemList(arrayListI, this.hubInteractor.getChangePartyTitle()));
        addDividingLine();
        if (this.ticketModsUpgradesDataManager.isTicketModifiable()) {
            addValidTicketDatesModule();
            addDividingLine();
        }
        addNumberOfDaysModule();
        addDividingLine();
        addTicketTypeModule();
        handleChangeParkModuleVisibility();
        if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForCombinedApAndTicketUpgrades", String.class), false) && (this.isTicketUpgradable || this.ticketModsUpgradesDataManager.isApUpgradable())) {
            addDividingLine();
            addAnnualPassesModule();
        }
        addDividingLineSubTotalModule();
        if (this.hubInteractor.isOriginalSelection()) {
            TicketModsUpgradesDataManager ticketModsUpgradesDataManager = this.ticketModsUpgradesDataManager;
            ticketModsUpgradesDataManager.setCurrentDaysRemaining(ticketModsUpgradesDataManager.getOriginalDaysRemaining());
        } else {
            addTotalModule();
        }
        addCheckoutButton();
        addUndoChangesButton();
        trackState(this.partyMemberItems.size(), this.modsDataContainer.getPartyMixList(), this.modsDataContainer);
        ((HubView) this.view).updateDaysRemainingStickyBar(!this.hubInteractor.isOriginalSelection());
        ((HubView) this.view).scrollToLastPosition();
        trackUserAlertAction();
    }

    private void trackUserAlertAction() {
        boolean z = this.isTicketUpgradable;
        if (z) {
            this.analyticsManager.trackUserAlertAction(z, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest(), this.ticketModsUpgradesDataManager.getDaysRemainingStickyBarText());
        }
    }

    public String getPencilDisabledIcon() {
        return this.modificationsResourceProvider.getPencilDisabledIcon();
    }

    public String getPencilEnabledIcon() {
        return this.modificationsResourceProvider.getPencilEnabledIcon();
    }

    public String getPrefix() {
        return this.modificationsResourceProvider.getHubPreviousProductPrefix();
    }

    public String getScreenTitle() {
        return this.hubInteractor.getScreenTitle();
    }

    public TicketCommerceConfiguration getTicketCommerceConfiguration() {
        return this.ticketCommerceConfiguration;
    }

    public void init(ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        this.modsDataContainer = modsDataContainer;
        this.hubInteractor.init(modsDataContainer, listOfEntitlementsResponse, str);
        this.analyticsManager = new HubAnalyticsManager(getTrackState(this.hubInteractor.canMakeChanges(), this.isTicketUpgradable, this.hubInteractor.isOriginalSelection(), modsDataContainer.isIotaFlowAfterParkSelection()), this.analyticsHelper);
        if (modsDataContainer.isIotaFlowAfterParkSelection()) {
            this.analyticsManager.setLinkCategory(AnalyticsContextData.CATEGORY_TKT_MOD_REVIEW);
        } else {
            this.analyticsManager.setLinkCategory(((HubView) this.view).getLinkCategory());
        }
        if (this.hubInteractor.shouldUndoChanges()) {
            onUndoChangesButtonClicked(true);
        } else if (modsDataContainer.getShouldRefreshHub()) {
            ((HubView) this.view).showLoader();
            this.hubInteractor.fetchHubConfiguration(Boolean.valueOf(this.ticketModsUpgradesDataManager.isPeachEnabled(modsDataContainer)));
        } else {
            showContent();
        }
        modsDataContainer.setShouldRefreshHub(false);
        modsDataContainer.setIotaFlowAfterParkSelection(false);
        this.pricingModalValidated = false;
    }

    public boolean isNumDaysEnabled() {
        return this.hubInteractor.getHubConfiguration().isNumDays();
    }

    public boolean isTicketTypeEnabled() {
        return this.hubInteractor.getHubConfiguration().isTicketType();
    }

    public void onAnnualPassesClicked(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, Fragment fragment) {
        if (isViewAttached()) {
            ((HubView) this.view).navigateToAnnualPasses(this.ticketCommerceConfiguration.getAPUpgradeNavigationEntry(listOfEntitlementsResponse, str, fragment));
        }
    }

    public void onChangeDatesClicked() {
        this.analyticsManager.trackActionValidTicketDates(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        ((HubView) this.view).navigateToChangeDates(this.modsDataContainer, this.hubInteractor.isIotaTicket());
    }

    public void onChangeParkClicked() {
        this.analyticsManager.trackActionChangePark(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        ((HubView) this.view).navigateToChangePark(this.modsDataContainer, null);
    }

    public void onChangeTicketTypeClicked() {
        this.analyticsManager.trackActionTicketType(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        ((HubView) this.view).navigateToEditTicketType(this.modsDataContainer);
    }

    public void onCheckoutButtonClicked() {
        this.analyticsManager.trackActionCheckout(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.getPricingPerSku(), this.ticketModsUpgradesDataManager.addChangeGuest());
        if (isCheckoutAllowed() && isDateAvailableForPurchase()) {
            if (!(this.isTicketUpgradable ? UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketUpgradesEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig) : UniversalCheckoutToggleUtils.isUnifiedCheckoutTicketModsEnabled(this.appVersionUtils, this.remoteConfiguration, this.unifiedCheckoutSecretConfig))) {
                ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForCommerceCheckout());
                return;
            } else if (this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForUnifiedCheckoutAdobeTarget", String.class), false)) {
                sendUnifiedCheckoutABTestingRequest();
                return;
            } else {
                ((HubView) this.view).navigateToCheckout(this.hubInteractor.createTicketOrderForUnifiedCheckout(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
                return;
            }
        }
        String strJoin = com.disney.wdpro.commons.utils.d.a(this.ticketModsUpgradesDataManager.getUnavailableDates()) ? new SimpleDateFormat(CalendarUtils.DATE_FORMAT).format(this.modsDataContainer.getCurrentProduct().getValidityStartDate()) : TextUtils.join(StringUtils.LABEL_SEPARATOR, this.ticketModsUpgradesDataManager.getUnavailableDates());
        String gamma2020ErrorTitle = this.modificationsResourceProvider.getGamma2020ErrorTitle();
        String gamma2020ErrorMessage = this.modificationsResourceProvider.getGamma2020ErrorMessage(strJoin, this.modsDataContainer.getCurrentProduct().getNumberOfDays());
        if (!y.b(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_HEADER, this.isTicketUpgradable))) {
            gamma2020ErrorTitle = this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_HEADER, this.isTicketUpgradable);
        }
        if (!y.b(this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_MESSAGE, this.isTicketUpgradable))) {
            gamma2020ErrorMessage = this.couchbaseResourceManager.getBlockoutConfigurationString(CouchbaseResourceConstants.BLOCKOUT_CALENDAR_DATES_NOT_AVAILABLE_MESSAGE, this.isTicketUpgradable).replace(TicketCommerceConstants.DATES_VARIABLE, strJoin).replace("[numDays]", String.valueOf(this.modsDataContainer.getCurrentProduct().getNumberOfDays()));
        }
        ((HubView) this.view).showErrorBannerWithCustomMessage(gamma2020ErrorTitle, gamma2020ErrorMessage);
    }

    @Subscribe
    public void onFetchDataResponse(EligibleProductsInteractor.EligibleProductResponseEvent eligibleProductResponseEvent) {
        ((HubView) this.view).hideLoader();
        if (eligibleProductResponseEvent.isSuccess() && ((List) eligibleProductResponseEvent.getPayload()).size() == 1) {
            this.hubInteractor.setCurrentProduct((EligibleProduct) k1.l((Iterable) eligibleProductResponseEvent.getPayload()));
            showContent();
        } else {
            showContent();
            ((HubView) this.view).showErrorBanner(eligibleProductResponseEvent.getThrowable());
        }
    }

    @Subscribe
    public void onFetchHubConfiguration(HubInteractor.HubConfigurationResponseEvent hubConfigurationResponseEvent) {
        ((HubView) this.view).hideLoader();
        showContent();
        if (this.pricingModalValidated) {
            return;
        }
        handlePricingModal();
        this.pricingModalValidated = true;
    }

    public void onNumberOfDaysClicked() {
        this.analyticsManager.trackActionNumberOfDays(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
        ((HubView) this.view).navigateToChangeNumberOfDays(this.modsDataContainer);
    }

    public void onUndoChangesButtonClicked(boolean z) {
        this.ticketModsUpgradesDataManager.setUnavailableDates(null);
        this.ticketModsUpgradesDataManager.setPricingPerSku(null);
        if (z) {
            this.analyticsManager.trackActionUndoChanges(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
            trackUserAlertAction();
        }
        this.hubInteractor.undoChanges();
        enableCheckoutAndUndoChangesButtons();
        TicketModsUpgradesDataManager ticketModsUpgradesDataManager = this.ticketModsUpgradesDataManager;
        ticketModsUpgradesDataManager.setCurrentDaysRemaining(ticketModsUpgradesDataManager.getOriginalDaysRemaining());
        ((HubView) this.view).updateDaysRemainingStickyBar(!this.hubInteractor.isOriginalSelection());
        handleChangeParkModuleVisibility();
        ((HubView) this.view).showLoader();
        this.hubInteractor.fetchHubConfiguration(Boolean.valueOf(this.ticketModsUpgradesDataManager.isPeachEnabled(this.modsDataContainer)));
    }

    public void setPartyMembers(List<PartyMemberItem> list) {
        this.partyMemberItems = list;
    }

    public void trackState(int i, List<AgeGroupCount> list, ModsDataContainer modsDataContainer) {
        this.analyticsManager.trackState(this.isTicketUpgradable, i, this.ticketModsUpgradesDataManager.getOriginalDaysRemaining(), list, modsDataContainer.getOriginalProduct(), modsDataContainer.getCurrentProduct(), modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.getPricingPerSku(), this.ticketModsUpgradesDataManager.addChangeGuest(), this.ticketModsUpgradesDataManager.isTicketExpired(), modsDataContainer.isIotaFlowAfterParkSelection());
    }

    public void trackViewCalendarAction(String str, String str2) {
        this.analyticsManager.trackViewCalendarAction(str, str2);
    }
}
