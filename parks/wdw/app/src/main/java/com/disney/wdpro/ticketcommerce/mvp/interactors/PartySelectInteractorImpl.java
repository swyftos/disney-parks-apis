package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsDataManagerImpl;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.viewitems.SelectableGuestItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketModsScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AssignedGuest;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.PartySelectItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.GroupingEntitlement;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.body.GroupingRequest;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.io.StreamCorruptedException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectInteractorImpl extends TicketModsDataManagerImpl implements PartySelectInteractor {
    private static final String ADD_ONS = "addOns";
    private static final String AVATAR_SUFFIX = ";entityType=Avatar";
    private static final String BASE_ADD_ON_ID = "none";
    private static final String DISCLAIMER = "disclaimer";
    private static final String KEY_FLEX = "flex";
    private static final String NUM_DAYS = "numDays";
    private static final String PRO_MOBILE_UPGRADE_SHORT_DESCRIPTION = "pro_mobile.upgradeShortDescription";
    private static final String TRACK_NAME = "trackName";
    private static final String UPGRADE_OPTION_CONTENT = "upgrade-option-content";
    private static final String UPGRADE_SHORT_DESCRIPTION = "upgradeShortDescription";
    private AvatarApiClient avatarApiClient;
    private CouchbaseResourceManager couchbaseResourceManager;
    private GroupingResponse groupingResponse;
    private boolean isTicketUpgradable;
    private ListOfEntitlementsResponse listOfEntitlementsResponse;
    private int maxPartySize;
    private List<SelectableGuestItem> originalSelectedGuests;
    private PartySelectInteractor.PartySelectData partySelectData;
    private RemoteConfiguration remoteConfiguration;
    private String selectedEntitlement;
    private TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Inject
    PartySelectInteractorImpl(TicketModsScriptletApiClient ticketModsScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, ImportantDetailsInteractor importantDetailsInteractor, TicketModsUpgradesDataManager ticketModsUpgradesDataManager, AvatarApiClient avatarApiClient, RemoteConfiguration remoteConfiguration, CouchbaseResourceManager couchbaseResourceManager) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, ticketModsScriptletApiClient, importantDetailsInteractor, couchbaseResourceManager);
        this.ticketModsUpgradesDataManager = ticketModsUpgradesDataManager;
        this.avatarApiClient = avatarApiClient;
        this.remoteConfiguration = remoteConfiguration;
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private void checkCMSContent() throws Exception {
        this.ticketModsUpgradesDataManager.setCmsContent(this.groupingResponse.getCms());
        String partySelectString = this.couchbaseResourceManager.getPartySelectString("title", this.isTicketUpgradable);
        String partySelectString2 = this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String hubString = this.couchbaseResourceManager.getHubString("title", this.isTicketUpgradable);
        String hubString2 = this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String hubString3 = this.couchbaseResourceManager.getHubString(CouchbaseResourceConstants.BUTTON_UNDO, this.isTicketUpgradable);
        String changeNumOfDaysString = this.couchbaseResourceManager.getChangeNumOfDaysString("title", this.isTicketUpgradable);
        String changeNumOfDaysString2 = this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String changeNumOfDaysString3 = this.couchbaseResourceManager.getChangeNumOfDaysString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
        String changeDateString = this.couchbaseResourceManager.getChangeDateString("title", this.isTicketUpgradable);
        String changeDateString2 = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String changeDateString3 = this.couchbaseResourceManager.getChangeDateString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
        String changeTicketTypeString = this.couchbaseResourceManager.getChangeTicketTypeString("title", this.isTicketUpgradable);
        String changeTicketTypeString2 = this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String changeTicketTypeString3 = this.couchbaseResourceManager.getChangeTicketTypeString(CouchbaseResourceConstants.BUTTON_MORE_CHANGES, this.isTicketUpgradable);
        String changeTicketTypeViewDetailsModelString = this.couchbaseResourceManager.getChangeTicketTypeViewDetailsModelString("title", this.isTicketUpgradable);
        String confirmPurchaseString = this.couchbaseResourceManager.getConfirmPurchaseString("title", this.isTicketUpgradable);
        String confirmPurchaseString2 = this.couchbaseResourceManager.getConfirmPurchaseString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable);
        String confirmPurchaseString3 = this.couchbaseResourceManager.getConfirmPurchaseString(CouchbaseResourceConstants.BUTTON_SUBMIT_CHANGES, this.isTicketUpgradable);
        String confirmationString = this.couchbaseResourceManager.getConfirmationString("title", this.isTicketUpgradable);
        String daysRemainingString = this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.SINGLE_DAY);
        String daysRemainingString2 = this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.REMAINING_BEFORE_PURCHASE);
        String daysRemainingString3 = this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.REMAINING_AFTER_PURCHASE);
        String daysRemainingString4 = this.couchbaseResourceManager.getDaysRemainingString(CouchbaseResourceConstants.MULTI_DAY);
        String validityDatesString = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES, this.isTicketUpgradable);
        String validityDatesString2 = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY, this.isTicketUpgradable);
        String validityDatesString3 = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_WITH_BUFFER, this.isTicketUpgradable);
        String validityDatesString4 = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_FLEX, this.isTicketUpgradable);
        String validityDatesString5 = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_FLEX, this.isTicketUpgradable);
        String validityDatesString6 = this.couchbaseResourceManager.getValidityDatesString(CouchbaseResourceConstants.VALIDITY_DATES_1_DAY_WITH_BUFFER_FLEX, this.isTicketUpgradable);
        if (y.b(partySelectString) || y.b(partySelectString2) || y.b(hubString) || y.b(hubString2) || y.b(hubString3) || y.b(changeNumOfDaysString) || y.b(changeNumOfDaysString2) || y.b(changeNumOfDaysString3) || y.b(changeDateString) || y.b(changeDateString2) || y.b(changeDateString3) || y.b(changeTicketTypeString) || y.b(changeTicketTypeString2) || y.b(changeTicketTypeString3) || y.b(changeTicketTypeViewDetailsModelString) || y.b(confirmPurchaseString) || y.b(confirmPurchaseString2) || y.b(confirmPurchaseString3) || y.b(confirmationString) || y.b(daysRemainingString) || y.b(daysRemainingString2) || y.b(daysRemainingString3) || y.b(daysRemainingString4) || y.b(validityDatesString) || y.b(validityDatesString2) || y.b(validityDatesString3) || y.b(validityDatesString4) || y.b(validityDatesString5) || y.b(validityDatesString6)) {
            throw new StreamCorruptedException("Missing CMS content");
        }
    }

    private SelectableGuestItem createSelectableGuestItem(Profile profile, EntitlementData entitlementData, String str, String str2) {
        String str3;
        String imageAvatar = (profile == null || profile.getAvatar() == null) ? "" : profile.getAvatar().getImageAvatar();
        String visualId = entitlementData.getVisualId();
        if (profile != null) {
            PersonName name = profile.getName();
            Objects.requireNonNull(name);
            str3 = (String) name.getFirstName().g("");
        } else {
            str3 = "";
        }
        return new SelectableGuestItem.Builder(visualId, str3, profile != null ? (String) profile.getName().getLastName().g("") : "", str).setEnabled(true).setChecked(entitlementData.getVisualId().equals(str2)).setShowAvatar(true).setAvatarURL(imageAvatar).setLoggedInUser(true).build();
    }

    private String getAddOnDisclaimerFromFeature(Feature feature) {
        if (!feature.getDescriptions().d()) {
            return "";
        }
        for (Description description : ((Map) feature.getDescriptions().c()).values()) {
            if (description.getKey().equalsIgnoreCase(DISCLAIMER)) {
                return description.getText();
            }
        }
        return "";
    }

    private String getAddOnTrackNameFromFeature(Feature feature) {
        if (!feature.getDescriptions().d()) {
            return "";
        }
        for (Description description : ((Map) feature.getDescriptions().c()).values()) {
            if (description.getKey().equalsIgnoreCase(TRACK_NAME)) {
                return description.getText();
            }
        }
        return "";
    }

    private ProductInstance getSelectedProductInstance() {
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        if (listOfEntitlementsResponse != null) {
            return (ProductInstance) listOfEntitlementsResponse.getProductInstances().get(getSelectedEntitlementData().getProductInstanceId());
        }
        return null;
    }

    private boolean isOneParkPerDayTicket(Map<String, Feature> map) {
        return map.containsKey(TicketCommerceConstants.ONE_PARK_PER_DAY_UPGRADE_OPTION_CONTENT);
    }

    private boolean verifyPartyMixSize(List<SelectableGuestItem> list) {
        return list != null && list.size() < this.maxPartySize;
    }

    protected GroupingEntitlement createGroupingEntitlement(EntitlementData entitlementData) {
        ProductInstance productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementData.getProductInstanceId());
        if (productInstance == null) {
            return null;
        }
        GroupingEntitlement groupingEntitlement = new GroupingEntitlement(entitlementData.getVisualId(), entitlementData.getProductTypeId(), (String) entitlementData.getValidStartDate().g(""), (String) entitlementData.getValidEndDate().g(""), productInstance.getDiscountGroups().isEmpty() ? null : (ProductInstance.DiscountGroup) productInstance.getDiscountGroups().get(0), entitlementData.isModifiable(), entitlementData.isTicketUpgradeable(), (List) productInstance.getOptions().g(q1.i()), Integer.parseInt(y.b(entitlementData.getDaysRemaining()) ? getOptionType((List) productInstance.getOptions().c(), "numDays") : entitlementData.getDaysRemaining()));
        if (entitlementData.getParkId().d()) {
            groupingEntitlement.setParkId(entitlementData.getParkId());
        }
        return groupingEntitlement;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01b0 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:3:0x000b, B:6:0x0027, B:8:0x002d, B:10:0x0039, B:15:0x0047, B:17:0x0053, B:19:0x006f, B:20:0x0073, B:22:0x0079, B:23:0x007d, B:24:0x00da, B:26:0x00e0, B:29:0x00f4, B:32:0x0108, B:34:0x0112, B:37:0x012d, B:42:0x0145, B:44:0x014f, B:46:0x0163, B:51:0x0181, B:53:0x0197, B:58:0x01bd, B:60:0x01ea, B:62:0x01f0, B:64:0x01f6, B:68:0x0222, B:69:0x022a, B:71:0x0234, B:72:0x0239, B:55:0x01b0, B:57:0x01b6, B:48:0x0173, B:50:0x0179, B:41:0x0142, B:36:0x011e, B:73:0x023e, B:75:0x0264, B:81:0x027f, B:83:0x0289, B:84:0x028d, B:76:0x0268, B:78:0x0272, B:80:0x027c, B:38:0x0138), top: B:88:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01b6 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:3:0x000b, B:6:0x0027, B:8:0x002d, B:10:0x0039, B:15:0x0047, B:17:0x0053, B:19:0x006f, B:20:0x0073, B:22:0x0079, B:23:0x007d, B:24:0x00da, B:26:0x00e0, B:29:0x00f4, B:32:0x0108, B:34:0x0112, B:37:0x012d, B:42:0x0145, B:44:0x014f, B:46:0x0163, B:51:0x0181, B:53:0x0197, B:58:0x01bd, B:60:0x01ea, B:62:0x01f0, B:64:0x01f6, B:68:0x0222, B:69:0x022a, B:71:0x0234, B:72:0x0239, B:55:0x01b0, B:57:0x01b6, B:48:0x0173, B:50:0x0179, B:41:0x0142, B:36:0x011e, B:73:0x023e, B:75:0x0264, B:81:0x027f, B:83:0x0289, B:84:0x028d, B:76:0x0268, B:78:0x0272, B:80:0x027c, B:38:0x0138), top: B:88:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01bd A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:3:0x000b, B:6:0x0027, B:8:0x002d, B:10:0x0039, B:15:0x0047, B:17:0x0053, B:19:0x006f, B:20:0x0073, B:22:0x0079, B:23:0x007d, B:24:0x00da, B:26:0x00e0, B:29:0x00f4, B:32:0x0108, B:34:0x0112, B:37:0x012d, B:42:0x0145, B:44:0x014f, B:46:0x0163, B:51:0x0181, B:53:0x0197, B:58:0x01bd, B:60:0x01ea, B:62:0x01f0, B:64:0x01f6, B:68:0x0222, B:69:0x022a, B:71:0x0234, B:72:0x0239, B:55:0x01b0, B:57:0x01b6, B:48:0x0173, B:50:0x0179, B:41:0x0142, B:36:0x011e, B:73:0x023e, B:75:0x0264, B:81:0x027f, B:83:0x0289, B:84:0x028d, B:76:0x0268, B:78:0x0272, B:80:0x027c, B:38:0x0138), top: B:88:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01ea A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:3:0x000b, B:6:0x0027, B:8:0x002d, B:10:0x0039, B:15:0x0047, B:17:0x0053, B:19:0x006f, B:20:0x0073, B:22:0x0079, B:23:0x007d, B:24:0x00da, B:26:0x00e0, B:29:0x00f4, B:32:0x0108, B:34:0x0112, B:37:0x012d, B:42:0x0145, B:44:0x014f, B:46:0x0163, B:51:0x0181, B:53:0x0197, B:58:0x01bd, B:60:0x01ea, B:62:0x01f0, B:64:0x01f6, B:68:0x0222, B:69:0x022a, B:71:0x0234, B:72:0x0239, B:55:0x01b0, B:57:0x01b6, B:48:0x0173, B:50:0x0179, B:41:0x0142, B:36:0x011e, B:73:0x023e, B:75:0x0264, B:81:0x027f, B:83:0x0289, B:84:0x028d, B:76:0x0268, B:78:0x0272, B:80:0x027c, B:38:0x0138), top: B:88:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x021f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0221  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x01bd, please report this as an issue */
    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public PartySelectInteractor.PartySelectResponseEvent fetchData() {
        GroupingEntitlement groupingEntitlement;
        EntitlementData entitlementDataFindEntitlementData;
        ProductInstance productInstance;
        SelectableGuestItem selectableGuestItemCreateSelectableGuestItem;
        Avatar avatarRetrieveAvatarByIdAndMediaKeySync;
        String imageAvatar;
        boolean z;
        EntitlementData entitlementData;
        String selectedEntitlement = getSelectedEntitlement();
        PartySelectInteractor.PartySelectResponseEvent partySelectResponseEvent = new PartySelectInteractor.PartySelectResponseEvent();
        try {
            ArrayList arrayListI = q1.i();
            ArrayList arrayListI2 = q1.i();
            ArrayList arrayListI3 = q1.i();
            Iterator it = this.listOfEntitlementsResponse.getEntitlements().iterator();
            GroupingEntitlement groupingEntitlementCreateGroupingEntitlement = null;
            String str = "";
            String str2 = str;
            loop0: while (true) {
                groupingEntitlement = groupingEntitlementCreateGroupingEntitlement;
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    entitlementData = (EntitlementData) it.next();
                    if (entitlementData.isTicketUpgradeable() && y.b(entitlementData.getDaysRemaining())) {
                        break loop0;
                    }
                    if (entitlementData.getVisualId().equals(this.selectedEntitlement)) {
                        break;
                    }
                    GroupingEntitlement groupingEntitlementCreateGroupingEntitlement2 = createGroupingEntitlement(entitlementData);
                    if (groupingEntitlementCreateGroupingEntitlement2 != null) {
                        arrayListI3.add(groupingEntitlementCreateGroupingEntitlement2);
                    }
                }
                str = (String) entitlementData.getValidStartDate().g("");
                str2 = (String) entitlementData.getValidEndDate().g("");
                groupingEntitlementCreateGroupingEntitlement = createGroupingEntitlement(entitlementData);
                if (groupingEntitlementCreateGroupingEntitlement != null) {
                    arrayListI3.add(groupingEntitlementCreateGroupingEntitlement);
                }
            }
            GroupingResponse groupingResponse = this.ticketModsScriptletApiClient.getGroupingResponse(new GroupingRequest(this.authenticationManager.getUserSwid(), this.ticketCommerceConfiguration.getThemePark().getDisneyMobileStoreId(), groupingEntitlement, arrayListI3, str, str2, p.a(), p.e(Boolean.TRUE), p.e(Boolean.FALSE), p.e(2), p.a()), this.ticketCommerceConfiguration.getTicketSalesSellableDate(), this.isTicketUpgradable, true);
            this.groupingResponse = groupingResponse;
            this.ticketModsUpgradesDataManager.setGroupingMap(groupingResponse.getGroupingMap());
            checkCMSContent();
            Iterator it2 = this.groupingResponse.getGroupingMap().entrySet().iterator();
            while (it2.hasNext() && (entitlementDataFindEntitlementData = findEntitlementData((String) ((Map.Entry) it2.next()).getKey())) != null && (productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementDataFindEntitlementData.getProductInstanceId())) != null) {
                String ageGroup = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : getAgeGroup((List) productInstance.getOptions().c());
                AssignedGuest assignedGuest = (AssignedGuest) entitlementDataFindEntitlementData.getAssignedGuest().c();
                try {
                    this.profile = this.profileManager.getAggregatedProfile();
                } catch (Exception e) {
                    e.getMessage();
                }
                if (!(entitlementDataFindEntitlementData.getAssignedGuest().d() && ((AssignedGuest) entitlementDataFindEntitlementData.getAssignedGuest().c()).getProfileId().d() && hasName((AssignedGuest) entitlementDataFindEntitlementData.getAssignedGuest().c())) && verifyPartyMixSize(arrayListI)) {
                    selectableGuestItemCreateSelectableGuestItem = createSelectableGuestItem(this.profile, entitlementDataFindEntitlementData, ageGroup, selectedEntitlement);
                } else if (!((String) assignedGuest.getProfileId().c()).equals(this.authenticationManager.getUserSwid())) {
                    String str3 = (String) assignedGuest.getProfileId().c();
                    Profile profile = this.profile;
                    Objects.requireNonNull(profile);
                    if (!str3.equals(profile.getXid())) {
                        String firstName = getFirstName(assignedGuest);
                        String lastName = getLastName(assignedGuest);
                        avatarRetrieveAvatarByIdAndMediaKeySync = this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(((String) assignedGuest.getAvatarId().g("")) + AVATAR_SUFFIX, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                        if (avatarRetrieveAvatarByIdAndMediaKeySync != null) {
                            imageAvatar = "";
                        } else {
                            imageAvatar = "";
                        }
                        SelectableGuestItem.Builder avatarURL = new SelectableGuestItem.Builder(entitlementDataFindEntitlementData.getVisualId(), firstName, lastName, ageGroup).setEnabled(true).setChecked(entitlementDataFindEntitlementData.getVisualId().equals(selectedEntitlement)).setShowAvatar(true).setAvatarURL(imageAvatar);
                        if (arrayListI.size() >= this.maxPartySize) {
                            z = true;
                        } else {
                            z = false;
                        }
                        selectableGuestItemCreateSelectableGuestItem = avatarURL.setShowFade(z).build();
                    } else if (verifyPartyMixSize(arrayListI)) {
                        selectableGuestItemCreateSelectableGuestItem = createSelectableGuestItem(this.profile, entitlementDataFindEntitlementData, ageGroup, selectedEntitlement);
                    } else {
                        String firstName2 = getFirstName(assignedGuest);
                        String lastName2 = getLastName(assignedGuest);
                        avatarRetrieveAvatarByIdAndMediaKeySync = this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(((String) assignedGuest.getAvatarId().g("")) + AVATAR_SUFFIX, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                        if (avatarRetrieveAvatarByIdAndMediaKeySync != null || avatarRetrieveAvatarByIdAndMediaKeySync.getImageAvatar() == null) {
                            imageAvatar = "";
                        } else {
                            imageAvatar = avatarRetrieveAvatarByIdAndMediaKeySync.getImageAvatar();
                        }
                        SelectableGuestItem.Builder avatarURL2 = new SelectableGuestItem.Builder(entitlementDataFindEntitlementData.getVisualId(), firstName2, lastName2, ageGroup).setEnabled(true).setChecked(entitlementDataFindEntitlementData.getVisualId().equals(selectedEntitlement)).setShowAvatar(true).setAvatarURL(imageAvatar);
                        if (arrayListI.size() >= this.maxPartySize) {
                            z = true;
                        } else {
                            z = false;
                        }
                        selectableGuestItemCreateSelectableGuestItem = avatarURL2.setShowFade(z).build();
                    }
                } else if (verifyPartyMixSize(arrayListI)) {
                    selectableGuestItemCreateSelectableGuestItem = createSelectableGuestItem(this.profile, entitlementDataFindEntitlementData, ageGroup, selectedEntitlement);
                } else {
                    String firstName3 = getFirstName(assignedGuest);
                    String lastName3 = getLastName(assignedGuest);
                    avatarRetrieveAvatarByIdAndMediaKeySync = this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(((String) assignedGuest.getAvatarId().g("")) + AVATAR_SUFFIX, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
                    if (avatarRetrieveAvatarByIdAndMediaKeySync != null) {
                        imageAvatar = "";
                    } else {
                        imageAvatar = "";
                    }
                    SelectableGuestItem.Builder avatarURL3 = new SelectableGuestItem.Builder(entitlementDataFindEntitlementData.getVisualId(), firstName3, lastName3, ageGroup).setEnabled(true).setChecked(entitlementDataFindEntitlementData.getVisualId().equals(selectedEntitlement)).setShowAvatar(true).setAvatarURL(imageAvatar);
                    if (arrayListI.size() >= this.maxPartySize) {
                        z = true;
                    } else {
                        z = false;
                    }
                    selectableGuestItemCreateSelectableGuestItem = avatarURL3.setShowFade(z).build();
                }
                if (entitlementDataFindEntitlementData.getVisualId().equals(selectedEntitlement)) {
                    arrayListI.add(selectableGuestItemCreateSelectableGuestItem);
                } else {
                    arrayListI2.add(selectableGuestItemCreateSelectableGuestItem);
                }
            }
            PartySelectInteractor.PartySelectData partySelectData = new PartySelectInteractor.PartySelectData(selectedEntitlement, arrayListI, arrayListI2, this.couchbaseResourceManager.getPartySelectString(CouchbaseResourceConstants.BUTTON, this.isTicketUpgradable), this.couchbaseResourceManager.getPartySelectString("title", this.isTicketUpgradable));
            this.originalSelectedGuests = new ArrayList(arrayListI);
            PartySelectInteractor.PartySelectData persistedPartySelectGuestList = getPersistedPartySelectGuestList();
            if (persistedPartySelectGuestList == null) {
                persistPartySelectGuestList(partySelectData);
            } else if (!y.b(persistedPartySelectGuestList.getSelectedEntitlement()) && !persistedPartySelectGuestList.getSelectedEntitlement().equals(selectedEntitlement)) {
                persistPartySelectGuestList(partySelectData);
            }
            if (getSelectedEntitlement().equals(selectedEntitlement)) {
                partySelectResponseEvent.setResult(partySelectData);
            } else {
                partySelectResponseEvent.setResult(true);
            }
        } catch (Exception e2) {
            partySelectResponseEvent.setException(e2);
        }
        return partySelectResponseEvent;
    }

    protected EntitlementData findEntitlementData(String str) {
        for (EntitlementData entitlementData : this.listOfEntitlementsResponse.getEntitlements()) {
            if (entitlementData.getVisualId().equals(str)) {
                return entitlementData;
            }
        }
        return null;
    }

    protected String getAddOnDescriptionFromFeature(Feature feature, String str) {
        if (!feature.getDescriptions().d()) {
            return "";
        }
        for (Description description : ((Map) feature.getDescriptions().c()).values()) {
            if (description.getKey().equalsIgnoreCase(str)) {
                return description.getText();
            }
        }
        return "";
    }

    protected String getAddOnOptionId(ProductInstance productInstance) {
        if (!productInstance.getOptions().d()) {
            return "none";
        }
        for (Option option : (List) productInstance.getOptions().c()) {
            if (ADD_ONS.equals(option.getOptionType())) {
                for (String str : option.getOptionValue()) {
                    if (!KEY_FLEX.equals(str)) {
                        return str;
                    }
                }
            }
        }
        return "none";
    }

    protected String getAgeGroup(List<Option> list) {
        String ageGroupFromOptions = getAgeGroupFromOptions(list);
        if (this.ticketCommerceConfiguration.getThemePark() == DisneyThemePark.DLR) {
            ageGroupFromOptions.getClass();
            switch (ageGroupFromOptions) {
                case "allAges":
                    ageGroupFromOptions = "Ages 3+";
                    break;
                case "ADULT":
                    ageGroupFromOptions = "Ages 10+";
                    break;
                case "CHILD":
                    ageGroupFromOptions = "Ages 3-9";
                    break;
            }
        }
        return ageGroupFromOptions.isEmpty() ? ageGroupFromOptions : String.format(TicketCommerceConstants.AGE_GROUP_TEXT, ageGroupFromOptions);
    }

    protected String getAgeGroupFromOptions(List<Option> list) {
        return getOptionType(list, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
    }

    protected String getDefaultEntitlement() {
        String entitlementId = "";
        for (SelectableGuestItem selectableGuestItem : this.partySelectData.getSelectedGuestItems()) {
            if (selectableGuestItem.getEntitlementId().equals(this.selectedEntitlement)) {
                return this.selectedEntitlement;
            }
            entitlementId = selectableGuestItem.getEntitlementId();
        }
        if ("".equals(entitlementId) && !com.disney.wdpro.commons.utils.d.a(this.partySelectData.getUnselectedGuestItems())) {
            for (SelectableGuestItem selectableGuestItem2 : this.partySelectData.getUnselectedGuestItems()) {
                if (selectableGuestItem2.getEntitlementId().equals(this.selectedEntitlement)) {
                    return this.selectedEntitlement;
                }
                entitlementId = selectableGuestItem2.getEntitlementId();
            }
        }
        return entitlementId;
    }

    public EntitlementData getEntitlementData(String str) {
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        if (listOfEntitlementsResponse == null) {
            return null;
        }
        for (EntitlementData entitlementData : listOfEntitlementsResponse.getEntitlements()) {
            if (entitlementData.getVisualId().equalsIgnoreCase(str)) {
                return entitlementData;
            }
        }
        return null;
    }

    protected String getFirstName(AssignedGuest assignedGuest) {
        if (assignedGuest.getFirstName().d()) {
            return (String) assignedGuest.getFirstName().c();
        }
        if (!assignedGuest.getNickname().d()) {
            return "";
        }
        String[] strArrSplit = ((String) assignedGuest.getNickname().c()).split(TicketCommerceConstants.WHITE_SPACE_REGEX);
        return strArrSplit.length > 0 ? strArrSplit[0] : "";
    }

    protected String getLastName(AssignedGuest assignedGuest) {
        if (assignedGuest.getLastName().d()) {
            return (String) assignedGuest.getLastName().c();
        }
        if (!assignedGuest.getNickname().d()) {
            return "";
        }
        String[] strArrSplit = ((String) assignedGuest.getNickname().c()).split(TicketCommerceConstants.WHITE_SPACE_REGEX);
        return strArrSplit.length > 1 ? strArrSplit[1] : "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public ListOfEntitlementsResponse getListOfEntitlementsResponse() {
        return this.listOfEntitlementsResponse;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public ModsDataContainer getModsDataContainer() {
        String defaultEntitlement = getDefaultEntitlement();
        List<AgeGroupCount> partyMix = getPartyMix();
        List themeParks = this.listOfEntitlementsResponse.getThemeParks();
        EligibleProduct startingEligibleProduct = getStartingEligibleProduct(defaultEntitlement);
        return new ModsDataContainer(defaultEntitlement, startingEligibleProduct, startingEligibleProduct, partyMix, themeParks, this.groupingResponse.getCms(), this.groupingResponse.getConfiguration());
    }

    protected String getName(Map<String, Feature> map, Map<String, Name> map2) {
        for (Map.Entry<String, Feature> entry : map.entrySet()) {
            if (entry.getKey().contains("upgrade-option-content") && entry.getValue().getDescriptions().d() && ((Map) entry.getValue().getDescriptions().c()).containsKey(TicketCommerceConstants.UPGRADE_NAME)) {
                return ((Description) ((Map) entry.getValue().getDescriptions().c()).get(TicketCommerceConstants.UPGRADE_NAME)).getText();
            }
        }
        return getName(map2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public String getNumberOfDays() {
        return getOptionType((List) getSelectedProductInstance().getOptions().c(), "numDays");
    }

    protected String getOneDayParkAlternativeName(Map<String, Feature> map) {
        return (map.containsKey(TicketCommerceConstants.BASE_TICKET_MODS_CONTENT) && map.get(TicketCommerceConstants.BASE_TICKET_MODS_CONTENT).getDescriptions().d()) ? ((Description) ((Map) map.get(TicketCommerceConstants.BASE_TICKET_MODS_CONTENT).getDescriptions().c()).get(TicketCommerceConstants.MOD_NAME)).getText() : "";
    }

    protected String getOptionType(List<Option> list, String str) {
        for (Option option : list) {
            if (option.getOptionType() != null && option.getOptionType().equalsIgnoreCase(str)) {
                return (String) option.getOptionValue().get(0);
            }
        }
        return "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public List<SelectableGuestItem> getOriginalSelectedGuests() {
        return this.originalSelectedGuests;
    }

    protected List<AgeGroupCount> getPartyMix() {
        String entitlementId;
        EntitlementData entitlementDataFindEntitlementData;
        ProductInstance productInstance;
        HashMap mapT = t1.t();
        final HashMap mapT2 = t1.t();
        final HashMap mapT3 = t1.t();
        Iterator<SelectableGuestItem> it = this.partySelectData.getSelectedGuestItems().iterator();
        while (it.hasNext() && (entitlementDataFindEntitlementData = findEntitlementData((entitlementId = it.next().getEntitlementId()))) != null && (productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementDataFindEntitlementData.getProductInstanceId())) != null) {
            AgeGroup ageGroupFromString = AgeGroup.fromString(productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : getAgeGroupFromOptions((List) productInstance.getOptions().g(q1.i())));
            if (mapT.containsKey(ageGroupFromString)) {
                mapT.put(ageGroupFromString, Integer.valueOf(((Integer) mapT.get(ageGroupFromString)).intValue() + 1));
                List list = (List) mapT2.get(ageGroupFromString);
                list.add(entitlementId);
                mapT2.put(ageGroupFromString, list);
            } else {
                ArrayList arrayListI = q1.i();
                arrayListI.add(entitlementId);
                mapT.put(ageGroupFromString, 1);
                mapT2.put(ageGroupFromString, arrayListI);
            }
            mapT3.put(ageGroupFromString, productInstance.getId());
        }
        final ArrayList arrayListI2 = q1.i();
        mapT.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(new Function() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((AgeGroup) obj).name();
            }
        }))).forEach(new Consumer() { // from class: com.disney.wdpro.ticketcommerce.mvp.interactors.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                arrayListI2.add(new AgeGroupCount((AgeGroup) entry.getKey(), ((Integer) entry.getValue()).intValue(), (List) mapT2.get(entry.getKey()), (String) mapT3.get(entry.getKey())));
            }
        });
        return arrayListI2;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public PartySelectInteractor.PartySelectData getPersistedPartySelectGuestList() {
        return this.partySelectData;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public String getSelectedEntitlement() {
        return this.selectedEntitlement;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public EntitlementData getSelectedEntitlementData() {
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        if (listOfEntitlementsResponse == null) {
            return null;
        }
        for (EntitlementData entitlementData : listOfEntitlementsResponse.getEntitlements()) {
            if (entitlementData.getVisualId().equalsIgnoreCase(this.selectedEntitlement)) {
                return entitlementData;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public String getSelectedTicketName() {
        return getSelectedProductInstance().getName();
    }

    protected EligibleProduct getStartingEligibleProduct(String str) {
        EligibleProduct eligibleProduct = null;
        if (str.isEmpty()) {
            return null;
        }
        HashMap mapT = t1.t();
        HashMap mapT2 = t1.t();
        ProductInstance productInstance = null;
        String str2 = null;
        EntitlementData entitlementData = null;
        for (SelectableGuestItem selectableGuestItem : this.partySelectData.getSelectedGuestItems()) {
            for (EntitlementData entitlementData2 : this.listOfEntitlementsResponse.getEntitlements()) {
                EligibleProduct eligibleProduct2 = eligibleProduct;
                if (selectableGuestItem.getEntitlementId().equals(entitlementData2.getVisualId())) {
                    if (entitlementData2.getVisualId().equals(str)) {
                        productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementData2.getProductInstanceId());
                        entitlementData = entitlementData2;
                    }
                    String str3 = (String) this.groupingResponse.getGroupingMap().get(selectableGuestItem.getEntitlementId());
                    mapT.put(selectableGuestItem.getEntitlementId(), str3);
                    Pricing pricing = new Pricing();
                    pricing.setSubtotal(BigDecimal.ZERO.toString());
                    PartySelectItem partySelectItem = new PartySelectItem();
                    partySelectItem.setModificationPrice(p.e(pricing));
                    if (str3 != null) {
                        partySelectItem.setAgeGroup(Pattern.compile("_\\d+_C_").matcher(str3).find() ? TicketCommerceConstants.CHILD : TicketCommerceConstants.ADULT);
                        partySelectItem.setId(str3);
                    }
                    mapT2.put(getEntitlementData(selectableGuestItem.getEntitlementId()).getSku(), partySelectItem);
                    str2 = str3;
                }
                eligibleProduct = eligibleProduct2;
            }
        }
        EligibleProduct eligibleProduct3 = eligibleProduct;
        if (productInstance == null) {
            for (SelectableGuestItem selectableGuestItem2 : this.partySelectData.getUnselectedGuestItems()) {
                for (EntitlementData entitlementData3 : this.listOfEntitlementsResponse.getEntitlements()) {
                    if (selectableGuestItem2.getEntitlementId().equals(entitlementData3.getVisualId())) {
                        if (entitlementData3.getVisualId().equals(str)) {
                            productInstance = (ProductInstance) this.listOfEntitlementsResponse.getProductInstances().get(entitlementData3.getProductInstanceId());
                            entitlementData = entitlementData3;
                        }
                        str2 = (String) this.groupingResponse.getGroupingMap().get(selectableGuestItem2.getEntitlementId());
                        mapT.put(selectableGuestItem2.getEntitlementId(), str2);
                        Pricing pricing2 = new Pricing();
                        pricing2.setSubtotal(BigDecimal.ZERO.toString());
                        PartySelectItem partySelectItem2 = new PartySelectItem();
                        partySelectItem2.setModificationPrice(p.e(pricing2));
                        if (str2 != null) {
                            partySelectItem2.setAgeGroup(Pattern.compile("_\\d+_C_").matcher(str2).find() ? TicketCommerceConstants.CHILD : TicketCommerceConstants.ADULT);
                            partySelectItem2.setId(str2);
                        }
                        mapT2.put(getEntitlementData(selectableGuestItem2.getEntitlementId()).getSku(), partySelectItem2);
                    }
                }
            }
        }
        if (productInstance == null) {
            return eligibleProduct3;
        }
        EligibleProduct eligibleProduct4 = new EligibleProduct();
        eligibleProduct4.setSku(getSelectedEntitlementData().getSku());
        eligibleProduct4.setEntitlementMap(mapT);
        eligibleProduct4.setProductInstanceId(str2);
        List discountGroups = productInstance.getDiscountGroups();
        if (discountGroups.size() > 0) {
            eligibleProduct4.setAffiliationKey(((ProductInstance.DiscountGroup) discountGroups.get(0)).getId());
        }
        eligibleProduct4.setName(getName(productInstance.getNames()));
        eligibleProduct4.setAddOn(makeAddOn(productInstance));
        try {
            if (entitlementData.getValidStartDate().d()) {
                eligibleProduct4.setServiceFormattedValidityStartDate((String) entitlementData.getValidStartDate().c());
                eligibleProduct4.setValidityStartDate(new SimpleDateFormat("yyyy-MM-dd").parse((String) entitlementData.getValidStartDate().c()));
            }
            if (entitlementData.getValidEndDate().d()) {
                eligibleProduct4.setServiceFormattedValidityEndDate((String) entitlementData.getValidEndDate().c());
                eligibleProduct4.setValidityEndDate(new SimpleDateFormat("yyyy-MM-dd").parse((String) entitlementData.getValidEndDate().c()));
            }
        } catch (ParseException unused) {
        }
        if (productInstance.getOptions().d()) {
            for (Option option : (List) productInstance.getOptions().c()) {
                if ("numDays".equals(option.getOptionType())) {
                    eligibleProduct4.setNumberOfDays(Integer.parseInt((String) option.getOptionValue().get(0)));
                } else if (ADD_ONS.equals(option.getOptionType())) {
                    Iterator it = option.getOptionValue().iterator();
                    while (it.hasNext()) {
                        if (KEY_FLEX.equals((String) it.next())) {
                            eligibleProduct4.setFlex(true);
                            break;
                        }
                    }
                }
            }
        }
        if (this.listOfEntitlementsResponse.getThemeParks() != null) {
            for (ThemeParkInformation themeParkInformation : this.listOfEntitlementsResponse.getThemeParks()) {
                String facilityId = themeParkInformation.getFacilityId();
                if (((Feature) ((Map) productInstance.getFeatures().c()).get(facilityId)) != null) {
                    eligibleProduct4.setFacilityId(facilityId);
                    eligibleProduct4.setPark(themeParkInformation.getName());
                    break;
                }
            }
        }
        ProductPricing.Builder builder = new ProductPricing.Builder();
        BigDecimal bigDecimal = BigDecimal.ZERO;
        eligibleProduct4.setModificationPricing(builder.setTotal(bigDecimal).setSubtotal(bigDecimal).setTax(bigDecimal).setCurrency("USD").setPartySelectMap(mapT2).build());
        return eligibleProduct4;
    }

    protected boolean hasName(AssignedGuest assignedGuest) {
        return assignedGuest.getFirstName().d() || assignedGuest.getLastName().d() || assignedGuest.getNickname().d();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public void init(ListOfEntitlementsResponse listOfEntitlementsResponse, String str, int i) {
        this.listOfEntitlementsResponse = listOfEntitlementsResponse;
        this.selectedEntitlement = str;
        this.maxPartySize = i;
        this.isTicketUpgradable = this.ticketModsUpgradesDataManager.isUpgradable();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public boolean isFlex() {
        EligibleProduct startingEligibleProduct = getStartingEligibleProduct(getDefaultEntitlement());
        if (startingEligibleProduct != null) {
            return startingEligibleProduct.isFlex();
        }
        return false;
    }

    protected EligibleProduct.AddOn makeAddOn(ProductInstance productInstance) {
        String str;
        String str2;
        String str3;
        String addOnOptionId = getAddOnOptionId(productInstance);
        String addOnDescriptionFromFeature = "";
        if (productInstance.getFeatures().d()) {
            String addOnTrackNameFromFeature = "";
            String addOnDisclaimerFromFeature = addOnTrackNameFromFeature;
            for (Feature feature : ((Map) productInstance.getFeatures().c()).values()) {
                if (feature.getId().contains("upgrade-option-content")) {
                    addOnDescriptionFromFeature = getAddOnDescriptionFromFeature(feature, PRO_MOBILE_UPGRADE_SHORT_DESCRIPTION);
                    if (y.b(addOnDescriptionFromFeature)) {
                        addOnDescriptionFromFeature = getAddOnDescriptionFromFeature(feature, UPGRADE_SHORT_DESCRIPTION);
                    }
                    addOnTrackNameFromFeature = getAddOnTrackNameFromFeature(feature);
                    addOnDisclaimerFromFeature = getAddOnDisclaimerFromFeature(feature);
                }
            }
            str3 = addOnDisclaimerFromFeature;
            str2 = addOnTrackNameFromFeature;
            str = addOnDescriptionFromFeature;
        } else {
            str = "";
            str2 = str;
            str3 = str2;
        }
        EligibleProduct.AddOn addOn = new EligibleProduct.AddOn(addOnOptionId, productInstance.getName(), str, str2, str3);
        if (productInstance.getFeatures().d()) {
            String name = getName((Map) productInstance.getFeatures().c(), productInstance.getNames());
            if (isOneParkPerDayTicket((Map) productInstance.getFeatures().c())) {
                addOn.setAlternativeName(getOneDayParkAlternativeName((Map) productInstance.getFeatures().c()));
            }
            addOn.setName(name);
        }
        return addOn;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public void persistPartySelectGuestList(PartySelectInteractor.PartySelectData partySelectData) {
        this.partySelectData = partySelectData;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.PartySelectInteractor
    public void setSelectedEntitlement(String str) {
        this.selectedEntitlement = str;
    }

    protected String getName(Map<String, Name> map) {
        if (map.containsKey(TicketCommerceConstants.NAME_KEY_WDPRO_MOBILE_NAME)) {
            return map.get(TicketCommerceConstants.NAME_KEY_WDPRO_MOBILE_NAME).getText();
        }
        return map.get(TicketCommerceConstants.NAME_KEY_STANDARD_NAME).getText();
    }
}
