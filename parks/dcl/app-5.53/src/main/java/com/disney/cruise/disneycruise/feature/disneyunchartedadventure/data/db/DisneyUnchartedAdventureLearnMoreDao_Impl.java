package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.model.DisneyUnchartedAdventureLearnMore;
import com.google.gson.JsonElement;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DisneyUnchartedAdventureLearnMoreDao_Impl implements DisneyUnchartedAdventureLearnMoreDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<DisneyUnchartedAdventureLearnMore> __deletionAdapterOfDisneyUnchartedAdventureLearnMore;
    private final DisneyUnchartedAdventureLearnMoreTypeConverter __disneyUnchartedAdventureLearnMoreTypeConverter = new DisneyUnchartedAdventureLearnMoreTypeConverter();
    private final EntityInsertionAdapter<DisneyUnchartedAdventureLearnMore> __insertionAdapterOfDisneyUnchartedAdventureLearnMore;
    private final EntityInsertionAdapter<DisneyUnchartedAdventureLearnMore> __insertionAdapterOfDisneyUnchartedAdventureLearnMore_1;
    private final EntityDeletionOrUpdateAdapter<DisneyUnchartedAdventureLearnMore> __updateAdapterOfDisneyUnchartedAdventureLearnMore;

    public DisneyUnchartedAdventureLearnMoreDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfDisneyUnchartedAdventureLearnMore = new EntityInsertionAdapter<DisneyUnchartedAdventureLearnMore>(__db) { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao_Impl.1
            protected String createQuery() {
                return "INSERT OR ABORT INTO `DisneyUnchartedAdventureLearnMore` (`code`,`sections`,`stateAnalytics`,`dismissAnalytics`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final DisneyUnchartedAdventureLearnMore entity) {
                statement.bindString(1, entity.getCode());
                String strFromJsonElement = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromJsonElement(entity.getSections());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
                String strFromAnalytics = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getStateAnalytics());
                if (strFromAnalytics == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, strFromAnalytics);
                }
                String strFromAnalytics2 = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getDismissAnalytics());
                if (strFromAnalytics2 == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, strFromAnalytics2);
                }
            }
        };
        this.__insertionAdapterOfDisneyUnchartedAdventureLearnMore_1 = new EntityInsertionAdapter<DisneyUnchartedAdventureLearnMore>(__db) { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao_Impl.2
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `DisneyUnchartedAdventureLearnMore` (`code`,`sections`,`stateAnalytics`,`dismissAnalytics`) VALUES (?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final DisneyUnchartedAdventureLearnMore entity) {
                statement.bindString(1, entity.getCode());
                String strFromJsonElement = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromJsonElement(entity.getSections());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
                String strFromAnalytics = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getStateAnalytics());
                if (strFromAnalytics == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, strFromAnalytics);
                }
                String strFromAnalytics2 = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getDismissAnalytics());
                if (strFromAnalytics2 == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, strFromAnalytics2);
                }
            }
        };
        this.__deletionAdapterOfDisneyUnchartedAdventureLearnMore = new EntityDeletionOrUpdateAdapter<DisneyUnchartedAdventureLearnMore>(__db) { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao_Impl.3
            protected String createQuery() {
                return "DELETE FROM `DisneyUnchartedAdventureLearnMore` WHERE `code` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final DisneyUnchartedAdventureLearnMore entity) {
                statement.bindString(1, entity.getCode());
            }
        };
        this.__updateAdapterOfDisneyUnchartedAdventureLearnMore = new EntityDeletionOrUpdateAdapter<DisneyUnchartedAdventureLearnMore>(__db) { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao_Impl.4
            protected String createQuery() {
                return "UPDATE OR ABORT `DisneyUnchartedAdventureLearnMore` SET `code` = ?,`sections` = ?,`stateAnalytics` = ?,`dismissAnalytics` = ? WHERE `code` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final DisneyUnchartedAdventureLearnMore entity) {
                statement.bindString(1, entity.getCode());
                String strFromJsonElement = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromJsonElement(entity.getSections());
                if (strFromJsonElement == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromJsonElement);
                }
                String strFromAnalytics = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getStateAnalytics());
                if (strFromAnalytics == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, strFromAnalytics);
                }
                String strFromAnalytics2 = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromAnalytics(entity.getDismissAnalytics());
                if (strFromAnalytics2 == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, strFromAnalytics2);
                }
                statement.bindString(5, entity.getCode());
            }
        };
    }

    @Override // com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao
    public void insert(final DisneyUnchartedAdventureLearnMore disneyUnchartedAdventureLearnMore) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDisneyUnchartedAdventureLearnMore_1.insert(disneyUnchartedAdventureLearnMore);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao
    public LiveData<DisneyUnchartedAdventureLearnMore> getDisneyUnchartedAdventureLearnMoreLiveData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM DisneyUnchartedAdventureLearnMore", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"DisneyUnchartedAdventureLearnMore"}, false, new Callable<DisneyUnchartedAdventureLearnMore>() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public DisneyUnchartedAdventureLearnMore call() throws Exception {
                DisneyUnchartedAdventureLearnMore string = null;
                Cursor cursorQuery = DBUtil.query(DisneyUnchartedAdventureLearnMoreDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sections");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stateAnalytics");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dismissAnalytics");
                    if (cursorQuery.moveToFirst()) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        JsonElement jsonElementFromString = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromString(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        Analytics analyticsStringToAnalytics = DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.stringToAnalytics(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                            string = cursorQuery.getString(columnIndexOrThrow4);
                        }
                        string = new DisneyUnchartedAdventureLearnMore(string2, jsonElementFromString, analyticsStringToAnalytics, DisneyUnchartedAdventureLearnMoreDao_Impl.this.__disneyUnchartedAdventureLearnMoreTypeConverter.stringToAnalytics(string));
                    }
                    return string;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao
    public DisneyUnchartedAdventureLearnMore getDisneyUnchartedAdventureLearnMore() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM DisneyUnchartedAdventureLearnMore", 0);
        this.__db.assertNotSuspendingTransaction();
        DisneyUnchartedAdventureLearnMore string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sections");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stateAnalytics");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dismissAnalytics");
            if (cursorQuery.moveToFirst()) {
                String string2 = cursorQuery.getString(columnIndexOrThrow);
                JsonElement jsonElementFromString = this.__disneyUnchartedAdventureLearnMoreTypeConverter.fromString(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                Analytics analyticsStringToAnalytics = this.__disneyUnchartedAdventureLearnMoreTypeConverter.stringToAnalytics(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                    string = cursorQuery.getString(columnIndexOrThrow4);
                }
                string = new DisneyUnchartedAdventureLearnMore(string2, jsonElementFromString, analyticsStringToAnalytics, this.__disneyUnchartedAdventureLearnMoreTypeConverter.stringToAnalytics(string));
            }
            return string;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
