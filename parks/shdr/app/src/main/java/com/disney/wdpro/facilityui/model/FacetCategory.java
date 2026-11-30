package com.disney.wdpro.facilityui.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacetCategory {

    public enum FacetCategoryTypes {
        UNTYPED,
        LOCATION(false),
        RESERVATIONS_ACCEPTED,
        MOBILE_ORDER,
        QUICK,
        ACTIVITY_TYPE,
        AGE,
        ANNUAL_PASS,
        CUISINE,
        DINING_EXP,
        OTHER_DINING,
        ENTERTAINMENT_TYPE,
        EXPERIENCE_TYPE,
        HEIGHT(false),
        INTERESTS,
        MEAL_PERIOD,
        MERCHANDISE,
        PRICE,
        PRICE_RANGE,
        TABLE_SERVICE,
        THRILL_LEVEL,
        ACCESSIBILITY_SERVICE_ANIMALS,
        ACCESSIBILITY_PHYSICAL_CON,
        ACCESSIBILITY_MOBILITIES,
        ACCESSIBILITY_HEARING_VISUAL,
        GUEST_SERVICES,
        DINING_PLAN,
        ANY_HEIGHT,
        HOTEL_TYPE,
        HOTEL_CATEGORY,
        HOTEL_LOCATION,
        HOTEL_CHARACTERISTICS,
        HOTEL_AMENITIES,
        EXPECTANT_MOTHERS,
        HEALTH_CONCERNS,
        FEATURES,
        DETAIL_INFO,
        LANDS,
        GRAB,
        DINING_FACILITY,
        BENEFIT,
        ENTITY_TYPE(false);

        private boolean multipleSelectionAllowed;

        FacetCategoryTypes() {
            this.multipleSelectionAllowed = true;
        }

        FacetCategoryTypes(boolean z) {
            this.multipleSelectionAllowed = z;
        }

        public boolean isMultipleSelectionAllowed() {
            return this.multipleSelectionAllowed;
        }
    }

    FacetCategoryTypes getFacetCategoryType();

    int getValueResourceId();
}
