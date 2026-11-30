package fw;

import au.j;
import au.k;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public enum d implements k {
    ACTIVITY_TYPE(j.a.ACTIVITY_TYPE, j0.cb_facet_category_activity_type, j0.activity_type),
    AGE(j.a.AGE, j0.cb_facet_category_age_type, j0.age),
    ANNUAL_PASS(j.a.ANNUAL_PASS, j0.cb_facet_category_annual_passholder_type, j0.annual_pass),
    CUISINE(j.a.CUISINE, j0.cb_facet_category_cuisine_type, j0.cuisine),
    RESERVATION_OFFERINGS(j.a.RESERVATION_OFFERINGS, j0.cb_facet_category_reservation_offerings, j0.reservation_offerings),
    MAKE_RESERVATION_OFFERINGS(j.a.MAKE_RESERVATION, NO_DISPLAY_STR_RESOURCE, j0.make_reservation),
    STAND_BY_PASS(j.a.STAND_BY_PASS, NO_DISPLAY_STR_RESOURCE, j0.stand_by_pass),
    RESERVE_DINING(j.a.RESERVE_DINING, NO_DISPLAY_STR_RESOURCE, j0.reserve_dining),
    VIEW_MENU(j.a.VIEW_MENU, NO_DISPLAY_STR_RESOURCE, j0.view_menu),
    DISNEY_PREMIER_ACCESS_SINGLE(j.a.DISNEY_PREMIER_ACCESS_SINGLE, NO_DISPLAY_STR_RESOURCE, j0.dpa_single),
    DISNEY_PREMIER_ACCESS_PACKAGE(j.a.DISNEY_PREMIER_ACCESS_PACKAGE, NO_DISPLAY_STR_RESOURCE, j0.dpa_package),
    DISNEY_PREMIER_ACCESS_PRODUCT_DETAIL(j.a.DISNEY_PREMIER_ACCESS_PRODUCT_DETAIL, NO_DISPLAY_STR_RESOURCE, j0.dpa_product_detail),
    DINING_EXP(j.a.DINING_EXP, j0.cb_facet_category_dining_experience_type, j0.dining_experience),
    ENTERTAINMENT_TYPE(j.a.ENTERTAINMENT_TYPE, j0.cb_facet_category_entertainment_type, j0.entertainment_type),
    EXPERIENCE_TYPE(j.a.EXPERIENCE_TYPE, j0.cb_facet_category_experience_type, j0.experience_type),
    HEIGHT(j.a.HEIGHT, j0.cb_facet_category_height_type, j0.height),
    INTERESTS(j.a.INTERESTS, j0.cb_finder_detail_interests, j0.interests),
    MEAL_PERIOD(j.a.MEAL_PERIOD, j0.cb_facet_category_meal_period_type, j0.meal_period),
    MERCHANDISE(j.a.MERCHANDISE, j0.cb_facet_category_merchandise_type, j0.merchandise),
    PRICE(j.a.PRICE, j0.cb_finder_detail_price, j0.price_facet),
    PRICE_RANGE(j.a.PRICE_RANGE, j0.cb_facet_category_price_range_type, j0.price_range),
    TABLE_SERVICE(j.a.TABLE_SERVICE, j0.cb_facet_category_dining_experience_type, j0.table_service_facet),
    QUICK_SERVICE(j.a.QUICK, j0.cb_facet_category_quick_service_type, j0.quick_service_facet_category),
    OTHER_DINING(j.a.OTHER_DINING, j0.cb_facet_category_other_dining, j0.other_dining_facet_category),
    THRILL_LEVEL(j.a.THRILL_LEVEL, j0.cb_facet_category_thrill_type, j0.thrill_factor),
    PHOTOPASS_CATEGORY(j.a.PHOTOPASS_CATEGORY, j0.cb_facet_category_photopass, j0.photopass_category),
    ACCESSIBILITY_SERVICE_ANIMALS(j.a.ACCESSIBILITY_SERVICE_ANIMALS, j0.cb_facet_category_service_animals_type, j0.service_animals),
    ACCESSIBILITY_PHYSICAL_CON(j.a.ACCESSIBILITY_PHYSICAL_CON, j0.cb_facet_category_physical_considerations_type, j0.physical_considerations),
    ACCESSIBILITY_MOBILITIES(j.a.ACCESSIBILITY_MOBILITIES, j0.cb_facet_category_mobility_disabilities_type, j0.mobility_disabilities),
    ACCESSIBILITY_HEARING_VISUAL(j.a.ACCESSIBILITY_HEARING_VISUAL, j0.cb_facet_category_hearing_visual_type, j0.hearing_and_visual_disability),
    GUEST_SERVICES(j.a.GUEST_SERVICES, j0.cb_facility_type_guest_services, j0.guest_services),
    QUEUE_STATUS(j.a.QUEUE_STATUS, NO_DISPLAY_STR_RESOURCE, j0.queue_status),
    DISNEY_AR_CAMERA(j.a.DISNEY_AR_CAMERA, NO_DISPLAY_STR_RESOURCE, j0.ar_camera_launch),
    BUY_ADMISSION_PASS(j.a.BUY_ADMISSION_PASS, NO_DISPLAY_STR_RESOURCE, j0.buy_admission_pass),
    MOBILE_ORDER(j.a.MOBILE_ORDER, NO_DISPLAY_STR_RESOURCE, j0.mobile_order);

    private static final int NO_DISPLAY_STR_RESOURCE = -1;
    private final j.a categoryType;
    private final int displayStringResourceId;
    private final int valueResourceId;

    d(j.a aVar, int i, int i2) {
        this.categoryType = aVar;
        this.displayStringResourceId = i;
        this.valueResourceId = i2;
    }

    @Override // au.k
    public int getDisplayStringResourceId() {
        return this.displayStringResourceId;
    }

    @Override // au.j
    /* JADX INFO: renamed from: getFacetCategoryType */
    public j.a getCategoryType() {
        return this.categoryType;
    }

    @Override // au.j
    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
