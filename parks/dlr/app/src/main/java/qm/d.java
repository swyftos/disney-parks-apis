package qm;

import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d {
    public static final e DATABASE = new e();
    private static final int DATABASE_VERSION = 170;
    private static final String DATA_TYPE_DOUBLE = "DOUBLE";
    private static final String DATA_TYPE_INTEGER = "INTEGER";
    private static final String DATA_TYPE_REAL = "REAL";
    private static final String DATA_TYPE_TEXT = "TEXT";
    private static final String DATA_TYPE_TEXT_NOT_NULL = "TEXT NOT NULL";
    private static final String DATA_TYPE_TEXT_NOT_NULL_UNIQUE = "TEXT NOT NULL UNIQUE";
    private static final String DATA_TYPE_VARCHAR = "VARCHAR";
    private static final String DATA_TYPE_VARCHAR_UNIQUE = "VARCHAR UNIQUE";
    private static final String QUERY_PARAMETER = "=?";

    public static class a extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM Addresses WHERE facility_id = ?";
        public final qm.a COLUMN_CITY;
        public final qm.a COLUMN_COUNTRY;
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_FIRST_LINE;
        public final qm.a COLUMN_POSTAL_CODE;
        public final qm.a COLUMN_SECOND_LINE;
        public final qm.a COLUMN_STATE;

        a() {
            super("Addresses", "FOREIGN KEY(`facility_id`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            this.COLUMN_FACILITY_ID = a("facility_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FIRST_LINE = a("firstLine", d.DATA_TYPE_VARCHAR);
            this.COLUMN_SECOND_LINE = a("secondLine", d.DATA_TYPE_VARCHAR);
            this.COLUMN_CITY = a("city", d.DATA_TYPE_VARCHAR);
            this.COLUMN_STATE = a("state", d.DATA_TYPE_VARCHAR);
            this.COLUMN_COUNTRY = a("country", d.DATA_TYPE_VARCHAR);
            this.COLUMN_POSTAL_CODE = a("postalCode", d.DATA_TYPE_VARCHAR);
        }
    }

    public static class b extends qm.c {
        public final qm.a COLUMN_ANCESTOR_LAND_ID;
        public final qm.a COLUMN_CHARACTER_ID;
        public final qm.a COLUMN_END_TIME;
        public final qm.a COLUMN_FACLITY_ID;
        public final qm.a COLUMN_LATITUDE;
        public final qm.a COLUMN_LOCATION_NAME;
        public final qm.a COLUMN_LONGITUDE;
        public final qm.a COLUMN_START_TIME;

        b() {
            super("Appearances", "FOREIGN KEY(`characterId`) REFERENCES Characters ( characterId ) ON UPDATE CASCADE,FOREIGN KEY(`facilityId`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE,FOREIGN KEY(`ancestorLandId`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("characterId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_CHARACTER_ID = aVarA;
            qm.a aVarA2 = a("facilityId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACLITY_ID = aVarA2;
            this.COLUMN_START_TIME = a("startTime", d.DATA_TYPE_VARCHAR);
            this.COLUMN_END_TIME = a("endTime", d.DATA_TYPE_VARCHAR);
            this.COLUMN_LOCATION_NAME = a("locationName", d.DATA_TYPE_VARCHAR);
            this.COLUMN_LONGITUDE = a("longitude", d.DATA_TYPE_VARCHAR);
            this.COLUMN_LATITUDE = a("latitude", d.DATA_TYPE_VARCHAR);
            qm.a aVarA3 = a("ancestorLandId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_ANCESTOR_LAND_ID = aVarA3;
            b(aVarA2);
            b(aVarA);
            b(aVarA3);
        }
    }

    public static class c extends qm.c {
        public final qm.a COLUMN_AVATAR_ID;
        public final qm.a COLUMN_AVATAR_NAME;
        public final qm.a COLUMN_MEDIA_KEY;
        public final qm.a COLUMN_URL;

        c() {
            super("Avatars", "UNIQUE (`avatarId`, `mediaKey`)");
            this.COLUMN_AVATAR_ID = a("avatarId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_MEDIA_KEY = a("mediaKey", d.DATA_TYPE_VARCHAR);
            this.COLUMN_AVATAR_NAME = a("avatarName", d.DATA_TYPE_VARCHAR);
            this.COLUMN_URL = a("url", d.DATA_TYPE_VARCHAR);
        }
    }

    /* JADX INFO: renamed from: qm.d$d, reason: collision with other inner class name */
    public static class C0143d extends qm.c {
        public final qm.a COLUMN_AVATAR_LARGE;
        public final qm.a COLUMN_AVATAR_SMALL;
        public final qm.a COLUMN_BANNER_URL;
        public final qm.a COLUMN_CHARACTER_ID;
        public final qm.a COLUMN_DESCRIPTION;
        public final qm.a COLUMN_NAME;
        public final qm.a COLUMN_THUMBNAIL_URL;

        C0143d() {
            super("Characters");
            this.COLUMN_BANNER_URL = a("bannerUrl", d.DATA_TYPE_VARCHAR);
            this.COLUMN_THUMBNAIL_URL = a("thumbnailUrl", d.DATA_TYPE_VARCHAR);
            this.COLUMN_CHARACTER_ID = a("characterId", d.DATA_TYPE_VARCHAR_UNIQUE);
            this.COLUMN_DESCRIPTION = a("description", d.DATA_TYPE_VARCHAR);
            this.COLUMN_NAME = a(f0.NAME_PROPERTY, d.DATA_TYPE_VARCHAR);
            this.COLUMN_AVATAR_SMALL = a("avatarSmall", d.DATA_TYPE_VARCHAR);
            this.COLUMN_AVATAR_LARGE = a("avatarLarge", d.DATA_TYPE_VARCHAR);
        }
    }

    public static final class e extends qm.b {
        public final a ADDRESSES;
        public final b APPEARANCES;
        public final c AVATARS;
        public final C0143d CHARACTERS;
        public final f FACET_GROUPS;
        public final j FACILITIES;
        public final g FACILITY_BUILDING_LOCATION;
        public final h FACILITY_FACETS;
        public final i FACILITY_POLICIES;
        public final k FACILITY_VIEW_AREAS;
        public final l LOCATIONS;
        public final m MEAL_PERIODS;
        public final n PRODUCTS;
        public final o SCHEDULES;
        public final o TEMP_SCHEDULES;

        public e() {
            super(d.DATABASE_VERSION);
            this.FACILITIES = (j) b(new j());
            this.LOCATIONS = (l) b(new l());
            this.FACILITY_FACETS = (h) b(new h());
            this.SCHEDULES = (o) b(new o());
            this.TEMP_SCHEDULES = (o) b(new o("TempSchedules"));
            this.APPEARANCES = (b) b(new b());
            this.CHARACTERS = (C0143d) b(new C0143d());
            this.ADDRESSES = (a) b(new a());
            this.FACILITY_VIEW_AREAS = (k) b(new k());
            this.FACILITY_BUILDING_LOCATION = (g) b(new g());
            this.AVATARS = (c) b(new c());
            this.MEAL_PERIODS = (m) b(new m());
            this.PRODUCTS = (n) b(new n());
            this.FACET_GROUPS = (f) b(new f());
            this.FACILITY_POLICIES = (i) b(new i());
            Iterator<qm.c> it = d().iterator();
            while (it.hasNext()) {
                a(it.next().d());
            }
        }
    }

    public static class f extends qm.c {
        public final qm.a COLUMN_FACET_CATEGORY;
        public final qm.a COLUMN_FACET_CATEGORY_LEGEND;
        public final qm.a COLUMN_FACET_GROUPING;
        public final qm.a COLUMN_FACET_URL_FRIENDLY_ID;
        public final qm.a COLUMN_FACET_VALUE;
        public final qm.a COLUMN_FACILITY_TYPE;

        f() {
            super("FacetGroups");
            this.COLUMN_FACILITY_TYPE = a("facitity_type", d.DATA_TYPE_TEXT);
            this.COLUMN_FACET_CATEGORY = a("facet_category", d.DATA_TYPE_TEXT);
            this.COLUMN_FACET_CATEGORY_LEGEND = a("facet_category_legend", d.DATA_TYPE_TEXT);
            this.COLUMN_FACET_URL_FRIENDLY_ID = a("facet_url_friendly_id", d.DATA_TYPE_TEXT);
            this.COLUMN_FACET_VALUE = a("facet_value", d.DATA_TYPE_TEXT);
            this.COLUMN_FACET_GROUPING = a("grouping", d.DATA_TYPE_TEXT);
        }
    }

    public static class g extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM FacilityBuildingsLocation WHERE facility_id = ?";
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a ID;
        public final qm.a LOCATION_LAT;
        public final qm.a LOCATION_LNG;
        public final qm.a NAME;

        g() {
            super("FacilityBuildingsLocation", "FOREIGN KEY(facility_id) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("facility_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.ID = a("id", d.DATA_TYPE_VARCHAR);
            this.NAME = a(f0.NAME_PROPERTY, d.DATA_TYPE_VARCHAR);
            this.LOCATION_LAT = a("location_lat", d.DATA_TYPE_REAL);
            this.LOCATION_LNG = a("location_lng", d.DATA_TYPE_REAL);
            b(aVarA);
        }
    }

    public static class h extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM FacilityFacets WHERE facility_id = ?";
        private static final String SQL_UPDATE_ORDER_STATEMENT = "REPLACE INTO FacilityFacets SELECT FF.\"_id\", FF.facility_id, FF.facet_id, FF.facet_url_friendly_id, FF.facet_value, FF.facet_category, FF.facet_sub_category, FG.\"_id\" AS facet_order FROM FacilityFacets AS FF INNER JOIN Facilities AS F ON F.id = FF.facility_id LEFT JOIN FacetGroups AS FG ON FG.facitity_type = F.type AND FG.facet_category = FF.facet_category AND FG.facet_url_friendly_id = FF.facet_url_friendly_id";
        public final qm.a COLUMN_FACET_CATEGORY;
        public final qm.a COLUMN_FACET_ID;
        public final qm.a COLUMN_FACET_ORDER;
        public final qm.a COLUMN_FACET_SUB_CATEGORY;
        public final qm.a COLUMN_FACET_URL_FRIENDLY_ID;
        public final qm.a COLUMN_FACET_VALUE;
        public final qm.a COLUMN_FACILITY_ID;

        h() {
            super("FacilityFacets", "FOREIGN KEY(`facility_id`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("facility_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.COLUMN_FACET_ID = a("facet_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACET_URL_FRIENDLY_ID = a("facet_url_friendly_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACET_VALUE = a("facet_value", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACET_CATEGORY = a("facet_category", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACET_SUB_CATEGORY = a("facet_sub_category", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACET_ORDER = a("facet_order", d.DATA_TYPE_INTEGER);
            b(aVarA);
        }
    }

    public static class i extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM FacilityPolicies WHERE facility_id = ?";
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_POLICY_DESCRIPTION_TEXT;
        public final qm.a COLUMN_POLICY_DESCRIPTION_TYPE;
        public final qm.a COLUMN_POLICY_GROUP;
        public final qm.a COLUMN_POLICY_ID;
        public final qm.a COLUMN_POLICY_NAME;

        i() {
            super("FacilityPolicies", "FOREIGN KEY(facility_id) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("facility_id", d.DATA_TYPE_TEXT);
            this.COLUMN_FACILITY_ID = aVarA;
            this.COLUMN_POLICY_ID = a("policy_id", d.DATA_TYPE_TEXT);
            this.COLUMN_POLICY_NAME = a("policy_name", d.DATA_TYPE_TEXT);
            this.COLUMN_POLICY_GROUP = a("policy_group", d.DATA_TYPE_TEXT);
            this.COLUMN_POLICY_DESCRIPTION_TYPE = a("policy_description_type", d.DATA_TYPE_TEXT);
            this.COLUMN_POLICY_DESCRIPTION_TEXT = a("policy_description_text", d.DATA_TYPE_TEXT);
            b(aVarA);
        }
    }

    public static final class j extends qm.c {
        private static final String VIRTUAL_FACILITIES_SQL_DELETE_STATEMENT = "DELETE from Facilities WHERE id like ?";
        public final qm.a COLUMN_ALTERNATE_IDENTIFIER;
        public final qm.a COLUMN_ANCESTOR_DESTINATION;
        public final qm.a COLUMN_ANCESTOR_DESTINATION_ID;
        public final qm.a COLUMN_ANCESTOR_ENTERTAINMENT_VENUE;
        public final qm.a COLUMN_ANCESTOR_FACILITY;
        public final qm.a COLUMN_ANCESTOR_FACILITY_TYPE;
        public final qm.a COLUMN_ANCESTOR_LAND;
        public final qm.a COLUMN_ANCESTOR_RESORT;
        public final qm.a COLUMN_ANCESTOR_RESORT_AREA;
        public final qm.a COLUMN_ANCESTOR_THEME_PARK;
        public final qm.a COLUMN_ANCESTOR_WATER_PARK;
        public final qm.a COLUMN_DASHBOARD_HERO_ANIMATION_URL;
        public final qm.a COLUMN_DASHBOARD_SQUARE_ANIMATION_URL;
        public final qm.a COLUMN_DESCRIPTION;
        public final qm.a COLUMN_DETAIL_HERO_ANIMATION_URL;
        public final qm.a COLUMN_DETAIL_IMAGE;
        public final qm.a COLUMN_DIGITAL_REDEMPTION_IMAGE;
        public final qm.a COLUMN_DISNEY_OWNED;
        public final qm.a COLUMN_DURATION;
        public final qm.a COLUMN_END_DATE;
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_FAST_PASS;
        public final qm.a COLUMN_FAST_PASS_PLUS;
        public final qm.a COLUMN_NAME;
        public final qm.a COLUMN_PHONE;
        public final qm.a COLUMN_PRICE_RANGE;
        public final qm.a COLUMN_PRIMARY_LOCATION_LAT;
        public final qm.a COLUMN_PRIMARY_LOCATION_LNG;
        public final qm.a COLUMN_RESORT_GROUPING;
        public final qm.a COLUMN_SHORT_NAME;
        public final qm.a COLUMN_SMALL_THUMB;
        public final qm.a COLUMN_SPONSOR_NAME;
        public final qm.a COLUMN_START_DATE;
        public final qm.a COLUMN_SUB_TYPE;
        public final qm.a COLUMN_TYPE;
        public final qm.a COLUMN_URL;

        j() {
            super("Facilities");
            this.COLUMN_FACILITY_ID = a("id", "TEXT NOT NULL UNIQUE ON CONFLICT REPLACE");
            this.COLUMN_NAME = a(f0.NAME_PROPERTY, d.DATA_TYPE_TEXT_NOT_NULL);
            this.COLUMN_SHORT_NAME = a("short_name", d.DATA_TYPE_TEXT);
            this.COLUMN_TYPE = a(DineCrashHelper.DINE_RESERVATION_TYPE, d.DATA_TYPE_TEXT_NOT_NULL);
            this.COLUMN_URL = a("url", d.DATA_TYPE_TEXT);
            this.COLUMN_SMALL_THUMB = a("small_thumb_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DETAIL_IMAGE = a("detail_image_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DASHBOARD_SQUARE_ANIMATION_URL = a("dashboard_square_animation_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DASHBOARD_HERO_ANIMATION_URL = a("dashboard_hero_animation_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DETAIL_HERO_ANIMATION_URL = a("detail_hero_animation_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DIGITAL_REDEMPTION_IMAGE = a("digital_redemption_url", d.DATA_TYPE_TEXT);
            this.COLUMN_DESCRIPTION = a("description", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_DESTINATION_ID = a("ancestor_destination_id", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_LAND = a("ancestor_land", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE = a("ancestor_entertainment_venue", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_THEME_PARK = a("ancestor_theme_park", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_WATER_PARK = a("ancestor_water_park", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_RESORT = a("ancestor_resort", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_RESORT_AREA = a("ancestor_resort_area", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_DESTINATION = a("ancestor_destination", d.DATA_TYPE_TEXT);
            this.COLUMN_ALTERNATE_IDENTIFIER = a("alternate_identifier", d.DATA_TYPE_TEXT);
            this.COLUMN_SUB_TYPE = a("sub_type", d.DATA_TYPE_TEXT);
            this.COLUMN_PRICE_RANGE = a("price_range", d.DATA_TYPE_TEXT);
            qm.a aVarA = a("resort_grouping", d.DATA_TYPE_TEXT);
            this.COLUMN_RESORT_GROUPING = aVarA;
            this.COLUMN_PRIMARY_LOCATION_LAT = a("primary_location_lat", d.DATA_TYPE_REAL);
            this.COLUMN_PRIMARY_LOCATION_LNG = a("primary_location_lng", d.DATA_TYPE_REAL);
            this.COLUMN_ANCESTOR_FACILITY = a("ancestor_facility", d.DATA_TYPE_TEXT);
            this.COLUMN_ANCESTOR_FACILITY_TYPE = a("ancestor_facility_type", d.DATA_TYPE_TEXT);
            this.COLUMN_PHONE = a("phone", d.DATA_TYPE_TEXT);
            this.COLUMN_FAST_PASS = a("fast_pass", d.DATA_TYPE_INTEGER);
            this.COLUMN_FAST_PASS_PLUS = a("fast_pass_plus", d.DATA_TYPE_INTEGER);
            this.COLUMN_DISNEY_OWNED = a("disney_owned", d.DATA_TYPE_INTEGER);
            this.COLUMN_SPONSOR_NAME = a("sponsor_name", d.DATA_TYPE_TEXT);
            this.COLUMN_DURATION = a("duration", d.DATA_TYPE_TEXT);
            this.COLUMN_START_DATE = a("start_date", d.DATA_TYPE_TEXT);
            this.COLUMN_END_DATE = a("end_date", d.DATA_TYPE_TEXT);
            b(aVarA);
        }
    }

    public static class k extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM FacilityViewAreas WHERE facility_id = ?";
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a ID;
        public final qm.a LOCATION_LAT;
        public final qm.a LOCATION_LNG;
        public final qm.a NAME;

        k() {
            super("FacilityViewAreas", "FOREIGN KEY(facility_id) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("facility_id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.ID = a("id", d.DATA_TYPE_VARCHAR);
            this.NAME = a(f0.NAME_PROPERTY, d.DATA_TYPE_VARCHAR);
            this.LOCATION_LAT = a("location_lat", d.DATA_TYPE_REAL);
            this.LOCATION_LNG = a("location_lng", d.DATA_TYPE_REAL);
            b(aVarA);
        }
    }

    public static class l extends qm.c {
        private static final String SQL_DELETE_STATEMENT = "DELETE FROM Locations WHERE facilityId = ?";
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_LATITUDE;
        public final qm.a COLUMN_LONGITUDE;
        public final qm.a COLUMN_NAME;

        l() {
            super("Locations", "FOREIGN KEY(`facilityId`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("facilityId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.COLUMN_NAME = a(f0.NAME_PROPERTY, d.DATA_TYPE_VARCHAR);
            this.COLUMN_LONGITUDE = a("longitude", d.DATA_TYPE_DOUBLE);
            this.COLUMN_LATITUDE = a("latitude", d.DATA_TYPE_DOUBLE);
            b(aVarA);
        }
    }

    public static class m extends qm.c {
        public final qm.a COLUMN_DATE;
        public final qm.a COLUMN_END_TIME;
        public final qm.a COLUMN_EXPERIENCE;
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_ID;
        public final qm.a COLUMN_MEAL_TYPE;
        public final qm.a COLUMN_PRICE;
        public final qm.a COLUMN_SCHEDULE_TYPE;
        public final qm.a COLUMN_START_TIME;

        m() {
            super("MealPeriods", "FOREIGN KEY (facilityId) REFERENCES Facilities (id) ON DELETE CASCADE ON UPDATE CASCADE");
            qm.a aVarA = a("id", d.DATA_TYPE_VARCHAR);
            this.COLUMN_ID = aVarA;
            qm.a aVarA2 = a("facilityId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA2;
            this.COLUMN_MEAL_TYPE = a("mealType", d.DATA_TYPE_VARCHAR);
            this.COLUMN_PRICE = a(AnalyticsContextData.KEY_PRICE, d.DATA_TYPE_VARCHAR);
            this.COLUMN_EXPERIENCE = a("experience", d.DATA_TYPE_VARCHAR);
            this.COLUMN_SCHEDULE_TYPE = a("scheduleType", d.DATA_TYPE_VARCHAR);
            qm.a aVarA3 = a(DineCrashHelper.DINE_RESERVATION_DATE, d.DATA_TYPE_VARCHAR);
            this.COLUMN_DATE = aVarA3;
            this.COLUMN_START_TIME = a("startTime", d.DATA_TYPE_VARCHAR);
            this.COLUMN_END_TIME = a("endTime", d.DATA_TYPE_VARCHAR);
            b(aVarA);
            b(aVarA2, aVarA3);
        }
    }

    public static class n extends qm.c {
        public final qm.a COLUMN_DATE;
        public final qm.a COLUMN_END_TIME;
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_ID;
        public final qm.a COLUMN_MAX_PARTY_SIZE;
        public final qm.a COLUMN_MIN_PARTY_SIZE;
        public final qm.a COLUMN_PREPAID;
        public final qm.a COLUMN_PRODUCT_TYPE;
        public final qm.a COLUMN_SCHEDULE_TYPE;
        public final qm.a COLUMN_START_TIME;

        n() {
            super("Products", "FOREIGN KEY (facilityId) REFERENCES Facilities (id) ON DELETE CASCADE ON UPDATE CASCADE");
            this.COLUMN_ID = a("id", d.DATA_TYPE_VARCHAR);
            qm.a aVarA = a("facilityId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.COLUMN_PRODUCT_TYPE = a(DineCrashHelper.DINE_RESERVATION_TYPE, d.DATA_TYPE_VARCHAR);
            this.COLUMN_MIN_PARTY_SIZE = a("minPartySize", d.DATA_TYPE_INTEGER);
            this.COLUMN_MAX_PARTY_SIZE = a("maxPartySize", d.DATA_TYPE_INTEGER);
            this.COLUMN_PREPAID = a("prePaid", d.DATA_TYPE_INTEGER);
            this.COLUMN_SCHEDULE_TYPE = a("scheduleType", d.DATA_TYPE_VARCHAR);
            this.COLUMN_DATE = a(DineCrashHelper.DINE_RESERVATION_DATE, d.DATA_TYPE_VARCHAR);
            this.COLUMN_START_TIME = a("startTime", d.DATA_TYPE_VARCHAR);
            this.COLUMN_END_TIME = a("endTime", d.DATA_TYPE_VARCHAR);
            b(aVarA);
        }
    }

    public static class o extends qm.c {
        public final qm.a COLUMN_DATE;
        public final qm.a COLUMN_END_TIME;
        public final qm.a COLUMN_FACILITY_ID;
        public final qm.a COLUMN_START_TIME;
        public final qm.a COLUMN_TYPE;

        o() {
            this("Schedules");
        }

        o(String str) {
            super(str, "FOREIGN KEY(`facilityId`) REFERENCES Facilities ( id ) ON DELETE SET NULL ON UPDATE CASCADE");
            qm.a aVarA = a("facilityId", d.DATA_TYPE_VARCHAR);
            this.COLUMN_FACILITY_ID = aVarA;
            this.COLUMN_TYPE = a(DineCrashHelper.DINE_RESERVATION_TYPE, d.DATA_TYPE_VARCHAR);
            qm.a aVarA2 = a(DineCrashHelper.DINE_RESERVATION_DATE, d.DATA_TYPE_VARCHAR);
            this.COLUMN_DATE = aVarA2;
            this.COLUMN_START_TIME = a("startTime", d.DATA_TYPE_VARCHAR);
            this.COLUMN_END_TIME = a("endTime", d.DATA_TYPE_VARCHAR);
            b(aVarA, aVarA2);
            b(aVarA);
        }
    }

    public static final class p {
        public static final a ADDRESSES;
        public static final b APPEARANCES;
        public static final c AVATARS;
        public static final C0143d CHARACTERS;
        public static final f FACET_GROUPS;
        public static final j FACILITIES;
        public static final g FACILITY_BUILDING_LOCATION_TABLE;
        public static final h FACILITY_FACETS;
        public static final i FACILITY_POLICIES;
        public static final k FACILITY_VIEW_AREA_TABLE;
        public static final l LOCATIONS;
        public static final m MEAL_PERIODS;
        public static final n PRODUCTS;
        public static final o SCHEDULES;
        public static final o TEMP_SCHEDULES;

        static {
            e eVar = d.DATABASE;
            FACILITIES = eVar.FACILITIES;
            LOCATIONS = eVar.LOCATIONS;
            FACILITY_FACETS = eVar.FACILITY_FACETS;
            SCHEDULES = eVar.SCHEDULES;
            TEMP_SCHEDULES = eVar.TEMP_SCHEDULES;
            APPEARANCES = eVar.APPEARANCES;
            CHARACTERS = eVar.CHARACTERS;
            ADDRESSES = eVar.ADDRESSES;
            FACILITY_VIEW_AREA_TABLE = eVar.FACILITY_VIEW_AREAS;
            FACILITY_BUILDING_LOCATION_TABLE = eVar.FACILITY_BUILDING_LOCATION;
            AVATARS = eVar.AVATARS;
            MEAL_PERIODS = eVar.MEAL_PERIODS;
            PRODUCTS = eVar.PRODUCTS;
            FACET_GROUPS = eVar.FACET_GROUPS;
            FACILITY_POLICIES = eVar.FACILITY_POLICIES;
        }

        public static List<qm.c> a() {
            return d.DATABASE.d();
        }
    }
}
