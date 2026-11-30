package com.disney.wdpro.database.schema;

import com.disney.wdpro.facility.business.AssembleFacilityDecoder;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class TableDefinition {
    public static final DefaultDatabase DATABASE = new DefaultDatabase();

    public static class CategoriesTable extends Table {
        public final Column COLUMN_CATEGORY_DISABLE_IMAGE;
        public final Column COLUMN_CATEGORY_DISPLAY_FINDER;
        public final Column COLUMN_CATEGORY_DISPLAY_HOMEPAGE;
        public final Column COLUMN_CATEGORY_ENABLE;
        public final Column COLUMN_CATEGORY_ICON;
        public final Column COLUMN_CATEGORY_IMAGE;
        public final Column COLUMN_CATEGORY_KEY;
        public final Column COLUMN_CATEGORY_MAP_SELECTED_IMAGE;
        public final Column COLUMN_CATEGORY_MAP_UNSELECT_IMAGE;
        public final Column COLUMN_CATEGORY_NAME;
        public final Column COLUMN_CATEGORY_SORT;

        CategoriesTable() {
            super("Categories");
            this.COLUMN_CATEGORY_KEY = addColumn(ConfigurationName.KEY, "TEXT");
            this.COLUMN_CATEGORY_NAME = addColumn("name", "TEXT");
            this.COLUMN_CATEGORY_ICON = addColumn("icon", "TEXT");
            this.COLUMN_CATEGORY_IMAGE = addColumn("image", "TEXT");
            this.COLUMN_CATEGORY_DISABLE_IMAGE = addColumn("disableImage", "TEXT");
            this.COLUMN_CATEGORY_MAP_UNSELECT_IMAGE = addColumn("mapUnselectImage", "TEXT");
            this.COLUMN_CATEGORY_MAP_SELECTED_IMAGE = addColumn("mapSelectedImage", "TEXT");
            this.COLUMN_CATEGORY_ENABLE = addColumn("enable", "INTEGER");
            this.COLUMN_CATEGORY_SORT = addColumn("sort", "INTEGER");
            this.COLUMN_CATEGORY_DISPLAY_FINDER = addColumn("displayInFinder", "INTEGER");
            this.COLUMN_CATEGORY_DISPLAY_HOMEPAGE = addColumn("displayInHomePage", "INTEGER");
        }
    }

    public static final class DefaultDatabase extends Database {
        public final ProductVersionTable ASSEMBLE_VERSIONS;
        public final CategoriesTable CATEGORIES;
        public final DetailFacetTable DETAIL_FACETS;
        public final FacetGroupsTable FACET_GROUPS;
        public final FacilityTable FACILITIES;
        public final FacilitiesOrderTable FACILITIES_ORDER;
        public final FacilityFacetTable FACILITY_FACETS;
        public final FacilityPoliciesTable FACILITY_POLICIES;
        public final ListFacetTable LIST_FACETS;
        public final LocationsTable LOCATIONS;
        public final FacilityCouponsTable RELATEDCOUPONS;
        public final FacilityRelatedProductsTable RELATEDPRODUCTS;
        public final FacilityTicketsTable RELATEDTICKETS;
        public final FacilityRelatedMediasTable RELATED_MEDIAS;
        public final FacilityReserveEntriesTable RESERVE_ENTRIES;
        public final ScheduleTable SCHEDULES;
        public final TagGroupsTable TAG_GROUPS;
        public final ScheduleTable TEMP_SCHEDULES;

        public DefaultDatabase() {
            super(181);
            this.FACILITIES = (FacilityTable) addTable(new FacilityTable());
            this.LOCATIONS = (LocationsTable) addTable(new LocationsTable());
            this.FACILITY_FACETS = (FacilityFacetTable) addTable(new FacilityFacetTable());
            this.LIST_FACETS = (ListFacetTable) addTable(new ListFacetTable());
            this.DETAIL_FACETS = (DetailFacetTable) addTable(new DetailFacetTable());
            this.SCHEDULES = (ScheduleTable) addTable(new ScheduleTable());
            this.TEMP_SCHEDULES = (ScheduleTable) addTable(new ScheduleTable("TempSchedules"));
            this.FACET_GROUPS = (FacetGroupsTable) addTable(new FacetGroupsTable());
            this.TAG_GROUPS = (TagGroupsTable) addTable(new TagGroupsTable());
            this.FACILITY_POLICIES = (FacilityPoliciesTable) addTable(new FacilityPoliciesTable());
            this.ASSEMBLE_VERSIONS = (ProductVersionTable) addTable(new ProductVersionTable());
            this.CATEGORIES = (CategoriesTable) addTable(new CategoriesTable());
            this.FACILITIES_ORDER = (FacilitiesOrderTable) addTable(new FacilitiesOrderTable());
            this.RELATEDCOUPONS = (FacilityCouponsTable) addTable(new FacilityCouponsTable());
            this.RELATEDTICKETS = (FacilityTicketsTable) addTable(new FacilityTicketsTable());
            this.RELATEDPRODUCTS = (FacilityRelatedProductsTable) addTable(new FacilityRelatedProductsTable());
            this.RELATED_MEDIAS = (FacilityRelatedMediasTable) addTable(new FacilityRelatedMediasTable());
            this.RESERVE_ENTRIES = (FacilityReserveEntriesTable) addTable(new FacilityReserveEntriesTable());
            Iterator it = getTables().iterator();
            while (it.hasNext()) {
                addIndexes(((Table) it.next()).getCreateIndexesStatement());
            }
        }
    }

    public static class DetailFacetTable extends Table {
        public final Column COLUMN_FACET_CATEGORY;
        public final Column COLUMN_FACET_ID;
        public final Column COLUMN_FACET_SUB_CATEGORY;
        public final Column COLUMN_FACET_URL_FRIENDLY_ID;
        public final Column COLUMN_FACET_VALUE;
        public final Column COLUMN_FACILITY_ID;

        DetailFacetTable() {
            super("DetailFacets", "FOREIGN KEY(`facility_id`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facility_id", "VARCHAR");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_FACET_ID = addColumn("facet_id", "VARCHAR");
            this.COLUMN_FACET_URL_FRIENDLY_ID = addColumn("facet_url_friendly_id", "VARCHAR");
            this.COLUMN_FACET_VALUE = addColumn("facet_value", "VARCHAR");
            this.COLUMN_FACET_CATEGORY = addColumn("facet_category", "VARCHAR");
            this.COLUMN_FACET_SUB_CATEGORY = addColumn("facet_sub_category", "VARCHAR");
            addIndex(columnAddColumn);
        }

        public String getDeleteStatementByFacilityId() {
            return "DELETE FROM DetailFacets WHERE facility_id = ?";
        }
    }

    public static class FacetGroupsTable extends Table {
        public final Column COLUMN_FACET_CATEGORY;
        public final Column COLUMN_FACET_CATEGORY_LEGEND;
        public final Column COLUMN_FACET_GROUPING;
        public final Column COLUMN_FACET_URL_FRIENDLY_ID;
        public final Column COLUMN_FACET_VALUE;
        public final Column COLUMN_FACILITY_TYPE;

        FacetGroupsTable() {
            super("FacetGroups");
            this.COLUMN_FACILITY_TYPE = addColumn("facitity_type", "TEXT");
            this.COLUMN_FACET_CATEGORY = addColumn("facet_category", "TEXT");
            this.COLUMN_FACET_CATEGORY_LEGEND = addColumn("facet_category_legend", "TEXT");
            this.COLUMN_FACET_URL_FRIENDLY_ID = addColumn("facet_url_friendly_id", "TEXT");
            this.COLUMN_FACET_VALUE = addColumn("facet_value", "TEXT");
            this.COLUMN_FACET_GROUPING = addColumn("grouping", "TEXT");
        }
    }

    public static class FacilitiesOrderTable extends Table {
        public final Column COLUMN_FACILITIES_ORDER_ID;
        public final Column COLUMN_FACILITIES_ORDER_KEY;
        public final Column COLUMN_FACILITIES_ORDER_SORT;

        FacilitiesOrderTable() {
            super("FacilitiesOrder");
            this.COLUMN_FACILITIES_ORDER_ID = addColumn("facilityId", "TEXT");
            this.COLUMN_FACILITIES_ORDER_SORT = addColumn("sort", "INTEGER");
            this.COLUMN_FACILITIES_ORDER_KEY = addColumn(ConfigurationName.KEY, "TEXT");
        }
    }

    public static class FacilityCouponsTable extends Table {
        public final Column COLUMN_FACILITY_COUPONS_KEY;
        public final Column COLUMN_FACILITY_COUPONS_ORDER;
        public final Column COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID;

        FacilityCouponsTable() {
            super("FacilityCoupons");
            this.COLUMN_FACILITY_COUPONS_KEY = addColumn("facilityId", "TEXT");
            this.COLUMN_FACILITY_COUPONS_ORDER = addColumn("couponsDisplayOrder", "INTEGER");
            this.COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID = addColumn("couponsProductTypeId", "TEXT");
        }

        public String getDeleteFacilityCouponsTabStatement() {
            return "DELETE FROM FacilityCoupons WHERE facilityId = ?";
        }
    }

    public static class FacilityFacetTable extends Table {
        public final Column COLUMN_FACET_CATEGORY;
        public final Column COLUMN_FACET_ID;
        public final Column COLUMN_FACET_ORDER;
        public final Column COLUMN_FACET_SUB_CATEGORY;
        public final Column COLUMN_FACET_URL_FRIENDLY_ID;
        public final Column COLUMN_FACET_VALUE;
        public final Column COLUMN_FACILITY_ID;

        FacilityFacetTable() {
            super("FacilityFacets", "FOREIGN KEY(`facility_id`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facility_id", "VARCHAR");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_FACET_ID = addColumn("facet_id", "VARCHAR");
            this.COLUMN_FACET_URL_FRIENDLY_ID = addColumn("facet_url_friendly_id", "VARCHAR");
            this.COLUMN_FACET_VALUE = addColumn("facet_value", "VARCHAR");
            this.COLUMN_FACET_CATEGORY = addColumn("facet_category", "VARCHAR");
            this.COLUMN_FACET_SUB_CATEGORY = addColumn("facet_sub_category", "VARCHAR");
            this.COLUMN_FACET_ORDER = addColumn("facet_order", "INTEGER");
            addIndex(columnAddColumn);
        }

        public String getDeleteStatementByFacilityId() {
            return "DELETE FROM FacilityFacets WHERE facility_id = ?";
        }

        public String getUpdateOrderStatement() {
            return "REPLACE INTO FacilityFacets SELECT FF.\"_id\", FF.facility_id, FF.facet_id, FF.facet_url_friendly_id, FF.facet_value, FF.facet_category, FF.facet_sub_category, TG.\"_id\" AS facet_order FROM FacilityFacets AS FF INNER JOIN Facilities AS F ON F.id = FF.facility_id LEFT JOIN TagGroups AS TG ON TG.facitity_type = F.type AND TG.facet_category = FF.facet_category AND TG.facet_url_friendly_id = FF.facet_url_friendly_id";
        }
    }

    public static class FacilityPoliciesTable extends Table {
        public final Column COLUMN_FACILITY_ID;
        public final Column COLUMN_POLICY_DESCRIPTION_TEXT;
        public final Column COLUMN_POLICY_DESCRIPTION_TYPE;
        public final Column COLUMN_POLICY_GROUP;
        public final Column COLUMN_POLICY_ID;
        public final Column COLUMN_POLICY_NAME;

        FacilityPoliciesTable() {
            super("FacilityPolicies", "FOREIGN KEY(facility_id) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facility_id", "TEXT");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_POLICY_ID = addColumn("policy_id", "TEXT");
            this.COLUMN_POLICY_NAME = addColumn("policy_name", "TEXT");
            this.COLUMN_POLICY_GROUP = addColumn("policy_group", "TEXT");
            this.COLUMN_POLICY_DESCRIPTION_TYPE = addColumn("policy_description_type", "TEXT");
            this.COLUMN_POLICY_DESCRIPTION_TEXT = addColumn("policy_description_text", "TEXT");
            addIndex(columnAddColumn);
        }

        public String getDeleteStatementByFacilityId() {
            return "DELETE FROM FacilityPolicies WHERE facility_id = ?";
        }
    }

    public static class FacilityRelatedMediasTable extends Table {
        public final Column COLUMN_MEDIAS_ID;
        public final Column COLUMN_MEDIAS_IMAGE_URL;
        public final Column COLUMN_MEDIAS_THUMBNAIL_URL;
        public final Column COLUMN_MEDIAS_TITLE;
        public final Column COLUMN_MEDIAS_TYPE;
        public final Column COLUMN_MEDIAS_VIDEO_URL;

        FacilityRelatedMediasTable() {
            super("FacilityRelatedMedias");
            this.COLUMN_MEDIAS_ID = addColumn("facilityId", "TEXT");
            this.COLUMN_MEDIAS_IMAGE_URL = addColumn("imageUrl", "TEXT");
            this.COLUMN_MEDIAS_THUMBNAIL_URL = addColumn("thumbnailUrl", "TEXT");
            this.COLUMN_MEDIAS_VIDEO_URL = addColumn("sourceUrl", "TEXT");
            this.COLUMN_MEDIAS_TYPE = addColumn("type", "TEXT");
            this.COLUMN_MEDIAS_TITLE = addColumn("title", "TEXT");
        }

        public String getDeleteFacilityRelatedProductsTabStatement() {
            return "DELETE FROM FacilityRelatedMedias WHERE facilityId = ?";
        }
    }

    public static class FacilityRelatedProductsTable extends Table {
        public final Column COLUMN_FACILITY_RELATED_ATTRACTION_IDS;
        public final Column COLUMN_FACILITY_RELATED_ENTERTAINMENT_IDS;
        public final Column COLUMN_FACILITY_RELATED_FIND_IDS;
        public final Column COLUMN_FACILITY_RELATED_FOOD_IDS;
        public final Column COLUMN_FACILITY_RELATED_KEY;
        public final Column COLUMN_FACILITY_RELATED_RESTAURANT_IDS;

        FacilityRelatedProductsTable() {
            super("FacilityRelatedProducts");
            this.COLUMN_FACILITY_RELATED_KEY = addColumn("facilityId", "TEXT");
            this.COLUMN_FACILITY_RELATED_FOOD_IDS = addColumn("hotFoodIds", "TEXT");
            this.COLUMN_FACILITY_RELATED_ATTRACTION_IDS = addColumn("attractionIds", "TEXT");
            this.COLUMN_FACILITY_RELATED_RESTAURANT_IDS = addColumn("restaurantIds", "TEXT");
            this.COLUMN_FACILITY_RELATED_ENTERTAINMENT_IDS = addColumn("entertainmentIds", "TEXT");
            this.COLUMN_FACILITY_RELATED_FIND_IDS = addColumn("findInHereIds", "TEXT");
        }

        public String getDeleteFacilityRelatedProductsTabStatement() {
            return "DELETE FROM FacilityRelatedProducts WHERE facilityId = ?";
        }
    }

    public static class FacilityReserveEntriesTable extends Table {
        public final Column COLUMN_ACTIVE_TOGGLE;
        public final Column COLUMN_FACILITY_ID;
        public final Column COLUMN_ICON_URL;
        public final Column COLUMN_ROUT_PATH;
        public final Column COLUMN_TITLE_EN;
        public final Column COLUMN_TITLE_ZH;

        FacilityReserveEntriesTable() {
            super("FacilityReserveEntries");
            this.COLUMN_FACILITY_ID = addColumn("facilityId", "TEXT");
            this.COLUMN_TITLE_ZH = addColumn("titleZH", "TEXT");
            this.COLUMN_TITLE_EN = addColumn("titleEN", "TEXT");
            this.COLUMN_ICON_URL = addColumn("iconUrl", "TEXT");
            this.COLUMN_ACTIVE_TOGGLE = addColumn("activeToggle", "TEXT");
            this.COLUMN_ROUT_PATH = addColumn("routPath", "TEXT");
        }

        public String getDeleteFacilityReserveEntriesTabStatement() {
            return "DELETE FROM FacilityReserveEntries WHERE facilityId = ?";
        }
    }

    public static final class FacilityTable extends Table {
        public final Column COLUMN_ALTERNATE_IDENTIFIER;
        public final Column COLUMN_ANCESTOR_DESTINATION;
        public final Column COLUMN_ANCESTOR_DESTINATION_ID;
        public final Column COLUMN_ANCESTOR_ENTERTAINMENT_VENUE;
        public final Column COLUMN_ANCESTOR_FACILITY;
        public final Column COLUMN_ANCESTOR_FACILITY_TYPE;
        public final Column COLUMN_ANCESTOR_LAND;
        public final Column COLUMN_ANCESTOR_RESORT;
        public final Column COLUMN_ANCESTOR_RESORT_AREA;
        public final Column COLUMN_ANCESTOR_THEME_PARK;
        public final Column COLUMN_ANCESTOR_WATER_PARK;
        public final Column COLUMN_DESCRIPTION;
        public final Column COLUMN_DETAIL_IMAGE;
        public final Column COLUMN_DIGITAL_REDEMPTION_IMAGE;
        public final Column COLUMN_DISABLE_MAP_ICON;
        public final Column COLUMN_DISNEY_OWNED;
        public final Column COLUMN_DISPLAY_IN;
        public final Column COLUMN_DISTANCE;
        public final Column COLUMN_DURATION;
        public final Column COLUMN_END_DATE;
        public final Column COLUMN_FACILITY_CLOSE_ACTION;
        public final Column COLUMN_FACILITY_FEATURED_DISHES_URL;
        public final Column COLUMN_FACILITY_ID;
        public final Column COLUMN_FAST_PASS;
        public final Column COLUMN_FAST_PASS_PLUS;
        public final Column COLUMN_HIDE_OPERATION_HOURS;
        public final Column COLUMN_MAP_ICON;
        public final Column COLUMN_MULTI_LOCATION;
        public final Column COLUMN_MULTI_LOCATION_LABEL;
        public final Column COLUMN_NAME;
        public final Column COLUMN_PHONE;
        public final Column COLUMN_POI_IMAGE_URL;
        public final Column COLUMN_POI_SQUARE_IMAGE_URL;
        public final Column COLUMN_PRICE_RANGE;
        public final Column COLUMN_PRIMARY_LOCATION_LAT;
        public final Column COLUMN_PRIMARY_LOCATION_LNG;
        public final Column COLUMN_RESORT_GROUPING;
        public final Column COLUMN_SMALL_THUMB;
        public final Column COLUMN_SPONSOR_NAME;
        public final Column COLUMN_START_DATE;
        public final Column COLUMN_SUB_TYPE;
        public final Column COLUMN_TYPE;
        public final Column COLUMN_URL;

        FacilityTable() {
            super("Facilities");
            this.COLUMN_FACILITY_ID = addColumn("id", "TEXT NOT NULL UNIQUE ON CONFLICT REPLACE");
            this.COLUMN_NAME = addColumn("name", "TEXT NOT NULL");
            this.COLUMN_TYPE = addColumn("type", "TEXT NOT NULL");
            this.COLUMN_URL = addColumn("url", "TEXT");
            this.COLUMN_SMALL_THUMB = addColumn("small_thumb_url", "TEXT");
            this.COLUMN_DETAIL_IMAGE = addColumn("detail_image_url", "TEXT");
            this.COLUMN_DIGITAL_REDEMPTION_IMAGE = addColumn("digital_redemption_url", "TEXT");
            this.COLUMN_DESCRIPTION = addColumn("description", "TEXT");
            this.COLUMN_ANCESTOR_DESTINATION_ID = addColumn("ancestor_destination_id", "TEXT");
            this.COLUMN_ANCESTOR_LAND = addColumn("ancestor_land", "TEXT");
            this.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE = addColumn("ancestor_entertainment_venue", "TEXT");
            this.COLUMN_ANCESTOR_THEME_PARK = addColumn("ancestor_theme_park", "TEXT");
            this.COLUMN_ANCESTOR_WATER_PARK = addColumn("ancestor_water_park", "TEXT");
            this.COLUMN_ANCESTOR_RESORT = addColumn("ancestor_resort", "TEXT");
            this.COLUMN_ANCESTOR_RESORT_AREA = addColumn("ancestor_resort_area", "TEXT");
            this.COLUMN_ANCESTOR_DESTINATION = addColumn("ancestor_destination", "TEXT");
            this.COLUMN_ALTERNATE_IDENTIFIER = addColumn("alternate_identifier", "TEXT");
            this.COLUMN_SUB_TYPE = addColumn("sub_type", "TEXT");
            this.COLUMN_PRICE_RANGE = addColumn("price_range", "TEXT");
            Column columnAddColumn = addColumn("resort_grouping", "TEXT");
            this.COLUMN_RESORT_GROUPING = columnAddColumn;
            this.COLUMN_PRIMARY_LOCATION_LAT = addColumn("primary_location_lat", "REAL");
            this.COLUMN_PRIMARY_LOCATION_LNG = addColumn("primary_location_lng", "REAL");
            this.COLUMN_ANCESTOR_FACILITY = addColumn("ancestor_facility", "TEXT");
            this.COLUMN_ANCESTOR_FACILITY_TYPE = addColumn("ancestor_facility_type", "TEXT");
            this.COLUMN_PHONE = addColumn("phone", "TEXT");
            this.COLUMN_FAST_PASS = addColumn("fast_pass", "INTEGER");
            this.COLUMN_FAST_PASS_PLUS = addColumn("fast_pass_plus", "INTEGER");
            this.COLUMN_DISNEY_OWNED = addColumn("disney_owned", "INTEGER");
            this.COLUMN_SPONSOR_NAME = addColumn("sponsor_name", "TEXT");
            this.COLUMN_DURATION = addColumn("duration", "TEXT");
            this.COLUMN_START_DATE = addColumn("start_date", "TEXT");
            this.COLUMN_END_DATE = addColumn("end_date", "TEXT");
            this.COLUMN_DISTANCE = addColumn("distance", "TEXT");
            this.COLUMN_MAP_ICON = addColumn("mapIcon", "TEXT");
            this.COLUMN_DISABLE_MAP_ICON = addColumn("mapDisableIcon", "TEXT");
            this.COLUMN_DISPLAY_IN = addColumn("displayIn", "TEXT");
            this.COLUMN_FACILITY_CLOSE_ACTION = addColumn("facilityCloseAction", "TEXT");
            this.COLUMN_FACILITY_FEATURED_DISHES_URL = addColumn("featuredDishesUrl", "TEXT");
            this.COLUMN_POI_IMAGE_URL = addColumn("poiImageUrl", "TEXT");
            this.COLUMN_POI_SQUARE_IMAGE_URL = addColumn("poiSquareImageUrl", "TEXT");
            this.COLUMN_HIDE_OPERATION_HOURS = addColumn("hideOperationHours", "INTEGER");
            this.COLUMN_MULTI_LOCATION = addColumn("multi_location", "INTEGER");
            this.COLUMN_MULTI_LOCATION_LABEL = addColumn("multi_location_label", "TEXT");
            addIndex(columnAddColumn);
        }

        public String getVirtualFacilityDeleteStatementById() {
            return "DELETE from Facilities WHERE id like ?";
        }
    }

    public static class FacilityTicketsTable extends Table {
        public final Column COLUMN_FACILITY_TICKETS_CATEGORY_ID;
        public final Column COLUMN_FACILITY_TICKETS_KEY;
        public final Column COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID;

        FacilityTicketsTable() {
            super("FacilityTickets");
            this.COLUMN_FACILITY_TICKETS_KEY = addColumn("facilityId", "TEXT");
            this.COLUMN_FACILITY_TICKETS_CATEGORY_ID = addColumn("ticketsCategoryId", "TEXT");
            this.COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID = addColumn("ticketsProductTypeId", "TEXT");
        }

        public String getDeleteFacilityTicketsTabStatement() {
            return "DELETE FROM FacilityTickets WHERE facilityId = ?";
        }
    }

    public static class ListFacetTable extends Table {
        public final Column COLUMN_FACET_CATEGORY;
        public final Column COLUMN_FACET_ID;
        public final Column COLUMN_FACET_SUB_CATEGORY;
        public final Column COLUMN_FACET_URL_FRIENDLY_ID;
        public final Column COLUMN_FACET_VALUE;
        public final Column COLUMN_FACILITY_ID;

        ListFacetTable() {
            super("ListFacets", "FOREIGN KEY(`facility_id`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facility_id", "VARCHAR");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_FACET_ID = addColumn("facet_id", "VARCHAR");
            this.COLUMN_FACET_URL_FRIENDLY_ID = addColumn("facet_url_friendly_id", "VARCHAR");
            this.COLUMN_FACET_VALUE = addColumn("facet_value", "VARCHAR");
            this.COLUMN_FACET_CATEGORY = addColumn("facet_category", "VARCHAR");
            this.COLUMN_FACET_SUB_CATEGORY = addColumn("facet_sub_category", "VARCHAR");
            addIndex(columnAddColumn);
        }

        public String getDeleteStatementByFacilityId() {
            return "DELETE FROM ListFacets WHERE facility_id = ?";
        }
    }

    public static class LocationsTable extends Table {
        public final Column COLUMN_FACILITY_ID;
        public final Column COLUMN_LATITUDE;
        public final Column COLUMN_LONGITUDE;
        public final Column COLUMN_NAME;

        LocationsTable() {
            super("Locations", "FOREIGN KEY(`facilityId`) REFERENCES Facilities ( id ) ON DELETE CASCADE ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facilityId", "VARCHAR");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_NAME = addColumn("name", "VARCHAR");
            this.COLUMN_LONGITUDE = addColumn("longitude", "DOUBLE");
            this.COLUMN_LATITUDE = addColumn("latitude", "DOUBLE");
            addIndex(columnAddColumn);
        }

        public String getDeleteStatementByFacilityId() {
            return "DELETE FROM Locations WHERE facilityId = ?";
        }
    }

    public static class ProductVersionTable extends Table {
        public final Column COLUMN_ASSEMBLE_CLIENT_ID;
        public final Column COLUMN_ASSEMBLE_CURRENT_ID;
        public final Column COLUMN_ASSEMBLE_TYPE;

        ProductVersionTable() {
            super("ProductVersion");
            this.COLUMN_ASSEMBLE_TYPE = addColumn("type", "TEXT");
            this.COLUMN_ASSEMBLE_CLIENT_ID = addColumn(AssembleFacilityDecoder.ASSEMBLE_KEY_CLIENT, "TEXT");
            this.COLUMN_ASSEMBLE_CURRENT_ID = addColumn(AssembleFacilityDecoder.ASSEMBLE_KEY_CURRENT, "TEXT");
        }
    }

    public static class ScheduleTable extends Table {
        public final Column COLUMN_DATE;
        public final Column COLUMN_END_TIME;
        public final Column COLUMN_FACILITY_ID;
        public final Column COLUMN_START_TIME;
        public final Column COLUMN_TYPE;

        ScheduleTable() {
            this("Schedules");
        }

        ScheduleTable(String str) {
            super(str, "FOREIGN KEY(`facilityId`) REFERENCES Facilities ( id ) ON DELETE SET NULL ON UPDATE CASCADE");
            Column columnAddColumn = addColumn("facilityId", "VARCHAR");
            this.COLUMN_FACILITY_ID = columnAddColumn;
            this.COLUMN_TYPE = addColumn("type", "VARCHAR");
            Column columnAddColumn2 = addColumn(RtspHeaders.DATE, "VARCHAR");
            this.COLUMN_DATE = columnAddColumn2;
            this.COLUMN_START_TIME = addColumn(Constant.START_TIME, "VARCHAR");
            this.COLUMN_END_TIME = addColumn("endTime", "VARCHAR");
            addIndex(columnAddColumn, columnAddColumn2);
            addIndex(columnAddColumn);
        }
    }

    public static final class Tables {
        public static final ProductVersionTable ASSEMBLE_VERSIONS;
        public static final CategoriesTable CATEGORIES;
        public static final DetailFacetTable DETAIL_FACETS;
        public static final FacetGroupsTable FACET_GROUPS;
        public static final FacilityTable FACILITIES;
        public static final FacilitiesOrderTable FACILITIES_ORDER;
        public static final FacilityFacetTable FACILITY_FACETS;
        public static final FacilityPoliciesTable FACILITY_POLICIES;
        public static final ListFacetTable LIST_FACETS;
        public static final LocationsTable LOCATIONS;
        public static final FacilityCouponsTable RELATEDCOUPONS;
        public static final FacilityRelatedProductsTable RELATEDPRODUCTS;
        public static final FacilityTicketsTable RELATEDTICKETS;
        public static final FacilityRelatedMediasTable RELATED_MEDIAS;
        public static final FacilityReserveEntriesTable RESERVE_ENTRIES;
        public static final ScheduleTable SCHEDULES;
        public static final TagGroupsTable TAG_GROUPS;
        public static final ScheduleTable TEMP_SCHEDULES;

        static {
            DefaultDatabase defaultDatabase = TableDefinition.DATABASE;
            FACILITIES = defaultDatabase.FACILITIES;
            LOCATIONS = defaultDatabase.LOCATIONS;
            FACILITY_FACETS = defaultDatabase.FACILITY_FACETS;
            LIST_FACETS = defaultDatabase.LIST_FACETS;
            DETAIL_FACETS = defaultDatabase.DETAIL_FACETS;
            SCHEDULES = defaultDatabase.SCHEDULES;
            TEMP_SCHEDULES = defaultDatabase.TEMP_SCHEDULES;
            FACET_GROUPS = defaultDatabase.FACET_GROUPS;
            TAG_GROUPS = defaultDatabase.TAG_GROUPS;
            FACILITY_POLICIES = defaultDatabase.FACILITY_POLICIES;
            ASSEMBLE_VERSIONS = defaultDatabase.ASSEMBLE_VERSIONS;
            CATEGORIES = defaultDatabase.CATEGORIES;
            FACILITIES_ORDER = defaultDatabase.FACILITIES_ORDER;
            RELATEDCOUPONS = defaultDatabase.RELATEDCOUPONS;
            RELATEDTICKETS = defaultDatabase.RELATEDTICKETS;
            RELATEDPRODUCTS = defaultDatabase.RELATEDPRODUCTS;
            RELATED_MEDIAS = defaultDatabase.RELATED_MEDIAS;
            RESERVE_ENTRIES = defaultDatabase.RESERVE_ENTRIES;
        }

        public static List values() {
            return TableDefinition.DATABASE.getTables();
        }
    }

    public static class TagGroupsTable extends Table {
        public final Column COLUMN_FACET_CATEGORY;
        public final Column COLUMN_FACET_CATEGORY_LEGEND;
        public final Column COLUMN_FACET_GROUPING;
        public final Column COLUMN_FACET_URL_FRIENDLY_ID;
        public final Column COLUMN_FACET_VALUE;
        public final Column COLUMN_FACILITY_TYPE;

        TagGroupsTable() {
            super("TagGroups");
            this.COLUMN_FACILITY_TYPE = addColumn("facitity_type", "TEXT");
            this.COLUMN_FACET_CATEGORY = addColumn("facet_category", "TEXT");
            this.COLUMN_FACET_CATEGORY_LEGEND = addColumn("facet_category_legend", "TEXT");
            this.COLUMN_FACET_URL_FRIENDLY_ID = addColumn("facet_url_friendly_id", "TEXT");
            this.COLUMN_FACET_VALUE = addColumn("facet_value", "TEXT");
            this.COLUMN_FACET_GROUPING = addColumn("grouping", "TEXT");
        }
    }
}
