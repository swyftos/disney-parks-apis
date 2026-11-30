package com.disney.wdpro.dlr.model.facetcategories;

import com.disney.wdpro.dlr.t;
import ro.j;
import ro.k;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public enum FacetCategoryTitleItem implements k {
    ACTIVITY_TYPE(j.a.ACTIVITY_TYPE, t.cb_facet_category_activity_type, t.activity_type),
    AGE(j.a.AGE, t.cb_facet_category_age_type, t.age),
    ANNUAL_PASS(j.a.ANNUAL_PASS, t.cb_facet_category_annual_passholder_type, t.annual_pass),
    CUISINE(j.a.CUISINE, t.cb_facet_category_cuisine_type, t.cuisine),
    RESERVATION_OFFERINGS(j.a.RESERVATION_OFFERINGS, t.cb_facet_category_reservation_offerings, t.reservation_offerings),
    DINING_EXP(j.a.DINING_EXP, t.cb_facet_category_dining_experience_type, t.dining_experience),
    ENTERTAINMENT_TYPE(j.a.ENTERTAINMENT_TYPE, t.cb_facet_category_entertainment_type, t.entertainment_type),
    EXPERIENCE_TYPE(j.a.EXPERIENCE_TYPE, t.cb_facet_category_experience_type, t.experience_type),
    HEIGHT(j.a.HEIGHT, t.cb_facet_category_height_type, t.height),
    INTERESTS(j.a.INTERESTS, t.cb_finder_detail_interests, t.interests),
    MEAL_PERIOD(j.a.MEAL_PERIOD, t.cb_facet_category_meal_period_type, t.meal_period),
    MERCHANDISE(j.a.MERCHANDISE, t.cb_facet_category_merchandise_type, t.merchandise),
    PRICE(j.a.PRICE, t.cb_finder_detail_price, t.price_facet),
    PRICE_RANGE(j.a.PRICE_RANGE, t.cb_facet_category_price_range_type, t.price_range),
    TABLE_SERVICE(j.a.TABLE_SERVICE, t.cb_facet_category_dining_experience_type, t.table_service_facet),
    THRILL_LEVEL(j.a.THRILL_LEVEL, t.cb_facet_category_thrill_type, t.thrill_factor),
    PHOTOPASS_CATEGORY(j.a.PHOTOPASS_CATEGORY, t.cb_facet_category_photopass, t.photopass_category),
    ACCESSIBILITY_SERVICE_ANIMALS(j.a.ACCESSIBILITY_SERVICE_ANIMALS, t.cb_facet_category_service_animals_type, t.service_animals),
    ACCESSIBILITY_PHYSICAL_CON(j.a.ACCESSIBILITY_PHYSICAL_CON, t.cb_facet_category_physical_considerations_type, t.physical_considerations),
    ACCESSIBILITY_MOBILITIES(j.a.ACCESSIBILITY_MOBILITIES, t.cb_facet_category_mobility_disabilities_type, t.mobility_disabilities),
    ACCESSIBILITY_HEARING_VISUAL(j.a.ACCESSIBILITY_HEARING_VISUAL, t.cb_facet_category_hearing_visual_type, t.hearing_and_visual_disability),
    GUEST_SERVICES(j.a.GUEST_SERVICES, t.cb_facility_type_guest_services, t.guest_services),
    OTHER_DINING(j.a.OTHER_DINING, t.cb_facet_category_other_dining, t.other_dining),
    GUEST_RATING(j.a.GUEST_RATING, t.cb_facet_category_guest_rating, t.guest_rating),
    QUICK_SERVICE(j.a.QUICK, t.cb_facet_category_quick_service_type, t.quick_service_facet),
    FEATURES(j.a.FEATURES, t.cb_facet_category_features_type, t.features_type),
    HOTEL_CATEGORY(j.a.HOTEL_CATEGORY, t.cb_facet_category_hotel_category_type, t.hotel_category),
    HOTEL_DISTANCE_DISNEYLAND_RESORT(j.a.DISTANCE_DISNEYLAND_RESORT, t.cb_facet_category_distance_disneyland_resort, t.distance_disneyland_resort),
    HOTEL_AMENITIES(j.a.HOTEL_AMENITIES, t.cb_facet_category_hotel_amenities_type, t.hotel_amenities),
    HOTEL_DINING(j.a.HOTEL_DINING, t.cb_facet_category_hotel_dining, t.hotel_dining),
    HOTEL_ROOM_FEATURES(j.a.HOTEL_ROOM_FEATURES, t.cb_facet_category_room_features, t.room_features);

    private j.a categoryType;
    private int displayStringResourceId;
    private int valueResourceId;

    FacetCategoryTitleItem(j.a aVar, int i, int i2) {
        this.categoryType = aVar;
        this.displayStringResourceId = i;
        this.valueResourceId = i2;
    }

    public int getDisplayStringResourceId() {
        return this.displayStringResourceId;
    }

    public j.a getFacetCategoryType() {
        return this.categoryType;
    }

    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
