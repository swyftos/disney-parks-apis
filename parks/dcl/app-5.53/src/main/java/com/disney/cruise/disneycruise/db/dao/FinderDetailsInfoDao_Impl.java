package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.disney.cruise.disneycruise.db.converters.CtaTypeConverter;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FinderDetailsInfoDao_Impl implements FinderDetailsInfoDao {
    private final RoomDatabase __db;

    public FinderDetailsInfoDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDetailsInfoDao
    public FinderDetailsInfo getByActivityId(final String activityId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT activityId, activityDescription as description, activityName as title, activityhero_image_url as imageUrl, activityicon_hex_code as iconCode FROM Activity WHERE activityId = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, activityId);
        this.__db.assertNotSuspendingTransaction();
        FinderDetailsInfo finderDetailsInfo = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst()) {
                finderDetailsInfo = new FinderDetailsInfo();
                finderDetailsInfo.setActivityId(cursorQuery.getString(0));
                finderDetailsInfo.setDescription(cursorQuery.getString(1));
                finderDetailsInfo.setTitle(cursorQuery.getString(2));
                finderDetailsInfo.setImageUrl(cursorQuery.getString(3));
                finderDetailsInfo.setIconCode(cursorQuery.getString(4));
            }
            return finderDetailsInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FinderDetailsInfoDao
    public FinderDetailsInfo getByVenueId(final String venueId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT venueId, venueDescription as description, venueName as title, venuehero_image_url as imageUrl, venueicon_hex_code as iconCode, venueType, area as venueArea, ctas FROM Venue WHERE venueId = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, venueId);
        this.__db.assertNotSuspendingTransaction();
        FinderDetailsInfo finderDetailsInfo = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst()) {
                finderDetailsInfo = new FinderDetailsInfo();
                finderDetailsInfo.setVenueId(cursorQuery.getString(0));
                finderDetailsInfo.setDescription(cursorQuery.getString(1));
                finderDetailsInfo.setTitle(cursorQuery.getString(2));
                finderDetailsInfo.setImageUrl(cursorQuery.getString(3));
                finderDetailsInfo.setIconCode(cursorQuery.getString(4));
                finderDetailsInfo.setVenueType(cursorQuery.getString(5));
                finderDetailsInfo.setVenueArea(cursorQuery.getString(6));
                finderDetailsInfo.setCtas(CtaTypeConverter.stringToCtaList(cursorQuery.getString(7)));
            }
            return finderDetailsInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
