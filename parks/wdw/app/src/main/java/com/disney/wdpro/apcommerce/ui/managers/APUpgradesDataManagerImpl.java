package com.disney.wdpro.apcommerce.ui.managers;

import android.text.TextUtils;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.analytics.ProductStringBuilder;
import com.disney.wdpro.apcommerce.exceptions.ApUpgradeRequiredKeyNotFoundException;
import com.disney.wdpro.apcommerce.exceptions.UpgradableEntitlementMissingException;
import com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.AffiliationItem;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestGroups;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.ui.model.UpgradeData;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.Name;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.AssignedGuest;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.evas.UpgradeProduct;
import com.google.common.base.s;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class APUpgradesDataManagerImpl extends EntitlementAssociationDataManager implements APUpgradesDataManager {
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private String birthdate;
    private DefaultUpgradeInfo defaultUpgradeInfo;
    private boolean isBundle;
    private final PassesResourceManager passesResourceManager;
    private String profileName;
    private Map<AddonData, List<SelectableGuestItem>> selectedAddonDataToSelectableGuestListMap;
    Set<String> selectedAddons;
    private final Comparator<String> selectedListComparator;
    private Map<String, String> selectedVisualIdToAffiliationIdMap;
    private final Comparator<AffiliationItem> sortAffiliationsByPriority;
    private List<SelectableGuestItem> unselectableItems;
    private Map<String, UpgradeData> upgradeDataMap;
    private UserApiClient userApiClient;

    private final class DefaultUpgradeInfo {
        private final String affiliationID;
        private final String productID;
        private final String productName;
        private final String visualID;

        DefaultUpgradeInfo(String str, String str2, String str3) {
            String text;
            this.visualID = str;
            this.productID = str2;
            this.affiliationID = str3;
            Map<String, ProductInstance> map = APUpgradesDataManagerImpl.this.productInstanceMap;
            if (map != null) {
                text = APUpgradesDataManagerImpl.this.getEntitlementName(map.get(str2), APUpgradesDataManagerImpl.this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText();
            } else {
                text = null;
            }
            this.productName = text;
        }

        public String toString() {
            return String.format("Default product to Upgrade to: Product ID[%s] \n Product Name [%s] \n Affiliation [%s]", this.productID, this.productName, this.affiliationID);
        }
    }

    @Inject
    public APUpgradesDataManagerImpl(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, APCommerceResourceProvider aPCommerceResourceProvider, AvatarApiClient avatarApiClient, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, UserApiClient userApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, PassesResourceManager passesResourceManager, com.disney.wdpro.commons.utils.a aVar) {
        super(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, avatarApiClient, authenticationManager, profileManager, xVar, remoteConfiguration, jVar);
        this.isBundle = false;
        this.selectedAddons = new HashSet();
        Comparator<String> comparator = new Comparator<String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                Guest guest = ((UpgradeData) APUpgradesDataManagerImpl.this.upgradeDataMap.get(str)).getGuest();
                Guest guest2 = ((UpgradeData) APUpgradesDataManagerImpl.this.upgradeDataMap.get(str2)).getGuest();
                if (guest.isLoggedInUser() && !guest2.isLoggedInUser()) {
                    return -1;
                }
                if (!guest2.isLoggedInUser() || guest.isLoggedInUser()) {
                    return guest.getFullName().compareToIgnoreCase(guest2.getFullName()) != 0 ? guest.getFullName().compareToIgnoreCase(guest2.getFullName()) : str.compareTo(str2);
                }
                return 1;
            }
        };
        this.selectedListComparator = comparator;
        this.sortAffiliationsByPriority = new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.k
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.lambda$new$0((AffiliationItem) obj, (AffiliationItem) obj2);
            }
        };
        this.selectedVisualIdToBaseProductInstanceIdMap = t1.A(comparator);
        this.upgradeDataMap = t1.t();
        this.selectedVisualIdToAffiliationIdMap = t1.t();
        this.unselectableItems = q1.i();
        this.userApiClient = userApiClient;
        this.passesResourceManager = passesResourceManager;
        this.appVersionUtils = aVar;
    }

    public static /* synthetic */ void a(List list, String str) {
        if (list.contains(str)) {
            return;
        }
        list.add(str);
    }

    private String addSelectionForPurchase(String str) {
        s.t(this.selectedVisualIdForAssociation, "Visual ID not set for association");
        addSelectionForPurchase(this.selectedVisualIdForAssociation, str, this.selectedAffiliationId);
        String str2 = this.selectedVisualIdForAssociation;
        this.selectedVisualIdForAssociation = null;
        return str2;
    }

    private void applyLockedWaterParkAndSportsSelections() {
        List<SelectableGuestItem> value;
        Iterator<Map.Entry<AddonData, List<SelectableGuestItem>>> it = this.selectedAddonDataToSelectableGuestListMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<AddonData, List<SelectableGuestItem>> next = it.next();
            if (APCommerceConstants.WATER_PARK_AND_SPORTS_ADDON_ID.equals(next.getKey().getId())) {
                value = next.getValue();
                break;
            }
        }
        if (value == null) {
            return;
        }
        for (SelectableGuestItem selectableGuestItem : value) {
            if (!selectableGuestItem.isEnabled() && selectableGuestItem.isChecked()) {
                selectableGuestItem.updateProductAddonIds(Boolean.TRUE, APCommerceConstants.WATER_PARK_AND_SPORTS_ADDON_ID);
                updateProductInstanceIdWithAddons(selectableGuestItem.getVisualId(), selectableGuestItem.getProductAddonIds());
            }
        }
    }

    public static /* synthetic */ int c(Map map, AffiliationItem affiliationItem, AffiliationItem affiliationItem2) {
        Affiliation affiliation = (Affiliation) map.get(affiliationItem.getId());
        Affiliation affiliation2 = (Affiliation) map.get(affiliationItem2.getId());
        if (affiliation == null && affiliation2 == null) {
            return 0;
        }
        if (affiliation == null) {
            return 1;
        }
        if (affiliation2 == null) {
            return -1;
        }
        return Integer.compare(affiliation.getPriorityOrder(), affiliation2.getPriorityOrder());
    }

    private String changeAgeGroupById(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str2.contains(APCommerceConstants.ADULT) && str3.contains(APCommerceConstants.CHILD)) {
            str = str4.replace(str5, str6);
        }
        return (str2.contains(APCommerceConstants.CHILD) && str3.contains(APCommerceConstants.ADULT)) ? str4.replace(str6, str5) : str;
    }

    private String changeProductIdAgeGroupByUpgradeProductList(String str, UpgradeProduct upgradeProduct) {
        return changeAgeGroupById(str, str, upgradeProduct.getId(), str, APCommerceConstants.ADULT, APCommerceConstants.CHILD);
    }

    private List<AnnualPassItem> createAnnualPassItems(final String str, List<UpgradeProduct> list) {
        if (list == null) {
            return q1.i();
        }
        return g0.q(list).y(new com.google.common.base.k<UpgradeProduct, AnnualPassItem>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl.3
            /* JADX WARN: Code duplicated, block: B:39:0x0124  */
            public AnnualPassItem apply(UpgradeProduct upgradeProduct) {
                Map<String, ProductInstance> map;
                if (upgradeProduct == null || (map = APUpgradesDataManagerImpl.this.productInstanceMap) == null || map.get(upgradeProduct.getId()) == null) {
                    return null;
                }
                ProductInstance productInstance = APUpgradesDataManagerImpl.this.productInstanceMap.get(upgradeProduct.getId());
                APUpgradesDataManagerImpl aPUpgradesDataManagerImpl = APUpgradesDataManagerImpl.this;
                String text = aPUpgradesDataManagerImpl.getEntitlementName(productInstance, aPUpgradesDataManagerImpl.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText();
                if (text.isEmpty() || !productInstance.getPricing().d()) {
                    return null;
                }
                boolean z = APUpgradesDataManagerImpl.this.hasBlockoutDates(productInstance.getProductTypeId()) || APUpgradesDataManagerImpl.this.getStaticCalendarFeature(productInstance.getProductTypeId()).d();
                AnnualPassItem.Builder webBaseUrl = new AnnualPassItem.Builder(productInstance.getId()).setName(text).setProductTypeId(productInstance.getProductTypeId()).setAnnualPassIconResId(APUpgradesDataManagerImpl.this.apCommerceResourceProvider.provideAnnualPassIconResId()).setSubtotalPrice(upgradeProduct.getSubTotalPrice().toString()).showCalendarClosures(APUpgradesDataManagerImpl.this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR).setBlockoutDates(z).setSoldOut(productInstance.isSoldOut()).setProductCategoryType(ProductCategoryType.ANNUAL_PASS_UPGRADE).setWebBaseUrl(APUpgradesDataManagerImpl.this.commonsEnvironment.getWebBaseUrl());
                if (productInstance.getFeatureIds() != null) {
                    String featureDescription = APUpgradesDataManagerImpl.this.getFeatureDescription((List) productInstance.getFeatureIds().g(q1.i()), "Admission Days");
                    String brick = APUpgradesDataManagerImpl.this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.NO_BLOCKOUT_DATES);
                    if (!z) {
                        featureDescription = brick;
                    } else if (featureDescription.isEmpty()) {
                        if (APUpgradesDataManagerImpl.this.isWDW()) {
                            featureDescription = APCommerceConstants.BLANK_SPACE;
                        }
                    } else if (featureDescription.equals("365")) {
                        featureDescription = brick;
                    } else {
                        featureDescription = featureDescription + " Days of Admission";
                    }
                    webBaseUrl.setAdmissionDays(featureDescription);
                    webBaseUrl.setTicketValue(APCommerceConstants.DOLLAR_SIGN + ((UpgradeData) APUpgradesDataManagerImpl.this.upgradeDataMap.get(str)).getCurrentTicketValue());
                }
                if (productInstance.getPolicyIds() != null) {
                    List list2 = (List) productInstance.getPolicyIds().g(q1.i());
                    APUpgradesDataManagerImpl aPUpgradesDataManagerImpl2 = APUpgradesDataManagerImpl.this;
                    webBaseUrl.setDisclaimersAndPolicies(aPUpgradesDataManagerImpl2.getPolicyString(aPUpgradesDataManagerImpl2.getPolicyIdsFromGroup(list2, "Terms of Use")));
                }
                if (upgradeProduct.isMonthlyPaymentEligible()) {
                    webBaseUrl.setMonthlyPaymentElegible(Boolean.TRUE.equals(APUpgradesDataManagerImpl.this.remoteConfiguration.getAsType("enableAPUpgradesMonthlyPayment", Boolean.class)) && upgradeProduct.isMonthlyPaymentEligible()).setPricePerMonth(upgradeProduct.getPricePerMonth().toString());
                    webBaseUrl.setDeposit(upgradeProduct.getDeposit().toString());
                }
                if (APUpgradesDataManagerImpl.this.descriptionMap.containsKey(productInstance.getProductTypeId() + "-mobileListDescription")) {
                    webBaseUrl.setAdmissionBenefits(APUpgradesDataManagerImpl.this.getDescriptions(productInstance.getProductTypeId() + "-mobileListDescription"));
                }
                webBaseUrl.setThemePark(APUpgradesDataManagerImpl.this.apCommerceConfiguration.getThemePark());
                return webBaseUrl.build();
            }
        }).k(u.j()).x(this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.DLR) ? AnnualPassItem.getPriceComparator() : AnnualPassItem.getReversePriceComparator());
    }

    public static /* synthetic */ int d(AddonData addonData, AddonData addonData2) {
        return addonData.getMobilePriorityOrder() - addonData2.getMobilePriorityOrder();
    }

    private void evaluateAddons(String str, ProductInstance productInstance) {
        if (this.selectedAddons.isEmpty()) {
            NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
            if (navigableMap != null) {
                navigableMap.put(str, productInstance.getId());
                return;
            }
            return;
        }
        Map<String, ProductInstance> map = this.productInstanceMap;
        if (map != null) {
            for (Map.Entry<String, ProductInstance> entry : map.entrySet()) {
                String category = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : AgeGroup.ALL_AGES.getCategory();
                if (entry.getValue().getProductTypeId().equals(productInstance.getProductTypeId()) && entry.getValue().getAddOns().d() && ((List) entry.getValue().getAddOns().c()).equals(new ArrayList(this.selectedAddons)) && entry.getValue().getAgeGroup().d() && ((String) entry.getValue().getAgeGroup().c()).equals(category)) {
                    ProductInstance value = entry.getValue();
                    boolean zIsMonthlyPaymentEligible = productInstance.isMonthlyPaymentEligible();
                    boolean zIsMonthlyPaymentEligible2 = value.isMonthlyPaymentEligible();
                    if ((zIsMonthlyPaymentEligible && zIsMonthlyPaymentEligible2) || (!zIsMonthlyPaymentEligible && !zIsMonthlyPaymentEligible2)) {
                        NavigableMap<String, String> navigableMap2 = this.selectedVisualIdToProductInstanceIdMap;
                        if (navigableMap2 != null) {
                            navigableMap2.put(str, value.getId());
                        }
                    }
                }
            }
        }
    }

    private List<String> findPossibleAddons(ProductInstance productInstance) {
        final ArrayList arrayList = new ArrayList();
        for (ProductInstance productInstance2 : this.productInstanceMap.values()) {
            if (productInstance2.getProductTypeId().equals(productInstance.getProductTypeId()) && productInstance2.getAddOns().d()) {
                ((List) productInstance2.getAddOns().c()).forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.o
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        APUpgradesDataManagerImpl.a(arrayList, (String) obj);
                    }
                });
            }
        }
        return arrayList;
    }

    private SelectableGuestItem findSelectedGuest(String str, List<SelectableGuestItem> list) {
        for (SelectableGuestItem selectableGuestItem : list) {
            if (selectableGuestItem.getVisualId().equalsIgnoreCase(str)) {
                return selectableGuestItem;
            }
        }
        return null;
    }

    private UpgradeProduct findUpgradeProductByVisualIdAndProductInstanceId(String str, String str2) {
        UpgradeData upgradeData = this.upgradeDataMap.get(str);
        if (upgradeData.getUpgradeProducts() == null) {
            return null;
        }
        String strChangeProductIdAgeGroupByUpgradeProductList = str2;
        for (List<UpgradeProduct> list : upgradeData.getUpgradeProducts().values()) {
            for (UpgradeProduct upgradeProduct : list) {
                if (isWDW()) {
                    strChangeProductIdAgeGroupByUpgradeProductList = changeProductIdAgeGroupByUpgradeProductList(str2, list.get(0));
                }
                if (upgradeProduct.getId().equals(strChangeProductIdAgeGroupByUpgradeProductList)) {
                    return upgradeProduct;
                }
            }
        }
        return null;
    }

    private List<AnnualPassItem> generateAnnualPassUpgradesData(String str, List<EntitlementData> list) throws ApUpgradeRequiredKeyNotFoundException {
        generateUpgradeDataMapAndUnselectableItems(str, list);
        this.selectedAffiliationId = getTopPriorityAffiliationIdWithUpgradableProducts(str);
        return createAnnualPassItems(str, getBaseUpgradeProduct(str));
    }

    private List<UpgradeProduct> getBaseUpgradeProduct(String str) {
        ArrayList arrayListI = q1.i();
        for (UpgradeProduct upgradeProduct : this.upgradeDataMap.get(str).getUpgradeProducts().get(this.selectedAffiliationId)) {
            if (upgradeProduct.isBase()) {
                arrayListI.add(upgradeProduct);
            }
        }
        return arrayListI;
    }

    private void getBundleIdFromEntitlementId(final List<EntitlementData> list) {
        try {
            EntitlementData entitlementData = list.get(IntStream.range(0, list.size()).filter(new IntPredicate() { // from class: com.disney.wdpro.apcommerce.ui.managers.j
                @Override // java.util.function.IntPredicate
                public final boolean test(int i) {
                    return this.a.lambda$getBundleIdFromEntitlementId$1(list, i);
                }
            }).findFirst().orElse(-1));
            if (entitlementData != null) {
                this.isBundle = entitlementData.isBundle();
            }
        } catch (IndexOutOfBoundsException unused) {
            this.isBundle = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFriendlyNameForAnalytics(String str) {
        Map<String, ProductInstance> map = this.productInstanceMap;
        if (map != null) {
            return ((Name) map.get(str).getNames().get("standardName")).getText();
        }
        return null;
    }

    private String getTopPriorityAffiliationIdWithUpgradableProducts(String str) {
        final Map<String, Affiliation> map = this.affiliationMap;
        if (com.disney.wdpro.commons.utils.d.b(map)) {
            return getTopPriorityAffiliationId();
        }
        UpgradeData upgradeData = this.upgradeDataMap.get(str);
        if (upgradeData == null || com.disney.wdpro.commons.utils.d.b(upgradeData.getUpgradeProducts())) {
            return getTopPriorityAffiliationId();
        }
        ArrayList<AffiliationItem> arrayListI = q1.i();
        for (Map.Entry<String, Affiliation> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                arrayListI.add(new AffiliationItem(entry.getKey(), "", "", false));
            }
        }
        Collections.sort(arrayListI, new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return APUpgradesDataManagerImpl.c(map, (AffiliationItem) obj, (AffiliationItem) obj2);
            }
        });
        for (AffiliationItem affiliationItem : arrayListI) {
            if (!com.disney.wdpro.commons.utils.d.a(upgradeData.getUpgradeProducts().get(affiliationItem.getId()))) {
                return affiliationItem.getId();
            }
        }
        return getTopPriorityAffiliationId();
    }

    private void handleAffiliationErrors(ListOfEntitlementsResponse listOfEntitlementsResponse) {
        if (listOfEntitlementsResponse.getAffiliations() != null) {
            ArrayList arrayListI = q1.i();
            for (Map.Entry entry : listOfEntitlementsResponse.getAffiliations().entrySet()) {
                if (y.b(((Affiliation) entry.getValue()).getName())) {
                    arrayListI.add((String) entry.getKey());
                }
            }
            Iterator it = arrayListI.iterator();
            while (it.hasNext()) {
                listOfEntitlementsResponse.getAffiliations().remove((String) it.next());
            }
        }
    }

    private void handleAffiliationsWithNoUpgradablePasses(ListOfEntitlementsResponse listOfEntitlementsResponse) {
        EntitlementData entitlementData;
        if (listOfEntitlementsResponse.getAffiliations() != null) {
            ArrayList arrayListI = q1.i();
            Iterator it = listOfEntitlementsResponse.getEntitlements().iterator();
            do {
                if (!it.hasNext()) {
                    entitlementData = null;
                    break;
                }
                entitlementData = (EntitlementData) it.next();
            } while (!entitlementData.getVisualId().equals(this.selectedVisualIdForAssociation));
            if (entitlementData != null) {
                for (Map.Entry entry : listOfEntitlementsResponse.getAffiliations().entrySet()) {
                    if (!entitlementData.getUpgradeProducts().containsKey(entry.getKey())) {
                        arrayListI.add(entry);
                    }
                }
                listOfEntitlementsResponse.getAffiliations().entrySet().removeAll(arrayListI);
            }
        }
    }

    private boolean hasWaterParkUsageApplied(EntitlementData entitlementData) {
        if (entitlementData.getUseCount() > 0 && entitlementData.getNumDays() > 0) {
            try {
                if (Integer.parseInt(entitlementData.getWaterParkDaysRemaining()) < entitlementData.getNumDays()) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    private boolean isEntitlementUpgradable(List<EntitlementData> list) {
        return g0.q(list).d(new t<EntitlementData>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl.2
            public boolean apply(EntitlementData entitlementData) {
                return entitlementData != null && entitlementData.getVisualId().equals(APUpgradesDataManagerImpl.this.selectedVisualIdForAssociation) && entitlementData.isUpgradable() && !entitlementData.getUpgradeProducts().isEmpty();
            }
        });
    }

    private boolean isItemAddedForPurchase(String str) {
        return this.selectedVisualIdToBaseProductInstanceIdMap.containsKey(str) && this.selectedVisualIdToAffiliationIdMap.containsKey(str);
    }

    private boolean isSelectableGuestChecked(String str, String str2) {
        String str3 = this.selectedVisualIdToBaseProductInstanceIdMap.get(str2);
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        String str4 = navigableMap != null ? navigableMap.get(str2) : "";
        Map<String, ProductInstance> map = this.productInstanceMap;
        List list = map != null ? (List) map.get(str3).getAddOns().g(q1.i()) : null;
        Map<String, ProductInstance> map2 = this.productInstanceMap;
        List list2 = map2 != null ? (List) map2.get(str4).getAddOns().g(q1.i()) : null;
        list2.removeAll(list);
        return list2.contains(str);
    }

    private boolean isSelectedPassAvailable(String str, UpgradeData upgradeData) {
        Iterator<UpgradeProduct> it = upgradeData.getUpgradeProducts().get(this.selectedAffiliationId).iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getId().equals(str)) {
                z = true;
            }
        }
        return z;
    }

    private boolean isVisualIdUpgradableToDefaultUpgradeInfo(String str) {
        UpgradeData upgradeData;
        List<UpgradeProduct> list;
        if (this.defaultUpgradeInfo == null || (upgradeData = this.upgradeDataMap.get(str)) == null || (list = upgradeData.getUpgradeProducts().get(this.defaultUpgradeInfo.affiliationID)) == null) {
            return false;
        }
        if (!isWDW()) {
            if (!upgradeData.getUpgradeProducts().containsKey(this.defaultUpgradeInfo.affiliationID)) {
                return false;
            }
            Iterator<UpgradeProduct> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getId().equals(this.defaultUpgradeInfo.productID)) {
                    return true;
                }
            }
            return false;
        }
        BigDecimal bigDecimal = new BigDecimal(0);
        String strChangeProductIdAgeGroupByUpgradeProductList = changeProductIdAgeGroupByUpgradeProductList(this.defaultUpgradeInfo.productID, list.get(0));
        if (!isSelectedPassAvailable(strChangeProductIdAgeGroupByUpgradeProductList, upgradeData)) {
            return false;
        }
        Map<String, ProductInstance> map = this.productInstanceMap;
        if (map != null) {
            for (ProductInstance productInstance : map.values()) {
                if (productInstance.getId().equals(strChangeProductIdAgeGroupByUpgradeProductList) && productInstance.getPricing().d()) {
                    bigDecimal = new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal());
                }
            }
        }
        return bigDecimal.compareTo(new BigDecimal(upgradeData.getCurrentTicketValue())) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAddonDataToGuestItemListMap$5(AddonData addonData, UpgradeData upgradeData, String str, String str2, List list, String str3) {
        if (str3.equals(addonData.getId())) {
            SelectableGuestItem.Builder builder = new SelectableGuestItem.Builder(upgradeData.getGuest(), str, upgradeData.getEntitlementName(), upgradeData.getSku());
            if (this.selectedVisualIdToProductInstanceIdMap != null) {
                if (APCommerceConstants.WATER_PARK_AND_SPORTS_ADDON_ID.equals(addonData.getId()) && upgradeData.isWaterParkUsageApplied()) {
                    builder.setChecked(true).setEnabled(false);
                } else {
                    builder.setChecked(isSelectableGuestChecked(addonData.getId(), str)).setEnabled(true);
                }
                builder.setValueApplied(str2).setProductAddonIds(w2.h((Iterable) this.productInstanceMap.get(this.selectedVisualIdToProductInstanceIdMap.get(str)).getAddOns().g(q1.i()))).setShowAvatar(isWDW());
                list.add(builder.build());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getBundleIdFromEntitlementId$1(List list, int i) {
        return ((EntitlementData) list.get(i)).getVisualId().equalsIgnoreCase(this.selectedVisualIdForAssociation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$new$0(AffiliationItem affiliationItem, AffiliationItem affiliationItem2) {
        return this.affiliationMap.get(affiliationItem.getId()).getPriorityOrder() - this.affiliationMap.get(affiliationItem2.getId()).getPriorityOrder();
    }

    private boolean minAppVersionForTep3Enabled() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTEP3", String.class), false);
    }

    private void printCart() {
        this.selectedVisualIdToBaseProductInstanceIdMap.isEmpty();
        for (String str : this.selectedVisualIdToBaseProductInstanceIdMap.keySet()) {
            this.selectedVisualIdToBaseProductInstanceIdMap.get(str);
            s.e(!y.b(this.selectedVisualIdToAffiliationIdMap.get(str)), "No affiliation info found for visual id in cart.");
        }
    }

    private void removeSelectionForPurchase(String str) {
        if (this.selectedVisualIdToBaseProductInstanceIdMap.containsKey(str)) {
            this.selectedVisualIdToBaseProductInstanceIdMap.remove(str);
        }
        if (this.selectedVisualIdToAffiliationIdMap.containsKey(str)) {
            this.selectedVisualIdToAffiliationIdMap.remove(str);
        }
        printCart();
    }

    private void saveSelectedAddon(Set<String> set) {
        if (set.isEmpty()) {
            this.selectedAddons = new HashSet();
        } else {
            this.selectedAddons = set;
        }
    }

    private boolean toIncludeInUnselectableItems(boolean z) {
        return isDLR() && minAppVersionForTep3Enabled() && (isBundle() != z);
    }

    protected boolean areAssignedGuestNamesPresent(EntitlementData entitlementData) {
        if (!entitlementData.getAssignedGuest().d()) {
            return false;
        }
        AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
        return (assignedGuest.getProfileIdentifierType().d() && ((String) assignedGuest.getProfileIdentifierType().c()).equals(com.disney.wdpro.async_messaging.salesforce.b.KEY_SWID) && assignedGuest.getProfileId().d() && ((String) assignedGuest.getProfileId().c()).equals(this.swid)) || assignedGuest.getFirstName().d() || assignedGuest.getLastName().d() || assignedGuest.getNickname().d();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public String buildAnalyticsProductString() {
        return g0.q(getSkuCount().values()).y(new com.google.common.base.k<Object[], String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APUpgradesDataManagerImpl.4
            public String apply(Object[] objArr) {
                Map<String, ProductInstance> map;
                if (objArr != null) {
                    String str = (String) objArr[0];
                    int iIntValue = ((Integer) objArr[1]).intValue();
                    if (str != null) {
                        APUpgradesDataManagerImpl aPUpgradesDataManagerImpl = APUpgradesDataManagerImpl.this;
                        NavigableMap<String, String> navigableMap = aPUpgradesDataManagerImpl.selectedVisualIdToProductInstanceIdMap;
                        ProductInstance productInstance = (navigableMap == null || (map = aPUpgradesDataManagerImpl.productInstanceMap) == null) ? null : map.get(navigableMap.get(str));
                        UpgradeData upgradeData = (UpgradeData) APUpgradesDataManagerImpl.this.upgradeDataMap.get(str);
                        if (productInstance != null && upgradeData != null) {
                            ProductStringBuilder productStringBuilder = new ProductStringBuilder(productInstance.getSku());
                            productStringBuilder.units(iIntValue);
                            productStringBuilder.setPassFriendlyName(APUpgradesDataManagerImpl.this.getFriendlyNameForAnalytics(upgradeData.getProductInstanceId()));
                            if (productInstance.getPricing().d()) {
                                productStringBuilder.price(APUpgradesDataManagerImpl.this.buildTotalRevenueForApUpgrade(upgradeData.getCurrentTicketValue(), ((Pricing) productInstance.getPricing().c()).getTotal(), iIntValue));
                                productStringBuilder.changeType(ProductStringBuilder.PassChangeType.getChangeType(new BigDecimal(upgradeData.getCurrentTicketValue()), new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal())));
                            }
                            return productStringBuilder.build();
                        }
                    }
                }
                return null;
            }
        }).k(u.j()).t(EvasBaseDataManager.PRODUCT_STRING_JOINER);
    }

    public String buildTotalRevenueForApUpgrade(String str, String str2, int i) {
        return new BigDecimal(str2).subtract(new BigDecimal(str)).multiply(BigDecimal.valueOf(i)).toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesGuestSelectionDataAccessor
    public String changeItemSelectionState(String str) {
        APUpgradesDataManagerImpl aPUpgradesDataManagerImpl;
        if (isItemAddedForPurchase(str)) {
            removeSelectionForPurchase(str);
            return "";
        }
        if (!isVisualIdUpgradableToDefaultUpgradeInfo(str)) {
            return "";
        }
        String strChangeAgeGroupById = this.defaultUpgradeInfo.productID;
        if (isWDW()) {
            UpgradeData upgradeData = this.upgradeDataMap.get(str);
            aPUpgradesDataManagerImpl = this;
            strChangeAgeGroupById = aPUpgradesDataManagerImpl.changeAgeGroupById(strChangeAgeGroupById, upgradeData.getProductInstanceId(), this.defaultUpgradeInfo.productID, this.defaultUpgradeInfo.productID, APCommerceConstants.CHILD, APCommerceConstants.ADULT);
            if (!aPUpgradesDataManagerImpl.isSelectedPassAvailable(strChangeAgeGroupById, upgradeData)) {
                return "";
            }
        } else {
            aPUpgradesDataManagerImpl = this;
        }
        aPUpgradesDataManagerImpl.addSelectionForPurchase(str, strChangeAgeGroupById, aPUpgradesDataManagerImpl.defaultUpgradeInfo.affiliationID);
        return aPUpgradesDataManagerImpl.getDefaultUpgradeProductNameToUpgrade();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected void clearCachedData() {
        this.upgradeDataMap.clear();
        this.selectedVisualIdToAffiliationIdMap.clear();
        this.selectedVisualIdToBaseProductInstanceIdMap.clear();
        this.unselectableItems.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public void clearSelectedAddons() {
        this.selectedAddons.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.SelectAllDataAccessor
    public void deselectAll() {
        this.selectedVisualIdToBaseProductInstanceIdMap.clear();
        this.selectedVisualIdToAffiliationIdMap.clear();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor
    public ResponseEvent fetchData(FetchDataAccessor.FetchConfig fetchConfig) {
        if (y.b(this.birthdate)) {
            try {
                this.profile = this.profileManager.getAggregatedProfile();
            } catch (Exception e) {
                e.getMessage();
            }
            this.birthdate = this.profile.getDateOfBirth();
            if (this.profile.getName() != null) {
                this.profileName = ((String) this.profile.getName().getFirstName().g("")) + APCommerceConstants.BLANK_SPACE + ((String) this.profile.getName().getLastName().g(""));
            }
        }
        if (!y.b(this.selectedVisualIdForAssociation)) {
            return super.fetchData(fetchConfig);
        }
        ResponseEvent newResponseEvent = getNewResponseEvent();
        newResponseEvent.setException(new IllegalStateException("FetchData called without setting the selectedVisualIdForAssociation"));
        return newResponseEvent;
    }

    public void generateUpgradeDataMapAndUnselectableItems(String str, List<EntitlementData> list) throws ApUpgradeRequiredKeyNotFoundException {
        for (EntitlementData entitlementData : list) {
            if (!entitlementData.getCategory().getId().equals("AnnualPass") && areAssignedGuestNamesPresent(entitlementData)) {
                String productInstanceId = entitlementData.getProductInstanceId();
                String sku = entitlementData.getSku();
                Map<String, ProductInstance> map = this.productInstanceMap;
                if (map != null && !map.containsKey(productInstanceId)) {
                    throw new IllegalArgumentException(productInstanceId);
                }
                Guest guestMakeGuest = makeGuest(entitlementData);
                if (entitlementData.getUpgradeProducts().isEmpty() || toIncludeInUnselectableItems(entitlementData.isBundle())) {
                    this.unselectableItems.add(new SelectableGuestItem.Builder(guestMakeGuest, entitlementData.getVisualId(), null, entitlementData.getSku()).setShowAvatar(isWDW()).build());
                } else {
                    if (entitlementData.getAssignedGuest().d()) {
                    }
                    if (!entitlementData.getCurrentTicketValue().d()) {
                        throw new ApUpgradeRequiredKeyNotFoundException(ApUpgradeRequiredKeyNotFoundException.CURRENT_TICKET_VALUE);
                    }
                    String str2 = (String) entitlementData.getCurrentTicketValue().c();
                    Map<String, ProductInstance> map2 = this.productInstanceMap;
                    String text = map2 != null ? getEntitlementName(map2.get(productInstanceId), this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText() : null;
                    if (entitlementData.getStatus() == EntitlementData.Status.ACTIVE) {
                        this.upgradeDataMap.put(entitlementData.getVisualId(), new UpgradeData(guestMakeGuest, productInstanceId, sku, str2, entitlementData.getUpgradeProducts(), text, hasWaterParkUsageApplied(entitlementData)));
                    }
                }
            }
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getAddOnAnalyticsProductString() {
        return buildAnalyticsProductString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor
    public Map<AddonData, List<SelectableGuestItem>> getAddonDataToGuestItemListMap() {
        final APUpgradesDataManagerImpl aPUpgradesDataManagerImpl;
        TreeMap treeMapA = t1.A(new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return APUpgradesDataManagerImpl.d((AddonData) obj, (AddonData) obj2);
            }
        });
        this.selectedAddonDataToSelectableGuestListMap = treeMapA;
        Map<String, AddonData> map = this.addonDataMap;
        if (map == null) {
            return treeMapA;
        }
        for (final AddonData addonData : map.values()) {
            final ArrayList arrayListI = q1.i();
            for (Map.Entry<String, String> entry : this.selectedVisualIdToBaseProductInstanceIdMap.entrySet()) {
                final String key = entry.getKey();
                String value = entry.getValue();
                Map<String, ProductInstance> map2 = this.productInstanceMap;
                if (map2 != null) {
                    List<String> listFindPossibleAddons = this.findPossibleAddons(map2.get(value));
                    String productTypeId = this.productInstanceMap.get(value).getProductTypeId();
                    final UpgradeData upgradeData = this.upgradeDataMap.get(key);
                    if (this.findUpgradeProductByVisualIdAndProductInstanceId(key, value) != null) {
                        final String fullPrice = this.isWDW() ? this.addonDataMap.get(addonData.getId()).getFullPrice() : this.addonDataMap.get(addonData.getId()).getAnnualPriceMap().get(productTypeId);
                        aPUpgradesDataManagerImpl = this;
                        listFindPossibleAddons.forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.m
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                this.a.lambda$getAddonDataToGuestItemListMap$5(addonData, upgradeData, key, fullPrice, arrayListI, (String) obj);
                            }
                        });
                    }
                } else {
                    aPUpgradesDataManagerImpl = this;
                }
                if (!arrayListI.isEmpty()) {
                    aPUpgradesDataManagerImpl.selectedAddonDataToSelectableGuestListMap.put(addonData, arrayListI);
                }
                this = aPUpgradesDataManagerImpl;
            }
        }
        APUpgradesDataManagerImpl aPUpgradesDataManagerImpl2 = this;
        aPUpgradesDataManagerImpl2.applyLockedWaterParkAndSportsSelections();
        return aPUpgradesDataManagerImpl2.selectedAddonDataToSelectableGuestListMap;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor
    public List<AffiliationItem> getAffiliations() {
        TreeSet treeSet = new TreeSet(this.sortAffiliationsByPriority);
        if (!com.disney.wdpro.commons.utils.d.b(this.affiliationMap)) {
            for (Map.Entry<String, Affiliation> entry : this.affiliationMap.entrySet()) {
                if (entry.getValue() != null) {
                    String key = entry.getKey();
                    treeSet.add(new AffiliationItem(key, this.passesResourceManager.getAffiliation(key, PassesResourceConstants.AffiliationConstants.NAME), this.passesResourceManager.getAffiliation(key, "description"), key.equals(this.selectedAffiliationId)));
                }
            }
        }
        return q1.j(treeSet);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public List<AnnualPassItem> getAnnualPassItems() {
        String str = this.selectedVisualIdForAssociation;
        return createAnnualPassItems(str, getBaseUpgradeProduct(str));
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getAvailableAddonIds(BaseAddonAccessor baseAddonAccessor) {
        HashSet hashSetG = w2.g();
        if (!(baseAddonAccessor instanceof RenewalsAndUpgradesAddonAccessor)) {
            return "";
        }
        Iterator<AddonData> it = ((RenewalsAndUpgradesAddonAccessor) baseAddonAccessor).getAddonDataToGuestItemListMap().keySet().iterator();
        while (it.hasNext()) {
            hashSetG.add(it.next().getId());
        }
        return !hashSetG.isEmpty() ? TextUtils.join(APCommerceConstants.COMMA, hashSetG) : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected String getCategoryId() {
        return "AnnualPass";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithAffiliationDataAccessor
    public String getChangePassTextAlert() {
        Map<String, ProductInstance> map;
        if (isVisualIdUpgradableToDefaultUpgradeInfo(this.selectedVisualIdForAssociation) || (map = this.productInstanceMap) == null) {
            return null;
        }
        return map.get(this.defaultUpgradeInfo.productID).getName();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected Map<String, Price> getCumulativePricing() {
        NavigableMap<String, String> navigableMap;
        HashMap mapT = t1.t();
        Price.SupportedCurrency supportedCurrency = Price.SupportedCurrency.USD;
        Price.SafeCurrency currency = supportedCurrency.getCurrency();
        BigInteger bigInteger = BigInteger.ZERO;
        Price pricePriceFromCurrency = Price.priceFromCurrency(currency, new BigDecimal(bigInteger));
        Price pricePriceFromCurrency2 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency3 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency4 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency5 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        if (this.productInstanceMap != null && (navigableMap = this.selectedVisualIdToProductInstanceIdMap) != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                String currency2 = this.productInstanceMap.get(entry.getValue()).getPricing().d() ? ((Pricing) this.productInstanceMap.get(entry.getValue()).getPricing().c()).getCurrency() : Price.SupportedCurrency.USD.getCurrency().getCurrencyCode();
                UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(entry.getKey(), entry.getValue());
                if (upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId != null) {
                    pricePriceFromCurrency = pricePriceFromCurrency.add(Price.priceFromCurrencyCode(currency2, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getTotalPrice()));
                    pricePriceFromCurrency2 = pricePriceFromCurrency2.add(Price.priceFromCurrencyCode(currency2, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getSubTotalPrice()));
                    pricePriceFromCurrency3 = pricePriceFromCurrency3.add(Price.priceFromCurrencyCode(currency2, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getTax()));
                    pricePriceFromCurrency4 = pricePriceFromCurrency4.add(Price.priceFromCurrencyCode(currency2, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getPricePerMonth()));
                }
            }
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
        return (this.affiliationMap.containsKey(this.selectedAffiliationId) && this.upgradeDataMap.containsKey(this.selectedVisualIdForAssociation) && this.upgradeDataMap.get(this.selectedVisualIdForAssociation).getUpgradeProducts().size() > 0) ? this.affiliationMap.get(this.selectedAffiliationId).getName() : "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesGuestSelectionDataAccessor
    public String getDefaultUpgradeProductNameToUpgrade() {
        return this.defaultUpgradeInfo.productName;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent getNewResponseEvent() {
        return new SelectPassWithFetchDataAccessor.SelectPassResponseEvent();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesGuestSelectionDataAccessor
    public String getPassNames() {
        StringBuilder sb = new StringBuilder();
        if (!this.upgradeDataMap.isEmpty()) {
            Iterator<UpgradeData> it = this.upgradeDataMap.values().iterator();
            while (it.hasNext()) {
                sb.append(it.next().getEntitlementName());
                sb.append(APCommerceConstants.COMMA);
            }
            sb = new StringBuilder(sb.substring(0, sb.length() - 1));
        }
        return sb.toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected Map<String, Price> getPerItemPriceMap(String str, String str2) {
        HashMap mapT = t1.t();
        UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(str, str2);
        Map<String, ProductInstance> map = this.productInstanceMap;
        if (map != null) {
            String currency = map.get(str2).getPricing().d() ? ((Pricing) this.productInstanceMap.get(str2).getPricing().c()).getCurrency() : Price.SupportedCurrency.USD.getCurrency().getCurrencyCode();
            if (upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId != null) {
                mapT.put("total_price", Price.priceFromCurrencyCode(currency, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getTotalPrice()));
                mapT.put("subtotal_price", Price.priceFromCurrencyCode(currency, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getSubTotalPrice()));
                mapT.put("tax_price", Price.priceFromCurrencyCode(currency, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getTax()));
                mapT.put("monthly_price", Price.priceFromCurrencyCode(currency, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getPricePerMonth()));
                mapT.put("down_payment", Price.priceFromCurrencyCode(currency, upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getDeposit()));
            }
        }
        return mapT;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager
    public ProductInstance getProductInstance(String str) {
        Map<String, ProductInstance> map = this.productInstanceMap;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected List<String> getProductInstanceIds() {
        List<UpgradeProduct> list = this.upgradeDataMap.get(this.selectedVisualIdForAssociation).getUpgradeProducts().get(this.selectedAffiliationId);
        ArrayList arrayList = new ArrayList();
        Iterator<UpgradeProduct> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public String getSalesLandingHeaderDescription() {
        return null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public String getSalesLandingHeaderTitle() {
        return null;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesGuestSelectionDataAccessor
    public SelectableGuestGroups getSelectableGuestGroups() {
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        for (Map.Entry<String, UpgradeData> entry : this.upgradeDataMap.entrySet()) {
            Guest guest = entry.getValue().getGuest();
            String key = entry.getKey();
            String sku = entry.getValue().getSku();
            if (this.selectedVisualIdToBaseProductInstanceIdMap.containsKey(entry.getKey())) {
                arrayListI.add(new SelectableGuestItem.Builder(guest, key, getEntitlementName(this.productInstanceMap.get(this.selectedVisualIdToBaseProductInstanceIdMap.get(key)), this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText(), sku).setChecked(true).setEnabled(true).setValueApplied(entry.getValue().getCurrentTicketValue()).setShowAvatar(isWDW()).build());
            } else {
                arrayListI2.add(new SelectableGuestItem.Builder(guest, key, null, sku).setChecked(false).setEnabled(true).setValueApplied(entry.getValue().getCurrentTicketValue()).setShowAvatar(isWDW()).build());
            }
        }
        return new SelectableGuestGroups(arrayListI, arrayListI2, this.unselectableItems);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getSelectedAddonIds(BaseAddonAccessor baseAddonAccessor) {
        HashSet hashSetG = w2.g();
        if (baseAddonAccessor instanceof RenewalsAndUpgradesAddonAccessor) {
            for (Map.Entry<AddonData, List<SelectableGuestItem>> entry : ((RenewalsAndUpgradesAddonAccessor) baseAddonAccessor).getAddonDataToGuestItemListMap().entrySet()) {
                Iterator<SelectableGuestItem> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    if (it.next().isChecked()) {
                        hashSetG.add(entry.getKey().getId());
                    }
                }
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
        ArrayList arrayListI = q1.i();
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                UpgradeData upgradeData = this.upgradeDataMap.get(entry.getKey());
                UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(entry.getKey(), entry.getValue());
                String string = upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId != null ? upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getSubTotalPrice().toString() : "0.00";
                List<String> optionByType = getOptionByType(entry.getValue(), "ageGroup");
                String displayAgeGroup = !optionByType.isEmpty() ? getDisplayAgeGroup(optionByType.get(0)) : "3+";
                String currentTicketValue = upgradeData.getCurrentTicketValue();
                Map<String, ProductInstance> map = this.productInstanceMap;
                arrayListI.add(new SelectedPassItem.Builder(upgradeData.getGuest(), map != null ? getEntitlementName(map.get(entry.getValue()), this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW) ? "wdproName" : "wdproMobileName").getText() : null, upgradeData.getSku()).setPrice(string).setSavings(currentTicketValue).setAge(displayAgeGroup).setValueApplied(currentTicketValue).setShowAvatar(isWDW()).build());
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public int getSelectedProductItems() {
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap == null) {
            return 0;
        }
        return navigableMap.size();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public Map<String, Object[]> getSkuCount() {
        HashMap map = new HashMap();
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                if (entry != null) {
                    UpgradeData upgradeData = this.upgradeDataMap.get(entry.getKey());
                    Map<String, ProductInstance> map2 = this.productInstanceMap;
                    ProductInstance productInstance = map2 != null ? map2.get(entry.getValue()) : null;
                    if (upgradeData != null && productInstance != null && productInstance.getPricing().d()) {
                        String sku = productInstance.getSku();
                        map.put(sku, new Object[]{entry.getKey(), Integer.valueOf(map.containsKey(sku) ? 1 + Integer.valueOf(String.valueOf(((Object[]) map.get(sku))[1])).intValue() : 1)});
                    }
                }
            }
        }
        return map;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public ArrayList<TicketItem> getTicketItems() {
        ArrayList<TicketItem> arrayListI = q1.i();
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                UpgradeData upgradeData = this.upgradeDataMap.get(key);
                List<String> optionByType = getOptionByType(entry.getValue(), "ageGroup");
                AgeGroup ageGroupFindByCategory = !optionByType.isEmpty() ? AgeGroup.findByCategory(optionByType.get(0)) : AgeGroup.ALL_AGES;
                Guest guest = upgradeData.getGuest();
                Map<String, ProductInstance> map = this.productInstanceMap;
                ProductInstance productInstance = map != null ? map.get(value) : null;
                TicketItem.TicketItemBuilder ticketItemBuilderWithAgeGroup = new TicketItem.TicketItemBuilder().setIsConnectedGuest(guest.isConnectedGuest()).withProductInstanceId(value).withCategoryId("AnnualPass").withDtiStoreId(this.apCommerceConfiguration.getThemePark().getContextId()).withEntitlementId(key).withAvatarImageUrl(guest.getAvatarURL()).withAffiliationType(AffiliationType.findById(productInstance.isMonthlyPaymentEligible() ? this.selectedAffiliationId : AffiliationType.STD_GST.getId())).withGuestName(new PersonName((String) null, guest.getFirstName(), (String) null, guest.getLastName(), (String) null)).withBirthdate(guest.getBirthdate()).withAgeGroup(ageGroupFindByCategory);
                ticketItemBuilderWithAgeGroup.withSku(productInstance.getSku());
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
                if (guest.isLoggedInUser()) {
                    ticketItemBuilderWithAgeGroup.withGuestInfo("swid", this.swid);
                }
                arrayListI.add(ticketItemBuilderWithAgeGroup.build());
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected void handleDataErrors(ListOfEntitlementsResponse listOfEntitlementsResponse) {
        handleAffiliationErrors(listOfEntitlementsResponse);
        handleAffiliationsWithNoUpgradablePasses(listOfEntitlementsResponse);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public boolean hasAddonOption() {
        this.selectedVisualIdToProductInstanceIdMap = t1.B(this.selectedVisualIdToBaseProductInstanceIdMap);
        for (Map.Entry<String, String> entry : this.selectedVisualIdToBaseProductInstanceIdMap.entrySet()) {
            UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(entry.getKey(), entry.getValue());
            clearSelectedAddons();
            Map<String, ProductInstance> map = this.productInstanceMap;
            if (map != null && !findPossibleAddons(map.get(upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getId())).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReservationTransferScreenAccessor
    public boolean isBundle() {
        return this.isBundle;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.EligibilityAccessor
    public boolean isEligibleForMonthlyPayment() {
        if (!Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPUpgradesMonthlyPayment", Boolean.class))) {
            return false;
        }
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap == null) {
            return true;
        }
        for (String str : navigableMap.keySet()) {
            UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(str, this.selectedVisualIdToProductInstanceIdMap.get(str));
            if (upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId != null && !upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.isMonthlyPaymentEligible()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected Guest makeGuest(EntitlementData entitlementData) {
        Guest.Builder guestName = getGuestName(entitlementData);
        guestName.setConnectedGuest(entitlementData.getPrimaryGuest().d() && !this.authenticationManager.getUserSwid().equals(entitlementData.getPrimaryGuest().h()));
        if (entitlementData.getAssignedGuest().d()) {
            AssignedGuest assignedGuest = (AssignedGuest) entitlementData.getAssignedGuest().c();
            String str = ((String) assignedGuest.getFirstName().g("")) + APCommerceConstants.BLANK_SPACE + ((String) assignedGuest.getLastName().g(""));
            if (((String) assignedGuest.getProfileId().g("")).equals(this.authenticationManager.getUserSwid()) || str.equals(this.profileName)) {
                guestName.withBirthdate(this.birthdate);
                guestName.setLoggedInUser(true);
                if (this.profile.getAvatar() != null) {
                    guestName.withAvatarUrl(this.profile.getAvatar().getImageAvatar());
                }
            } else if (this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW) {
                Avatar avatarRetrieveAvatarByIdSync = this.avatarApiClient.retrieveAvatarByIdSync(((String) assignedGuest.getAvatarId().g("")) + ";entityType=Avatar");
                String imageAvatar = avatarRetrieveAvatarByIdSync != null ? avatarRetrieveAvatarByIdSync.getImageAvatar() : "";
                guestName.addProfileInformation((String) assignedGuest.getProfileIdentifierType().g(""), (String) assignedGuest.getProfileId().g(""));
                guestName.withAvatarUrl(imageAvatar);
                if (str.equals(this.profileName) && assignedGuest.getBirthdate().d()) {
                    guestName.withBirthdate((String) assignedGuest.getBirthdate().c());
                }
            }
        }
        return guestName.build();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected void parseResponse(ListOfEntitlementsResponse listOfEntitlementsResponse, ResponseEvent responseEvent) throws ApUpgradeRequiredKeyNotFoundException {
        if (listOfEntitlementsResponse != null) {
            try {
                this.profile = this.profileManager.getAggregatedProfile();
            } catch (Exception e) {
                e.getMessage();
            }
            List<EntitlementData> entitlements = listOfEntitlementsResponse.getEntitlements();
            if (!isEntitlementUpgradable(entitlements)) {
                responseEvent.setException(new UpgradableEntitlementMissingException("The entitlement is not upgradable. Entitlement selected to upgrade: " + this.selectedVisualIdForAssociation));
                return;
            }
            this.productInstanceMap = listOfEntitlementsResponse.getProductInstances();
            this.blockoutMap = listOfEntitlementsResponse.getBlockoutDates();
            this.blockoutEndDatesMap = listOfEntitlementsResponse.getBlockoutEndDates();
            this.featureMap = listOfEntitlementsResponse.getFeatures();
            this.descriptionMap = listOfEntitlementsResponse.getDescriptions();
            this.policyMap = listOfEntitlementsResponse.getPolicies();
            this.affiliationMap = listOfEntitlementsResponse.getAffiliations();
            this.relationshipDetailsMap = listOfEntitlementsResponse.getRelationshipDetails();
            this.addOnsMap = listOfEntitlementsResponse.getAddOns();
            this.blockoutConfiguration = listOfEntitlementsResponse.getBlockoutConfiguration();
            generateAddonDataMap();
            getBundleIdFromEntitlementId(entitlements);
            ((SelectPassWithFetchDataAccessor.SelectPassResponseEvent) responseEvent).setResult(new SelectPassWithFetchDataAccessor.SelectPassResponse(generateAnnualPassUpgradesData(this.selectedVisualIdForAssociation, entitlements), getCurrentAffiliationTitle(), this.selectedAffiliationId, this.blockoutConfiguration));
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager, com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected boolean productMapContains(String str) {
        return this.upgradeDataMap.get(this.selectedVisualIdForAssociation).getUpgradeProducts().containsKey(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent recreateResponse() {
        SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent = new SelectPassWithFetchDataAccessor.SelectPassResponseEvent();
        String str = this.selectedVisualIdForAssociation;
        selectPassResponseEvent.setResult(new SelectPassWithFetchDataAccessor.SelectPassResponse(createAnnualPassItems(str, getBaseUpgradeProduct(str)), getCurrentAffiliationTitle(), this.selectedAffiliationId, this.blockoutConfiguration));
        return selectPassResponseEvent;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectAllDataAccessor
    public void selectAll() {
        Iterator<String> it = this.upgradeDataMap.keySet().iterator();
        while (it.hasNext()) {
            addSelectionForPurchase(it.next(), this.defaultUpgradeInfo.productID, this.defaultUpgradeInfo.affiliationID);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public void selectProduct(String str) {
        addSelectionForPurchase(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor
    public void setProductIdForAssociation(String str) {
        DefaultUpgradeInfo defaultUpgradeInfo = new DefaultUpgradeInfo(addSelectionForPurchase(str), str, this.selectedAffiliationId);
        this.defaultUpgradeInfo = defaultUpgradeInfo;
        defaultUpgradeInfo.toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AssociationDataAccessor, com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesLandingFragmentDataAccessor
    public void setVisualIdForAssociation(String str) {
        this.selectedVisualIdForAssociation = str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectAllDataAccessor
    public boolean showSelectAll() {
        Iterator<String> it = this.upgradeDataMap.keySet().iterator();
        while (it.hasNext()) {
            if (!isVisualIdUpgradableToDefaultUpgradeInfo(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public void updateProductInstanceIdWithAddons(String str, Set<String> set) {
        String str2 = this.selectedVisualIdToBaseProductInstanceIdMap.get(str);
        Map<String, ProductInstance> map = this.productInstanceMap;
        ProductInstance productInstance = map != null ? map.get(str2) : null;
        saveSelectedAddon(set);
        Iterator<Map.Entry<AddonData, List<SelectableGuestItem>>> it = this.selectedAddonDataToSelectableGuestListMap.entrySet().iterator();
        while (it.hasNext()) {
            SelectableGuestItem selectableGuestItemFindSelectedGuest = findSelectedGuest(str, it.next().getValue());
            if (selectableGuestItemFindSelectedGuest != null) {
                selectableGuestItemFindSelectedGuest.updateProductAddonIds(set);
            }
        }
        evaluateAddons(str, productInstance);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.AffiliationsDataAccessor
    public void updateSelectedAffiliationId(String str) {
        this.selectedAffiliationId = str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor
    public MultiplePaymentOption getPaymentOptionItem() {
        BigInteger bigInteger = BigInteger.ZERO;
        BigDecimal bigDecimal = new BigDecimal(bigInteger);
        RoundingMode roundingMode = RoundingMode.HALF_EVEN;
        BigDecimal scale = bigDecimal.setScale(2, roundingMode);
        BigDecimal scale2 = new BigDecimal(bigInteger).setScale(2, roundingMode);
        BigDecimal scale3 = new BigDecimal(bigInteger).setScale(0, roundingMode);
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                UpgradeProduct upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId = findUpgradeProductByVisualIdAndProductInstanceId(entry.getKey(), entry.getValue());
                scale2 = scale2.add(upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getPricePerMonth());
                scale = scale.add(upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getSubTotalPrice());
                scale3 = scale3.add(upgradeProductFindUpgradeProductByVisualIdAndProductInstanceId.getDeposit());
            }
        }
        return new MultiplePaymentOption.Builder(scale2.toString(), scale.toString(), this.apCommerceResourceProvider.provideMonthlyPaymentResidentCheckBoxTextResId()).setDownPayment(scale3.toString()).setPayMonthly(isEligibleForMonthlyPayment()).setShouldShowDownPayment(true).build();
    }

    private void addSelectionForPurchase(String str, String str2, String str3) {
        this.selectedVisualIdToBaseProductInstanceIdMap.put(str, str2);
        this.selectedVisualIdToAffiliationIdMap.put(str, str3);
        printCart();
    }
}
