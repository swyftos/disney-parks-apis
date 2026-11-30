package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.entities.Icon;
import com.disney.cruise.disneycruise.db.entities.IconImage;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.Rules;
import com.disney.cruise.disneycruise.model.SelectedFilter;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class FilterDao_Impl implements FilterDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Filter> __deletionAdapterOfFilter;
    private final EntityInsertionAdapter<Filter> __insertionAdapterOfFilter;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Filter> __updateAdapterOfFilter;

    public FilterDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfFilter = new EntityInsertionAdapter<Filter>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Filter` (`filterId`,`name`,`displayOrder`,`linkedFilter`,`emptyList`,`subfilters`,`filtericon_id`,`filtericon_title`,`filtericon_hex_code`,`categories`,`types`,`elements`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Filter entity) {
                Icon icon;
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getDisplayOrder() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getDisplayOrder());
                }
                if (entity.getLinkedFilter() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getLinkedFilter());
                }
                if (entity.getEmptyList() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getEmptyList());
                }
                String strStringListToString = DBConverters.stringListToString(entity.getSubfilters());
                if (strStringListToString == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, strStringListToString);
                }
                IconImage images = entity.getImages();
                if (images != null && (icon = images.getIcon()) != null) {
                    if (icon.getId() == null) {
                        statement.bindNull(7);
                    } else {
                        statement.bindString(7, icon.getId());
                    }
                    if (icon.getTitle() == null) {
                        statement.bindNull(8);
                    } else {
                        statement.bindString(8, icon.getTitle());
                    }
                    if (icon.getHexCharacter() == null) {
                        statement.bindNull(9);
                    } else {
                        statement.bindString(9, icon.getHexCharacter());
                    }
                } else {
                    statement.bindNull(7);
                    statement.bindNull(8);
                    statement.bindNull(9);
                }
                Rules rules = entity.getRules();
                if (rules != null) {
                    String strStringListToString2 = DBConverters.stringListToString(rules.getCategories());
                    if (strStringListToString2 == null) {
                        statement.bindNull(10);
                    } else {
                        statement.bindString(10, strStringListToString2);
                    }
                    String strStringListToString3 = DBConverters.stringListToString(rules.getTypes());
                    if (strStringListToString3 == null) {
                        statement.bindNull(11);
                    } else {
                        statement.bindString(11, strStringListToString3);
                    }
                    String strStringListToString4 = DBConverters.stringListToString(rules.getElements());
                    if (strStringListToString4 == null) {
                        statement.bindNull(12);
                        return;
                    } else {
                        statement.bindString(12, strStringListToString4);
                        return;
                    }
                }
                statement.bindNull(10);
                statement.bindNull(11);
                statement.bindNull(12);
            }
        };
        this.__deletionAdapterOfFilter = new EntityDeletionOrUpdateAdapter<Filter>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Filter` WHERE `filterId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Filter entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfFilter = new EntityDeletionOrUpdateAdapter<Filter>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Filter` SET `filterId` = ?,`name` = ?,`displayOrder` = ?,`linkedFilter` = ?,`emptyList` = ?,`subfilters` = ?,`filtericon_id` = ?,`filtericon_title` = ?,`filtericon_hex_code` = ?,`categories` = ?,`types` = ?,`elements` = ? WHERE `filterId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Filter entity) {
                Icon icon;
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getDisplayOrder() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getDisplayOrder());
                }
                if (entity.getLinkedFilter() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getLinkedFilter());
                }
                if (entity.getEmptyList() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getEmptyList());
                }
                String strStringListToString = DBConverters.stringListToString(entity.getSubfilters());
                if (strStringListToString == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, strStringListToString);
                }
                IconImage images = entity.getImages();
                if (images != null && (icon = images.getIcon()) != null) {
                    if (icon.getId() == null) {
                        statement.bindNull(7);
                    } else {
                        statement.bindString(7, icon.getId());
                    }
                    if (icon.getTitle() == null) {
                        statement.bindNull(8);
                    } else {
                        statement.bindString(8, icon.getTitle());
                    }
                    if (icon.getHexCharacter() == null) {
                        statement.bindNull(9);
                    } else {
                        statement.bindString(9, icon.getHexCharacter());
                    }
                } else {
                    statement.bindNull(7);
                    statement.bindNull(8);
                    statement.bindNull(9);
                }
                Rules rules = entity.getRules();
                if (rules != null) {
                    String strStringListToString2 = DBConverters.stringListToString(rules.getCategories());
                    if (strStringListToString2 == null) {
                        statement.bindNull(10);
                    } else {
                        statement.bindString(10, strStringListToString2);
                    }
                    String strStringListToString3 = DBConverters.stringListToString(rules.getTypes());
                    if (strStringListToString3 == null) {
                        statement.bindNull(11);
                    } else {
                        statement.bindString(11, strStringListToString3);
                    }
                    String strStringListToString4 = DBConverters.stringListToString(rules.getElements());
                    if (strStringListToString4 == null) {
                        statement.bindNull(12);
                    } else {
                        statement.bindString(12, strStringListToString4);
                    }
                } else {
                    statement.bindNull(10);
                    statement.bindNull(11);
                    statement.bindNull(12);
                }
                statement.bindString(13, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Filter";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Filter> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfFilter.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FilterDao
    public List<Filter> getFilterTabs() throws Throwable {
        Icon icon;
        IconImage iconImage;
        Rules rules;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Filter JOIN SubFilter ON SubFilter.subFilter_id = Filter.filterId WHERE SubFilter.filter_id = 'finder-tabs;type=filter' ORDER BY CAST(Filter.displayOrder AS INTEGER)", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filterId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayOrder");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "linkedFilter");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "emptyList");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subfilters");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filtericon_id");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filtericon_title");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filtericon_hex_code");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "categories");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "types");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "elements");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9)) {
                    roomSQLiteQueryAcquire = roomSQLiteQueryAcquire;
                    iconImage = null;
                } else {
                    if (cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9)) {
                        roomSQLiteQueryAcquire = roomSQLiteQueryAcquire;
                        icon = null;
                    } else {
                        icon = new Icon();
                        icon.setId(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        icon.setTitle(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        icon.setHexCharacter(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    }
                    iconImage = new IconImage();
                    iconImage.setIcon(icon);
                }
                try {
                    if (cursorQuery.isNull(columnIndexOrThrow10) && cursorQuery.isNull(columnIndexOrThrow11) && cursorQuery.isNull(columnIndexOrThrow12)) {
                        rules = null;
                    } else {
                        rules = new Rules();
                        rules.setCategories(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10)));
                        rules.setTypes(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11)));
                        rules.setElements(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12)));
                    }
                    Filter filter = new Filter();
                    int i = columnIndexOrThrow8;
                    filter.setId(cursorQuery.getString(columnIndexOrThrow));
                    filter.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    filter.setDisplayOrder(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    filter.setLinkedFilter(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    filter.setEmptyList(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    filter.setSubfilters(DBConverters.stringToStringList(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6)));
                    filter.setImages(iconImage);
                    filter.setRules(rules);
                    arrayList.add(filter);
                    columnIndexOrThrow8 = i;
                    roomSQLiteQueryAcquire = roomSQLiteQueryAcquire;
                    columnIndexOrThrow7 = columnIndexOrThrow7;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                    throw th;
                }
            }
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQueryAcquire = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.FilterDao
    public LiveData<List<SelectedFilter>> getAuthenticatedFilters() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Filter.filterId AS id, Filter.name FROM Filter WHERE Upper(Filter.elements) = 'ACTIVITIES' AND Filter.subfilters IS NULL AND Filter.types IS NULL ORDER BY CAST(Filter.displayOrder as INTEGER)", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Filter"}, false, new Callable<List<SelectedFilter>>() { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.6
            @Override // java.util.concurrent.Callable
            public List<SelectedFilter> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(FilterDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        SelectedFilter selectedFilter = new SelectedFilter();
                        selectedFilter.setId(cursorQuery.getString(0));
                        selectedFilter.setName(cursorQuery.getString(1));
                        arrayList.add(selectedFilter);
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

    @Override // com.disney.cruise.disneycruise.db.dao.FilterDao
    public LiveData<List<SelectedFilter>> getNotAuthenticatedFilters() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Filter.filterId AS id, Filter.name FROM Filter WHERE Upper(Filter.elements) = 'ACTIVITIES' AND Filter.categories IS NOT NULL ORDER BY CAST(Filter.displayOrder as INTEGER)", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Filter"}, false, new Callable<List<SelectedFilter>>() { // from class: com.disney.cruise.disneycruise.db.dao.FilterDao_Impl.7
            @Override // java.util.concurrent.Callable
            public List<SelectedFilter> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(FilterDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        SelectedFilter selectedFilter = new SelectedFilter();
                        selectedFilter.setId(cursorQuery.getString(0));
                        selectedFilter.setName(cursorQuery.getString(1));
                        arrayList.add(selectedFilter);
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
