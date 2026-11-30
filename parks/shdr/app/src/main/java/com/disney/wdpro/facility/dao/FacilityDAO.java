package com.disney.wdpro.facility.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.database.schema.Table;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityFacetGroup;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facility.model.RelatedMediasInfo;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.common.base.Function;
import com.google.common.base.Splitter;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacilityDAO {
    private static final String ANCESTOR_ID_PREDICATE = "where ancestor_facility=? ";
    private static final String DETAIL_FACET_GROUP_QUERY = "SELECT facility_id, facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM DetailFacets";
    private static final String DETAIL_FACET_QUERY = "SELECT facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM DetailFacets WHERE facility_id = ?";
    private static final String DISPLAY_FINDER_QUERY = "SELECT displayInFinder FROM Categories WHERE key = ?";
    private static final String DISPLAY_HOT_QUERY = "SELECT displayInHomePage FROM Categories WHERE key = ?";
    private static final String DUMMYTYPE_FACILITY_IDS_QUERY = "SELECT * FROM FacilitiesOrder";
    private static final String DUMMY_TYPE_DISPLAY_QUERY = "SELECT * FROM Categories WHERE key = ?";
    private static final String FACILITY_BY_SCHEDULE_QUERY;
    private static final String FACILITY_CATEGORIES_QUERY = "SELECT * FROM Categories WHERE enable = ? ORDER BY sort ASC";
    private static final String FACILITY_DISCOUNTS_QUERY = "SELECT facet_value, facet_url_friendly_id, facet_category, facet_sub_category FROM FacilityFacets WHERE facility_id = ? and facet_category = ? ORDER BY facet_sub_category, facet_order ASC";
    private static final String FACILITY_DISTANCE = "WHERE (primary_location_lat != 0 and primary_location_lng != 0)";
    private static final String FACILITY_FACET_GROUPS_DUMMY_TYPE_QUERY = "SELECT NULL AS facet_id, FG.facet_url_friendly_id, FG.facet_value, FG.facet_category, FG.facet_category_legend, NULL AS facet_sub_category FROM FacetGroups AS FG where FG.facitity_type = ?";
    private static final String FACILITY_FACET_GROUPS_QUERY = "SELECT NULL AS facet_id, FG.facet_url_friendly_id, FG.facet_value, FG.facet_category, FG.facet_category_legend, NULL AS facet_sub_category FROM FacetGroups AS FG where FG.facitity_type = ? and (select count(*) as amount from FacilityFacets AS FFac JOIN Facilities AS Fac ON Fac.id = FFac.facility_id where Fac.type = FG.facitity_type and FFac.facet_url_friendly_id=FG.facet_url_friendly_id) > 0 ORDER BY FG.facet_category, FG._id ASC";
    private static final String FACILITY_FACET_GROUP_QUERY = "SELECT facility_id, facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM FacilityFacets ORDER BY facet_order ASC";
    private static final String FACILITY_FACET_QUERY = "SELECT facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM FacilityFacets WHERE facility_id = ? ORDER BY facet_order ASC";
    private static final String FACILITY_FACET_QUERY_BY_FACET_ID = "JOIN facilityFacets ON F.id = facilityFacets.facility_id WHERE facilityFacets.facet_id in (%s) group by id";
    private static final String FACILITY_FACET_QUERY_BY_FACET_URL_FRIENDLY_ID_AND_CATEGORY_ID = "JOIN facilityFacets ON F.id = facilityFacets.facility_id WHERE facilityFacets.facet_url_friendly_id = ? AND facilityFacets.facet_category = ?";
    private static final String FACILITY_FACET_QUERY_ORDER_BY_FACET_CATEGORY = "SELECT facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM FacilityFacets WHERE facility_id = ? ORDER BY facet_category";
    private static final String FACILITY_IDS_QUERY = "SELECT facilityId FROM FacilitiesOrder WHERE key = ? ORDER BY sort ASC";
    private static final String FACILITY_KEY_QUERY = "SELECT key FROM FacilitiesOrder WHERE facilityId = ?";
    private static final String FACILITY_NEARBY = "WHERE (primary_location_lat != 0 and primary_location_lng != 0 and alternate_identifier IS NOT NULL)";
    private static final String FACILITY_POLICIES_QUERY = "SELECT policy_id, policy_name, policy_group, policy_description_type, policy_description_text FROM FacilityPolicies WHERE facility_id = ?";
    private static final String FACILITY_PROJECTION;
    private static final String FACILITY_QUERY;
    private static final String FACILITY_RELATED_COUPON_QUERY = "SELECT * FROM FacilityCoupons";
    private static final String FACILITY_RELATED_TICKET_QUERY = "SELECT * FROM FacilityTickets";
    private static final String FACILITY_SORT_QUERY = "SELECT sort FROM FacilitiesOrder WHERE key = ? AND facilityId = ?";
    private static final String FACILITY_TAG_GROUPS_DUMMY_TYPE_QUERY = "SELECT NULL AS facet_id, TG.facet_url_friendly_id, TG.facet_value, TG.facet_category, TG.facet_category_legend, NULL AS facet_sub_category FROM TagGroups AS TG where TG.facitity_type = ?";
    private static final String FACILITY_TAG_GROUPS_QUERY = "SELECT NULL AS facet_id, TG.facet_url_friendly_id, TG.facet_value, TG.facet_category, TG.facet_category_legend, NULL AS facet_sub_category FROM TagGroups AS TG where TG.facitity_type = ? and (select count(*) as amount from FacilityFacets AS FFac JOIN Facilities AS Fac ON Fac.id = FFac.facility_id where Fac.type = TG.facitity_type and FFac.facet_url_friendly_id=TG.facet_url_friendly_id) > 0 ORDER BY TG.facet_category, TG._id ASC";
    private static final String FINDER_FACILITY_CATEGORIES_QUERY = "SELECT * FROM Categories WHERE enable = ? AND displayInFinder = ? ORDER BY sort ASC";
    private static final String FTS_PREDICATE = "WHERE (name LIKE ? OR description LIKE ?) AND type not in ('land', 'destination', 'theme-park', 'resort-area', 'Entertainment-Venue') and (primary_location_lat != 0 and primary_location_lng != 0)";
    private static final String FUZZY_TEXT_PREDICATE = "WHERE (name LIKE ?) and (primary_location_lat != 0 and primary_location_lng != 0)";
    private static final String GUEST_SERVICE_GROUPING_PREDICATE = "where ancestor_facility in (select id from facilities where type = 'guest-service' and (sub_type is null or sub_type not in ('Restroom', 'PhotoPass')))";
    private static final String HOMEPAGE_FACILITY_CATEGORIES_QUERY = "SELECT * FROM Categories WHERE enable = ? AND displayInHomePage = ? ORDER BY sort ASC";
    private static final String ID_LIKE = "where id like ?";
    private static final String ID_PREDICATE = "where id COLLATE NOCASE = ?";
    private static final String LIST_FACET_GROUP_QUERY = "SELECT facility_id, facet_id, facet_url_friendly_id, facet_value, facet_category, facet_sub_category FROM ListFacets";
    private static final String LOCATION_PREDICATE = "INNER JOIN Locations L1 ON F.id=L1.facilityId INNER JOIN Locations L2 ON F.id=L2.facilityId  WHERE L1.name = 'North East Bounds' AND L1.latitude >= ? AND L1.longitude >= ? AND L2.name = 'South West Bounds' AND L2.longitude <= ? and L2.latitude <= ? AND F.type = ?";
    private static final String ORDER_BY_FACILITY_NAME = "ORDER BY name";
    private static final String PHOTO_PASS_PREDICATE = "where sub_type = 'PhotoPass' and ancestor_facility IS NOT NULL ";
    private static final String PHOTO_PASS_SUBTYPE = "PhotoPass";
    private static final String PRODUCT_VERSION_QUERY = "SELECT currentVersionId FROM ProductVersion WHERE type = ?";
    private static final String REFURBISHMENT_PREDICATE = "JOIN schedules ON F.id = schedules.facilityid where schedules.type = ? and schedules.date = ?";
    private static final String RELATED_ATTRACTIONS_QUERY = "SELECT attractionIds FROM FacilityRelatedProducts WHERE facilityId = ?";
    private static final String RELATED_COUPONS_QUERY = "SELECT couponsProductTypeId FROM FacilityCoupons WHERE facilityId = ? ORDER BY couponsDisplayOrder ASC";
    private static final String RELATED_ENTERTAINMENTS_QUERY = "SELECT entertainmentIds FROM FacilityRelatedProducts WHERE facilityId = ?";
    private static final String RELATED_FIND_IN_HERE_QUERY = "SELECT findInHereIds FROM FacilityRelatedProducts WHERE facilityId = ?";
    private static final String RELATED_HOTFOODS_QUERY = "SELECT hotFoodIds FROM FacilityRelatedProducts WHERE facilityId = ?";
    private static final String RELATED_MEDIAS_QUERY = "SELECT * FROM FacilityRelatedMedias WHERE facilityId = ?";
    private static final String RELATED_RESTAURANTS_QUERY = "SELECT restaurantIds FROM FacilityRelatedProducts WHERE facilityId = ?";
    private static final String RELATED_TICKETS_QUERY = "SELECT * FROM FacilityTickets WHERE facilityId = ?";
    private static final String RESERVE_ENTRIES_QUERY = "SELECT * FROM FacilityReserveEntries WHERE facilityId = ?";
    private static final String RESORT_WITH_SAME_GROUP_PREDICATE = "WHERE type = 'resort' AND resort_grouping IN \t(SELECT DISTINCT resort_grouping FROM Facilities WHERE id IN (%s) AND resort_grouping IS NOT NULL) ";
    private static final String RESTROOM_PREDICATE = "where sub_type = 'Restroom' and ancestor_facility IS NOT NULL ";
    private static final String RESTROOM_SUBTYPE = "Restroom";
    public static final int SQL_QUERY_VARIABLES_LIMIT = 499;
    private static final String TYPE_OR_ANCESTOR_TYPE_QUERY = "where (F.type in (%s) or F.ancestor_facility_type in (%s)) and (primary_location_lat != 0 and primary_location_lng != 0) ";
    private static final String TYPE_PREDICATE = "where F.type in (%s) and (primary_location_lat != 0 and primary_location_lng != 0)";
    private static final String TYPE_SUBTYPE_PREDICATE = "WHERE F.type = ? AND (primary_location_lat != 0 and primary_location_lng != 0) AND F.sub_type in (%s)";
    private DisneySqliteOpenHelper sqliteOpenHelper;
    private Time time;

    static {
        String str = "Select id, url, F.name, F.type, F.sub_type, small_thumb_url, detail_image_url, digital_redemption_url, description, phone, F.sponsor_name, primary_location_lat, primary_location_lng, fast_pass, fast_pass_plus, disney_owned, duration, start_date, end_date, distance, mapIcon, mapDisableIcon, displayIn, facilityCloseAction, featuredDishesUrl, ancestor_theme_park, ancestor_water_park, ancestor_resort, ancestor_resort_area, ancestor_entertainment_venue, ancestor_land, ancestor_destination_id, poiImageUrl, poiSquareImageUrl,hideOperationHours,multi_location, multi_location_label," + ancestorName("ancestor_theme_park") + ancestorName("ancestor_water_park") + ancestorName("ancestor_resort") + ancestorName("ancestor_resort_area") + ancestorName("ancestor_entertainment_venue") + ancestorName("ancestor_land") + ancestorName("ancestor_facility") + ancestorName("ancestor_destination_id") + "ancestor_facility, ancestor_facility_type, alternate_identifier";
        FACILITY_PROJECTION = str;
        FACILITY_QUERY = str + " from facilities F ";
        FACILITY_BY_SCHEDULE_QUERY = str + ", S.date, S.startTime, s.endTime FROM FACILITIES F JOIN SCHEDULES S ON F.id = S.facilityId WHERE S.type = ? AND S.date = ? AND F.type NOT IN ('theme-park','land','Entertainment-Venue','Spa') ORDER BY F.id";
    }

    @Inject
    public FacilityDAO(DisneySqliteOpenHelper disneySqliteOpenHelper, Time time) {
        this.sqliteOpenHelper = disneySqliteOpenHelper;
        this.time = time;
    }

    private static String ancestorName(String str) {
        return String.format("(select name from facilities where id=F.%s) as %s, ", str, str + "_name");
    }

    private FacilityDiscount createFacilityDiscount(String str, List<FacilityDiscount.FacilityDiscountPercentage> list) {
        return new FacilityDiscount.Builder().withTitle(str).withDiscounts(list).build();
    }

    private List<String> getDatabaseTypeListFromFacilityDataType(Facility.FacilityDataType... facilityDataTypeArr) {
        return Lists.transform(Lists.newArrayList(facilityDataTypeArr), new Function<Facility.FacilityDataType, String>() { // from class: com.disney.wdpro.facility.dao.FacilityDAO.1
            @Override // com.google.common.base.Function
            public String apply(Facility.FacilityDataType facilityDataType) {
                return facilityDataType.getType();
            }
        });
    }

    private List<Facility> getFacilitiesFromCursor(Cursor cursor) {
        ImmutableList.Builder builder = ImmutableList.builder();
        while (cursor.moveToNext()) {
            builder.add(mapFacilityCursor(cursor));
        }
        cursor.close();
        return builder.build();
    }

    private FacilityDiscount.FacilityDiscountPercentage getFacilityDiscountPercentage(String str) {
        String str2;
        String str3;
        List<String> listSplitToList = Splitter.on('-').trimResults().omitEmptyStrings().splitToList(str);
        if (listSplitToList.size() == 2) {
            str2 = listSplitToList.get(0);
            str3 = listSplitToList.get(1);
        } else {
            str2 = "";
            str3 = "";
        }
        return new FacilityDiscount.FacilityDiscountPercentage(str2, str3);
    }

    private boolean isTableExists(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            try {
                String[] strArr = {"table", str};
                cursorRawQuery = sQLiteDatabase == null ? sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type = ? AND name = ?", strArr) : NBSSQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*) FROM sqlite_master WHERE type = ? AND name = ?", strArr);
                if (cursorRawQuery.moveToFirst()) {
                    boolean z = cursorRawQuery.getInt(0) > 0;
                    cursorRawQuery.close();
                    return z;
                }
            } catch (Exception e) {
                e.fillInStackTrace();
                if (cursorRawQuery != null) {
                }
                return false;
            }
            cursorRawQuery.close();
            return false;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public List<String> findAllDummyTypeFacilityIds() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DUMMYTYPE_FACILITY_IDS_QUERY, null) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DUMMYTYPE_FACILITY_IDS_QUERY, null);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                arrayListNewArrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.FACILITIES_ORDER.COLUMN_FACILITIES_ORDER_ID.getColumnName())));
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public ArrayListMultimap<String, FacilityFacet> findAllFacets() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_FACET_GROUP_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_FACET_GROUP_QUERY, strArr);
        int columnIndex = cursorRawQuery.getColumnIndex("facility_id");
        ArrayListMultimap<String, FacilityFacet> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            arrayListMultimapCreate.put(cursorRawQuery.getString(columnIndex), mapFacetsCursor(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public LinkedHashMap<String, FacilityFacetGroup> findAllFacetsPerCategoryByDummyType(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_FACET_GROUPS_DUMMY_TYPE_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_FACET_GROUPS_DUMMY_TYPE_QUERY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        LinkedHashMap<String, FacilityFacetGroup> linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
        try {
            if (cursorRawQuery.moveToFirst()) {
                TableDefinition.FacetGroupsTable facetGroupsTable = TableDefinition.Tables.FACET_GROUPS;
                String string = facetGroupsTable.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                String string2 = facetGroupsTable.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                do {
                    TableDefinition.FacetGroupsTable facetGroupsTable2 = TableDefinition.Tables.FACET_GROUPS;
                    if (!TextUtils.equals(string2, facetGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery))) {
                        linkedHashMapNewLinkedHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
                        String string3 = facetGroupsTable2.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                        string2 = facetGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                        string = string3;
                        arrayListNewArrayList = Lists.newArrayList();
                    }
                    arrayListNewArrayList.add(mapFacetsCursor(cursorRawQuery));
                } while (cursorRawQuery.moveToNext());
                linkedHashMapNewLinkedHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
            }
            return linkedHashMapNewLinkedHashMap;
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public Map<String, FacilityFacetGroup> findAllFacetsPerCategoryByFacilityType(Facility.FacilityDataType facilityDataType) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {facilityDataType.getType()};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_FACET_GROUPS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_FACET_GROUPS_QUERY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        HashMap mapNewHashMap = Maps.newHashMap();
        try {
            if (cursorRawQuery.moveToFirst()) {
                TableDefinition.FacetGroupsTable facetGroupsTable = TableDefinition.Tables.FACET_GROUPS;
                String string = facetGroupsTable.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                String string2 = facetGroupsTable.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                do {
                    TableDefinition.FacetGroupsTable facetGroupsTable2 = TableDefinition.Tables.FACET_GROUPS;
                    if (!TextUtils.equals(string2, facetGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery))) {
                        mapNewHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
                        String string3 = facetGroupsTable2.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                        string2 = facetGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                        string = string3;
                        arrayListNewArrayList = Lists.newArrayList();
                    }
                    arrayListNewArrayList.add(mapFacetsCursor(cursorRawQuery));
                } while (cursorRawQuery.moveToNext());
                mapNewHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
            }
            return mapNewHashMap;
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public List<Facility> findAllFacilities() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + FACILITY_DISTANCE;
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, null));
    }

    public List<FacilityCategoryDTO> findAllFacilityCategories() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {"1"};
        return getFacilityCategoriesFromCursor(arrayListNewArrayList, readableDatabase, readableDatabase == null ? readableDatabase.rawQuery(FACILITY_CATEGORIES_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_CATEGORIES_QUERY, strArr));
    }

    public List<String> findAllFacilityIdsByKey(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        try {
            SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
            String[] strArr = {str};
            Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_IDS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_IDS_QUERY, strArr);
            if (cursorRawQuery.getCount() > 0) {
                cursorRawQuery.moveToFirst();
                for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                    arrayListNewArrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.FACILITIES_ORDER.COLUMN_FACILITIES_ORDER_ID.getColumnName())));
                    cursorRawQuery.moveToNext();
                }
            }
            cursorRawQuery.close();
            readableDatabase.close();
            return arrayListNewArrayList;
        } catch (IllegalStateException e) {
            e.fillInStackTrace();
            return arrayListNewArrayList;
        }
    }

    public List<FacilityCategoryDTO> findAllFinderFacilityCategories() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {"1", "1"};
        return getFacilityCategoriesFromCursor(arrayListNewArrayList, readableDatabase, readableDatabase == null ? readableDatabase.rawQuery(FINDER_FACILITY_CATEGORIES_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FINDER_FACILITY_CATEGORIES_QUERY, strArr));
    }

    public List<FacilityCategoryDTO> findAllHomePageFacilityCategories() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {"1", "1"};
        return getFacilityCategoriesFromCursor(arrayListNewArrayList, readableDatabase, readableDatabase == null ? readableDatabase.rawQuery(HOMEPAGE_FACILITY_CATEGORIES_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, HOMEPAGE_FACILITY_CATEGORIES_QUERY, strArr));
    }

    public List<Facility> findAllNearByFacilities() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + FACILITY_NEARBY;
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, null));
    }

    public ArrayListMultimap<String, String> findAllRelatedCoupons() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_RELATED_COUPON_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_RELATED_COUPON_QUERY, strArr);
        int columnIndex = cursorRawQuery.getColumnIndex("facilityId");
        ArrayListMultimap<String, String> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            arrayListMultimapCreate.put(cursorRawQuery.getString(columnIndex), TableDefinition.Tables.RELATEDCOUPONS.COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID.getString(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public ArrayListMultimap<String, RelatedTickets> findAllRelatedTickets() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_RELATED_TICKET_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_RELATED_TICKET_QUERY, strArr);
        int columnIndex = cursorRawQuery.getColumnIndex("facilityId");
        ArrayListMultimap<String, RelatedTickets> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            RelatedTickets relatedTickets = new RelatedTickets();
            TableDefinition.FacilityTicketsTable facilityTicketsTable = TableDefinition.Tables.RELATEDTICKETS;
            relatedTickets.setProductTypeId(facilityTicketsTable.COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID.getString(cursorRawQuery));
            relatedTickets.setCategoryId(facilityTicketsTable.COLUMN_FACILITY_TICKETS_CATEGORY_ID.getString(cursorRawQuery));
            arrayListMultimapCreate.put(cursorRawQuery.getString(columnIndex), relatedTickets);
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public LinkedHashMap<String, FacilityFacetGroup> findAllTagFacetsPerCategoryByDummyType(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_TAG_GROUPS_DUMMY_TYPE_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_TAG_GROUPS_DUMMY_TYPE_QUERY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        LinkedHashMap<String, FacilityFacetGroup> linkedHashMapNewLinkedHashMap = Maps.newLinkedHashMap();
        try {
            if (cursorRawQuery.moveToFirst()) {
                TableDefinition.TagGroupsTable tagGroupsTable = TableDefinition.Tables.TAG_GROUPS;
                String string = tagGroupsTable.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                String string2 = tagGroupsTable.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                do {
                    TableDefinition.TagGroupsTable tagGroupsTable2 = TableDefinition.Tables.TAG_GROUPS;
                    if (!TextUtils.equals(string2, tagGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery))) {
                        linkedHashMapNewLinkedHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
                        String string3 = tagGroupsTable2.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                        string2 = tagGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                        string = string3;
                        arrayListNewArrayList = Lists.newArrayList();
                    }
                    arrayListNewArrayList.add(mapFacetsCursor(cursorRawQuery));
                } while (cursorRawQuery.moveToNext());
                linkedHashMapNewLinkedHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
            }
            return linkedHashMapNewLinkedHashMap;
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public Map<String, FacilityFacetGroup> findAllTagGroupByFacilityType(Facility.FacilityDataType facilityDataType) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {facilityDataType.getType()};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_TAG_GROUPS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_TAG_GROUPS_QUERY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        HashMap mapNewHashMap = Maps.newHashMap();
        try {
            if (cursorRawQuery.moveToFirst()) {
                TableDefinition.TagGroupsTable tagGroupsTable = TableDefinition.Tables.TAG_GROUPS;
                String string = tagGroupsTable.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                String string2 = tagGroupsTable.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                do {
                    TableDefinition.TagGroupsTable tagGroupsTable2 = TableDefinition.Tables.TAG_GROUPS;
                    if (!TextUtils.equals(string2, tagGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery))) {
                        mapNewHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
                        String string3 = tagGroupsTable2.COLUMN_FACET_CATEGORY_LEGEND.getString(cursorRawQuery);
                        string2 = tagGroupsTable2.COLUMN_FACET_CATEGORY.getString(cursorRawQuery);
                        string = string3;
                        arrayListNewArrayList = Lists.newArrayList();
                    }
                    arrayListNewArrayList.add(mapFacetsCursor(cursorRawQuery));
                } while (cursorRawQuery.moveToNext());
                mapNewHashMap.put(string2, mapFacilityFacetFilterCursor(string, string2, arrayListNewArrayList));
            }
            return mapNewHashMap;
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public List<Facility> findByText(String str) {
        String[] strArr = {"%" + str + "%", "%" + str + "%"};
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str2 = FACILITY_QUERY + FTS_PREDICATE + ORDER_BY_FACILITY_NAME;
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr));
    }

    public List<Facility> findClosedByScheduleType(Date date, Schedule.ScheduleType scheduleType) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = this.time.getServiceDateFormatter().format(date);
        String str2 = FACILITY_QUERY + REFURBISHMENT_PREDICATE;
        String[] strArr = {scheduleType.getType(), str};
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr));
    }

    public String findCurrentVersionId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String string = "";
        if (!isTableExists(readableDatabase, "ProductVersion")) {
            readableDatabase.close();
            return "";
        }
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(PRODUCT_VERSION_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, PRODUCT_VERSION_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.ASSEMBLE_VERSIONS.COLUMN_ASSEMBLE_CURRENT_ID.getColumnName()));
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return string;
    }

    public ArrayListMultimap<String, FacilityFacet> findDetailFacets() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DETAIL_FACET_GROUP_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DETAIL_FACET_GROUP_QUERY, strArr);
        int columnIndex = cursorRawQuery.getColumnIndex("facility_id");
        ArrayListMultimap<String, FacilityFacet> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            arrayListMultimapCreate.put(cursorRawQuery.getString(columnIndex), mapFacetsCursor(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public List<FacilityFacet> findDetailFacetsByFacilityId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DETAIL_FACET_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DETAIL_FACET_QUERY, strArr);
        ImmutableList.Builder builder = ImmutableList.builder();
        while (cursorRawQuery.moveToNext()) {
            builder.add(mapFacetsCursor(cursorRawQuery));
        }
        cursorRawQuery.close();
        return builder.build();
    }

    public List<String> findDummyTypeDisplayInfo(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DUMMY_TYPE_DISPLAY_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DUMMY_TYPE_DISPLAY_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                TableDefinition.CategoriesTable categoriesTable = TableDefinition.Tables.CATEGORIES;
                long j = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(categoriesTable.COLUMN_CATEGORY_DISPLAY_FINDER.getColumnName()));
                long j2 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(categoriesTable.COLUMN_CATEGORY_DISPLAY_HOMEPAGE.getColumnName()));
                if (j > 0) {
                    arrayListNewArrayList.add("FINDER");
                }
                if (j2 > 0) {
                    arrayListNewArrayList.add("HOT");
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<Facility> findEventsAndTours() {
        return findWithTypeOrVirtualWithParentType(Facility.FacilityDataType.EVENTS, Facility.FacilityDataType.TOURS);
    }

    public List<FacilityFacet> findFacetsByFacilityId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_FACET_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_FACET_QUERY, strArr);
        ImmutableList.Builder builder = ImmutableList.builder();
        while (cursorRawQuery.moveToNext()) {
            builder.add(mapFacetsCursor(cursorRawQuery));
        }
        cursorRawQuery.close();
        return builder.build();
    }

    public Map<String, List<FacilityFacet>> findFacetsByFacilityIdGroupByCategory(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_FACET_QUERY_ORDER_BY_FACET_CATEGORY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_FACET_QUERY_ORDER_BY_FACET_CATEGORY, strArr);
        HashMap mapNewHashMap = Maps.newHashMap();
        if (cursorRawQuery.moveToFirst()) {
            do {
                FacilityFacet facilityFacetMapFacetsCursor = mapFacetsCursor(cursorRawQuery);
                String category = facilityFacetMapFacetsCursor.getCategory();
                if (!mapNewHashMap.containsKey(category)) {
                    mapNewHashMap.put(category, Lists.newArrayList());
                }
                ((List) mapNewHashMap.get(category)).add(facilityFacetMapFacetsCursor);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        return ImmutableMap.copyOf((Map) mapNewHashMap);
    }

    public List<Facility> findFacilitiesByFacetIdAndCategoryId(String str, String str2) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str3 = FACILITY_QUERY + FACILITY_FACET_QUERY_BY_FACET_URL_FRIENDLY_ID_AND_CATEGORY_ID;
        String[] strArr = {str, str2};
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str3, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str3, strArr));
    }

    public Multimap<Facility, Schedule> findFacilitiesForScheduleType(Date date, Schedule.ScheduleType scheduleType) {
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = this.time.getServiceDateFormatter().format(date);
        String str2 = FACILITY_BY_SCHEDULE_QUERY;
        String[] strArr = {scheduleType.getType(), str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr);
        while (cursorRawQuery.moveToNext()) {
            Facility facilityMapFacilityCursor = mapFacilityCursor(cursorRawQuery);
            Schedule.Builder builder = new Schedule.Builder();
            TableDefinition.ScheduleTable scheduleTable = TableDefinition.Tables.SCHEDULES;
            arrayListMultimapCreate.put(facilityMapFacilityCursor, builder.startDate(scheduleTable.COLUMN_START_TIME.getLong(cursorRawQuery).longValue()).endDate(scheduleTable.COLUMN_END_TIME.getLong(cursorRawQuery).longValue()).build());
        }
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return arrayListMultimapCreate;
    }

    public List<Facility> findFacilitiesWithFacetId(String... strArr) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = String.format(FACILITY_QUERY + FACILITY_FACET_QUERY_BY_FACET_ID, Table.getCommaSeparatedQuestionMarks(Arrays.asList(strArr)));
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr));
    }

    public Facility findFacilityContainingLocation(String str, String str2, Facility.FacilityDataType facilityDataType) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str3 = FACILITY_QUERY + LOCATION_PREDICATE;
        String[] strArr = {str2, str, str, str2, facilityDataType.getType()};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str3, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str3, strArr);
        Facility facilityMapFacilityCursor = cursorRawQuery.moveToNext() ? mapFacilityCursor(cursorRawQuery) : null;
        cursorRawQuery.close();
        return facilityMapFacilityCursor;
    }

    public List<FacilityDiscount> findFacilityDiscountsByFacilityIdAndType(String str, String str2) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str, str2};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_DISCOUNTS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_DISCOUNTS_QUERY, strArr);
        ImmutableList.Builder builder = ImmutableList.builder();
        try {
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            if (cursorRawQuery.moveToFirst()) {
                String string = TableDefinition.Tables.FACILITY_FACETS.COLUMN_FACET_SUB_CATEGORY.getString(cursorRawQuery);
                do {
                    TableDefinition.FacilityFacetTable facilityFacetTable = TableDefinition.Tables.FACILITY_FACETS;
                    if (!TextUtils.equals(string, facilityFacetTable.COLUMN_FACET_SUB_CATEGORY.getString(cursorRawQuery))) {
                        builder.add(createFacilityDiscount(string, arrayListNewArrayList));
                        string = facilityFacetTable.COLUMN_FACET_SUB_CATEGORY.getString(cursorRawQuery);
                        arrayListNewArrayList = Lists.newArrayList();
                    }
                    arrayListNewArrayList.add(getFacilityDiscountPercentage(facilityFacetTable.COLUMN_FACET_VALUE.getString(cursorRawQuery)));
                } while (cursorRawQuery.moveToNext());
                builder.add(createFacilityDiscount(string, arrayListNewArrayList));
            }
            return builder.build();
        } finally {
            cursorRawQuery.close();
        }
    }

    public String findFacilityDisplayInfo(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DISPLAY_FINDER_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DISPLAY_FINDER_QUERY, strArr);
        String str2 = "";
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                if (cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(TableDefinition.Tables.CATEGORIES.COLUMN_CATEGORY_DISPLAY_FINDER.getColumnName())) > 0) {
                    str2 = "FINDER";
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return str2;
    }

    public List<String> findFacilityKey(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_KEY_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_KEY_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                arrayListNewArrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.FACILITIES_ORDER.COLUMN_FACILITIES_ORDER_KEY.getColumnName())));
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<FacilityPolicy> findFacilityPoliciesByFacilityId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_POLICIES_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_POLICIES_QUERY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayListNewArrayList.add(mapFacilityPolicyCursor(cursorRawQuery));
            } catch (Throwable th) {
                cursorRawQuery.close();
                throw th;
            }
        }
        cursorRawQuery.close();
        return arrayListNewArrayList;
    }

    public int findFacilitySort(String str, String str2) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str, str2};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(FACILITY_SORT_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, FACILITY_SORT_QUERY, strArr);
        int i = 0;
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            int i2 = 0;
            while (i < cursorRawQuery.getCount()) {
                i2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(TableDefinition.Tables.FACILITIES_ORDER.COLUMN_FACILITIES_ORDER_SORT.getColumnName()));
                cursorRawQuery.moveToNext();
                i++;
            }
            i = i2;
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return i;
    }

    public String findHotPageDisplayInfo(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(DISPLAY_HOT_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, DISPLAY_HOT_QUERY, strArr);
        String str2 = "";
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                if (cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(TableDefinition.Tables.CATEGORIES.COLUMN_CATEGORY_DISPLAY_HOMEPAGE.getColumnName())) > 0) {
                    str2 = "HOT";
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return str2;
    }

    public ArrayListMultimap<String, FacilityFacet> findListFacets() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(LIST_FACET_GROUP_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, LIST_FACET_GROUP_QUERY, strArr);
        int columnIndex = cursorRawQuery.getColumnIndex("facility_id");
        ArrayListMultimap<String, FacilityFacet> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            arrayListMultimapCreate.put(cursorRawQuery.getString(columnIndex), mapFacetsCursor(cursorRawQuery));
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public Map<String, Facility> findMapWithIdList(List<String> list) {
        return Maps.uniqueIndex(findWithFacilityIds(list), Facility.getFacilityToStringTransformFunction());
    }

    public List<Facility> findPhotoPasses() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + PHOTO_PASS_PREDICATE + ORDER_BY_FACILITY_NAME;
        String[] strArr = new String[0];
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr));
    }

    public ArrayListMultimap<String, Facility> findPointsOfInterestGroupedByGuestServices() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + GUEST_SERVICE_GROUPING_PREDICATE + ORDER_BY_FACILITY_NAME;
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr);
        ArrayListMultimap<String, Facility> arrayListMultimapCreate = ArrayListMultimap.create();
        while (cursorRawQuery.moveToNext()) {
            Facility facilityMapFacilityCursor = mapFacilityCursor(cursorRawQuery);
            arrayListMultimapCreate.put(facilityMapFacilityCursor.getAncestorFacility(), facilityMapFacilityCursor);
        }
        cursorRawQuery.close();
        return arrayListMultimapCreate;
    }

    public List<String> findRelatedAttractions(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_ATTRACTIONS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_ATTRACTIONS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_ATTRACTION_IDS.getColumnName()));
                if (!TextUtils.isEmpty(string)) {
                    String[] strArrSplit = string.split(",");
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        arrayListNewArrayList.add(strArrSplit[i]);
                    }
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<String> findRelatedCoupons(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_COUPONS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_COUPONS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                arrayListNewArrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDCOUPONS.COLUMN_FACILITY_COUPONS_PRODUCT_TYPE_ID.getColumnName())));
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<String> findRelatedEntertainments(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_ENTERTAINMENTS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_ENTERTAINMENTS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_ENTERTAINMENT_IDS.getColumnName()));
                if (!TextUtils.isEmpty(string)) {
                    String[] strArrSplit = string.split(",");
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        arrayListNewArrayList.add(strArrSplit[i]);
                    }
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<Facility> findRelatedFacilities(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str2 = FACILITY_QUERY + ANCESTOR_ID_PREDICATE;
        String[] strArr = {str};
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr));
    }

    public List<String> findRelatedFindInHereIds(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_FIND_IN_HERE_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_FIND_IN_HERE_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_FIND_IDS.getColumnName()));
                if (!TextUtils.isEmpty(string)) {
                    arrayListNewArrayList.add(string);
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<String> findRelatedHotFoods(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_HOTFOODS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_HOTFOODS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_FOOD_IDS.getColumnName()));
                if (!TextUtils.isEmpty(string)) {
                    String[] strArrSplit = string.split(",");
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        arrayListNewArrayList.add(strArrSplit[i]);
                    }
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<RelatedMediasInfo> findRelatedMedias(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_MEDIAS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_MEDIAS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                TableDefinition.FacilityRelatedMediasTable facilityRelatedMediasTable = TableDefinition.Tables.RELATED_MEDIAS;
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityRelatedMediasTable.COLUMN_MEDIAS_IMAGE_URL.getColumnName()));
                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityRelatedMediasTable.COLUMN_MEDIAS_THUMBNAIL_URL.getColumnName()));
                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityRelatedMediasTable.COLUMN_MEDIAS_VIDEO_URL.getColumnName()));
                String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityRelatedMediasTable.COLUMN_MEDIAS_TYPE.getColumnName()));
                String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityRelatedMediasTable.COLUMN_MEDIAS_TITLE.getColumnName()));
                RelatedMediasInfo relatedMediasInfo = new RelatedMediasInfo();
                relatedMediasInfo.setImageUrl(string);
                relatedMediasInfo.setThumbnailUrl(string2);
                relatedMediasInfo.setVideoUrl(string3);
                relatedMediasInfo.setType(string4);
                relatedMediasInfo.setTitle(string5);
                arrayListNewArrayList.add(relatedMediasInfo);
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<String> findRelatedRestaurants(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_RESTAURANTS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_RESTAURANTS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(TableDefinition.Tables.RELATEDPRODUCTS.COLUMN_FACILITY_RELATED_RESTAURANT_IDS.getColumnName()));
                if (!TextUtils.isEmpty(string)) {
                    String[] strArrSplit = string.split(",");
                    for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                        arrayListNewArrayList.add(strArrSplit[i]);
                    }
                }
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<RelatedTickets> findRelatedTickets(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RELATED_TICKETS_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RELATED_TICKETS_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                TableDefinition.FacilityTicketsTable facilityTicketsTable = TableDefinition.Tables.RELATEDTICKETS;
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityTicketsTable.COLUMN_FACILITY_TICKETS_CATEGORY_ID.getColumnName()));
                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityTicketsTable.COLUMN_FACILITY_TICKETS_PRODUCT_TYPE_ID.getColumnName()));
                RelatedTickets relatedTickets = new RelatedTickets();
                relatedTickets.setCategoryId(string);
                relatedTickets.setProductTypeId(string2);
                arrayListNewArrayList.add(relatedTickets);
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<ReserveEntriesModel> findReserveEntries(String str) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(RESERVE_ENTRIES_QUERY, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, RESERVE_ENTRIES_QUERY, strArr);
        if (cursorRawQuery.getCount() > 0) {
            cursorRawQuery.moveToFirst();
            for (int i = 0; i < cursorRawQuery.getCount(); i++) {
                TableDefinition.FacilityReserveEntriesTable facilityReserveEntriesTable = TableDefinition.Tables.RESERVE_ENTRIES;
                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_FACILITY_ID.getColumnName()));
                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_ICON_URL.getColumnName()));
                String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_TITLE_ZH.getColumnName()));
                String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_TITLE_EN.getColumnName()));
                String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_ROUT_PATH.getColumnName()));
                String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(facilityReserveEntriesTable.COLUMN_ACTIVE_TOGGLE.getColumnName()));
                ReserveEntriesModel reserveEntriesModel = new ReserveEntriesModel();
                reserveEntriesModel.setFacilityId(string);
                reserveEntriesModel.setThumbnailUrl(string2);
                reserveEntriesModel.setTitleZh(string3);
                reserveEntriesModel.setTitleEn(string4);
                reserveEntriesModel.setRoutPath(string5);
                reserveEntriesModel.setActiveToggle(Boolean.parseBoolean(string6));
                arrayListNewArrayList.add(reserveEntriesModel);
                cursorRawQuery.moveToNext();
            }
        }
        cursorRawQuery.close();
        readableDatabase.close();
        return arrayListNewArrayList;
    }

    public List<Facility> findResortsInSameGroup(List<String> list) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + String.format(RESORT_WITH_SAME_GROUP_PREDICATE, Table.getCommaSeparatedQuestionMarks(list)) + ORDER_BY_FACILITY_NAME;
        String[] strArr = (String[]) list.toArray(new String[list.size()]);
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr));
    }

    public List<Facility> findRestrooms() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = FACILITY_QUERY + RESTROOM_PREDICATE + ORDER_BY_FACILITY_NAME;
        String[] strArr = new String[0];
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr));
    }

    public List<Facility> findWithFacilityIds(List<String> list) {
        if (list == null || list.isEmpty()) {
            return ImmutableList.of();
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayListNewArrayList.add(findWithId(list.get(i)));
        }
        return arrayListNewArrayList;
    }

    public Facility findWithId(String str) {
        try {
            SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
            String str2 = FACILITY_QUERY + ID_PREDICATE;
            String[] strArr = {str};
            Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr);
            Facility facilityMapFacilityCursor = cursorRawQuery.moveToNext() ? mapFacilityCursor(cursorRawQuery) : null;
            cursorRawQuery.close();
            return facilityMapFacilityCursor;
        } catch (IllegalStateException e) {
            e.fillInStackTrace();
            return null;
        }
    }

    public List<Facility> findWithIdBasedDistanceLimit(List<String> list, double d, double d2, int i) {
        String str;
        if (list == null || list.isEmpty()) {
            return ImmutableList.of();
        }
        String str2 = "WHERE id IN (" + Table.getCommaSeparatedQuestionMarks(list) + ") OR ancestor_facility IN (" + Table.getCommaSeparatedQuestionMarks(list) + ") ";
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        arrayListNewArrayList.addAll(list);
        arrayListNewArrayList.addAll(list);
        if (d == TangramUtils.DEFAULT_ZERO_MARGIN || d2 == TangramUtils.DEFAULT_ZERO_MARGIN) {
            str = str2 + ORDER_BY_FACILITY_NAME;
        } else {
            str = str2 + ("ORDER BY ((('" + d + "' - primary_location_lat) * ('" + d + "' - primary_location_lat))+(('" + d2 + "' - primary_location_lng) * ('" + d2 + "'- primary_location_lng)))");
        }
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str3 = FACILITY_QUERY + str + " ASC LIMIT " + i;
        String[] strArr = (String[]) arrayListNewArrayList.toArray(new String[arrayListNewArrayList.size()]);
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str3, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str3, strArr));
    }

    public List<Facility> findWithIdList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return ImmutableList.of();
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        int i = 0;
        while (i < list.size()) {
            int i2 = i + SQL_QUERY_VARIABLES_LIMIT;
            List<String> listSubList = list.subList(i, Math.min(i2, list.size()));
            String str = "WHERE id IN (" + Table.getCommaSeparatedQuestionMarks(listSubList) + ") OR ancestor_facility IN (" + Table.getCommaSeparatedQuestionMarks(listSubList) + ") ";
            ArrayList arrayListNewArrayList2 = Lists.newArrayList();
            arrayListNewArrayList2.addAll(listSubList);
            arrayListNewArrayList2.addAll(listSubList);
            SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
            String str2 = FACILITY_QUERY + str + ORDER_BY_FACILITY_NAME;
            String[] strArr = (String[]) arrayListNewArrayList2.toArray(new String[arrayListNewArrayList2.size()]);
            arrayListNewArrayList.addAll(getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr)));
            i = i2;
        }
        return arrayListNewArrayList;
    }

    public List<Facility> findWithType(Facility.FacilityDataType... facilityDataTypeArr) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        List<String> databaseTypeListFromFacilityDataType = getDatabaseTypeListFromFacilityDataType(facilityDataTypeArr);
        String str = FACILITY_QUERY + String.format(TYPE_PREDICATE, Table.getCommaSeparatedQuestionMarks(databaseTypeListFromFacilityDataType)) + ORDER_BY_FACILITY_NAME;
        String[] strArr = (String[]) databaseTypeListFromFacilityDataType.toArray(new String[databaseTypeListFromFacilityDataType.size()]);
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str, strArr));
    }

    public List<Facility> findWithTypeAndSubtypes(Facility.FacilityDataType facilityDataType, String... strArr) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str = String.format(FACILITY_QUERY + TYPE_SUBTYPE_PREDICATE, Table.getCommaSeparatedQuestionMarks(Arrays.asList(strArr)));
        List listAsList = Lists.asList(facilityDataType.getType(), strArr);
        String str2 = str + ORDER_BY_FACILITY_NAME;
        String[] strArr2 = (String[]) listAsList.toArray(new String[listAsList.size()]);
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr2) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr2));
    }

    public List<Facility> findWithTypeOrVirtualWithParentType(Facility.FacilityDataType... facilityDataTypeArr) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        ArrayList arrayListNewArrayList = Lists.newArrayList(getDatabaseTypeListFromFacilityDataType(facilityDataTypeArr));
        String commaSeparatedQuestionMarks = Table.getCommaSeparatedQuestionMarks(arrayListNewArrayList);
        String str = String.format(TYPE_OR_ANCESTOR_TYPE_QUERY, commaSeparatedQuestionMarks, commaSeparatedQuestionMarks);
        arrayListNewArrayList.addAll(arrayListNewArrayList);
        String str2 = FACILITY_QUERY + str + ORDER_BY_FACILITY_NAME;
        String[] strArr = (String[]) arrayListNewArrayList.toArray(new String[arrayListNewArrayList.size()]);
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr));
    }

    public List<Facility> fuzzyFindByText(String str) {
        String[] strArr = {"%" + str + "%"};
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str2 = FACILITY_QUERY + FUZZY_TEXT_PREDICATE + ORDER_BY_FACILITY_NAME;
        return getFacilitiesFromCursor(readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr));
    }

    public Facility fuzzyFindWithId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str2 = FACILITY_QUERY + ID_LIKE;
        String[] strArr = {"%" + str + ";%"};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr);
        Facility facilityMapFacilityCursor = cursorRawQuery.moveToNext() ? mapFacilityCursor(cursorRawQuery) : null;
        cursorRawQuery.close();
        return facilityMapFacilityCursor;
    }

    public Facility fuzzyFindWithIdWithLongId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String str2 = FACILITY_QUERY + ID_LIKE;
        String[] strArr = {"%" + str + "%"};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(str2, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, str2, strArr);
        Facility facilityMapFacilityCursor = cursorRawQuery.moveToNext() ? mapFacilityCursor(cursorRawQuery) : null;
        cursorRawQuery.close();
        return facilityMapFacilityCursor;
    }

    public List<FacilityCategoryDTO> getFacilityCategoriesFromCursor(List<FacilityCategoryDTO> list, SQLiteDatabase sQLiteDatabase, Cursor cursor) {
        if (cursor.getCount() > 0) {
            cursor.moveToFirst();
            for (int i = 0; i < cursor.getCount(); i++) {
                TableDefinition.CategoriesTable categoriesTable = TableDefinition.Tables.CATEGORIES;
                String string = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_KEY.getColumnName()));
                String string2 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_NAME.getColumnName()));
                String string3 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_ICON.getColumnName()));
                String string4 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_IMAGE.getColumnName()));
                String string5 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_DISABLE_IMAGE.getColumnName()));
                String string6 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_MAP_UNSELECT_IMAGE.getColumnName()));
                String string7 = cursor.getString(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_MAP_SELECTED_IMAGE.getColumnName()));
                int i2 = cursor.getInt(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_ENABLE.getColumnName()));
                int i3 = cursor.getInt(cursor.getColumnIndex(categoriesTable.COLUMN_CATEGORY_SORT.getColumnName()));
                FacilityCategoryDTO facilityCategoryDTO = new FacilityCategoryDTO();
                facilityCategoryDTO.setKey(string);
                facilityCategoryDTO.setName(string2);
                facilityCategoryDTO.setIcon(string3);
                facilityCategoryDTO.setImage(string4);
                facilityCategoryDTO.setDisabledImage(string5);
                facilityCategoryDTO.setMapUnselectImage(string6);
                facilityCategoryDTO.setMapSelectedImage(string7);
                boolean z = true;
                if (i2 != 1) {
                    z = false;
                }
                facilityCategoryDTO.setEnable(z);
                facilityCategoryDTO.setOrder(i3);
                list.add(facilityCategoryDTO);
                cursor.moveToNext();
            }
        }
        cursor.close();
        sQLiteDatabase.close();
        return list;
    }

    protected FacilityFacet mapFacetsCursor(Cursor cursor) {
        FacilityFacet.Builder builder = new FacilityFacet.Builder();
        TableDefinition.FacilityFacetTable facilityFacetTable = TableDefinition.Tables.FACILITY_FACETS;
        return builder.facetId(facilityFacetTable.COLUMN_FACET_ID.getString(cursor)).urlFriendlyId(facilityFacetTable.COLUMN_FACET_URL_FRIENDLY_ID.getString(cursor)).value(facilityFacetTable.COLUMN_FACET_VALUE.getString(cursor)).category(facilityFacetTable.COLUMN_FACET_CATEGORY.getString(cursor)).subCategory(facilityFacetTable.COLUMN_FACET_SUB_CATEGORY.getString(cursor)).build();
    }

    protected Facility mapFacilityCursor(Cursor cursor) {
        StringBuilder sb = new StringBuilder();
        TableDefinition.FacilityTable facilityTable = TableDefinition.Tables.FACILITIES;
        sb.append(facilityTable.COLUMN_ANCESTOR_THEME_PARK.getColumnName());
        sb.append("_name");
        int columnIndex = cursor.getColumnIndex(sb.toString());
        int columnIndex2 = cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_WATER_PARK.getColumnName() + "_name");
        int columnIndex3 = cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_RESORT.getColumnName() + "_name");
        int columnIndex4 = cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_RESORT_AREA.getColumnName() + "_name");
        int columnIndex5 = cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_LAND.getColumnName() + "_name");
        int columnIndex6 = cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_FACILITY.getColumnName() + "_name");
        return new Facility.Builder().id(facilityTable.COLUMN_FACILITY_ID.getString(cursor)).altId(facilityTable.COLUMN_ALTERNATE_IDENTIFIER.getString(cursor)).url(facilityTable.COLUMN_URL.getString(cursor)).name(facilityTable.COLUMN_NAME.getString(cursor)).type(Facility.FacilityDataType.findByType(facilityTable.COLUMN_TYPE.getString(cursor))).subType(facilityTable.COLUMN_SUB_TYPE.getString(cursor)).listImageUrl(facilityTable.COLUMN_SMALL_THUMB.getString(cursor)).detailImageUrl(facilityTable.COLUMN_DETAIL_IMAGE.getString(cursor)).digitalRedemptionImageUrl(facilityTable.COLUMN_DIGITAL_REDEMPTION_IMAGE.getString(cursor)).description(facilityTable.COLUMN_DESCRIPTION.getString(cursor)).phone(facilityTable.COLUMN_PHONE.getString(cursor)).latitude(facilityTable.COLUMN_PRIMARY_LOCATION_LAT.getDouble(cursor).doubleValue()).longitude(facilityTable.COLUMN_PRIMARY_LOCATION_LNG.getDouble(cursor).doubleValue()).ancestorFacility(facilityTable.COLUMN_ANCESTOR_FACILITY.getString(cursor)).ancestorFacilityType(Facility.FacilityDataType.findByType(facilityTable.COLUMN_ANCESTOR_FACILITY_TYPE.getString(cursor))).ancestorThemeParkId(facilityTable.COLUMN_ANCESTOR_THEME_PARK.getString(cursor)).ancestorWaterParkId(facilityTable.COLUMN_ANCESTOR_WATER_PARK.getString(cursor)).ancestorResortId(facilityTable.COLUMN_ANCESTOR_RESORT.getString(cursor)).ancestorResortAreaId(facilityTable.COLUMN_ANCESTOR_RESORT_AREA.getString(cursor)).ancestorEntertainmentVenueId(facilityTable.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE.getString(cursor)).ancestorLandId(facilityTable.COLUMN_ANCESTOR_LAND.getString(cursor)).fastPass(facilityTable.COLUMN_FAST_PASS.getLong(cursor).longValue()).fastPassPlus(facilityTable.COLUMN_FAST_PASS_PLUS.getLong(cursor).longValue()).disneyOwned(facilityTable.COLUMN_DISNEY_OWNED.getLong(cursor).longValue()).sponsorName(facilityTable.COLUMN_SPONSOR_NAME.getString(cursor)).ancestorThemePark(cursor.getString(columnIndex)).ancestorWaterPark(cursor.getString(columnIndex2)).ancestorResort(cursor.getString(columnIndex3)).ancestorResortArea(cursor.getString(columnIndex4)).ancestorEntertainmentVenue(cursor.getString(cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_ENTERTAINMENT_VENUE.getColumnName() + "_name"))).ancestorLand(cursor.getString(columnIndex5)).ancestorFacilityName(cursor.getString(columnIndex6)).duration(facilityTable.COLUMN_DURATION.getString(cursor)).startDate(facilityTable.COLUMN_START_DATE.getString(cursor)).endDate(facilityTable.COLUMN_END_DATE.getString(cursor)).distance(facilityTable.COLUMN_DISTANCE.getString(cursor)).mapIcon(facilityTable.COLUMN_MAP_ICON.getString(cursor)).disableMapIcon(facilityTable.COLUMN_DISABLE_MAP_ICON.getString(cursor)).ancestorDestination(cursor.getString(cursor.getColumnIndex(facilityTable.COLUMN_ANCESTOR_DESTINATION_ID.getColumnName() + "_name"))).ancestorDestinationId(facilityTable.COLUMN_ANCESTOR_DESTINATION_ID.getString(cursor)).displayIn(facilityTable.COLUMN_DISPLAY_IN.getString(cursor)).facilityCloseAction(facilityTable.COLUMN_FACILITY_CLOSE_ACTION.getString(cursor)).featuredDishesUrl(facilityTable.COLUMN_FACILITY_FEATURED_DISHES_URL.getString(cursor)).withPoiImageUrl(facilityTable.COLUMN_POI_IMAGE_URL.getString(cursor)).withPoiSquareImageUrl(facilityTable.COLUMN_POI_SQUARE_IMAGE_URL.getString(cursor)).hideOperationHours(facilityTable.COLUMN_HIDE_OPERATION_HOURS.getLong(cursor)).multiLocation(facilityTable.COLUMN_MULTI_LOCATION.getLong(cursor).longValue()).multiLocationLabel(facilityTable.COLUMN_MULTI_LOCATION_LABEL.getString(cursor)).build();
    }

    protected FacilityFacetGroup mapFacilityFacetFilterCursor(String str, String str2, List<FacilityFacet> list) {
        return new FacilityFacetGroup.Builder().legend(str).facetCategory(str2).facetList(list).build();
    }

    protected FacilityPolicy mapFacilityPolicyCursor(Cursor cursor) {
        FacilityPolicy.Builder builder = new FacilityPolicy.Builder();
        TableDefinition.FacilityPoliciesTable facilityPoliciesTable = TableDefinition.Tables.FACILITY_POLICIES;
        return builder.name(facilityPoliciesTable.COLUMN_POLICY_NAME.getString(cursor)).id(facilityPoliciesTable.COLUMN_POLICY_ID.getString(cursor)).group(FacilityPolicy.FacilityPolicyGroup.findByGroup(facilityPoliciesTable.COLUMN_POLICY_GROUP.getString(cursor))).type(facilityPoliciesTable.COLUMN_POLICY_DESCRIPTION_TYPE.getString(cursor)).text(facilityPoliciesTable.COLUMN_POLICY_DESCRIPTION_TEXT.getString(cursor)).build();
    }
}
