package ro;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface j {
    a getFacetCategoryType();

    int getValueResourceId();

    public enum a implements com.disney.wdpro.support.filter.e {
        UNTYPED,
        LOCATION,
        RESERVATIONS_ACCEPTED,
        MOBILE_ORDER,
        WALK_UP,
        QUICK,
        ACTIVITY_TYPE,
        AGE,
        ALL_AGES,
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
        SPA_SERVICES,
        GUEST_RATING,
        HIDE_MAP,
        HIDE_GET_DIRECTION,
        HIDE_NEXT_BUS,
        PLAY_APP_ENABLED,
        MAX_PASS,
        DISTANCE_DISNEYLAND_RESORT,
        HOTEL_DINING,
        HOTEL_ROOM_FEATURES,
        AR,
        RESERVATION_OFFERINGS,
        NONBOOKABLE,
        PHOTOPASS_CATEGORY,
        PHOTOPASS_AR,
        MAKE_RESERVATION,
        STAND_BY_PASS,
        RESERVE_DINING,
        VIEW_MENU,
        DISNEY_PREMIER_ACCESS_SINGLE,
        DISNEY_PREMIER_ACCESS_PACKAGE,
        LISTEN_NOW,
        VQ,
        EA,
        EA_PLUS,
        HIDE_TAB_DINING,
        HIDE_TAB_GUEST_SERVICES,
        HIDE_TAB_RECREATION,
        HIDE_TAB_SHOPPING,
        HIDE_TAB_SPAS,
        HIDE_TAB_TOURS,
        HIDE_TAB_ENTERTAINMENT,
        HIDE_TAB_EVENTS,
        DINE_REMOVE_CANCEL,
        DINE_REMOVE_MODIFY,
        DINE_REMOVE_UPDATE_PARTY,
        DISNEY_PREMIER_ACCESS_PRODUCT_DETAIL,
        QUEUE_STATUS,
        DISNEY_AR_CAMERA,
        BUY_ADMISSION_PASS;

        private boolean multipleSelectionAllowed;

        a() {
            this.multipleSelectionAllowed = true;
        }

        public boolean isMultipleSelectionAllowed() {
            return this.multipleSelectionAllowed;
        }

        a(boolean z) {
            this.multipleSelectionAllowed = z;
        }
    }
}
