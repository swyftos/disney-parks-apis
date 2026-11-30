package com.disney.wdpro.apcommerce.ui.managers;

import android.text.Html;
import android.text.TextUtils;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AddGuestDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SalesAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.AffiliationItem;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.BlockoutFilterItem;
import com.disney.wdpro.apcommerce.ui.model.FullPaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.ui.model.PaymentOptionItem;
import com.disney.wdpro.apcommerce.ui.model.QuantitySelectorItem;
import com.disney.wdpro.apcommerce.ui.model.ReviewImportantDetailsPolicyItem;
import com.disney.wdpro.apcommerce.ui.model.SalesProduct;
import com.disney.wdpro.apcommerce.ui.model.SelectableAddonItem;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestGroups;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestWithAgeItem;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.AccessClassificationType;
import com.disney.wdpro.friendsservices.model.GroupClassificationType;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.tms.SellableProductsRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Policy;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.AgeGroup;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.Friend;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.ListOfSellableProductsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.SellableProduct;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.u1;
import com.google.common.collect.w2;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
public class APSalesDataManagerImpl extends EvasBaseDataManager implements APSalesDataManager {
    private static final String ADULT_AGE_KEY = "adult";
    private static final String DEFAULT_DOWN_PAYMENT = "0.00";
    private static final String IMAGINE_KEY_PRODUCT_TYPE_ID = "imagine-key-pass";
    private static final String JOIN_TOKEN = ";";
    private static final int LEAP_DAY = 60;
    private static final int MISSING_AGE = -1;
    private static final String REVIEW_IMPORTANT_DETAILS_SOCAL_POLICY_ID = "passport-info-socal";
    private static final String SOCAL_RESIDENT_AFFILIATION_ID = "SOCAL_RESIDENT";
    private static final String TEMPORARY_IDENTIFIER = "temporary_identifier";
    private static final String TIX_PREFIX = "tix";
    private static final String TRIPLE_COLON = ":::";
    private static final int TWO_DECIMAL_POINTS = 2;
    private static final int ZERO_DECIMAL_POINTS = 0;
    private String birthdate;
    private String defaultAgeGroupId;
    private FriendApiClient friendApiClient;
    private List<Guest> guestList;
    private Map<Guest, DemographicData> guestToDemographicDataMap;
    private boolean importantDetailsReviewed;
    private DemographicData loggedInUserData;
    private Map<AgeGroup, Integer> partyMixMap;
    private PassesResourceManager passesResourceManager;
    private Map<AgeGroup, Integer> remainingPartyMixMap;
    private boolean residentCheckboxAccepted;
    private boolean reviewImportantDetailsAccepted;
    private SalesProduct salesProductBeforeOptions;
    Set<String> selectedAddons;
    private u1<AgeGroup, Guest> selectedGuestsMap;
    private SalesProduct selectedSalesProduct;
    private Map<String, List<SellableProduct>> sellableProductMap;
    public final Comparator<AffiliationItem> sortAffiliationsByPriority;
    private List<AgeGroup> supportedAgeGroups;
    private AtomicInteger tempIdentifierValue;
    private Guest updateAgeGuest;
    String upgradeFromRelatedProductInstance;
    private static final List<String> REVIEW_IMPORTANT_DETAILS_POLICY_IDS = q1.l(new String[]{"block-out-restriction-magic-key-pass", "cancel-reservation-no-show-policy", "pass-tc-info", "magic-key-benefits-discounts", "awakening-info-ap-dlr"});
    private static final com.google.common.base.l PRODUCT_STRING_JOINER = com.google.common.base.l.k(APCommerceConstants.COMMA);

    @Inject
    public APSalesDataManagerImpl(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, FriendApiClient friendApiClient, AvatarApiClient avatarApiClient, ProfileManager profileManager, AuthenticationManager authenticationManager, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, PassesResourceManager passesResourceManager) {
        super(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, avatarApiClient, authenticationManager, profileManager, xVar, remoteConfiguration, jVar);
        this.tempIdentifierValue = new AtomicInteger(0);
        this.upgradeFromRelatedProductInstance = "";
        this.selectedAddons = new HashSet();
        this.sortAffiliationsByPriority = new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.lambda$new$0((AffiliationItem) obj, (AffiliationItem) obj2);
            }
        };
        this.profileManager = profileManager;
        this.friendApiClient = friendApiClient;
        this.passesResourceManager = passesResourceManager;
        this.partyMixMap = t1.t();
        this.remainingPartyMixMap = t1.t();
        this.guestList = q1.i();
        this.guestToDemographicDataMap = t1.t();
        this.selectedGuestsMap = com.google.common.collect.o.K();
        this.payMonthly = true;
    }

    public static /* synthetic */ void b(List list, String str) {
        if (list.contains(str)) {
            return;
        }
        list.add(str);
    }

    public static /* synthetic */ int d(SelectableAddonItem selectableAddonItem, SelectableAddonItem selectableAddonItem2) {
        return selectableAddonItem.mobilePriorityOrder() - selectableAddonItem2.mobilePriorityOrder();
    }

    private List<String> findPossibleAddons(ProductInstance productInstance) {
        final ArrayList arrayList = new ArrayList();
        for (ProductInstance productInstance2 : this.productInstanceMap.values()) {
            if (productInstance2.getProductTypeId().equals(productInstance.getProductTypeId()) && productInstance2.getAddOns().d()) {
                ((List) productInstance2.getAddOns().c()).forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.f
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        APSalesDataManagerImpl.b(arrayList, (String) obj);
                    }
                });
            }
        }
        return arrayList;
    }

    private List<Guest> generateGuestList(List<Friend> list) {
        ArrayList arrayListI = q1.i();
        Guest.Builder loggedInUser = new Guest.Builder((String) this.profile.getName().getFirstName().g(""), (String) this.profile.getName().getLastName().g("")).withMiddleName((String) this.profile.getName().getMiddleName().g("")).addProfileInformation("swid", this.authenticationManager.getUserSwid()).withAge(calculateAge(this.birthdate)).withBirthdate(this.birthdate).setLoggedInUser(true);
        if (this.profile.getAvatar() != null) {
            loggedInUser.withAvatarUrl(this.profile.getAvatar().getImageAvatar());
        }
        arrayListI.add(loggedInUser.build());
        if (list != null) {
            Iterator<Friend> it = list.iterator();
            while (it.hasNext()) {
                arrayListI.add(makeGuest(it.next()));
            }
        }
        return arrayListI;
    }

    private List<AnnualPassItem> generateSellablePassData(List<SellableProduct> list) {
        ArrayList arrayListI = q1.i();
        if (list == null) {
            return arrayListI;
        }
        Iterator<SellableProduct> it = list.iterator();
        while (it.hasNext()) {
            ProductInstance productInstance = this.productInstanceMap.get((String) it.next().getProductInstanceIds().get(this.defaultAgeGroupId));
            String text = getEntitlementName(productInstance, this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText();
            if (!text.isEmpty() && productInstance.getPricing().d()) {
                arrayListI.add(makeAnnualPassItem(productInstance, text, hasBlockoutDates(productInstance.getProductTypeId()) || getStaticCalendarFeature(productInstance.getProductTypeId()).d()));
            }
        }
        Collections.sort(arrayListI, this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.DLR) ? AnnualPassItem.getPriceComparator() : AnnualPassItem.getReversePriceComparator());
        return arrayListI;
    }

    private AgeGroup getAgeGroupFromAge(int i) {
        for (AgeGroup ageGroup : this.supportedAgeGroups) {
            if (i <= ageGroup.getEndAge()) {
                return ageGroup;
            }
        }
        return null;
    }

    private Set<String> getAllAddonIds(String str, String str2) {
        boolean zD = this.productInstanceMap.get(str2).getAddOns().d();
        boolean zD2 = this.productInstanceMap.get(str).getAddOns().d();
        if (!zD) {
            return w2.g();
        }
        if (!zD2) {
            return w2.h((Iterable) this.productInstanceMap.get(str2).getAddOns().c());
        }
        HashSet hashSetH = w2.h((Iterable) this.productInstanceMap.get(str2).getAddOns().c());
        hashSetH.removeAll((Collection) this.productInstanceMap.get(str).getAddOns().c());
        return hashSetH;
    }

    private String getDefaultAgeGroupId() {
        for (AgeGroup ageGroup : this.supportedAgeGroups) {
            if (ageGroup.isDefault()) {
                return ageGroup.getKey();
            }
        }
        return "";
    }

    private String getTopPriorityAffiliationIdWithSellableProducts() {
        if (com.disney.wdpro.commons.utils.d.b(this.affiliationMap)) {
            return getTopPriorityAffiliationId();
        }
        ArrayList<AffiliationItem> arrayListI = q1.i();
        for (Map.Entry<String, Affiliation> entry : this.affiliationMap.entrySet()) {
            if (entry.getValue() != null) {
                arrayListI.add(new AffiliationItem(entry.getKey(), "", "", false));
            }
        }
        Collections.sort(arrayListI, this.sortAffiliationsByPriority);
        for (AffiliationItem affiliationItem : arrayListI) {
            Map<String, List<SellableProduct>> map = this.sellableProductMap;
            if (!com.disney.wdpro.commons.utils.d.a(map != null ? map.get(affiliationItem.getId()) : null)) {
                return affiliationItem.getId();
            }
        }
        return getTopPriorityAffiliationId();
    }

    private void handleLeapDay(Calendar calendar) {
        if (!new GregorianCalendar().isLeapYear(calendar.get(1)) || calendar.get(6) <= LEAP_DAY) {
            return;
        }
        calendar.add(6, -1);
    }

    private boolean isAddonCheck(String str, String str2) {
        if (this.productInstanceMap.get(str2).getAddOns().d()) {
            return ((List) this.productInstanceMap.get(str2).getAddOns().c()).contains(str);
        }
        return false;
    }

    private boolean isSocalImagineKey() {
        return SOCAL_RESIDENT_AFFILIATION_ID.equals(this.selectedAffiliationId) && IMAGINE_KEY_PRODUCT_TYPE_ID.equals(this.selectedSalesProduct.getProductTypeId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getSelectableAddonItemList$2(AddonData addonData, String str, String str2, List list, String str3) {
        if (str3.equals(addonData.getId())) {
            SelectableAddonItem.Builder builder = new SelectableAddonItem.Builder(addonData.getId(), addonData.getMobilePriorityOrder(), addonData.getMobileStandardName(), addonData.getMobileDescription(), addonData.getFullPrice(), this.commonsEnvironment.getWebBaseUrl());
            builder.setChecked(isAddonCheck(addonData.getId(), str));
            builder.setAllAddonIds(getAllAddonIds(str2, str));
            list.add(builder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$new$0(AffiliationItem affiliationItem, AffiliationItem affiliationItem2) {
        Map<String, Affiliation> map = this.affiliationMap;
        if (map == null) {
            return 1;
        }
        if (map.get(affiliationItem.getId()).getPriorityOrder() < this.affiliationMap.get(affiliationItem2.getId()).getPriorityOrder()) {
            return -1;
        }
        return this.affiliationMap.get(affiliationItem.getId()).getPriorityOrder() == this.affiliationMap.get(affiliationItem2.getId()).getPriorityOrder() ? 0 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c3  */
    private AnnualPassItem makeAnnualPassItem(ProductInstance productInstance, String str, boolean z) {
        boolean z2 = false;
        AnnualPassItem.Builder webBaseUrl = new AnnualPassItem.Builder(productInstance.getId()).setName(str).setProductTypeId(productInstance.getProductTypeId()).setSubtotalPrice(productInstance.getPricing().d() ? ((Pricing) productInstance.getPricing().c()).getSubtotal() : null).setSku(productInstance.getSku()).setAnnualPassIconResId(this.apCommerceResourceProvider.provideAnnualPassIconResId()).showCalendarClosures(this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR).setBlockoutDates(z).setSoldOut(productInstance.isSoldOut()).setProductCategoryType(ProductCategoryType.ANNUAL_PASS_SALES).setWebBaseUrl(this.commonsEnvironment.getWebBaseUrl());
        if (productInstance.getFeatureIds() != null) {
            String featureDescription = getFeatureDescription((List) productInstance.getFeatureIds().g(q1.i()), "Admission Days");
            String brick = this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.NO_BLOCKOUT_DATES);
            if (!z) {
                featureDescription = brick;
            } else if (featureDescription.isEmpty()) {
                if (isWDW()) {
                    featureDescription = APCommerceConstants.BLANK_SPACE;
                }
            } else if (featureDescription.equals("365")) {
                featureDescription = brick;
            } else {
                featureDescription = featureDescription + " Days of Admission";
            }
            webBaseUrl.setAdmissionDays(featureDescription);
        }
        if (productInstance.getPolicyIds() != null) {
            webBaseUrl.setDisclaimersAndPolicies(getPolicyString(getPolicyIdsFromGroup((List) productInstance.getPolicyIds().g(q1.i()), "Terms of Use")));
        }
        if (productInstance.isMonthlyPaymentEligible()) {
            if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPSalesMonthlyPayment", Boolean.class)) && productInstance.isMonthlyPaymentEligible()) {
                z2 = true;
            }
            webBaseUrl.setMonthlyPaymentElegible(z2).setPricePerMonth((String) productInstance.getPricePerMonth().c());
            webBaseUrl.setDeposit((String) productInstance.getDeposit().g("0.00"));
        }
        if (this.descriptionMap.containsKey(productInstance.getProductTypeId() + "-mobileListDescription")) {
            webBaseUrl.setAdmissionBenefits(getDescriptions(productInstance.getProductTypeId() + "-mobileListDescription"));
        }
        webBaseUrl.setThemePark(this.apCommerceConfiguration.getThemePark());
        return webBaseUrl.build();
    }

    private Guest makeGuest(Friend friend) {
        Guest.Builder builderWithAge = new Guest.Builder(friend.getFirstName(), friend.getLastName()).withMiddleName(friend.getMiddleName()).withAge(friend.getAge());
        if (!y.b(friend.getSwid())) {
            builderWithAge.addProfileInformation("swid", friend.getSwid());
        }
        if (!y.b(friend.getXid())) {
            builderWithAge.addProfileInformation("xid", friend.getXid());
        }
        if (!y.b(friend.getGuid())) {
            builderWithAge.addProfileInformation("guid", friend.getGuid());
        }
        if (!y.b(friend.getBirthdate())) {
            builderWithAge.withBirthdate(friend.getBirthdate());
        }
        Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClient.retrieveAvatarByIdSync(friend.getAvatarId() + ";entityType=Avatar");
        builderWithAge.withAvatarUrl(avatarRetrieveAvatarByIdSync != null ? avatarRetrieveAvatarByIdSync.getImageAvatar() : "");
        if (friend.getSwid().equals(this.authenticationManager.getUserSwid())) {
            builderWithAge.setLoggedInUser(true);
        }
        return builderWithAge.build();
    }

    private void parseSellableResponse(ListOfSellableProductsResponse listOfSellableProductsResponse, SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent) {
        try {
            Profile aggregatedProfile = this.profileManager.getAggregatedProfile();
            this.profile = aggregatedProfile;
            restoreLoginData(aggregatedProfile);
        } catch (Exception e) {
            e.getMessage();
        }
        this.policyMap = listOfSellableProductsResponse.getPolicies();
        this.productInstanceMap = listOfSellableProductsResponse.getProductInstances();
        this.blockoutMap = listOfSellableProductsResponse.getBlockoutDates();
        this.blockoutEndDatesMap = listOfSellableProductsResponse.getBlockoutEndDates();
        this.featureMap = listOfSellableProductsResponse.getFeatures();
        this.descriptionMap = listOfSellableProductsResponse.getDescriptions();
        this.supportedAgeGroups = listOfSellableProductsResponse.getSupportedAgeGroups();
        this.affiliationMap = listOfSellableProductsResponse.getAffiliations();
        this.sellableProductMap = listOfSellableProductsResponse.getSellableProducts();
        this.selectedAffiliationId = getTopPriorityAffiliationIdWithSellableProducts();
        this.defaultAgeGroupId = getDefaultAgeGroupId();
        this.relationshipDetailsMap = listOfSellableProductsResponse.getRelationshipDetails();
        this.addOnsMap = listOfSellableProductsResponse.getAddOns();
        this.blockoutConfiguration = listOfSellableProductsResponse.getBlockoutConfiguration();
        generateAddonDataMap();
        this.guestList = generateGuestList(listOfSellableProductsResponse.getFriendsAndFamily());
        List<SellableProduct> list = this.sellableProductMap.get(this.selectedAffiliationId);
        selectPassResponseEvent.setResult(new SelectPassWithFetchDataAccessor.SelectPassResponse(generateSellablePassData(list), getCurrentAffiliationTitle(), this.selectedAffiliationId, this.blockoutConfiguration, list == null || list.isEmpty()));
    }

    private void saveSelectedAddon(Set<String> set) {
        if (set.isEmpty()) {
            this.selectedAddons = new HashSet();
            return;
        }
        String str = set.stream().findFirst().get();
        if (this.selectedAddons.contains(str)) {
            this.selectedAddons.remove(str);
        } else {
            this.selectedAddons.add(str);
        }
    }

    private void updateProductInstanceIds(ProductInstance productInstance, Map.Entry<String, ProductInstance> entry) {
        boolean zIsMonthlyPaymentEligible = productInstance.isMonthlyPaymentEligible();
        boolean zIsMonthlyPaymentEligible2 = entry.getValue().isMonthlyPaymentEligible();
        if (!(zIsMonthlyPaymentEligible && zIsMonthlyPaymentEligible2) && (zIsMonthlyPaymentEligible || zIsMonthlyPaymentEligible2)) {
            return;
        }
        this.selectedSalesProduct.updateProductInstanceIds(entry.getValue().getAgeGroup().d() ? (String) entry.getValue().getAgeGroup().c() : com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup.ALL_AGES.getCategory(), entry.getKey());
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AddGuestDataAccessor
    public ResponseEvent addFriendToFriendsAndFamily(DemographicData demographicData) {
        com.disney.wdpro.friendsservices.model.Friend friend = new com.disney.wdpro.friendsservices.model.Friend((String) demographicData.getName().getFirstName().c(), (String) demographicData.getName().getLastName().c(), (String) null, GroupClassificationType.TRAVELLING_PARTY);
        String str = new SimpleDateFormat("yyyy-MM-dd").format(demographicData.getBirthDate().getTime());
        friend.setAccessClassification(AccessClassificationType.PLAN_VIEW_ALL);
        friend.setDateOfBirth(str);
        AddGuestDataAccessor.AddToFriendsAndFamilyResponseEvent addToFriendsAndFamilyResponseEvent = new AddGuestDataAccessor.AddToFriendsAndFamilyResponseEvent();
        try {
            addToFriendsAndFamilyResponseEvent.setResult(this.friendApiClient.createManagedFriend(friend));
            return addToFriendsAndFamilyResponseEvent;
        } catch (IOException | CloneNotSupportedException e) {
            e.printStackTrace();
            addToFriendsAndFamilyResponseEvent.setException(e);
            return addToFriendsAndFamilyResponseEvent;
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AddGuestDataAccessor
    public void addGuest(DemographicData demographicData) {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(demographicData.getBirthDate().getTime());
        Guest.Builder builderWithBirthdate = new Guest.Builder((String) demographicData.getName().getFirstName().g(""), (String) demographicData.getName().getLastName().g("")).withMiddleName((String) demographicData.getName().getMiddleName().g("")).addProfileInformation(TEMPORARY_IDENTIFIER, String.valueOf(this.tempIdentifierValue.incrementAndGet())).withAge(calculateAge(str)).withBirthdate(str);
        if (!y.b(demographicData.getGuid())) {
            builderWithBirthdate.addProfileInformation("guid", demographicData.getGuid());
        }
        Guest guestBuild = builderWithBirthdate.build();
        this.guestList.add(guestBuild);
        this.guestToDemographicDataMap.put(guestBuild, demographicData);
        int iCalculateAge = calculateAge(str);
        if (iCalculateAge >= 3) {
            AgeGroup ageGroupFromAge = getAgeGroupFromAge(iCalculateAge);
            if (!this.partyMixMap.containsKey(ageGroupFromAge) || this.remainingPartyMixMap.get(ageGroupFromAge).intValue() <= 0) {
                return;
            }
            this.selectedGuestsMap.put(ageGroupFromAge, guestBuild);
            Map<AgeGroup, Integer> map = this.remainingPartyMixMap;
            map.put(ageGroupFromAge, Integer.valueOf(map.get(ageGroupFromAge).intValue() - 1));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public String buildAnalyticsProductString() {
        return g0.q(this.partyMixMap.entrySet()).y(new com.google.common.base.k<Map.Entry<AgeGroup, Integer>, String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APSalesDataManagerImpl.1
            public String apply(Map.Entry<AgeGroup, Integer> entry) {
                if (entry == null) {
                    return null;
                }
                String str = APSalesDataManagerImpl.this.selectedSalesProduct.getProductInstanceIds().get(entry.getKey().getKey());
                String sku = APSalesDataManagerImpl.this.productInstanceMap.get(str).getSku();
                int iIntValue = entry.getValue().intValue();
                return "tix;:::" + sku + APSalesDataManagerImpl.JOIN_TOKEN + Integer.toString(iIntValue) + APSalesDataManagerImpl.JOIN_TOKEN + String.format("%.2f", Double.valueOf(Double.valueOf(((Pricing) APSalesDataManagerImpl.this.productInstanceMap.get(str).getPricing().c()).getTotal()).doubleValue() * ((double) iIntValue)));
            }
        }).k(u.j()).t(PRODUCT_STRING_JOINER);
    }

    protected int calculateAge(String str) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        try {
            calendar.setTime(this.time.y().parse(str));
        } catch (ParseException unused) {
        }
        handleLeapDay(calendar);
        handleLeapDay(calendar2);
        int i = calendar2.get(1) - calendar.get(1);
        return calendar2.get(6) < calendar.get(6) ? i - 1 : i;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public void changeItemSelectionState(Guest guest, AgeGroup ageGroup) {
        if (this.selectedGuestsMap.get(ageGroup).contains(guest)) {
            this.selectedGuestsMap.get(ageGroup).remove(guest);
            Map<AgeGroup, Integer> map = this.remainingPartyMixMap;
            map.put(ageGroup, Integer.valueOf(map.get(ageGroup).intValue() + 1));
        } else {
            this.selectedGuestsMap.put(ageGroup, guest);
            Map<AgeGroup, Integer> map2 = this.remainingPartyMixMap;
            map2.put(ageGroup, Integer.valueOf(map2.get(ageGroup).intValue() - 1));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.PIIDataAccessor
    public void cleanupData() {
        this.guestToDemographicDataMap.clear();
        this.loggedInUserData = null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected void clearCachedData() {
        this.partyMixMap.clear();
        this.remainingPartyMixMap.clear();
        this.selectedGuestsMap.clear();
        this.guestToDemographicDataMap.clear();
        this.tempIdentifierValue.set(0);
        this.reviewImportantDetailsAccepted = false;
        this.importantDetailsReviewed = false;
        this.residentCheckboxAccepted = false;
        if (isDLR()) {
            this.guestList.clear();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public void clearSelectedAddons() {
        this.selectedAddons.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor
    public ResponseEvent fetchData(FetchDataAccessor.FetchConfig fetchConfig) {
        SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent = new SelectPassWithFetchDataAccessor.SelectPassResponseEvent();
        if (!this.updateFetchedData) {
            return (SelectPassWithFetchDataAccessor.SelectPassResponseEvent) recreateResponse();
        }
        clearCachedData();
        try {
            parseSellableResponse(this.ticketsAndPassesTmsApiClient.getListOfSellableProductsResponse(SellableProductsRequestData.builder().ownerId(this.authenticationManager.getUserSwid()).storeId(this.apCommerceConfiguration.getThemePark().getDisneyMobileStoreId()).contextId(this.apCommerceConfiguration.getThemePark().getContextId()).destination(this.apCommerceConfiguration.getThemePark().getDisneyThemeParkKey()).useEnv2(this.apCommerceConfiguration.useEnv2()).sellableOnDate(this.sellableOnDate).build()), selectPassResponseEvent);
            this.updateFetchedData = false;
        } catch (Exception e) {
            selectPassResponseEvent.setException(e);
            this.updateFetchedData = true;
        }
        return selectPassResponseEvent;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getAddOnAnalyticsProductString() {
        return g0.q(this.selectedSalesProduct.getProductInstanceIds().entrySet()).y(new com.google.common.base.k<Map.Entry<String, String>, String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APSalesDataManagerImpl.2
            public String apply(Map.Entry<String, String> entry) {
                if (entry == null) {
                    return "";
                }
                String str = APSalesDataManagerImpl.this.selectedSalesProduct.getProductInstanceIds().get(entry.getKey());
                String sku = APSalesDataManagerImpl.this.productInstanceMap.get(str).getSku();
                Double dValueOf = Double.valueOf(((Pricing) APSalesDataManagerImpl.this.productInstanceMap.get(str).getPricing().c()).getSubtotal());
                dValueOf.doubleValue();
                return APSalesDataManagerImpl.TIX_PREFIX + APSalesDataManagerImpl.JOIN_TOKEN + APSalesDataManagerImpl.TRIPLE_COLON + sku + APSalesDataManagerImpl.JOIN_TOKEN + Integer.toString(APSalesDataManagerImpl.this.selectedSalesProduct.getProductInstanceIds().size()) + APSalesDataManagerImpl.JOIN_TOKEN + String.format("%.2f", dValueOf);
            }
        }).k(u.j()).t(PRODUCT_STRING_JOINER);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.DemographicDataAccessor
    public AffiliationType getAffiliationType() {
        return AffiliationType.findById(this.selectedAffiliationId);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor
    public List<AffiliationItem> getAffiliations() {
        ArrayList arrayListI = q1.i();
        for (Map.Entry<String, Affiliation> entry : this.affiliationMap.entrySet()) {
            if (this.sellableProductMap.containsKey(entry.getKey())) {
                String key = entry.getKey();
                arrayListI.add(new AffiliationItem(key, this.passesResourceManager.getAffiliation(key, PassesResourceConstants.AffiliationConstants.NAME), this.passesResourceManager.getAffiliation(key, "description"), key.equals(this.selectedAffiliationId)));
            }
        }
        Collections.sort(arrayListI, this.sortAffiliationsByPriority);
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor, com.disney.wdpro.apcommerce.ui.managers.accessors.PartyMixDataAccessor
    public AnnualPassItem getAnnualPass() {
        SalesProduct salesProduct = this.selectedSalesProduct;
        if (salesProduct == null || salesProduct.getProductInstanceIds().isEmpty()) {
            return null;
        }
        ProductInstance productInstance = this.productInstanceMap.get(this.selectedSalesProduct.getProductInstanceIds().get(this.defaultAgeGroupId));
        String text = getEntitlementName(productInstance, this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText();
        boolean z = hasBlockoutDates(productInstance.getProductTypeId()) || getStaticCalendarFeature(productInstance.getProductTypeId()).d();
        return (text.isEmpty() || !productInstance.getPricing().d()) ? makeAnnualPassItem(productInstance, getEntitlementName(productInstance, "standardName").getText(), z) : makeAnnualPassItem(productInstance, text, z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public List<AnnualPassItem> getAnnualPassItems() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getAvailableAddonIds(BaseAddonAccessor baseAddonAccessor) {
        HashSet hashSetG = w2.g();
        if (!(baseAddonAccessor instanceof SalesAddonAccessor)) {
            return "";
        }
        Iterator<SelectableAddonItem> it = ((SalesAddonAccessor) baseAddonAccessor).getSelectableAddonItemList().iterator();
        while (it.hasNext()) {
            hashSetG.add(it.next().getAddonId());
        }
        return !hashSetG.isEmpty() ? TextUtils.join(APCommerceConstants.COMMA, hashSetG) : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesAddonAccessor
    public AnnualPassItem getBaseAnnualPass() {
        for (AnnualPassItem annualPassItem : generateSellablePassData(this.sellableProductMap.get(this.selectedAffiliationId))) {
            if (annualPassItem.getProductInstanceId().equals(this.productInstanceMap.get(this.salesProductBeforeOptions.getProductInstanceIds().get(this.defaultAgeGroupId)).getId())) {
                return annualPassItem;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.BlockoutCalendarDataAccessor
    public List<BlockoutFilterItem> getBlockoutFilterItems() {
        return super.getBlockoutFilterItems();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected String getCategoryId() {
        return "AnnualPass";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithAffiliationDataAccessor
    public String getChangePassTextAlert() {
        return null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected Map<String, Price> getCumulativePricing() {
        HashMap mapT = t1.t();
        Price.SupportedCurrency supportedCurrency = Price.SupportedCurrency.USD;
        String currencyCode = supportedCurrency.getCurrency().getCurrencyCode();
        BigInteger bigInteger = BigInteger.ZERO;
        BigDecimal bigDecimal = new BigDecimal(bigInteger);
        BigDecimal bigDecimal2 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal3 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal4 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal5 = new BigDecimal(bigInteger);
        Price pricePriceFromCurrency = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency2 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency3 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency4 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency5 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Iterator it = this.selectedGuestsMap.a().iterator();
        while (it.hasNext()) {
            ProductInstance productInstance = this.productInstanceMap.get(this.selectedSalesProduct.getProductInstanceIds().get(((AgeGroup) ((Map.Entry) it.next()).getKey()).getKey()));
            if (productInstance.getPricing().d()) {
                currencyCode = ((Pricing) productInstance.getPricing().c()).getCurrency();
                bigDecimal = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal());
                bigDecimal2 = new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal());
                bigDecimal3 = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax());
            }
            if (productInstance.isMonthlyPaymentEligible()) {
                pricePriceFromCurrency4 = pricePriceFromCurrency4.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal4));
                pricePriceFromCurrency5 = pricePriceFromCurrency5.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal5));
            }
            pricePriceFromCurrency = pricePriceFromCurrency.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal));
            pricePriceFromCurrency2 = pricePriceFromCurrency2.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal2));
            pricePriceFromCurrency3 = pricePriceFromCurrency3.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal3));
        }
        mapT.put("total_price", pricePriceFromCurrency);
        mapT.put("subtotal_price", pricePriceFromCurrency2);
        mapT.put("tax_price", pricePriceFromCurrency3);
        mapT.put("monthly_price", pricePriceFromCurrency4);
        mapT.put("down_payment", pricePriceFromCurrency5);
        return mapT;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithAffiliationDataAccessor
    public String getCurrentAffiliationTitle() {
        return (this.affiliationMap.containsKey(this.selectedAffiliationId) && this.sellableProductMap.containsKey(this.selectedAffiliationId) && this.sellableProductMap.get(this.selectedAffiliationId).size() > 0) ? this.affiliationMap.get(this.selectedAffiliationId).getName() : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangeAgeDataAccessor
    public Guest getGuestForChangeAge() {
        return this.updateAgeGuest;
    }

    public List<Guest> getGuestList() {
        return this.guestList;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.DemographicDataAccessor
    public DemographicData getMasterData() {
        return this.loggedInUserData;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent getNewResponseEvent() {
        return new SelectPassWithFetchDataAccessor.SelectPassResponseEvent();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.PartyMixDataAccessor
    public List<QuantitySelectorItem> getPartyMixItems() {
        LinkedList linkedListM = q1.m();
        List<AgeGroup> list = this.supportedAgeGroups;
        if (list != null && this.partyMixMap != null) {
            for (AgeGroup ageGroup : list) {
                int iIntValue = this.partyMixMap.containsKey(ageGroup) ? this.partyMixMap.get(ageGroup).intValue() : 0;
                QuantitySelectorItem quantitySelectorItem = new QuantitySelectorItem(this.passesResourceManager.getCommon(ageGroup.getKey() + "Label"), iIntValue, 0, this.remoteConfiguration.getAsType("maxAPItemsPerCategory", Integer.class) != null ? ((Integer) this.remoteConfiguration.getAsType("maxAPItemsPerCategory", Integer.class)).intValue() : 10, ageGroup);
                if (ADULT_AGE_KEY.equals(ageGroup.getKey())) {
                    if (isWDW() && iIntValue < 1) {
                        quantitySelectorItem.setValue(1);
                        updatePartyMix(quantitySelectorItem);
                    }
                    linkedListM.addFirst(quantitySelectorItem);
                } else {
                    linkedListM.addLast(quantitySelectorItem);
                }
            }
            return linkedListM;
        }
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public Map<AgeGroup, Integer> getPartyMixMap() {
        return this.partyMixMap;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor
    public PaymentOptionItem getPaymentOptionItem() {
        BigInteger bigInteger = BigInteger.ZERO;
        BigDecimal bigDecimal = new BigDecimal(bigInteger);
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal scale = bigDecimal.setScale(2, roundingMode);
        BigDecimal scale2 = new BigDecimal(bigInteger).setScale(2, roundingMode);
        BigDecimal scale3 = new BigDecimal(bigInteger).setScale(0, roundingMode);
        for (AgeGroup ageGroup : this.partyMixMap.keySet()) {
            ProductInstance productInstance = this.productInstanceMap.get(this.selectedSalesProduct.getProductInstanceIds().get(ageGroup.getKey()));
            if (productInstance.getPricePerMonth().d()) {
                scale2 = scale2.add(new BigDecimal((String) productInstance.getPricePerMonth().c()).multiply(new BigDecimal(this.partyMixMap.get(ageGroup).intValue())));
            }
            if (productInstance.getDeposit().d()) {
                scale3 = scale3.add(new BigDecimal((String) productInstance.getDeposit().c()).multiply(new BigDecimal(this.partyMixMap.get(ageGroup).intValue())));
            }
            if (productInstance.getPricing().d()) {
                scale = scale.add(new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()).multiply(new BigDecimal(this.partyMixMap.get(ageGroup).intValue())));
            }
        }
        return isEligibleForMonthlyPayment() ? new MultiplePaymentOption.Builder(scale2.toString(), scale.toString(), this.apCommerceResourceProvider.provideMonthlyPaymentResidentCheckBoxTextResId()).setPayMonthly(this.payMonthly).setDownPayment(scale3.toString()).setShouldShowDownPayment(true).build() : new FullPaymentOptionItem(scale.toString());
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public boolean getPaymentPlan() {
        return this.payMonthly;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected Map<String, Price> getPerItemPriceMap(String str, String str2) {
        HashMap mapT = t1.t();
        ProductInstance productInstance = this.productInstanceMap.get(str2);
        String currencyCode = Price.SupportedCurrency.USD.getCurrency().getCurrencyCode();
        BigInteger bigInteger = BigInteger.ZERO;
        Price pricePriceFromCurrencyCode = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(bigInteger));
        Price pricePriceFromCurrencyCode2 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(bigInteger));
        Price pricePriceFromCurrencyCode3 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(bigInteger));
        if (productInstance.getPricing().d()) {
            currencyCode = ((Pricing) productInstance.getPricing().c()).getCurrency();
            pricePriceFromCurrencyCode = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()));
            pricePriceFromCurrencyCode2 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax()));
            pricePriceFromCurrencyCode3 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal()));
        }
        if (productInstance.isMonthlyPaymentEligible()) {
            if (productInstance.getPricePerMonth().d()) {
                mapT.put("monthly_price", Price.priceFromCurrencyCode(currencyCode, new BigDecimal((String) productInstance.getPricePerMonth().c())));
            }
            if (productInstance.getDeposit().d()) {
                mapT.put("down_payment", Price.priceFromCurrencyCode(currencyCode, new BigDecimal((String) productInstance.getDeposit().c())));
            }
        }
        mapT.put("total_price", pricePriceFromCurrencyCode3);
        mapT.put("subtotal_price", pricePriceFromCurrencyCode);
        mapT.put("tax_price", pricePriceFromCurrencyCode2);
        return mapT;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager
    public ProductInstance getProductInstance(String str) {
        return this.productInstanceMap.get(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected List<String> getProductInstanceIds() {
        ArrayList arrayListI = q1.i();
        Iterator<List<SellableProduct>> it = this.sellableProductMap.values().iterator();
        while (it.hasNext()) {
            Iterator<SellableProduct> it2 = it.next().iterator();
            while (it2.hasNext()) {
                arrayListI.addAll(it2.next().getProductInstanceIds().values());
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public Map<AgeGroup, Integer> getRemainingPartyMixMap() {
        return this.remainingPartyMixMap;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public List<ReviewImportantDetailsPolicyItem> getReviewImportantDetailsPolicies() {
        ArrayList arrayListI = q1.i();
        String str = this.selectedSalesProduct.getProductInstanceIds().get(this.defaultAgeGroupId);
        if (str != null) {
            g0 g0VarQ = g0.q(REVIEW_IMPORTANT_DETAILS_POLICY_IDS);
            final Map<String, Policy> map = this.policyMap;
            Objects.requireNonNull(map);
            List listU = g0VarQ.k(new t() { // from class: com.disney.wdpro.apcommerce.ui.managers.i
                public final boolean apply(Object obj) {
                    return map.containsKey((String) obj);
                }
            }).u();
            if (listU.isEmpty()) {
                listU = (List) this.productInstanceMap.get(str).getPolicyIds().g(q1.i());
            }
            if (isSocalImagineKey() && this.policyMap.containsKey(REVIEW_IMPORTANT_DETAILS_SOCAL_POLICY_ID)) {
                listU = q1.j(listU);
                listU.add(REVIEW_IMPORTANT_DETAILS_SOCAL_POLICY_ID);
            }
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                Policy policy = this.policyMap.get((String) it.next());
                if (policy != null) {
                    arrayListI.add(new ReviewImportantDetailsPolicyItem(retrieveAllPolicyText(policy)));
                }
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public String getSalesLandingHeaderDescription() {
        return Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(this.passesResourceManager.getSalesLanding("description"), this.commonsEnvironment.getWebBaseUrl()), 63).toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public String getSalesLandingHeaderTitle() {
        return Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(this.passesResourceManager.getSalesLanding("title"), this.commonsEnvironment.getWebBaseUrl()), 63).toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesAddonAccessor
    @NotNull
    public List<SelectableAddonItem> getSelectableAddonItemList() {
        final ArrayList arrayList = new ArrayList();
        List<String> listFindPossibleAddons = findPossibleAddons(this.productInstanceMap.get(this.salesProductBeforeOptions.getProductInstanceIds().get(this.defaultAgeGroupId)));
        final String str = this.salesProductBeforeOptions.getProductInstanceIds().get(this.defaultAgeGroupId);
        final String str2 = this.selectedSalesProduct.getProductInstanceIds().get(this.defaultAgeGroupId);
        for (final AddonData addonData : this.addonDataMap.values()) {
            listFindPossibleAddons.forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.g
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$getSelectableAddonItemList$2(addonData, str2, str, arrayList, (String) obj);
                }
            });
        }
        arrayList.sort(new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return APSalesDataManagerImpl.d((SelectableAddonItem) obj, (SelectableAddonItem) obj2);
            }
        });
        return arrayList;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public SelectableGuestGroups getSelectableGuestGroups() {
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        ArrayList arrayListI3 = q1.i();
        for (Guest guest : this.guestList) {
            if (guest.getAge() == -1) {
                SelectableGuestWithAgeItem.Builder showUpdateAge = new SelectableGuestWithAgeItem.Builder(guest, null, null, this.productInstanceMap.get(this.selectedSalesProduct.getProductInstanceIds().get(getDefaultAgeGroupId())).getSku()).setShowUpdateAge(true);
                showUpdateAge.setShowAvatar(this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW).setEnabled(false);
                arrayListI3.add(showUpdateAge.build());
            } else {
                AgeGroup ageGroupFromAge = getAgeGroupFromAge(guest.getAge());
                SelectableGuestWithAgeItem.Builder showUpdateAge2 = new SelectableGuestWithAgeItem.Builder(guest, null, null, this.productInstanceMap.get(this.selectedSalesProduct.getProductInstanceIds().get(ageGroupFromAge.getKey())).getSku()).setAge(String.valueOf(guest.getAge())).setAgeGroup(ageGroupFromAge).setShowUpdateAge(false);
                showUpdateAge2.setShowAvatar(this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW).setEnabled(true);
                if (guest.getAge() < 3 || !this.partyMixMap.containsKey(ageGroupFromAge)) {
                    showUpdateAge2.setShowUpdateAge(true).setEnabled(false);
                    arrayListI3.add(showUpdateAge2.build());
                } else if (this.selectedGuestsMap.get(ageGroupFromAge).contains(guest)) {
                    showUpdateAge2.setChecked(true);
                    arrayListI.add(showUpdateAge2.build());
                } else if (this.remainingPartyMixMap.get(ageGroupFromAge).intValue() == 0) {
                    showUpdateAge2.setShowUpdateAge(true).setEnabled(false);
                    arrayListI3.add(showUpdateAge2.build());
                } else {
                    arrayListI2.add(showUpdateAge2.build());
                }
            }
        }
        return new SelectableGuestGroups(arrayListI, arrayListI2, arrayListI3);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getSelectedAddonIds(BaseAddonAccessor baseAddonAccessor) {
        HashSet hashSetG = w2.g();
        if (!(baseAddonAccessor instanceof SalesAddonAccessor)) {
            return "";
        }
        for (SelectableAddonItem selectableAddonItem : ((SalesAddonAccessor) baseAddonAccessor).getSelectableAddonItemList()) {
            if (selectableAddonItem.isSelected()) {
                hashSetG.add(selectableAddonItem.getAddonId());
            }
        }
        return !hashSetG.isEmpty() ? TextUtils.join(APCommerceConstants.COMMA, hashSetG) : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor
    public String getSelectedAffiliationId() {
        return this.selectedAffiliationId;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor
    public List<SelectedPassItem> getSelectedItems() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected List<String> getSelectedProductInstanceIdList() {
        return q1.l(new String[]{this.selectedSalesProduct.getProductInstanceIds().get(this.defaultAgeGroupId)});
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public int getSelectedProductItems() {
        return getSelectedProductInstanceIdList().size();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public SelectedTicketProducts getSelectedTicketProducts(ProductCategoryType productCategoryType) {
        Map<String, Price> cumulativePricing = getCumulativePricing();
        WebStoreId webStoreIdFindById = WebStoreId.findById(this.apCommerceConfiguration.getThemePark().getDisneyMobileStoreId());
        DestinationId destinationId = new DestinationId(this.apCommerceConfiguration.getThemePark().getDestinationId());
        SelectedTicketProducts.Builder builder = new SelectedTicketProducts.Builder();
        ArrayList arrayListI = q1.i();
        HashSet hashSetG = w2.g();
        Map<String, List<String>> mapT = t1.t();
        builder.setCombinedTotal(cumulativePricing.get("total_price")).setCombinedSubtotal(cumulativePricing.get("subtotal_price")).setCombinedTax(cumulativePricing.get("tax_price")).setTotalMonthlyPrice(cumulativePricing.get("monthly_price")).setTotalDownForMonthlyOption(cumulativePricing.get("down_payment")).setSessionId(this.sessionId).setWebStoreId(webStoreIdFindById).setDestinationId(destinationId).setDtiStoreId(this.apCommerceConfiguration.getThemePark().getContextId()).setSellableOnDate(this.sellableOnDate).setProductCategoryType(productCategoryType);
        Iterator it = this.selectedGuestsMap.a().iterator();
        while (it.hasNext()) {
            String str = this.selectedSalesProduct.getProductInstanceIds().get(((AgeGroup) ((Map.Entry) it.next()).getKey()).getKey());
            ProductInstance productInstance = this.productInstanceMap.get(str);
            DisplayNames displayNamesMakeDisplayNames = makeDisplayNames(productInstance);
            Map<String, Price> perItemPriceMap = getPerItemPriceMap(null, str);
            Price price = perItemPriceMap.get("subtotal_price");
            Price price2 = perItemPriceMap.get("tax_price");
            Price price3 = perItemPriceMap.get("total_price");
            Iterator it2 = it;
            Price price4 = perItemPriceMap.get("monthly_price");
            arrayListI.add(new SelectedTicketProducts.SelectedTicketProduct.Builder().setTicketDisplayNames(displayNamesMakeDisplayNames).setTicketPricing(new com.disney.wdpro.ticket_sales_base_lib.business.Pricing(price.getValue(), price2.getValue(), price3.getValue(), new BigDecimal(BigInteger.ZERO), productInstance.getPricing().d() ? ((Pricing) productInstance.getPricing().c()).getCurrency() : Price.SupportedCurrency.USD.getCurrency().getCurrencyCode(), true)).setProductInstanceId(productInstance.getId()).setMonthlyPrice(price4).setDownPayment(perItemPriceMap.get("down_payment")).setCategoryId(getCategoryId()).build());
            Iterable<String> iterable = (List) productInstance.getPolicyIds().g(q1.i());
            mapT.put(((DisplayNames.TicketTitle) displayNamesMakeDisplayNames.getTicketTitle().c()).getTitle(DisplayNameMap.Type.PLAIN_TEXT), getPolicyIdsFromGroup(iterable, "Terms of Use"));
            hashSetG.addAll(getPolicyIdsFromGroup(getPolicyIdsWithoutReservationRestriction(iterable), "Guest Policy"));
            it = it2;
        }
        builder.addPolicyWithLocation(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS, getPolicyStringWithHeaders(mapT));
        builder.addPolicyWithLocation(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS, getPolicyString(hashSetG));
        Iterator it3 = arrayListI.iterator();
        while (it3.hasNext()) {
            builder.addSelectedTicketProduct((SelectedTicketProducts.SelectedTicketProduct) it3.next());
        }
        return builder.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public Map<String, Object[]> getSkuCount() {
        return Collections.EMPTY_MAP;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public ArrayList<TicketItem> getTicketItems() {
        ArrayList<TicketItem> arrayListI = q1.i();
        for (Map.Entry entry : this.selectedGuestsMap.a()) {
            AgeGroup ageGroup = (AgeGroup) entry.getKey();
            Guest guest = (Guest) entry.getValue();
            String str = this.selectedSalesProduct.getProductInstanceIds().get(ageGroup.getKey());
            TicketItem.TicketItemBuilder ticketItemBuilderWithAgeGroup = new TicketItem.TicketItemBuilder().setIsConnectedGuest(guest.isConnectedGuest()).withProductInstanceId(str).withCategoryId("AnnualPass").withDtiStoreId(this.apCommerceConfiguration.getThemePark().getContextId()).withAvatarImageUrl(guest.getAvatarURL()).withAffiliationType(getAffiliationType()).withGuestName(new PersonName((String) null, guest.getFirstName(), (String) null, guest.getLastName(), (String) null)).withAgeGroup(com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup.findByCategory(ageGroup.getKey()));
            if (guest.getBirthdate() != null) {
                ticketItemBuilderWithAgeGroup.withBirthdate(guest.getBirthdate());
            }
            Set<String> setKeySet = guest.getProfileIdMap().keySet();
            if (setKeySet.contains("swid")) {
                ticketItemBuilderWithAgeGroup.withGuestInfo("swid", guest.getProfileId("swid"));
            } else {
                if (setKeySet.contains("xid")) {
                    ticketItemBuilderWithAgeGroup.withGuestInfo("xid", guest.getProfileId("xid"));
                    ticketItemBuilderWithAgeGroup.withXid(guest.getProfileId("xid"));
                }
                if (setKeySet.contains("guid")) {
                    ticketItemBuilderWithAgeGroup.withGuestInfo("guid", guest.getProfileId("guid"));
                }
            }
            if (this.guestToDemographicDataMap.containsKey(guest)) {
                ticketItemBuilderWithAgeGroup.withDemographicData(this.guestToDemographicDataMap.get(guest));
            }
            arrayListI.add(ticketItemBuilderWithAgeGroup.build());
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.DemographicDataAccessor
    public x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.DemographicDataAccessor
    public WebStoreId getWebStoreId() {
        return WebStoreId.findById(this.apCommerceConfiguration.getThemePark().getDisneyMobileStoreId());
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public boolean hasAddonOption() {
        clearSelectedAddons();
        return !findPossibleAddons(this.productInstanceMap.get(this.salesProductBeforeOptions.getProductInstanceIds().get(this.defaultAgeGroupId))).isEmpty();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public boolean hasReviewedImportantDetails() {
        return this.importantDetailsReviewed;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.EligibilityAccessor
    public boolean isEligibleForMonthlyPayment() {
        String str;
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPSalesMonthlyPayment", Boolean.class)) && (str = this.selectedSalesProduct.getProductInstanceIds().get(this.defaultAgeGroupId)) != null) {
            return this.productInstanceMap.get(str).isMonthlyPaymentEligible();
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public boolean isResidentCheckboxAccepted() {
        return this.residentCheckboxAccepted;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public boolean isReviewImportantDetailsAccepted() {
        return this.reviewImportantDetailsAccepted;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected boolean productMapContains(String str) {
        return this.sellableProductMap.containsKey(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent recreateResponse() {
        SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent = new SelectPassWithFetchDataAccessor.SelectPassResponseEvent();
        List<SellableProduct> list = this.sellableProductMap.get(this.selectedAffiliationId);
        selectPassResponseEvent.setResult(new SelectPassWithFetchDataAccessor.SelectPassResponse(generateSellablePassData(list), getCurrentAffiliationTitle(), this.selectedAffiliationId, this.blockoutConfiguration, list == null || list.isEmpty()));
        return selectPassResponseEvent;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public void resetGuestList() {
        clearCachedData();
        this.payMonthly = true;
        if (isDLR()) {
            this.guestList = generateGuestList(null);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ProfileDataAccessor
    public void restoreLoginData(Profile profile) {
        this.birthdate = profile.getDateOfBirth();
        DemographicData.DemographicDataBuilder demographicDataBuilderWithAddress = DemographicData.DemographicDataBuilder.getInstance().withName(profile.getName()).withEmail(profile.getEmail()).withAddress(profile.getBillingAddress());
        if (!com.disney.wdpro.commons.utils.d.a(profile.getPhones())) {
            demographicDataBuilderWithAddress.withPhone((Phone) profile.getPhones().get(0));
        }
        this.loggedInUserData = demographicDataBuilderWithAddress.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public void selectProduct(String str) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor
    public void setGuestForChangeAge(Guest guest) {
        this.updateAgeGuest = guest;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public void setImportantDetailsReviewed(boolean z) {
        this.importantDetailsReviewed = z;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangeAgeDataAccessor
    public void setNewBirthDate(Guest guest, String str) {
        guest.setAge(calculateAge(str), str);
        if (this.guestToDemographicDataMap.containsKey(guest)) {
            DemographicData demographicData = this.guestToDemographicDataMap.get(guest);
            DemographicData.DemographicDataBuilder demographicDataBuilderWithPhone = DemographicData.DemographicDataBuilder.getInstance().withShouldUseMasterData(demographicData.isUsingMasterData()).withName(demographicData.getName()).withAddress(demographicData.getAddress()).withEmail(demographicData.getEmail()).withPhone(demographicData.getPhone());
            SimpleDateFormat simpleDateFormatY = new x().y();
            Calendar calendar = Calendar.getInstance();
            try {
                calendar.setTime(simpleDateFormatY.parse(guest.getBirthdate()));
                demographicDataBuilderWithPhone.withBirthdate(calendar);
            } catch (ParseException e) {
                e.toString();
                demographicDataBuilderWithPhone.withBirthdate(demographicData.getBirthDate());
            }
            this.guestToDemographicDataMap.put(guest, demographicDataBuilderWithPhone.build());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor
    public void setPayMonthly(boolean z) {
        if (isEligibleForMonthlyPayment()) {
            this.payMonthly = z;
        } else {
            this.payMonthly = false;
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public void setProductIdForAssociation(String str) {
        for (SellableProduct sellableProduct : this.sellableProductMap.get(this.selectedAffiliationId)) {
            if (sellableProduct.getProductTypeId().equals(str)) {
                this.salesProductBeforeOptions = new SalesProduct(sellableProduct);
                this.selectedSalesProduct = new SalesProduct(sellableProduct);
                return;
            }
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public void setResidentCheckboxAccepted(boolean z) {
        this.residentCheckboxAccepted = z;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor
    public void setReviewImportantDetailsAccepted(boolean z) {
        this.reviewImportantDetailsAccepted = z;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public void setSessionId(String str) {
        this.sessionId = str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangeAgeDataAccessor
    public void updateFriendsAndFamily(Guest guest) {
        com.disney.wdpro.friendsservices.model.Friend friend = new com.disney.wdpro.friendsservices.model.Friend(guest.getFirstName(), guest.getLastName(), (String) null, GroupClassificationType.TRAVELLING_PARTY);
        friend.setAccessClassification(AccessClassificationType.PLAN_VIEW_ALL);
        friend.setDateOfBirth(guest.getBirthdate());
        friend.setGuid(guest.getProfileId("guid"));
        try {
            this.friendApiClient.updateManagedFriend(friend);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.PartyMixDataAccessor
    public void updatePartyMix(QuantitySelectorItem quantitySelectorItem) {
        int value = quantitySelectorItem.getValue();
        AgeGroup ageGroup = quantitySelectorItem.getAgeGroup();
        if (value == 0 && this.partyMixMap.containsKey(ageGroup)) {
            this.partyMixMap.remove(ageGroup);
        } else if (value != 0) {
            this.partyMixMap.put(ageGroup, Integer.valueOf(value));
        }
        this.remainingPartyMixMap = t1.u(this.partyMixMap);
        this.selectedGuestsMap.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public void updateProductInstanceIdWithAddons(String str, Set<String> set) {
        ProductInstance productInstance = this.productInstanceMap.get(this.salesProductBeforeOptions.getProductInstanceIds().get(this.defaultAgeGroupId));
        saveSelectedAddon(set);
        if (this.selectedAddons.isEmpty()) {
            for (Map.Entry<String, ProductInstance> entry : this.productInstanceMap.entrySet()) {
                if (entry.getValue().getProductTypeId().equals(this.salesProductBeforeOptions.getProductTypeId()) && !entry.getValue().getAddOns().d()) {
                    updateProductInstanceIds(productInstance, entry);
                }
            }
            return;
        }
        for (Map.Entry<String, ProductInstance> entry2 : this.productInstanceMap.entrySet()) {
            if (entry2.getValue().getProductTypeId().equals(this.salesProductBeforeOptions.getProductTypeId()) && entry2.getValue().getAddOns().d() && ((List) entry2.getValue().getAddOns().c()).equals(new ArrayList(this.selectedAddons))) {
                updateProductInstanceIds(productInstance, entry2);
            }
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor
    public void updateSelectedAffiliationId(String str) {
        this.selectedAffiliationId = str;
    }
}
