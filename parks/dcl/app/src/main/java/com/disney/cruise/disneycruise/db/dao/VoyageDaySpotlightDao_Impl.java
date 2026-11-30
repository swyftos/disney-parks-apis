package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class VoyageDaySpotlightDao_Impl implements VoyageDaySpotlightDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<SpotlightTopic> __deletionAdapterOfSpotlightTopic;
    private final EntityInsertionAdapter<SpotlightTopic> __insertionAdapterOfSpotlightTopic;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<SpotlightTopic> __updateAdapterOfSpotlightTopic;

    public VoyageDaySpotlightDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfSpotlightTopic = new EntityInsertionAdapter<SpotlightTopic>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `SpotlightTopic` (`spotlightTopic_primaryKey`,`spotlightTopic_id`,`spotlightTopic_element`,`spotlightTopic_sort_order`,`voyageDay_id`,`voyageDay_date`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final SpotlightTopic entity) {
                statement.bindLong(1, entity.getPrimaryKey());
                if (entity.getId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getId());
                }
                if (entity.getElement() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getElement());
                }
                statement.bindLong(4, entity.getSortOrder());
                if (entity.getVoyageDayId() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getVoyageDayId());
                }
                if (entity.getVoyageDayDateStr() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getVoyageDayDateStr());
                }
            }
        };
        this.__deletionAdapterOfSpotlightTopic = new EntityDeletionOrUpdateAdapter<SpotlightTopic>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `SpotlightTopic` WHERE `spotlightTopic_primaryKey` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final SpotlightTopic entity) {
                statement.bindLong(1, entity.getPrimaryKey());
            }
        };
        this.__updateAdapterOfSpotlightTopic = new EntityDeletionOrUpdateAdapter<SpotlightTopic>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `SpotlightTopic` SET `spotlightTopic_primaryKey` = ?,`spotlightTopic_id` = ?,`spotlightTopic_element` = ?,`spotlightTopic_sort_order` = ?,`voyageDay_id` = ?,`voyageDay_date` = ? WHERE `spotlightTopic_primaryKey` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final SpotlightTopic entity) {
                statement.bindLong(1, entity.getPrimaryKey());
                if (entity.getId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getId());
                }
                if (entity.getElement() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getElement());
                }
                statement.bindLong(4, entity.getSortOrder());
                if (entity.getVoyageDayId() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getVoyageDayId());
                }
                if (entity.getVoyageDayDateStr() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getVoyageDayDateStr());
                }
                statement.bindLong(7, entity.getPrimaryKey());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SpotlightTopic";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<SpotlightTopic> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfSpotlightTopic.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao
    public LiveData<List<SpotlightItem>> getObservableSpotlightItems(final String voyageDayDateStr) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT CASE SpotlightTopic.spotlightTopic_element WHEN 'ACTIVITIES' THEN Activity.activityName WHEN 'VENUES' THEN Venue.venueName WHEN 'PORTS' THEN Port.port_name WHEN 'ARTICLES' THEN Article.article_title WHEN 'PRODUCTS' THEN Product.product_name END AS name, CASE SpotlightTopic.spotlightTopic_element WHEN 'ACTIVITIES' THEN Activity.activityDescription WHEN 'VENUES' THEN Venue.venueDescription WHEN 'ARTICLES' THEN Article.article_contents WHEN 'PRODUCTS' THEN Product.product_description END AS description, CASE SpotlightTopic.spotlightTopic_element WHEN 'ACTIVITIES' THEN Activity.activityhero_image_url WHEN 'VENUES' THEN Venue.venuehero_image_url WHEN 'PORTS' THEN Port.port_hero_image_url WHEN 'ARTICLES' THEN Article.article_hero_image_url WHEN 'PRODUCTS' THEN Product.product_hero_image_url END AS imageUrl FROM SpotlightTopic LEFT OUTER JOIN Activity ON SpotlightTopic.spotlightTopic_id = Activity.activityId LEFT OUTER JOIN Venue ON SpotlightTopic.spotlightTopic_id = Venue.venueId LEFT OUTER JOIN Port ON SpotlightTopic.spotlightTopic_id = Port.port_id LEFT OUTER JOIN Article ON SpotlightTopic.spotlightTopic_id = Article.article_id LEFT OUTER JOIN Product ON SpotlightTopic.spotlightTopic_id = Product.product_id WHERE SpotlightTopic.voyageDay_date = ? and name IS NOT NULL ORDER BY SpotlightTopic.spotlightTopic_sort_order", 1);
        roomSQLiteQueryAcquire.bindString(1, voyageDayDateStr);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"SpotlightTopic", "Activity", "Venue", "Port", "Article", "Product"}, false, new Callable<List<SpotlightItem>>() { // from class: com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl.5
            @Override // java.util.concurrent.Callable
            public List<SpotlightItem> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(VoyageDaySpotlightDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new SpotlightItem(cursorQuery.getString(0), cursorQuery.getString(1), cursorQuery.getString(2)));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
