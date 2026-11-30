package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.analytics.manager.PartySelectAnalyticsManager;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.views.PartySelectView;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleAndDescriptionItem;
import com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketcommerce.util.TicketModsUpgradesStringFormatterHelper;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectPresenter extends TicketCommercePresenter<PartySelectView> {
    private static final String COUNT_KEY = "[count]";
    private static final int FIRST_ITEM_SELECTED = 0;
    private static final String MAX_KEY = "[max]";
    private static final int MAX_PARTY_SIZE = 8;
    private static final int ZERO_PARTY_SIZE = 0;
    private com.disney.wdpro.analytics.k analyticsHelper;
    private PartySelectAnalyticsManager analyticsManager;
    private com.disney.wdpro.commons.utils.a appVersionUtils;
    private CouchbaseResourceManager couchbaseResourceManager;
    private TnPClientServicesNewRelicCrashHelper crashHelper;
    private String defaultSelectedEntitlement;
    private boolean isEventSuccess;
    private boolean isTicketUpgradable;
    private ModificationsResourceProvider modificationsResourceProvider;
    private GroupingResponse.ModsCMSContent modsCMSContent;
    private ModsDataContainer modsDataContainer;
    private PartySelectInteractor partySelectInteractor;
    private RemoteConfiguration remoteConfiguration;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;
    private TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper;
    private com.disney.wdpro.commons.h ticketSalesAvailability;
    private x time;

    @Inject
    protected PartySelectPresenter(Bus bus, PartySelectInteractor partySelectInteractor, ModificationsResourceProvider modificationsResourceProvider, x xVar, com.disney.wdpro.analytics.k kVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, TicketModsUpgradesStringFormatterHelper ticketModsUpgradesStringFormatterHelper, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, com.disney.wdpro.commons.h hVar, CouchbaseResourceManager couchbaseResourceManager) {
        super(bus);
        this.isEventSuccess = false;
        this.partySelectInteractor = partySelectInteractor;
        this.modificationsResourceProvider = modificationsResourceProvider;
        this.time = xVar;
        this.analyticsHelper = kVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.ticketModsUpgradesStringFormatterHelper = ticketModsUpgradesStringFormatterHelper;
        this.crashHelper = tnPClientServicesNewRelicCrashHelper;
        this.ticketSalesAvailability = hVar;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private String getTicketValidDateDescription() throws Exception {
        EntitlementData selectedEntitlementData = this.partySelectInteractor.getSelectedEntitlementData();
        try {
            return this.ticketModsUpgradesStringFormatterHelper.buildProductValidityDates(this.partySelectInteractor.isFlex(), CalendarUtils.formatDate((String) selectedEntitlementData.getValidStartDate().c(), this.time), CalendarUtils.formatDate((String) selectedEntitlementData.getValidEndDate().c(), this.time), Integer.parseInt(this.partySelectInteractor.getNumberOfDays()), 0, this.modsDataContainer.getCurrentProduct() != null && this.modsDataContainer.getCurrentProduct().getAddOn().getId().contains(TicketCommerceConstants.PARK_HOPPER_PLUS));
        } catch (IllegalStateException e) {
            e.getMessage();
            throw e;
        } catch (ParseException e2) {
            throw e2;
        }
    }

    private boolean isDefaultEntitlementInGuestList(List<SelectableGuestItem> list) {
        return list.stream().filter(new Predicate() { // from class: com.disney.wdpro.ticketcommerce.mvp.presenters.r
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.lambda$isDefaultEntitlementInGuestList$0((SelectableGuestItem) obj);
            }
        }).findAny().orElse(null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$isDefaultEntitlementInGuestList$0(SelectableGuestItem selectableGuestItem) {
        return selectableGuestItem.getEntitlementId().equals(this.defaultSelectedEntitlement);
    }

    private void setPartySelectTicketNameAndValidDate(String str, String str2) {
        HeaderTitleAndDescriptionItem headerTitleAndDescriptionItem = new HeaderTitleAndDescriptionItem();
        headerTitleAndDescriptionItem.setTitle(str);
        headerTitleAndDescriptionItem.setDescription(str2);
        ((PartySelectView) this.view).setPartySelectTicketNameAndValidDate(headerTitleAndDescriptionItem);
    }

    private void setSelectedEntitlement(PartySelectInteractor.PartySelectData partySelectData) {
        if (partySelectData != null) {
            if (isDefaultEntitlementInGuestList(partySelectData.getSelectedGuestItems())) {
                this.partySelectInteractor.setSelectedEntitlement(this.defaultSelectedEntitlement);
                this.ticketModsUpgradesDataManager.setSelectedEntitlement(this.defaultSelectedEntitlement);
            } else if (partySelectData.getSelectedGuestItems().size() > 0) {
                String entitlementId = partySelectData.getSelectedGuestItems().get(0).getEntitlementId();
                this.partySelectInteractor.setSelectedEntitlement(entitlementId);
                this.ticketModsUpgradesDataManager.setSelectedEntitlement(entitlementId);
            }
        }
    }

    private void trackState() {
        PartySelectAnalyticsManager partySelectAnalyticsManager = this.analyticsManager;
        boolean z = this.isTicketUpgradable;
        ModsDataContainer modsDataContainer = this.modsDataContainer;
        EligibleProduct originalProduct = modsDataContainer != null ? modsDataContainer.getOriginalProduct() : null;
        ModsDataContainer modsDataContainer2 = this.modsDataContainer;
        partySelectAnalyticsManager.trackState(z, originalProduct, modsDataContainer2 != null ? modsDataContainer2.getCurrentProduct() : null, this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
    }

    public void clearPersistedPartySelectGuestList() {
        this.partySelectInteractor.persistPartySelectGuestList(null);
    }

    public void fetchData() {
        ((PartySelectView) this.view).showLoader();
        this.partySelectInteractor.fetchData();
    }

    public int getMaxPartySize() {
        return 8;
    }

    public GroupingResponse.ModsCMSContent getModsCMSContent() {
        return this.modsCMSContent;
    }

    public String getScreenTitle() {
        PartySelectInteractor.PartySelectData persistedPartySelectGuestList = this.partySelectInteractor.getPersistedPartySelectGuestList();
        return (persistedPartySelectGuestList == null || !this.isEventSuccess) ? this.couchbaseResourceManager.getPartySelectString("title", this.isTicketUpgradable) : persistedPartySelectGuestList.getPartySelectTitle();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    public void init(ListOfEntitlementsResponse listOfEntitlementsResponse, String str) {
        this.ticketModsUpgradesDataManager.setListOfEntitlementsResponse(listOfEntitlementsResponse);
        this.ticketModsUpgradesDataManager.setSelectedEntitlement(str);
        this.ticketModsUpgradesDataManager.setPricingPerSku(null);
        this.ticketModsUpgradesStringFormatterHelper.init();
        this.defaultSelectedEntitlement = str;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
        if (!this.ticketSalesAvailability.isTicketSalesAvailable()) {
            ((PartySelectView) this.view).navigateToBrowser(TicketCommerceConstants.DISNEY_HOLIDAYS_URL, true);
            return;
        }
        if (!this.isTicketUpgradable) {
            if (this.ticketModsUpgradesDataManager.isTicketModifiable()) {
            }
            if (!this.isTicketUpgradable) {
                this.partySelectInteractor.init(listOfEntitlementsResponse, str, 8);
                PartySelectAnalyticsManager partySelectAnalyticsManager = new PartySelectAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
                this.analyticsManager = partySelectAnalyticsManager;
                partySelectAnalyticsManager.setLinkCategory(((PartySelectView) this.view).getLinkCategory());
                fetchData();
                return;
            }
            this.partySelectInteractor.init(listOfEntitlementsResponse, str, 8);
            PartySelectAnalyticsManager partySelectAnalyticsManager2 = new PartySelectAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
            this.analyticsManager = partySelectAnalyticsManager2;
            partySelectAnalyticsManager2.setLinkCategory(((PartySelectView) this.view).getLinkCategory());
            fetchData();
            return;
            ((PartySelectView) this.view).navigateToModsDownScreen(this.isTicketUpgradable);
            return;
        }
        Boolean bool = Boolean.TRUE;
        if (bool.equals(this.remoteConfiguration.getAsType("enableTicketUpgrades", Boolean.class)) || !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false) || bool.equals(this.remoteConfiguration.getAsType("enableAnnualPassportUpgrades", Boolean.class)) || this.ticketModsUpgradesDataManager.isApUpgradable()) {
            if (this.ticketModsUpgradesDataManager.isTicketModifiable() || Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableTicketMods", Boolean.class)) || !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketModsAndroid", String.class), false)) {
                if ((!this.isTicketUpgradable && !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketUpgrades", String.class), false) && !Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAnnualPassportUpgrades", Boolean.class)) && !this.ticketModsUpgradesDataManager.isApUpgradable()) || (this.ticketModsUpgradesDataManager.isTicketModifiable() && !this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketModsAndroid", String.class), false))) {
                    ((PartySelectView) this.view).navigateToModsDownScreen(this.isTicketUpgradable);
                    return;
                }
                this.partySelectInteractor.init(listOfEntitlementsResponse, str, 8);
                PartySelectAnalyticsManager partySelectAnalyticsManager3 = new PartySelectAnalyticsManager(this.isTicketUpgradable, this.analyticsHelper);
                this.analyticsManager = partySelectAnalyticsManager3;
                partySelectAnalyticsManager3.setLinkCategory(((PartySelectView) this.view).getLinkCategory());
                fetchData();
                return;
            }
        }
        ((PartySelectView) this.view).navigateToModsDownScreen(this.isTicketUpgradable);
    }

    public boolean isDefaultGuestsChanged() {
        return false;
    }

    public void onContinueButtonClick() {
        ArrayList arrayListI = q1.i();
        for (SelectableGuestItem selectableGuestItem : this.partySelectInteractor.getPersistedPartySelectGuestList().getSelectedGuestItems()) {
            if (selectableGuestItem.isChecked()) {
                PartyMemberItem.Builder builderWithAvatarUrl = new PartyMemberItem.Builder(selectableGuestItem.getFirstName(), selectableGuestItem.getLastName()).withAvatarUrl(selectableGuestItem.getAvatarURL());
                if (selectableGuestItem.isLoggedInUser()) {
                    builderWithAvatarUrl.isLoggedInUser();
                }
                arrayListI.add(builderWithAvatarUrl.build());
            }
        }
        ModsDataContainer modsDataContainer = this.partySelectInteractor.getModsDataContainer();
        this.modsDataContainer = modsDataContainer;
        if (modsDataContainer.getOriginalProduct() == null || this.modsDataContainer.getOriginalProduct().getProductInstanceId() == null) {
            ((PartySelectView) this.view).showErrorBannerCloseActivity(new Throwable());
        } else {
            this.analyticsManager.trackActionContinue(this.isTicketUpgradable, this.modsDataContainer.getOriginalProduct(), this.modsDataContainer.getCurrentProduct(), this.modsDataContainer.getPartyMixList(), this.ticketModsUpgradesDataManager.addChangeGuest());
            ((PartySelectView) this.view).navigateToHub(arrayListI, this.modsDataContainer, this.partySelectInteractor.getListOfEntitlementsResponse(), this.partySelectInteractor.getSelectedEntitlement());
        }
    }

    @Subscribe
    public void onFetchDataResponse(PartySelectInteractor.PartySelectResponseEvent partySelectResponseEvent) {
        this.crashHelper.trackTimedActionEnd("HubOptions");
        if (!partySelectResponseEvent.isSuccess()) {
            ((PartySelectView) this.view).hideLoader();
            ((PartySelectView) this.view).showErrorBanner(partySelectResponseEvent.getThrowable());
            return;
        }
        if (partySelectResponseEvent.getPayload() != null) {
            this.isEventSuccess = true;
            ((PartySelectView) this.view).hideLoader();
            PartySelectInteractor.PartySelectData partySelectData = (PartySelectInteractor.PartySelectData) partySelectResponseEvent.getPayload();
            if (this.partySelectInteractor.getPersistedPartySelectGuestList() == null) {
                this.partySelectInteractor.persistPartySelectGuestList(partySelectData);
            }
            PartySelectInteractor.PartySelectData persistedPartySelectGuestList = this.partySelectInteractor.getPersistedPartySelectGuestList();
            ModsDataContainer modsDataContainer = this.partySelectInteractor.getModsDataContainer();
            this.modsDataContainer = modsDataContainer;
            this.modsCMSContent = modsDataContainer.getModsCMSContent();
            this.ticketModsUpgradesDataManager.setOriginalEligibleProduct(this.modsDataContainer.getOriginalProduct());
            this.ticketModsUpgradesDataManager.setCurrentSelectedEligibleProduct(this.modsDataContainer.getCurrentProduct());
            try {
                setPartySelectTicketNameAndValidDate(this.partySelectInteractor.getSelectedTicketName(), getTicketValidDateDescription());
                ((PartySelectView) this.view).setScreenTitleText();
                ((PartySelectView) this.view).setContinueButtonText(partySelectData.getPartySelectButton());
                ((PartySelectView) this.view).showGuests(persistedPartySelectGuestList.getSelectedGuestItems(), persistedPartySelectGuestList.getUnselectedGuestItems());
                setSelectedEntitlement(persistedPartySelectGuestList);
                setPartySelectDisclaimer();
                trackState();
            } catch (Exception e) {
                e.getMessage();
                ((PartySelectView) this.view).showErrorBanner(new Throwable());
            }
        }
    }

    public void setContinueButtonEnable(boolean z) {
        ((PartySelectView) this.view).setContinueButtonEnable(z);
    }

    public void setContinueButtonText() {
        PartySelectInteractor.PartySelectData persistedPartySelectGuestList = this.partySelectInteractor.getPersistedPartySelectGuestList();
        ((PartySelectView) this.view).setContinueButtonText(persistedPartySelectGuestList != null ? persistedPartySelectGuestList.getPartySelectButton() : "");
    }

    public void setPartySelectDisclaimer() {
        int size = this.partySelectInteractor.getPersistedPartySelectGuestList().getSelectedGuestItems().size();
        int size2 = this.partySelectInteractor.getPersistedPartySelectGuestList().getUnselectedGuestItems().size();
        String partySelectString = this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.TICKET_SELECTED_TITLE, this.isTicketUpgradable);
        String partySelectString2 = this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.MAX_PARTY_SIZE_DESCRIPTION, this.isTicketUpgradable);
        if (size == 0) {
            ((PartySelectView) this.view).setTicketDisclaimerDescription(this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.NO_TICKET_SELECTED_TITLE, this.isTicketUpgradable), this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.NO_TICKET_SELECTED_DESCRIPTION, this.isTicketUpgradable));
        } else if (size2 + size >= 8) {
            ((PartySelectView) this.view).setTicketDisclaimerDescription(partySelectString.replace(COUNT_KEY, String.valueOf(size)), partySelectString2.replace("[max]", String.valueOf(8)));
        } else {
            ((PartySelectView) this.view).setTicketDisclaimerDescription(partySelectString.replace(COUNT_KEY, String.valueOf(size)), "");
        }
    }

    public void updatePersistedPartySelectGuestList(SelectableGuestItem selectableGuestItem) {
        PartySelectInteractor.PartySelectData persistedPartySelectGuestList = this.partySelectInteractor.getPersistedPartySelectGuestList();
        if (selectableGuestItem.isChecked()) {
            persistedPartySelectGuestList.getUnselectedGuestItems().remove(selectableGuestItem);
            persistedPartySelectGuestList.getSelectedGuestItems().add(selectableGuestItem);
        } else {
            persistedPartySelectGuestList.getSelectedGuestItems().remove(selectableGuestItem);
            persistedPartySelectGuestList.getUnselectedGuestItems().add(selectableGuestItem);
        }
        this.partySelectInteractor.persistPartySelectGuestList(persistedPartySelectGuestList);
        this.ticketModsUpgradesDataManager.setAddChangeGuest(isDefaultGuestsChanged());
        setSelectedEntitlement(persistedPartySelectGuestList);
    }
}
