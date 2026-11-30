package com.disney.wdpro.apcommerce.ui.managers;

import android.text.TextUtils;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.exceptions.ApRenewalRequiredJsonKeyNotFoundException;
import com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor;
import com.disney.wdpro.apcommerce.ui.model.AddonData;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.ui.model.RenewalData;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.apcommerce.ui.model.SelectedPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.tms.TicketsAndPassesTmsApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.EntitlementData;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.google.common.base.p;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class APRenewalDataManagerImpl extends EntitlementAssociationDataManager implements APRenewalDataManager {
    private static final String CATEGORY_ID = "AnnualPassRenewal";
    private static final String DATED_FORMAT_STRING = "MMMM dd, yyyy";
    private final GlobalResourceManager globalResourceManager;
    private final PassesResourceManager passesResourceManager;
    protected Map<String, RenewalData> renewalDataMap;
    private Map<AddonData, List<SelectableGuestItem>> selectedAddonDataToSelectableGuestListMap;
    Set<String> selectedAddons;
    private List<SelectableGuestItem> unselectableItems;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManagerImpl$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Inject
    public APRenewalDataManagerImpl(TicketsAndPassesTmsApiClient ticketsAndPassesTmsApiClient, APCommerceConfiguration aPCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, AvatarApiClient avatarApiClient, APCommerceResourceProvider aPCommerceResourceProvider, x xVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.j jVar, GlobalResourceManager globalResourceManager, PassesResourceManager passesResourceManager) {
        super(ticketsAndPassesTmsApiClient, aPCommerceConfiguration, aPCommerceResourceProvider, avatarApiClient, authenticationManager, profileManager, xVar, remoteConfiguration, jVar);
        this.selectedAddons = new HashSet();
        this.globalResourceManager = globalResourceManager;
        this.passesResourceManager = passesResourceManager;
        this.renewalDataMap = t1.t();
        this.productInstanceMap = t1.t();
        this.selectedVisualIdToBaseProductInstanceIdMap = t1.A(new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.lambda$new$0((String) obj, (String) obj2);
            }
        });
        this.unselectableItems = q1.i();
    }

    public static /* synthetic */ int c(AddonData addonData, AddonData addonData2) {
        return addonData.getMobilePriorityOrder() - addonData2.getMobilePriorityOrder();
    }

    public static /* synthetic */ void d(List list, String str) {
        if (list.contains(str)) {
            return;
        }
        list.add(str);
    }

    private void evaluateAddons(String str, ProductInstance productInstance) {
        if (this.selectedAddons.isEmpty()) {
            this.selectedVisualIdToProductInstanceIdMap.put(str, productInstance.getId());
            return;
        }
        for (Map.Entry<String, ProductInstance> entry : this.productInstanceMap.entrySet()) {
            String category = productInstance.getAgeGroup().d() ? (String) productInstance.getAgeGroup().c() : AgeGroup.ALL_AGES.getCategory();
            if (entry.getValue().getProductTypeId().equals(productInstance.getProductTypeId()) && entry.getValue().getAddOns().d() && ((List) entry.getValue().getAddOns().c()).equals(new ArrayList(this.selectedAddons)) && entry.getValue().getAgeGroup().d() && ((String) entry.getValue().getAgeGroup().c()).equals(category)) {
                ProductInstance value = entry.getValue();
                boolean zIsMonthlyPaymentEligible = productInstance.isMonthlyPaymentEligible();
                boolean zIsMonthlyPaymentEligible2 = value.isMonthlyPaymentEligible();
                if ((zIsMonthlyPaymentEligible && zIsMonthlyPaymentEligible2) || (!zIsMonthlyPaymentEligible && !zIsMonthlyPaymentEligible2)) {
                    this.selectedVisualIdToProductInstanceIdMap.put(str, value.getId());
                }
            }
        }
    }

    private List<String> findPossibleAddons(ProductInstance productInstance) {
        final ArrayList arrayList = new ArrayList();
        for (ProductInstance productInstance2 : this.productInstanceMap.values()) {
            if (productInstance2.getProductTypeId().equals(productInstance.getProductTypeId()) && productInstance2.getAddOns().d()) {
                ((List) productInstance2.getAddOns().c()).forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.c
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        APRenewalDataManagerImpl.d(arrayList, (String) obj);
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

    private void generatePassLists(List<EntitlementData> list, List<SelectableGuestItem> list2, List<SelectableGuestItem> list3) {
        for (EntitlementData entitlementData : list) {
            if (getEntitlementCategoryId(entitlementData).equals("AnnualPass") && !entitlementData.isSkipRenewal()) {
                String visualId = entitlementData.getVisualId();
                try {
                    RenewalData renewalDataMakeRenewalData = makeRenewalData(entitlementData);
                    SelectableGuestItem.Builder showAvatar = new SelectableGuestItem.Builder(renewalDataMakeRenewalData.getGuest(), visualId, renewalDataMakeRenewalData.getEntitlementName(), renewalDataMakeRenewalData.getSku()).setIsRenewableToCurrentProduct(renewalDataMakeRenewalData.isRenewableToCurrentProduct()).setHasAddOns(hasAddOns(renewalDataMakeRenewalData.getProductInstanceId())).setEndDate(renewalDataMakeRenewalData.getEndDate()).setShowAvatar(isWDW());
                    if (isEntitlementOwned(entitlementData) || this.globalResourceManager.isApRenewalsConnectedGuestsEnabled()) {
                        if (entitlementData.isRenewable() && y.b(entitlementData.getRenewedDate())) {
                            this.renewalDataMap.put(visualId, renewalDataMakeRenewalData);
                            list2.add(showAvatar.setEnabled(true).build());
                        } else if (entitlementData.isSellable()) {
                            list3.add(showAvatar.build());
                        }
                    }
                } catch (IllegalArgumentException e) {
                    e.getMessage();
                }
            }
        }
    }

    private String getEntitlementCategoryId(EntitlementData entitlementData) {
        return (entitlementData.getCategory() == null || entitlementData.getCategory().getId() == null) ? "" : entitlementData.getCategory().getId();
    }

    private String getFormattedDate(String str) {
        try {
            Calendar calendarI = this.time.i();
            calendarI.setTime(this.time.y().parse(str));
            return this.time.b(DATED_FORMAT_STRING).format(calendarI.getTime());
        } catch (ParseException unused) {
            return "";
        }
    }

    private boolean isEntitlementOwned(EntitlementData entitlementData) {
        return (entitlementData.getPrimaryGuest().d() ? (String) entitlementData.getPrimaryGuest().c() : "").equals(this.swid);
    }

    private boolean isSelectableGuestChecked(String str, String str2) {
        String str3 = this.selectedVisualIdToBaseProductInstanceIdMap.get(str2);
        String str4 = this.selectedVisualIdToProductInstanceIdMap.get(str2);
        List list = (List) this.productInstanceMap.get(str3).getAddOns().g(q1.i());
        List list2 = (List) this.productInstanceMap.get(str4).getAddOns().g(q1.i());
        list2.removeAll(list);
        return list2.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAddonDataToGuestItemListMap$3(AddonData addonData, RenewalData renewalData, String str, String str2, List list, String str3) {
        if (str3.equals(addonData.getId())) {
            SelectableGuestItem.Builder builder = new SelectableGuestItem.Builder(renewalData.getGuest(), str, renewalData.getEntitlementName(), renewalData.getSku());
            builder.setChecked(isSelectableGuestChecked(addonData.getId(), str)).setValueApplied(str2).setProductAddonIds(w2.h((Iterable) this.productInstanceMap.get(this.selectedVisualIdToProductInstanceIdMap.get(str)).getAddOns().g(q1.i()))).setShowAvatar(isWDW());
            list.add(builder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$new$0(String str, String str2) {
        RenewalData renewalData = this.renewalDataMap.get(str);
        Objects.requireNonNull(renewalData);
        Guest guest = renewalData.getGuest();
        RenewalData renewalData2 = this.renewalDataMap.get(str2);
        Objects.requireNonNull(renewalData2);
        Guest guest2 = renewalData2.getGuest();
        if (guest.isLoggedInUser() && !guest2.isLoggedInUser()) {
            return -1;
        }
        if (!guest2.isLoggedInUser() || guest.isLoggedInUser()) {
            return guest.getFullName().compareToIgnoreCase(guest2.getFullName()) != 0 ? guest.getFullName().compareToIgnoreCase(guest2.getFullName()) : str.compareTo(str2);
        }
        return 1;
    }

    private RenewalData makeRenewalData(EntitlementData entitlementData) throws IllegalArgumentException {
        boolean z = entitlementData.getDefaultRenewableProductId().d() && !y.b((String) entitlementData.getDefaultRenewableProductId().c());
        String productInstanceId = entitlementData.getProductInstanceId();
        if (z && !hasAddOns(productInstanceId)) {
            productInstanceId = (String) entitlementData.getDefaultRenewableProductId().c();
        }
        String str = productInstanceId;
        Map map = (Map) entitlementData.getRenewalRelatedAddonMap().g(t1.t());
        if (this.productInstanceMap.containsKey(str)) {
            return new RenewalData(makeGuest(entitlementData), getEntitlementName(this.productInstanceMap.get(str), "wdproMobileName").getText(), getFormattedDate((String) entitlementData.getValidEndDate().g(APCommerceConstants.BLANK_SPACE)), str, (List) entitlementData.getRenewalProductIdsBase().f(entitlementData.getRenewalProductIds()).g(q1.j(map.keySet())), map, z, entitlementData.getSku());
        }
        throw new IllegalArgumentException(str);
    }

    private GuestSelectionWithFetchDataAccessor.GuestSelectionResponse recreateRenewableResponse() {
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        for (Map.Entry<String, RenewalData> entry : this.renewalDataMap.entrySet()) {
            String key = entry.getKey();
            RenewalData value = entry.getValue();
            Guest guest = entry.getValue().getGuest();
            if (!this.selectedVisualIdToBaseProductInstanceIdMap.containsKey(key)) {
                arrayListI2.add(new SelectableGuestItem.Builder(guest, key, value.getEntitlementName(), value.getSku()).setShowAvatar(isWDW()).setEndDate(value.getEndDate()).setEnabled(true).setIsRenewableToCurrentProduct(value.isRenewableToCurrentProduct()).setHasAddOns(hasAddOns(value.getProductInstanceId())).build());
            } else if ((!value.isRenewableToCurrentProduct() || hasAddOns(value.getProductInstanceId())) && value.getProductInstanceId().equals(this.selectedVisualIdToBaseProductInstanceIdMap.get(key))) {
                this.selectedVisualIdToBaseProductInstanceIdMap.remove(key);
                arrayListI2.add(new SelectableGuestItem.Builder(guest, key, value.getEntitlementName(), value.getSku()).setShowAvatar(isWDW()).setEndDate(value.getEndDate()).setEnabled(true).setIsRenewableToCurrentProduct(value.isRenewableToCurrentProduct()).setHasAddOns(hasAddOns(value.getProductInstanceId())).build());
            } else {
                arrayListI.add(new SelectableGuestItem.Builder(guest, key, getEntitlementName(this.productInstanceMap.get(this.selectedVisualIdToBaseProductInstanceIdMap.get(key)), "wdproMobileName").getText(), value.getSku()).setShowAvatar(isWDW()).setEndDate(value.getEndDate()).setEnabled(true).setChecked(true).setIsRenewableToCurrentProduct(value.isRenewableToCurrentProduct()).setHasAddOns(hasAddOns(value.getProductInstanceId())).build());
            }
        }
        return new GuestSelectionWithFetchDataAccessor.GuestSelectionResponse(arrayListI, arrayListI2, this.unselectableItems);
    }

    private void saveSelectedAddon(Set<String> set) {
        if (set.isEmpty()) {
            this.selectedAddons = new HashSet();
        } else {
            this.selectedAddons = set;
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public String buildAnalyticsProductString() {
        return g0.q(getSkuCount().values()).y(new com.google.common.base.k<Object[], String>() { // from class: com.disney.wdpro.apcommerce.ui.managers.APRenewalDataManagerImpl.1
            public String apply(Object[] objArr) {
                if (objArr == null) {
                    return null;
                }
                String str = (String) objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                if (str == null) {
                    return null;
                }
                RenewalData renewalData = APRenewalDataManagerImpl.this.renewalDataMap.get(str);
                APRenewalDataManagerImpl aPRenewalDataManagerImpl = APRenewalDataManagerImpl.this;
                ProductInstance productInstance = aPRenewalDataManagerImpl.productInstanceMap.get(aPRenewalDataManagerImpl.selectedVisualIdToProductInstanceIdMap.get(str));
                if (renewalData == null || productInstance == null || !productInstance.getPricing().d()) {
                    return null;
                }
                String productPriceLevelChange = "";
                String name = APRenewalDataManagerImpl.this.productInstanceMap.get(renewalData.getProductInstanceId()) != null ? APRenewalDataManagerImpl.this.productInstanceMap.get(renewalData.getProductInstanceId()).getName() : "";
                BigDecimal bigDecimal = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal());
                if (!renewalData.isRenewableToCurrentProduct()) {
                    productPriceLevelChange = "NA";
                } else if (APRenewalDataManagerImpl.this.productInstanceMap.get(renewalData.getProductInstanceId()).getPricing().d()) {
                    productPriceLevelChange = APRenewalDataManagerImpl.this.getProductPriceLevelChange(bigDecimal, new BigDecimal(((Pricing) APRenewalDataManagerImpl.this.productInstanceMap.get(renewalData.getProductInstanceId()).getPricing().c()).getTotal()));
                }
                return "tix;:::" + productInstance.getSku() + ";" + iIntValue + ";" + bigDecimal.multiply(BigDecimal.valueOf(iIntValue)) + ";;eVar36=" + name + "|eVar37=" + productPriceLevelChange;
            }
        }).k(u.j()).t(EvasBaseDataManager.PRODUCT_STRING_JOINER);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public String changePassSelectionState(String str) {
        if (this.selectedVisualIdToBaseProductInstanceIdMap.containsKey(str)) {
            this.selectedVisualIdToBaseProductInstanceIdMap.remove(str);
        } else {
            this.selectedVisualIdToBaseProductInstanceIdMap.put(str, this.renewalDataMap.get(str).getProductInstanceId());
        }
        return this.renewalDataMap.get(str).getEntitlementName();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected void clearCachedData() {
        this.renewalDataMap.clear();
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
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public String getAddOnAnalyticsProductString() {
        return buildAnalyticsProductString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.RenewalsAndUpgradesAddonAccessor
    public Map<AddonData, List<SelectableGuestItem>> getAddonDataToGuestItemListMap() {
        this.selectedAddonDataToSelectableGuestListMap = t1.A(new Comparator() { // from class: com.disney.wdpro.apcommerce.ui.managers.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return APRenewalDataManagerImpl.c((AddonData) obj, (AddonData) obj2);
            }
        });
        for (final AddonData addonData : this.addonDataMap.values()) {
            final ArrayList arrayListI = q1.i();
            for (Map.Entry<String, String> entry : this.selectedVisualIdToBaseProductInstanceIdMap.entrySet()) {
                final String key = entry.getKey();
                String value = entry.getValue();
                List<String> listFindPossibleAddons = this.findPossibleAddons(this.productInstanceMap.get(value));
                String productTypeId = this.productInstanceMap.get(value).getProductTypeId();
                final RenewalData renewalData = this.renewalDataMap.get(key);
                if (renewalData != null) {
                    final String renewalPrice = this.isWDW() ? this.addonDataMap.get(addonData.getId()).getRenewalPrice() : this.addonDataMap.get(addonData.getId()).getAnnualPriceMap().get(productTypeId);
                    final APRenewalDataManagerImpl aPRenewalDataManagerImpl = this;
                    listFindPossibleAddons.forEach(new Consumer() { // from class: com.disney.wdpro.apcommerce.ui.managers.b
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            this.a.lambda$getAddonDataToGuestItemListMap$3(addonData, renewalData, key, renewalPrice, arrayListI, (String) obj);
                        }
                    });
                    if (!arrayListI.isEmpty()) {
                        aPRenewalDataManagerImpl.selectedAddonDataToSelectableGuestListMap.put(addonData, arrayListI);
                    }
                    this = aPRenewalDataManagerImpl;
                }
            }
        }
        return this.selectedAddonDataToSelectableGuestListMap;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x012a  */
    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public List<AnnualPassItem> getAnnualPassItems() {
        ArrayList arrayListI = q1.i();
        if (this.renewalDataMap.containsKey(this.selectedVisualIdForAssociation)) {
            for (String str : this.renewalDataMap.get(this.selectedVisualIdForAssociation).getRenewalProductInstanceIds()) {
                ProductInstance productInstance = this.productInstanceMap.get(str);
                String text = getEntitlementName(productInstance, "wdproMobileName").getText();
                if (!text.isEmpty() && productInstance.getPricing().d()) {
                    boolean z = hasBlockoutDates(productInstance.getProductTypeId()) || getStaticCalendarFeature(productInstance.getProductTypeId()).d();
                    AnnualPassItem.Builder webBaseUrl = new AnnualPassItem.Builder(str).setName(text).setProductTypeId(productInstance.getProductTypeId()).setSubtotalPrice(((Pricing) productInstance.getPricing().c()).getSubtotal()).setAnnualPassIconResId(this.apCommerceResourceProvider.provideAnnualPassIconResId()).setFullPaymentDescription(this.apCommerceResourceProvider.provideFullPaymentDescriptionText()).showCalendarClosures(this.apCommerceConfiguration.getThemePark() == DisneyThemePark.DLR).setBlockoutDates(z).setOutOfState(hasOutOfState()).setSoldOut(productInstance.isSoldOut()).setProductCategoryType(ProductCategoryType.ANNUAL_PASS_RENEWALS).setWebBaseUrl(this.commonsEnvironment.getWebBaseUrl());
                    if (productInstance.getFeatureIds() != null) {
                        List<String> list = (List) productInstance.getFeatureIds().g(q1.i());
                        String featureDescription = getFeatureDescription(list, "Admission Days");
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
                        webBaseUrl.setDiscount(getFeatureDescription(list, "Savings"));
                    }
                    if (productInstance.getPolicyIds() != null) {
                        webBaseUrl.setDisclaimersAndPolicies(getPolicyString(getPolicyIdsFromGroup((List) productInstance.getPolicyIds().g(q1.i()), "Terms of Use")));
                    }
                    if (productInstance.isMonthlyPaymentEligible()) {
                        webBaseUrl.setMonthlyPaymentElegible(Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPRenewalsMonthlyPayment", Boolean.class)) && productInstance.isMonthlyPaymentEligible()).setPricePerMonth((String) productInstance.getPricePerMonth().g(APCommerceConstants.BLANK_SPACE));
                    }
                    if (this.descriptionMap.containsKey(productInstance.getProductTypeId() + "-mobileListDescription")) {
                        webBaseUrl.setAdmissionBenefits(getDescriptions(productInstance.getProductTypeId() + "-mobileListDescription"));
                    }
                    webBaseUrl.setThemePark(this.apCommerceConfiguration.getThemePark());
                    arrayListI.add(webBaseUrl.build());
                }
            }
            if (this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.DLR)) {
                Collections.sort(arrayListI);
                return arrayListI;
            }
            if (this.apCommerceConfiguration.getThemePark().equals(DisneyThemePark.WDW)) {
                Collections.sort(arrayListI);
                Collections.reverse(arrayListI);
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangePassDataAccessor
    public Map<String, SelectedPassItem> getAnnualPassItemsToChange() {
        List<SelectedPassItem> selectedItems = getSelectedItems();
        HashMap mapT = t1.t();
        Iterator<Map.Entry<String, String>> it = this.selectedVisualIdToBaseProductInstanceIdMap.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            mapT.put(it.next().getKey(), selectedItems.get(i));
            i++;
        }
        return mapT;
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
        return CATEGORY_ID;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangePassDataAccessor
    public String getChangePassTextAlert() {
        RenewalData renewalData = this.renewalDataMap.get(this.selectedVisualIdForAssociation);
        if (renewalData.isRenewableToCurrentProduct() || !this.selectedVisualIdToBaseProductInstanceIdMap.get(this.selectedVisualIdForAssociation).equals(renewalData.getProductInstanceId())) {
            return null;
        }
        return renewalData.getEntitlementName();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected Map<String, Price> getCumulativePricing() {
        HashMap mapT = t1.t();
        Price.SupportedCurrency supportedCurrency = Price.SupportedCurrency.USD;
        Price.SafeCurrency currency = supportedCurrency.getCurrency();
        BigInteger bigInteger = BigInteger.ZERO;
        Price pricePriceFromCurrency = Price.priceFromCurrency(currency, new BigDecimal(bigInteger));
        Price pricePriceFromCurrency2 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency3 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency4 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency5 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        String currencyCode = supportedCurrency.getCurrency().getCurrencyCode();
        BigDecimal bigDecimal = new BigDecimal(bigInteger);
        BigDecimal bigDecimal2 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal3 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal4 = new BigDecimal(bigInteger);
        BigDecimal bigDecimal5 = new BigDecimal(bigInteger);
        Iterator<String> it = this.selectedVisualIdToProductInstanceIdMap.values().iterator();
        while (it.hasNext()) {
            ProductInstance productInstance = this.productInstanceMap.get(it.next());
            if (productInstance.getPricing().d()) {
                currencyCode = ((Pricing) productInstance.getPricing().c()).getCurrency();
                bigDecimal = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal());
                bigDecimal2 = new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal());
                bigDecimal3 = new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax());
            }
            if (productInstance.getPricePerMonth().d()) {
                bigDecimal4 = new BigDecimal((String) productInstance.getPricePerMonth().c());
            }
            if (productInstance.getDeposit().d()) {
                bigDecimal5 = new BigDecimal((String) productInstance.getDeposit().c());
            }
            pricePriceFromCurrency = pricePriceFromCurrency.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal));
            pricePriceFromCurrency2 = pricePriceFromCurrency2.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal2));
            pricePriceFromCurrency3 = pricePriceFromCurrency3.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal3));
            pricePriceFromCurrency4 = pricePriceFromCurrency4.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal4));
            pricePriceFromCurrency5 = pricePriceFromCurrency5.add(Price.priceFromCurrencyCode(currencyCode, bigDecimal5));
        }
        mapT.put("total_price", pricePriceFromCurrency);
        mapT.put("subtotal_price", pricePriceFromCurrency2);
        mapT.put("tax_price", pricePriceFromCurrency3);
        mapT.put("monthly_price", pricePriceFromCurrency4);
        mapT.put("down_payment", pricePriceFromCurrency5);
        return mapT;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent getNewResponseEvent() {
        return new GuestSelectionWithFetchDataAccessor.GuestSelectionResponseEvent();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public String getOriginalPassesNames() {
        StringBuilder sb = new StringBuilder();
        if (!this.renewalDataMap.isEmpty()) {
            Iterator<RenewalData> it = this.renewalDataMap.values().iterator();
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
        Price.SupportedCurrency supportedCurrency = Price.SupportedCurrency.USD;
        String currencyCode = supportedCurrency.getCurrency().getCurrencyCode();
        Price.SafeCurrency currency = supportedCurrency.getCurrency();
        BigInteger bigInteger = BigInteger.ZERO;
        Price pricePriceFromCurrency = Price.priceFromCurrency(currency, new BigDecimal(bigInteger));
        Price pricePriceFromCurrency2 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency3 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency4 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        Price pricePriceFromCurrency5 = Price.priceFromCurrency(supportedCurrency.getCurrency(), new BigDecimal(bigInteger));
        ProductInstance productInstance = this.productInstanceMap.get(str2);
        if (productInstance.getPricing().d()) {
            currencyCode = ((Pricing) productInstance.getPricing().c()).getCurrency();
            pricePriceFromCurrency = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()));
            pricePriceFromCurrency2 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getTax()));
            pricePriceFromCurrency3 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal(((Pricing) productInstance.getPricing().c()).getTotal()));
        }
        if (productInstance.getPricePerMonth().d()) {
            pricePriceFromCurrency4 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal((String) productInstance.getPricePerMonth().c()));
        }
        if (productInstance.getDeposit().d()) {
            pricePriceFromCurrency5 = Price.priceFromCurrencyCode(currencyCode, new BigDecimal((String) productInstance.getDeposit().c()));
        }
        mapT.put("total_price", pricePriceFromCurrency3);
        mapT.put("subtotal_price", pricePriceFromCurrency);
        mapT.put("tax_price", pricePriceFromCurrency2);
        mapT.put("monthly_price", pricePriceFromCurrency4);
        mapT.put("down_payment", pricePriceFromCurrency5);
        return mapT;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.APCommerceBaseDataManager
    public ProductInstance getProductInstance(String str) {
        return this.productInstanceMap.get(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected List<String> getProductInstanceIds() {
        return this.renewalDataMap.get(this.selectedVisualIdForAssociation).getRenewalProductInstanceIds();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public String getRenewalLandingHeaderDescription() {
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()];
        if (i != 1) {
            return (i == 2 && this.featureMap.get("wdw-apRenewals-eligiblePassesInstructions-mobile") != null && this.featureMap.get("wdw-apRenewals-eligiblePassesInstructions-mobile").getDescriptions().d()) ? ((Description) ((Map) this.featureMap.get("wdw-apRenewals-eligiblePassesInstructions-mobile").getDescriptions().c()).get("shortDescription")).getText() : "";
        }
        return (this.featureMap.get("dlr-apRenewals-eligiblePassesInstructions-mobile") == null || !this.featureMap.get("dlr-apRenewals-eligiblePassesInstructions-mobile").getDescriptions().d()) ? "" : ((Description) ((Map) this.featureMap.get("dlr-apRenewals-eligiblePassesInstructions-mobile").getDescriptions().c()).get("shortDescription")).getText();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public String getRenewalLandingHeaderTitle() {
        int i = AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()];
        if (i != 1) {
            return (i == 2 && this.featureMap.get("wdw-apRenewals-PassesInstructionsTitle-mobile") != null && this.featureMap.get("wdw-apRenewals-PassesInstructionsTitle-mobile").getDescriptions().d()) ? ((Description) ((Map) this.featureMap.get("wdw-apRenewals-PassesInstructionsTitle-mobile").getDescriptions().c()).get("title")).getText() : "";
        }
        return (this.featureMap.get("dlr-apRenewals-PassInstructionsTitle-mobile") == null || !this.featureMap.get("dlr-apRenewals-PassInstructionsTitle-mobile").getDescriptions().d()) ? "" : ((Description) ((Map) this.featureMap.get("dlr-apRenewals-PassInstructionsTitle-mobile").getDescriptions().c()).get("title")).getText();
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

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor
    public List<SelectedPassItem> getSelectedItems() {
        String displayAgeGroup;
        ArrayList arrayListI = q1.i();
        NavigableMap<String, String> navigableMap = this.selectedVisualIdToProductInstanceIdMap;
        if (navigableMap != null && this.productInstanceMap != null) {
            for (Map.Entry<String, String> entry : navigableMap.entrySet()) {
                RenewalData renewalData = this.renewalDataMap.get(entry.getKey());
                p pricing = this.productInstanceMap.get(entry.getValue()).getPricing();
                String subtotal = pricing.d() ? ((Pricing) pricing.c()).getSubtotal() : "0.00";
                if (this.productInstanceMap.get(entry.getValue()).getAgeGroup().d()) {
                    displayAgeGroup = getDisplayAgeGroup((String) this.productInstanceMap.get(entry.getValue()).getAgeGroup().c());
                } else {
                    List<String> optionByType = getOptionByType(entry.getValue(), "ageGroup");
                    displayAgeGroup = !optionByType.isEmpty() ? getDisplayAgeGroup(optionByType.get(0)) : "3+";
                }
                arrayListI.add(new SelectedPassItem.Builder(renewalData.getGuest(), getEntitlementName(this.productInstanceMap.get(entry.getValue()), "wdproMobileName").getText(), renewalData.getSku()).setPrice(subtotal).setSavings(getFeatureDescription((List) this.productInstanceMap.get(entry.getValue()).getFeatureIds().g(q1.i()), "Savings")).setShowAvatar(isWDW()).setAge(displayAgeGroup).build());
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public int getSelectedProductItems() {
        return this.selectedVisualIdToProductInstanceIdMap.size();
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public Map<String, Object[]> getSkuCount() {
        HashMap map = new HashMap();
        for (Map.Entry<String, String> entry : this.selectedVisualIdToProductInstanceIdMap.entrySet()) {
            if (entry != null) {
                RenewalData renewalData = this.renewalDataMap.get(entry.getKey());
                ProductInstance productInstance = this.productInstanceMap.get(entry.getValue());
                if (renewalData != null && productInstance != null && productInstance.getPricing().d()) {
                    String sku = productInstance.getSku();
                    map.put(sku, new Object[]{entry.getKey(), Integer.valueOf(map.containsKey(sku) ? 1 + Integer.valueOf(String.valueOf(((Object[]) map.get(sku))[1])).intValue() : 1)});
                }
            }
        }
        return map;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewAndPurchaseDataAccessor
    public ArrayList<TicketItem> getTicketItems() {
        ArrayList<TicketItem> arrayListI = q1.i();
        for (Map.Entry<String, String> entry : this.selectedVisualIdToProductInstanceIdMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Guest guest = this.renewalDataMap.get(key).getGuest();
            ProductInstance productInstance = this.productInstanceMap.get(value);
            TicketItem.TicketItemBuilder ticketItemBuilderWithAvatarImageUrl = new TicketItem.TicketItemBuilder().setIsConnectedGuest(guest.isConnectedGuest()).withProductInstanceId(value).withCategoryId(CATEGORY_ID).withDtiStoreId(this.apCommerceConfiguration.getThemePark().getContextId()).withEntitlementId(key).withAgeGroup(productInstance.getAgeGroup().d() ? AgeGroup.findByCategory((String) productInstance.getAgeGroup().c()) : AgeGroup.ALL_AGES).withSku(productInstance.getSku()).withAvatarImageUrl(guest.getAvatarURL());
            Set<String> setKeySet = guest.getProfileIdMap().keySet();
            if (setKeySet.contains("swid")) {
                ticketItemBuilderWithAvatarImageUrl.withGuestInfo("swid", guest.getProfileId("swid"));
            } else {
                if (setKeySet.contains("xid")) {
                    ticketItemBuilderWithAvatarImageUrl.withGuestInfo("xid", guest.getProfileId("xid"));
                    ticketItemBuilderWithAvatarImageUrl.withXid(guest.getProfileId("xid"));
                }
                if (setKeySet.contains("guid")) {
                    ticketItemBuilderWithAvatarImageUrl.withGuestInfo("guid", guest.getProfileId("guid"));
                }
            }
            arrayListI.add(ticketItemBuilderWithAvatarImageUrl.build());
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected void handleDataErrors(ListOfEntitlementsResponse listOfEntitlementsResponse) {
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public boolean hasAddOns() {
        Iterator<RenewalData> it = this.renewalDataMap.values().iterator();
        while (it.hasNext()) {
            if (hasAddOns(it.next().getProductInstanceId())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public boolean hasAddonOption() {
        this.selectedVisualIdToProductInstanceIdMap = t1.B(this.selectedVisualIdToBaseProductInstanceIdMap);
        Iterator<Map.Entry<String, String>> it = this.selectedVisualIdToBaseProductInstanceIdMap.entrySet().iterator();
        while (it.hasNext()) {
            String value = it.next().getValue();
            clearSelectedAddons();
            if (!findPossibleAddons(this.productInstanceMap.get(value)).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasOutOfState() {
        Iterator<String> it = this.selectedVisualIdToBaseProductInstanceIdMap.keySet().iterator();
        while (it.hasNext()) {
            Iterator<String> it2 = this.renewalDataMap.get(it.next()).getRenewalProductInstanceIds().iterator();
            while (it2.hasNext()) {
                if (!this.productInstanceMap.get(it2.next()).isMonthlyPaymentEligible()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public boolean hasSunsetPass() {
        Iterator<RenewalData> it = this.renewalDataMap.values().iterator();
        while (it.hasNext()) {
            if (!it.next().isRenewableToCurrentProduct()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangePassDataAccessor
    public boolean isCheckboxEnabled() {
        int size = this.selectedVisualIdToBaseProductInstanceIdMap.size();
        Integer numValueOf = Integer.valueOf(size);
        if (size == 1) {
            return false;
        }
        HashMap mapT = t1.t();
        Iterator<String> it = this.selectedVisualIdToBaseProductInstanceIdMap.keySet().iterator();
        while (it.hasNext()) {
            for (String str : this.renewalDataMap.get(it.next()).getRenewalProductInstanceIds()) {
                if (!mapT.containsKey(str)) {
                    mapT.put(str, 0);
                }
                mapT.put(str, Integer.valueOf(((Integer) mapT.get(str)).intValue() + 1));
            }
        }
        Iterator it2 = mapT.values().iterator();
        while (it2.hasNext()) {
            if (!((Integer) it2.next()).equals(numValueOf)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager, com.disney.wdpro.apcommerce.ui.managers.accessors.EligibilityAccessor
    public boolean isEligibleForMonthlyPayment() {
        if (!Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAPRenewalsMonthlyPayment", Boolean.class))) {
            return false;
        }
        Iterator<String> it = getSelectedProductInstanceIdList().iterator();
        while (it.hasNext()) {
            if (!this.productInstanceMap.get(it.next()).isMonthlyPaymentEligible()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected void onPreFetchData() {
        this.payMonthly = false;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EntitlementAssociationDataManager
    protected void parseResponse(ListOfEntitlementsResponse listOfEntitlementsResponse, ResponseEvent responseEvent) throws ApRenewalRequiredJsonKeyNotFoundException {
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        if (listOfEntitlementsResponse != null) {
            try {
                this.profile = this.profileManager.getAggregatedProfile();
            } catch (Exception e) {
                e.getMessage();
            }
            List<EntitlementData> entitlements = listOfEntitlementsResponse.getEntitlements();
            this.policyMap = listOfEntitlementsResponse.getPolicies();
            this.productInstanceMap = listOfEntitlementsResponse.getProductInstances();
            this.blockoutMap = listOfEntitlementsResponse.getBlockoutDates();
            this.blockoutEndDatesMap = listOfEntitlementsResponse.getBlockoutEndDates();
            this.featureMap = listOfEntitlementsResponse.getFeatures();
            this.descriptionMap = listOfEntitlementsResponse.getDescriptions();
            this.relationshipDetailsMap = listOfEntitlementsResponse.getRelationshipDetails();
            this.addOnsMap = listOfEntitlementsResponse.getAddOns();
            this.blockoutConfiguration = listOfEntitlementsResponse.getBlockoutConfiguration();
            generatePassLists(entitlements, arrayListI2, this.unselectableItems);
            generateAddonDataMap();
        }
        ((GuestSelectionWithFetchDataAccessor.GuestSelectionResponseEvent) responseEvent).setResult(new GuestSelectionWithFetchDataAccessor.GuestSelectionResponse(arrayListI, arrayListI2, this.unselectableItems));
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.EvasBaseDataManager
    protected ResponseEvent recreateResponse() {
        GuestSelectionWithFetchDataAccessor.GuestSelectionResponseEvent guestSelectionResponseEvent = new GuestSelectionWithFetchDataAccessor.GuestSelectionResponseEvent();
        guestSelectionResponseEvent.setResult(recreateRenewableResponse());
        return guestSelectionResponseEvent;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectAllDataAccessor
    public void selectAll() {
        for (Map.Entry<String, RenewalData> entry : this.renewalDataMap.entrySet()) {
            this.selectedVisualIdToBaseProductInstanceIdMap.put(entry.getKey(), entry.getValue().getProductInstanceId());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassDataAccessor
    public void selectProduct(String str) {
        this.selectedVisualIdToBaseProductInstanceIdMap.put(this.selectedVisualIdForAssociation, str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.ChangePassDataAccessor
    public void selectProductForAllSelectedPasses(String str) {
        Iterator<String> it = this.selectedVisualIdToBaseProductInstanceIdMap.keySet().iterator();
        while (it.hasNext()) {
            this.selectedVisualIdToBaseProductInstanceIdMap.put(it.next(), str);
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.GuestSelectionWithFetchDataAccessor
    public void selectVisualIdForAssociation(String str) {
        this.selectedVisualIdForAssociation = str;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.SelectAllDataAccessor
    public boolean showSelectAll() {
        return true;
    }

    @Override // com.disney.wdpro.apcommerce.ui.managers.accessors.BaseAddonAccessor
    public void updateProductInstanceIdWithAddons(String str, Set<String> set) {
        ProductInstance productInstance = this.productInstanceMap.get(this.selectedVisualIdToBaseProductInstanceIdMap.get(str));
        saveSelectedAddon(set);
        Iterator<Map.Entry<AddonData, List<SelectableGuestItem>>> it = this.selectedAddonDataToSelectableGuestListMap.entrySet().iterator();
        while (it.hasNext()) {
            SelectableGuestItem selectableGuestItemFindSelectedGuest = findSelectedGuest(str, it.next().getValue());
            if (selectableGuestItemFindSelectedGuest != null) {
                selectableGuestItemFindSelectedGuest.updateProductAddonIds(set);
            }
        }
        if (productInstance != null) {
            evaluateAddons(str, productInstance);
        }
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
            Iterator<String> it = navigableMap.values().iterator();
            while (it.hasNext()) {
                ProductInstance productInstance = this.productInstanceMap.get(it.next());
                if (productInstance.getPricePerMonth().d()) {
                    scale2 = scale2.add(new BigDecimal((String) productInstance.getPricePerMonth().c()));
                }
                if (productInstance.getPricing().d()) {
                    scale = scale.add(new BigDecimal(((Pricing) productInstance.getPricing().c()).getSubtotal()));
                }
                if (productInstance.getDeposit().d()) {
                    scale3 = scale3.add(new BigDecimal((String) productInstance.getDeposit().c()));
                }
            }
        }
        return new MultiplePaymentOption.Builder(scale2.toString(), scale.toString(), this.apCommerceResourceProvider.provideMonthlyPaymentResidentCheckBoxTextResId()).setDownPayment(scale3.toString()).setPayMonthly(true).setShouldShowDownPayment(false).build();
    }
}
