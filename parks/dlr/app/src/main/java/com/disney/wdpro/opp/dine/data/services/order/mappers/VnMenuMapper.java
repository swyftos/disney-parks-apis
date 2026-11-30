package com.disney.wdpro.opp.dine.data.services.order.mappers;

import com.disney.wdpro.opp.dine.data.services.order.model.DinePlanCoupon;
import com.disney.wdpro.opp.dine.data.services.order.model.DinePlanCouponCode;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityCoupon;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuOptionalModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuRequiredModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuSpecialEventHour;
import com.disney.wdpro.opp.dine.data.services.order.model.PackagingOption;
import com.disney.wdpro.opp.dine.data.services.order.model.PackagingOptionDeserializer;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppStand;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.u;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.venuenext.vnfmdata.data.DinningPlan;
import com.venuenext.vnfmdata.data.ItemCategoriesMapper;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.ModifierCategory;
import com.venuenext.vnfmdata.data.ModifierGroup;
import com.venuenext.vnfmdata.data.Product;
import com.venuenext.vnfmdata.data.ProductCategory;
import com.venuenext.vnfmdata.data.ProductGroup;
import com.venuenext.vnfmdata.data.ProductInfo;
import com.venuenext.vnfmdata.data.SpecialEventHours;
import com.venuenext.vnfmdata.data.Stand;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public class VnMenuMapper {
    private static final String ALLERGY_FRIENDLY_CATEGORY = "Allergy Friendly";
    private static final String BEVERAGE_CATEGORY = "beverage";
    private static final int DECIMAL_POINT_POSITION_TO_CENTS = 2;
    private static final String ENTITLEMENTS_KEY = "entitlements";
    private static final String THEME_WATER_PARK_REGEX = "\\s*(?:(?:Water)|(?:Theme))?\\s*Park";
    private static final String UNCATEGORIZED = "Uncategorized";
    protected static final HashSet<String> menuCategories = new HashSet<>();

    private static void buildCategory(FacilityMenu.Builder builder, ProductCategory productCategory, ProductCategory productCategory2, Map<String, ProductCategory> map, Map<String, Map<String, MenuCategory>> map2, String str, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        String parentId;
        ProductCategory.ProductCategoryClassification productCategoryClassification;
        MenuCategory.Builder builder2 = new MenuCategory.Builder();
        if (productCategory == null) {
            return;
        }
        String categoryUuid = productCategory.getCategoryUuid();
        builder2.setName(productCategory.getCategoryName()).setId(categoryUuid).setLottieUrl(productCategory.getCategoryCustomImageUrl()).setFeatured(productCategory.isFeatured()).setMessageTitle(productCategory.getUserHeader()).setMessageBody(productCategory.getUserLongDescription()).setMessageAction(productCategory.getUserShortDescription());
        ProductCategory.ProductCategoryClassification.List userClassifications = productCategory.getUserClassifications();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) userClassifications) || (productCategoryClassification = (ProductCategory.ProductCategoryClassification) userClassifications.get(0)) == null) {
            parentId = null;
        } else {
            String id = productCategoryClassification.getId();
            parentId = productCategoryClassification.getParentId();
            Map<String, MenuCategory> linkedHashMap = map2.get(id);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                map2.put(id, linkedHashMap);
            }
            builder2.setSubCategoryMap(linkedHashMap);
        }
        boolean zB = y.b(parentId);
        if (productCategory2 != null) {
            ProductGroup.List productGroups = productCategory2.getProductGroups();
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) productGroups)) {
                boolean zIsAllergyFriendlyCategory = isAllergyFriendlyCategory(productCategory2);
                Iterator it = productGroups.iterator();
                while (it.hasNext()) {
                    builder2.addProduct(buildProduct((ProductGroup) it.next(), map, zIsAllergyFriendlyCategory, str, oppServicesCrashHelper, gson));
                }
            }
        }
        MenuCategory menuCategoryBuild = builder2.build();
        if (zB) {
            HashSet<String> hashSet = menuCategories;
            if (hashSet.contains(menuCategoryBuild.getId())) {
                return;
            }
            builder.addMenuCategory(menuCategoryBuild);
            hashSet.add(menuCategoryBuild.getId());
            return;
        }
        Map<String, MenuCategory> linkedHashMap2 = map2.get(parentId);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
            map2.put(parentId, linkedHashMap2);
        }
        linkedHashMap2.put(categoryUuid, menuCategoryBuild);
    }

    private static Map<String, ProductCategory> buildMenuCategoryMap(ProductCategory.List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ProductCategory productCategory = (ProductCategory) it.next();
            if (isValidProductCategory(productCategory)) {
                map.put(productCategory.getCategoryUuid(), productCategory);
            }
        }
        return map;
    }

    private static MenuProduct buildModifierProduct(ProductGroup productGroup, Map<String, ProductCategory> map, String str, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        return buildProduct(productGroup, map, false, false, str, oppServicesCrashHelper, gson);
    }

    private static List<MenuOptionalModifier> buildOptionalModifiers(ModifierGroup modifierGroup, Map<String, ProductCategory> map, String str, String str2, String str3, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        if (modifierGroup == null) {
            oppServicesCrashHelper.recordNullModifierGroupEvent(str, str3, str2);
            return null;
        }
        ModifierCategory modifierCategory = modifierGroup.getModifierCategory();
        if (modifierCategory == null) {
            oppServicesCrashHelper.recordNullModifierCategoryEvent(str, str3, str2);
            return null;
        }
        ProductGroup.List<ProductGroup> productGroups = modifierCategory.getProductGroups();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) productGroups)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (ProductGroup productGroup : productGroups) {
            ProductInfo productInfo = productGroup.getProductInfo();
            MenuOptionalModifier.Builder builderIsAvailable = new MenuOptionalModifier.Builder().setId(productGroup.getMenuItemUuid()).setName(productInfo.getName()).setSkuId(getProductSkuId(productGroup)).setImageUrl(CollectionUtils.getFirstItemIfPresent(productInfo.getListImageUrls())).setMaxCount(productInfo.getMaxModifiersCount()).setMinCount(productInfo.getMinModifiersCount()).isAvailable(isProductAvailable(productGroup).booleanValue());
            ModifierGroup.List<ModifierGroup> modifierGroups = productInfo.getModifierGroups();
            if (!CollectionUtils.isNullOrEmpty((Collection<?>) modifierGroups)) {
                for (ModifierGroup modifierGroup2 : modifierGroups) {
                    ProductGroup.List<ProductGroup> productGroups2 = modifierGroup2.getModifierCategory().getProductGroups();
                    if (!CollectionUtils.isNullOrEmpty((Collection<?>) productGroups2)) {
                        for (ProductGroup productGroup2 : productGroups2) {
                            if (modifierGroup2.isDefault(productGroup2)) {
                                builderIsAvailable.setDefaultSelectedProductId(productGroup2.getMenuItemUuid());
                            }
                            builderIsAvailable.setUpsell(modifierGroup.isFeatured(productGroup));
                            builderIsAvailable.addMenuProduct(buildModifierProduct(productGroup2, map, str, oppServicesCrashHelper, gson));
                        }
                        arrayList.add(builderIsAvailable.build());
                    }
                }
            }
        }
        return arrayList;
    }

    static List<PackagingOption> buildPackagingOptions(Menu.PackagingRequirementsList packagingRequirementsList) {
        Object objFromJson;
        if (CollectionUtils.isNullOrEmpty((Collection<?>) packagingRequirementsList)) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(packagingRequirementsList.size());
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(PackagingOption.class, new PackagingOptionDeserializer()).create();
        Iterator it = packagingRequirementsList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (gsonCreate == null) {
                try {
                    objFromJson = gsonCreate.fromJson(str, PackagingOption.class);
                } catch (JsonSyntaxException e) {
                    e.getMessage();
                }
            } else {
                objFromJson = GsonInstrumentation.fromJson(gsonCreate, str, PackagingOption.class);
            }
            arrayList.add((PackagingOption) objFromJson);
        }
        return arrayList;
    }

    private static MenuProduct buildProduct(ProductGroup productGroup, Map<String, ProductCategory> map, boolean z, String str, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        return buildProduct(productGroup, map, false, z, str, oppServicesCrashHelper, gson);
    }

    private static MenuRequiredModifier buildRequiredModifier(ModifierGroup modifierGroup, Map<String, ProductCategory> map, String str, String str2, String str3, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        if (modifierGroup == null) {
            oppServicesCrashHelper.recordNullModifierGroupEvent(str, str3, str2);
            return null;
        }
        ModifierCategory modifierCategory = modifierGroup.getModifierCategory();
        if (modifierCategory == null) {
            oppServicesCrashHelper.recordNullModifierCategoryEvent(str, str3, str2);
            return null;
        }
        MenuRequiredModifier.Builder type = new MenuRequiredModifier.Builder().setId(modifierCategory.getCategoryUuid()).setName(modifierCategory.getCategoryName()).setMaxCount(modifierGroup.getMaxCount()).setMinCount(modifierGroup.getMinCount()).setType(getRequiredModifierType(modifierGroup));
        ProductGroup.List<ProductGroup> productGroups = modifierCategory.getProductGroups();
        if (productGroups == null || productGroups.isEmpty()) {
            return type.build();
        }
        for (ProductGroup productGroup : productGroups) {
            String menuItemUuid = productGroup.getMenuItemUuid();
            if (modifierGroup.isDefault(productGroup)) {
                type.setDefaultSelectedProductId(menuItemUuid);
            }
            if (isToggleableProduct(modifierGroup, productGroup)) {
                type.addToggleableProductId(menuItemUuid).setNestedLabel(modifierGroup.getToggleCopy());
            }
            type.addMenuProduct(buildModifierProduct(productGroup, map, str, oppServicesCrashHelper, gson));
        }
        return type.build();
    }

    private static List<MenuSpecialEventHour> buildSpecialEventHours(SpecialEventHours.List list) {
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list)) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEventHours specialEventHours = (SpecialEventHours) it.next();
            arrayList.add(new MenuSpecialEventHour.Builder().eventName(specialEventHours.getEventName()).eventUrl(specialEventHours.getEventUrl()).externalEventType(specialEventHours.getExternalEventType()).copyHeader(specialEventHours.getCopyHeader()).copySummary(specialEventHours.getCopySummary()).cta(specialEventHours.getCta()).ctaUrl(specialEventHours.getCtaUrl()).endTime(specialEventHours.getEndTime()).startTime(specialEventHours.getStartTime()).type(specialEventHours.getType()).build());
        }
        return arrayList;
    }

    public static MenuProduct buildUpsellProduct(ProductGroup productGroup, ProductCategory.List list, String str, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        return buildProduct(productGroup, transformMajorCategoriesList(list), true, false, str, oppServicesCrashHelper, gson);
    }

    static List<FacilityCoupon> createFacilityCoupons(Stand stand, Gson gson) {
        if (stand != null && stand.getCustomerAttributes() != null) {
            try {
                JSONArray jSONArray = stand.getCustomerAttributes().getJSONArray(ENTITLEMENTS_KEY);
                String string = jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray);
                if (!y.b(string)) {
                    Type type = new TypeToken<ArrayList<FacilityCoupon>>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper.2
                    }.getType();
                    return (List) (gson == null ? gson.fromJson(string, type) : GsonInstrumentation.fromJson(gson, string, type));
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return n1.i();
    }

    static Facility.FacilityType getFacilityTypeForProductType(int i) {
        if (i != 1) {
            return i != 2 ? Facility.FacilityType.UNKNOWN : Facility.FacilityType.MERCHANDISE;
        }
        return Facility.FacilityType.RESTAURANT;
    }

    private static String getLinkedMenuItemUuid(ProductGroup productGroup) {
        Product.List productVariants = productGroup.getProductVariants();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) productVariants)) {
            return null;
        }
        return ((Product) productVariants.get(0)).getLinkedMenuItemUuid();
    }

    private static int getProductMenuCategory(ItemCategoriesMapper.List list, Map<String, ProductCategory> map) {
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list) || map == null) {
            return 1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ProductCategory productCategory = map.get(((ItemCategoriesMapper) it.next()).getCategoryUuid());
            if (productCategory != null && BEVERAGE_CATEGORY.equalsIgnoreCase(productCategory.getCategoryName())) {
                return 2;
            }
        }
        return 1;
    }

    private static String getProductSkuId(ProductGroup productGroup) {
        Product.List productVariants = productGroup.getProductVariants();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) productVariants)) {
            return null;
        }
        return ((Product) productVariants.get(0)).getProductSKU();
    }

    private static int getRequiredModifierType(ModifierGroup modifierGroup) {
        return modifierGroup.isSingleSelection() ? 1 : 2;
    }

    public static Menu getVnMenuFromStand(Stand stand) {
        if (stand == null) {
            return null;
        }
        Menu.List menus = stand.getMenus();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) menus)) {
            return null;
        }
        return (Menu) menus.get(0);
    }

    private static boolean isAllergyFriendlyCategory(ProductCategory productCategory) {
        return ALLERGY_FRIENDLY_CATEGORY.equalsIgnoreCase(productCategory.getCategoryType());
    }

    private static Boolean isProductAvailable(ProductGroup productGroup) {
        return Boolean.valueOf(productGroup.isInventoryStateAvailable());
    }

    private static boolean isToggleableProduct(ModifierGroup modifierGroup, ProductGroup productGroup) {
        List toggleableProductUuids = modifierGroup.getToggleableProductUuids();
        if (CollectionUtils.isNullOrEmpty(toggleableProductUuids)) {
            return false;
        }
        return toggleableProductUuids.contains(productGroup.getMenuItemUuid());
    }

    private static boolean isValidProductCategory(ProductCategory productCategory) {
        return (productCategory == null || productCategory.isMajor() || UNCATEGORIZED.equalsIgnoreCase(productCategory.getCategoryName())) ? false : true;
    }

    private static int mapVnPriceToPriceInCents(float f) {
        return Math.round(f * 100.0f);
    }

    @Deprecated
    public static List<Facility> mapVnStandListToFacilityList(Stand.List list, final Gson gson, final OppServicesCrashHelper oppServicesCrashHelper) {
        return n1.j(h1.e(h1.t(list, new k<Stand, Facility>() { // from class: com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper.1
            public Facility apply(Stand stand) {
                if (stand == null) {
                    return null;
                }
                return VnMenuMapper.mapVnStandToFacility(stand, gson, oppServicesCrashHelper);
            }
        }), u.j()));
    }

    public static Facility mapVnStandToFacility(Stand stand, Gson gson, OppServicesCrashHelper oppServicesCrashHelper) {
        return mapVnStandToFacility(stand, null, gson, oppServicesCrashHelper);
    }

    public static p<FacilityMenu> mapVnStandToFacilityMenu(Stand stand, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) {
        OppServicesCrashHelper oppServicesCrashHelper2;
        Gson gson2;
        Menu vnMenuFromStand = getVnMenuFromStand(stand);
        if (vnMenuFromStand == null) {
            return p.a();
        }
        FacilityMenu.Builder builder = new FacilityMenu.Builder();
        builder.setId(vnMenuFromStand.getStandMenuUuid()).setAlcoholMaxCount(vnMenuFromStand.getAlcoholLimit()).setMaxTotalPrice(mapVnPriceToPriceInCents(vnMenuFromStand.getMaxTotalPrice())).setMealPeriodName(vnMenuFromStand.getDisplayName()).setOrdersEnabled(vnMenuFromStand.isOrdersEnabled()).setStartTime(vnMenuFromStand.getStartTime()).setEndTime(vnMenuFromStand.getEndTime()).setPackagingOptions(buildPackagingOptions(vnMenuFromStand.getPackagingRequirements())).setSalesTaxIncludedAplicable(stand.isTaxInclusive()).setAlcoholWarningMessage(stand.getAlcoholWarningMessage());
        ProductCategory.List<ProductCategory> categories = stand.getCategories();
        if (CollectionUtils.isNullOrEmpty((Collection<?>) categories)) {
            return p.e(builder.build());
        }
        Map<String, ProductCategory> mapTransformMajorCategoriesList = transformMajorCategoriesList(vnMenuFromStand.getMajorCategories());
        builder.setDisclaimers(DisclaimerMapper.getMenuDisclaimers(stand.getCategories(), gson));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ProductCategory> mapBuildMenuCategoryMap = buildMenuCategoryMap(vnMenuFromStand.getMenuCategories());
        menuCategories.clear();
        for (ProductCategory productCategory : categories) {
            if (isValidProductCategory(productCategory)) {
                oppServicesCrashHelper2 = oppServicesCrashHelper;
                gson2 = gson;
                buildCategory(builder, productCategory, mapBuildMenuCategoryMap.get(productCategory.getCategoryUuid()), mapTransformMajorCategoriesList, linkedHashMap, stand.getStandUuid(), oppServicesCrashHelper2, gson2);
            } else {
                oppServicesCrashHelper2 = oppServicesCrashHelper;
                gson2 = gson;
            }
            oppServicesCrashHelper = oppServicesCrashHelper2;
            gson = gson2;
        }
        builder.setSpecialEventHours(buildSpecialEventHours(vnMenuFromStand.getSpecialEventsHours()));
        return p.e(builder.build());
    }

    private static MenuProduct.Builder processDinePlanEligibleCoupons(MenuProduct.Builder builder, ProductInfo productInfo) {
        DinningPlan.List<DinningPlan> dinningPlanEligibilities = productInfo.getDinningPlanEligibilities();
        if (!CollectionUtils.isNullOrEmpty((Collection<?>) dinningPlanEligibilities)) {
            for (DinningPlan dinningPlan : dinningPlanEligibilities) {
                String couponCode = dinningPlan.getCouponCode();
                builder.addEligibleDinePlanCoupon(new DinePlanCoupon.Builder().setId(dinningPlan.getId()).setName(dinningPlan.getName()).setCode(dinningPlan.getCouponCode()).setType(dinningPlan.getType()).setYear(dinningPlan.getYear()).build());
                if (DinePlanCouponCode.SNACK.equals(couponCode)) {
                    builder.setDinePlanSnack();
                }
            }
        }
        return builder;
    }

    public static String removeWaterOrThemeParkFromParkName(String str) {
        return y.b(str) ? "" : str.replaceAll(THEME_WATER_PARK_REGEX, "");
    }

    private static Map<String, ProductCategory> transformMajorCategoriesList(ProductCategory.List list) {
        if (CollectionUtils.isNullOrEmpty((Collection<?>) list)) {
            return null;
        }
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ProductCategory productCategory = (ProductCategory) it.next();
            map.put(productCategory.getCategoryUuid(), productCategory);
        }
        return map;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonSyntaxException */
    private static MenuProduct buildProduct(ProductGroup productGroup, Map<String, ProductCategory> map, boolean z, boolean z2, String str, OppServicesCrashHelper oppServicesCrashHelper, Gson gson) throws JsonSyntaxException {
        Map<String, ProductCategory> map2;
        String str2;
        OppServicesCrashHelper oppServicesCrashHelper2;
        Gson gson2;
        MenuProduct.Builder builder = new MenuProduct.Builder();
        if (productGroup == null || productGroup.getProductInfo() == null) {
            return builder.build();
        }
        ProductInfo productInfo = productGroup.getProductInfo();
        int productMenuCategory = getProductMenuCategory(productInfo.getCategories(), map);
        List<OppDisclaimer> listFilterProductDisclaimers = DisclaimerMapper.filterProductDisclaimers(productInfo.getCategories(), map, gson);
        builder.setSkuId(getProductSkuId(productGroup));
        builder.setId(productGroup.getMenuItemUuid()).setName(productInfo.getName()).setLongDescription(productInfo.getDescription()).setShortDescription(productInfo.getMarketingDescription()).setPriceInCents(productInfo.getDefaultPrice().movePointRight(2).intValue()).setDetailImageUrl(CollectionUtils.getFirstItemIfPresent(productInfo.getDetailImageUrls())).setFeaturedImageUrl(CollectionUtils.getFirstItemIfPresent(productInfo.getFeaturedImageUrls())).setUpsellImageUrl(CollectionUtils.getFirstItemIfPresent(productInfo.getListImageUrls())).setCategoryType(productMenuCategory).setComboMeal(productInfo.isCombo()).setUpsell(z).setAlcohol(productInfo.isAlcohol()).setAllergyFriendly(z2).setLinkedMenuItemUuid(getLinkedMenuItemUuid(productGroup)).setCustomImageUrl(productInfo.getCustomImageUrl()).setCustomMessageHeader(productInfo.getCustomerMessageHeader()).setCustomMessageCopy(productInfo.getCustomerMessageCopy()).setDisclaimers(listFilterProductDisclaimers).isAvailable(isProductAvailable(productGroup).booleanValue());
        MenuProduct.Builder builderProcessDinePlanEligibleCoupons = processDinePlanEligibleCoupons(builder, productInfo);
        ModifierGroup.List<ModifierGroup> modifierGroups = productInfo.getModifierGroups();
        if (!CollectionUtils.isNullOrEmpty((Collection<?>) modifierGroups)) {
            for (ModifierGroup modifierGroup : modifierGroups) {
                if (modifierGroup.isRequired()) {
                    map2 = map;
                    str2 = str;
                    oppServicesCrashHelper2 = oppServicesCrashHelper;
                    gson2 = gson;
                    MenuRequiredModifier menuRequiredModifierBuildRequiredModifier = buildRequiredModifier(modifierGroup, map2, str2, productInfo.getName(), productGroup.getMenuItemUuid(), oppServicesCrashHelper2, gson2);
                    if (menuRequiredModifierBuildRequiredModifier != null) {
                        builderProcessDinePlanEligibleCoupons.addRequiredModifier(menuRequiredModifierBuildRequiredModifier);
                    }
                } else {
                    map2 = map;
                    str2 = str;
                    oppServicesCrashHelper2 = oppServicesCrashHelper;
                    gson2 = gson;
                    List<MenuOptionalModifier> listBuildOptionalModifiers = buildOptionalModifiers(modifierGroup, map2, str2, productInfo.getName(), productGroup.getMenuItemUuid(), oppServicesCrashHelper2, gson2);
                    if (listBuildOptionalModifiers != null) {
                        builderProcessDinePlanEligibleCoupons.addOptionalModifiers(listBuildOptionalModifiers);
                    }
                }
                map = map2;
                str = str2;
                oppServicesCrashHelper = oppServicesCrashHelper2;
                gson = gson2;
            }
        }
        return builderProcessDinePlanEligibleCoupons.build();
    }

    public static Facility mapVnStandToFacility(Stand stand, OppStand oppStand, Gson gson, OppServicesCrashHelper oppServicesCrashHelper) {
        Facility.Builder facilityType = new Facility.Builder().setId(stand.getStandUuid()).setStoreId(stand.getExternalRefId()).setName(stand.getName()).setImageUrl(stand.getStandImageUrl()).setLocationLand(stand.getAncestorLocationLandArea()).setLocationParkResort(removeWaterOrThemeParkFromParkName(stand.getAncestorLocationParkResort())).setVendorId(stand.getVendorId()).setRtpStoreNumber(stand.getRtpStoreNumber()).setVnStand(stand).setFacilityCoupons(createFacilityCoupons(stand, gson)).setFacilityType(getFacilityTypeForProductType(stand.getProductType()));
        if (oppStand != null) {
            facilityType.setAffiliations(oppStand.getGuestAffiliations());
        }
        p<FacilityMenu> pVarMapVnStandToFacilityMenu = mapVnStandToFacilityMenu(stand, oppServicesCrashHelper, gson);
        if (pVarMapVnStandToFacilityMenu.d()) {
            facilityType.setHasActiveMealPeriod(true).setFacilityMenu((FacilityMenu) pVarMapVnStandToFacilityMenu.c());
        }
        return facilityType.build();
    }
}
