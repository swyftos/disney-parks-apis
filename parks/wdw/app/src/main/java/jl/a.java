package jl;

import android.text.TextUtils;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.common.collect.h1;
import java.util.Set;

/* JADX INFO: loaded from: classes32.dex */
public class a {
    public static final String ADULT = "adult";
    public static final String ALL_AGES = "allAges";
    public static final String APP_ABBREVIATION = "wdw";
    public static final String APP_ID_HEADER_KEY = "X-App-Id";
    public static final String APP_INSTANCE_ID_QUALIFIER = "wMDX";
    public static final String CHILD = "child";
    public static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";
    public static final String CORRELATION_ID_HEADER_KEY = "X-Correlation-ID";
    public static final int DEFAULT_TTL = 5;
    public static final String FULL_FACILITY_ID_ENTITY_TYPE = ";entityType=";
    public static final String GUEST_ACTIVE_TICKETS = "myActive";
    public static final String GUEST_FAMILY_ACTIVE_TICKETS = "familyActive";
    public static final String GUEST_FAMILY_PAST_TICKETS = "familyPast";
    public static final String GUEST_FRIENDS_ACTIVE_TICKETS = "friendActive";
    public static final String GUEST_FRIENDS_PAST_TICKETS = "friendPast";
    public static final String GUEST_PAST_TICKETS = "myPast";
    public static final String IS_A_NUMBER_REGEX = "[0-9]+";
    public static final int MAX_NAME_LENGTH = 28;
    public static final String MEP_VISUAL_ID = "(([0-9A-Za-z]{4})+[-\\s]|[0-9A-Za-z]{4}){3}";
    public static final long MINIMUM_INTERVAL_BETWEEN_CLICKS = 1000;
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MY_FAMILYS_PAST_TICKETS = 5;
    public static final int MY_FAMILYS_TICKETS = 2;
    public static final int MY_FRIENDS_PAST_TICKETS = 4;
    public static final int MY_FRIENDS_TICKETS = 1;
    public static final int MY_PAST_TICKETS = 3;
    public static final int MY_TICKETS = 0;
    public static final String MY_TICKETS_LIST_ITEM = "LIST_ITEM";
    public static final int PRE_RELEASE_DINE_WEBAPI = 4;
    public static final int PRE_RELEASE_FOLIO_WEBAPI = 3;
    public static final int PRE_RELEASE_ITINERARY_WEBAPI = 1;
    public static final int PRE_RELEASE_ROOM_CHECK_IN_WEBAPI = 2;
    public static final int PROGRESS_ANIMATION_DURATION = 700;
    public static final String REGEX_EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    public static final String REGEX_NAME_PATTERN = "^[A-Za-z-' ]*$";
    public static final String REGEX_NUMBERS = "[0-9]+$";
    public static final String REGEX_SPACES_AND_DASHES = "[-\\s]";
    public static final int SOFT_LAUNCH_HEADER = 0;
    public static final String SOFT_LAUNCH_HEADER_PREREL_DINE_WEBAPI_KEY = "X-PREREL-DINE-WEBAPI";
    public static final String SOFT_LAUNCH_HEADER_PREREL_FOLIO_WEBAPI_KEY = "X-PREREL-FOLIO-WEBAPI";
    public static final String SOFT_LAUNCH_HEADER_PREREL_ITINERARY_WEBAPI_KEY = "X-PREREL-ITINERARY-WEBAPI";
    public static final String SOFT_LAUNCH_HEADER_PREREL_ROOM_CHECK_IN_WEBAPI_KEY = "X-PREREL-ROOMCHECKIN-WEBAPI";
    public static final Set<String> TICKET_SALES_DISABLED_COUNTRIES = h1.D("GB", "IE", "GBR", "NIR", "SCT", "WLS", new String[]{"IRL", "AT", "BE", "BG", "HR", "CY", "CZ", "DK", "EE", "FI", "FR", "DE", "GR", "HU", "IT", "LV", "LT", "LU", "MT", "NL", "PL", "PT", "RO", "SK", "SI", "ES", "SE"});
    public static final String WDW_DESTINATION_ID = "80007798;entityType=destination";

    /* JADX INFO: renamed from: jl.a$a, reason: collision with other inner class name */
    public enum EnumC0037a {
        RESORT_ITINERARY_TYPE("RESORT"),
        DINING_ITINERARY_TYPE("DINING"),
        FASTPASS_ITINERARY_TYPE("FASTPASS"),
        NON_BOOKABLE_ITINERARY_TYPE("NON_BOOKABLE"),
        PERSONAL_SCHEDULE_ITINERARY_TYPE("PERSONAL_SCHEDULE"),
        PERSONAL_MAGIC("PERSONAL_MAGIC"),
        DAS_ITINERARY_TYPE("DAS");

        private String urlFriendlyItemType;

        EnumC0037a(String str) {
            this.urlFriendlyItemType = str;
        }

        public static EnumC0037a lookup(String str) {
            for (EnumC0037a enumC0037a : values()) {
                if (!TextUtils.isEmpty(str) && enumC0037a.getUrlFriendlyItemType().equalsIgnoreCase(str)) {
                    return enumC0037a;
                }
            }
            return null;
        }

        public String getUrlFriendlyItemType() {
            return this.urlFriendlyItemType;
        }
    }

    public interface b {
        public static final double ANIMAL_KINGDOM_BOTTOM_LEFT_LAT = 28.3544d;
        public static final double ANIMAL_KINGDOM_BOTTOM_LEFT_LNG = -81.5951d;
        public static final double ANIMAL_KINGDOM_TOP_RIGHT_LAT = 28.3683d;
        public static final double ANIMAL_KINGDOM_TOP_RIGHT_LNG = -81.5877d;
        public static final double EPCOT_BOTTOM_LEFT_LAT = 28.3676d;
        public static final double EPCOT_BOTTOM_LEFT_LNG = -81.5537d;
        public static final double EPCOT_TOP_RIGHT_LAT = 28.3766d;
        public static final double EPCOT_TOP_RIGHT_LNG = -81.5443d;
        public static final double HOLLYWOOD_STUDIO_BOTTOM_LEFT_LAT = 28.3541d;
        public static final double HOLLYWOOD_STUDIO_BOTTOM_LEFT_LNG = -81.5616d;
        public static final double HOLLYWOOD_STUDIO_TOP_RIGHT_LAT = 28.3617d;
        public static final double HOLLYWOOD_STUDIO_TOP_RIGHT_LNG = -81.5576d;
        public static final double MAGIC_KINGDOM_BOTTOM_LEFT_LAT = 28.4157d;
        public static final double MAGIC_KINGDOM_BOTTOM_LEFT_LNG = -81.5865d;
        public static final double MAGIC_KINGDOM_TOP_RIGHT_LAT = 28.4221d;
        public static final double MAGIC_KINGDOM_TOP_RIGHT_LNG = -81.5764d;
        public static final LatLngBounds MAGIC_KINGDOM_BOUNDS = new LatLngBounds(new LatLng(28.4157d, -81.5865d), new LatLng(28.4221d, -81.5764d));
        public static final LatLngBounds EPCOT_BOUNDS = new LatLngBounds(new LatLng(28.3676d, -81.5537d), new LatLng(28.3766d, -81.5443d));
        public static final LatLngBounds HOLLYWOOD_STUDIO_BOUNDS = new LatLngBounds(new LatLng(28.3541d, -81.5616d), new LatLng(28.3617d, -81.5576d));
        public static final LatLngBounds ANIMAL_KINGDOM_BOUNDS = new LatLngBounds(new LatLng(28.3544d, -81.5951d), new LatLng(28.3683d, -81.5877d));
    }
}
