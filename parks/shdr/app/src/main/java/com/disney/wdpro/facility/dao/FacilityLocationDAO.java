package com.disney.wdpro.facility.dao;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.model.FacilityLocation;
import com.google.common.collect.ImmutableList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FacilityLocationDAO {
    private static final String LOCATIONS_QUERY_BY_FACILITY_ID = "SELECT facilityId, name, longitude, latitude FROM Locations WHERE facilityId = ? ORDER BY _id ASC";
    private static final String LOCATIONS_QUERY_WITH_LAT_LONG = "SELECT facilityId FROM Locations WHERE latitude IS NOT NULL and longitude IS NOT NULL GROUP BY facilityId";
    private static final String NORTH_EAST_BOUNDS_NAME = "north east bounds";
    private static final String SOUTH_WEST_BOUNDS_NAME = "south west bounds";
    private DisneySqliteOpenHelper sqliteOpenHelper;

    @Inject
    public FacilityLocationDAO(DisneySqliteOpenHelper disneySqliteOpenHelper) {
        this.sqliteOpenHelper = disneySqliteOpenHelper;
    }

    public FacilityLocation findLocationByFacilityId(String str) {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(LOCATIONS_QUERY_BY_FACILITY_ID, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, LOCATIONS_QUERY_BY_FACILITY_ID, strArr);
        FacilityLocation.Builder builder = new FacilityLocation.Builder();
        while (cursorRawQuery.moveToNext()) {
            mapFacilityLocationFromCursor(builder, cursorRawQuery);
        }
        cursorRawQuery.close();
        return builder.build();
    }

    public List<FacilityLocation> findLocationsWithLatLong() {
        SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
        String[] strArr = new String[0];
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(LOCATIONS_QUERY_WITH_LAT_LONG, strArr) : NBSSQLiteInstrumentation.rawQuery(readableDatabase, LOCATIONS_QUERY_WITH_LAT_LONG, strArr);
        ImmutableList.Builder builder = ImmutableList.builder();
        while (cursorRawQuery.moveToNext()) {
            builder.add(findLocationByFacilityId(TableDefinition.Tables.LOCATIONS.COLUMN_FACILITY_ID.getString(cursorRawQuery)));
        }
        cursorRawQuery.close();
        return builder.build();
    }

    protected void mapFacilityLocationFromCursor(FacilityLocation.Builder builder, Cursor cursor) {
        TableDefinition.LocationsTable locationsTable = TableDefinition.Tables.LOCATIONS;
        String string = locationsTable.COLUMN_NAME.getString(cursor);
        if (string.toLowerCase().equals(NORTH_EAST_BOUNDS_NAME)) {
            builder.northEastLatitudeLongitude(locationsTable.COLUMN_LATITUDE.getDouble(cursor).doubleValue(), locationsTable.COLUMN_LONGITUDE.getDouble(cursor).doubleValue());
        } else if (string.toLowerCase().equals(SOUTH_WEST_BOUNDS_NAME)) {
            builder.southWestLatitudeLongitude(locationsTable.COLUMN_LATITUDE.getDouble(cursor).doubleValue(), locationsTable.COLUMN_LONGITUDE.getDouble(cursor).doubleValue());
        }
        builder.facilityId(locationsTable.COLUMN_FACILITY_ID.getString(cursor));
    }
}
