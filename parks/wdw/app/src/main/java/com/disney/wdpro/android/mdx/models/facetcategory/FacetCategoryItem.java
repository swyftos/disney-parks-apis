package com.disney.wdpro.android.mdx.models.facetcategory;

import gp.j;
import gp.k;

/* JADX INFO: loaded from: classes33.dex */
public enum FacetCategoryItem implements k {
    ACTIVITY_TYPE(j.a.ACTIVITY_TYPE, "Activity Type", vk.k.cb_facet_category_activity_type, vk.k.activity_facet),
    AGE(j.a.AGE, "Age", vk.k.cb_facet_category_age_type, vk.k.age_facet),
    CUISINE(j.a.CUISINE, "Cuisine", vk.k.cb_facet_category_cuisine_type, vk.k.cuisine_facet),
    RESERVATION_OFFERINGS(j.a.RESERVATION_OFFERINGS, "Celebration Add-Ons", vk.k.cb_facet_category_reservation_offerings, vk.k.reservation_offerings),
    DINING_EXP(j.a.DINING_EXP, "Dining Experience", vk.k.cb_facet_category_dining_experience_type, vk.k.dining_experience_facet),
    ENTERTAINMENT_TYPE(j.a.ENTERTAINMENT_TYPE, "Entertainment Type", vk.k.cb_facet_category_entertainment_type, vk.k.entertainment_type_facet),
    EXPERIENCE_TYPE(j.a.EXPERIENCE_TYPE, "Experience Type", vk.k.cb_facet_category_experience_type, vk.k.experience_type_facet),
    HEIGHT(j.a.HEIGHT, "Height", vk.k.cb_facet_category_height_type, vk.k.height_facet),
    INTERESTS(j.a.INTERESTS, "Interests", vk.k.cb_finder_detail_interests, vk.k.interests_facet),
    MERCHANDISE(j.a.MERCHANDISE, "Merchandise", vk.k.cb_facet_category_merchandise_type, vk.k.merchandise_facet),
    PRICE(j.a.PRICE, "Price", vk.k.cb_finder_detail_price, vk.k.price_facet),
    PRICE_RANGE(j.a.PRICE_RANGE, "Price Range", vk.k.cb_facet_category_price_range_type, vk.k.price_range_facet),
    TABLE_SERVICE(j.a.TABLE_SERVICE, "Table Service", vk.k.cb_facet_category_dining_experience_type, vk.k.table_service_facet),
    THRILL_LEVEL(j.a.THRILL_LEVEL, "Thrill Factor", vk.k.cb_facet_category_thrill_type, vk.k.thrill_factor_facet),
    PHOTOPASS_CATEGORY(j.a.PHOTOPASS_CATEGORY, "Photopass Category", vk.k.cb_facet_category_photopass, vk.k.photopass_category_facet),
    ACCESSIBILITY_SERVICE_ANIMALS(j.a.ACCESSIBILITY_SERVICE_ANIMALS, "Service Animals", vk.k.cb_facet_category_service_animals_type, vk.k.service_animals_facet),
    ACCESSIBILITY_PHYSICAL_CON(j.a.ACCESSIBILITY_PHYSICAL_CON, "Physical Considerations", vk.k.cb_facet_category_physical_considerations_type, vk.k.physical_considerations_facet),
    ACCESSIBILITY_MOBILITIES(j.a.ACCESSIBILITY_MOBILITIES, "Mobility Disabilities", vk.k.cb_facet_category_mobility_disabilities_type, vk.k.mobility_disabilities_facet),
    ACCESSIBILITY_HEARING_VISUAL(j.a.ACCESSIBILITY_HEARING_VISUAL, "Hearing & Visual Disability Services", vk.k.cb_facet_category_hearing_visual_type, vk.k.hearing_and_visual_disability_facet),
    GUEST_SERVICES(j.a.GUEST_SERVICES, "Guest Services", vk.k.cb_facility_type_guest_services, vk.k.guest_services_facet),
    DINING_PLAN(j.a.DINING_PLAN, "Dining Plan", vk.k.cb_facet_category_dining_plans_type, vk.k.dining_plans_facet),
    QUICK(j.a.QUICK, "Quick Service", vk.k.cb_facet_category_quick_service_type, vk.k.facet_quick_service_facet),
    FEATURES(j.a.FEATURES, "Features", vk.k.cb_facet_category_features_type, vk.k.features_facet),
    SPA_SERVICES(j.a.SPA_SERVICES, "Spa Services", vk.k.cb_facet_category_spa_services_type, vk.k.spa_services_facet),
    GUEST_RATING(j.a.GUEST_RATING, "Guest Rating", vk.k.cb_facet_category_guest_rating, vk.k.guest_rating),
    HOTEL_TYPE(j.a.HOTEL_TYPE, "Hotel Type", vk.k.cb_facet_category_hotel_type, vk.k.hotel_type),
    HOTEL_CATEGORY(j.a.HOTEL_CATEGORY, "Hotel Category", vk.k.cb_facet_category_hotel_category_type, vk.k.hotel_category),
    HOTEL_LOCATION(j.a.HOTEL_LOCATION, "Hotel Location", vk.k.cb_facet_category_hotel_location_type, vk.k.hotel_location),
    HOTEL_CHARACTERISTICS(j.a.HOTEL_CHARACTERISTICS, "Hotel Characteristics", vk.k.cb_facet_category_hotel_characteristics_type, vk.k.hotel_characteristics);

    private j.a categoryType;
    private int displayStringResourceId;
    private String name;
    private int valueResourceId;

    FacetCategoryItem(j.a aVar, String str, int i, int i2) {
        this.categoryType = aVar;
        this.displayStringResourceId = i;
        this.valueResourceId = i2;
        this.name = str;
    }

    public static FacetCategoryItem getFacetCategoryItemByName(String str) {
        for (FacetCategoryItem facetCategoryItem : values()) {
            if (facetCategoryItem.getName().equals(str)) {
                return facetCategoryItem;
            }
        }
        return null;
    }

    public int getDisplayStringResourceId() {
        return this.displayStringResourceId;
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public String getName() {
        return this.name;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
