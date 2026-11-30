package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.converters.MenuContentConverter;
import com.disney.cruise.disneycruise.feature.menu.model.Pricing;
import com.disney.cruise.disneycruise.model.MenuElement;
import com.disney.cruise.disneycruise.model.MenuItem;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class MenuItemDao_Impl implements MenuItemDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<MenuItem> __deletionAdapterOfMenuItem;
    private final EntityInsertionAdapter<MenuItem> __insertionAdapterOfMenuItem;
    private final MenuContentConverter __menuContentConverter = new MenuContentConverter();
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<MenuItem> __updateAdapterOfMenuItem;

    public MenuItemDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMenuItem = new EntityInsertionAdapter<MenuItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `MenuItem` (`menu_item_id`,`menu_item_name`,`menu_item_description`,`menu_item_pricingsinglePricing`,`menu_item_pricingmultiplePricing`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final MenuItem entity) {
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getDescription() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getDescription());
                }
                Pricing pricing = entity.getPricing();
                if (pricing != null) {
                    statement.bindLong(4, pricing.getSinglePricing());
                    String strFromMultiplePricingList = MenuItemDao_Impl.this.__menuContentConverter.fromMultiplePricingList(pricing.getMultiplePricing());
                    if (strFromMultiplePricingList == null) {
                        statement.bindNull(5);
                        return;
                    } else {
                        statement.bindString(5, strFromMultiplePricingList);
                        return;
                    }
                }
                statement.bindNull(4);
                statement.bindNull(5);
            }
        };
        this.__deletionAdapterOfMenuItem = new EntityDeletionOrUpdateAdapter<MenuItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `MenuItem` WHERE `menu_item_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final MenuItem entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfMenuItem = new EntityDeletionOrUpdateAdapter<MenuItem>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `MenuItem` SET `menu_item_id` = ?,`menu_item_name` = ?,`menu_item_description` = ?,`menu_item_pricingsinglePricing` = ?,`menu_item_pricingmultiplePricing` = ? WHERE `menu_item_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final MenuItem entity) {
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getDescription() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getDescription());
                }
                Pricing pricing = entity.getPricing();
                if (pricing != null) {
                    statement.bindLong(4, pricing.getSinglePricing());
                    String strFromMultiplePricingList = MenuItemDao_Impl.this.__menuContentConverter.fromMultiplePricingList(pricing.getMultiplePricing());
                    if (strFromMultiplePricingList == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, strFromMultiplePricingList);
                    }
                } else {
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                statement.bindString(6, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Delete from MenuItem";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<MenuItem> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMenuItem.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MenuItemDao
    public List<MenuElement> getMenuElements(final String menuGroupId) {
        Pricing pricing;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT MenuItem.* FROM MenuItem JOIN MenuGroupItem ON MenuGroupItem.menu_item_id = MenuItem.menu_item_id WHERE MenuGroupItem.menu_group_id = ? ORDER BY MenuGroupItem.menu_item_sort_order", 1);
        roomSQLiteQueryAcquire.bindString(1, menuGroupId);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, true, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_name");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_description");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_pricingsinglePricing");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_pricingmultiplePricing");
                ArrayMap<String, ArrayList<MenuItemImage>> arrayMap = new ArrayMap<>();
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    if (!arrayMap.containsKey(string)) {
                        arrayMap.put(string, new ArrayList<>());
                    }
                }
                cursorQuery.moveToPosition(-1);
                __fetchRelationshipMenuItemImageAscomDisneyCruiseDisneycruiseModelMenuItemImage(arrayMap);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    if (cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5)) {
                        pricing = null;
                    } else {
                        pricing = new Pricing(cursorQuery.getInt(columnIndexOrThrow4), this.__menuContentConverter.fromMultiplePricingString(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                    }
                    ArrayList<MenuItemImage> arrayList2 = arrayMap.get(cursorQuery.getString(columnIndexOrThrow));
                    MenuElement menuElement = new MenuElement();
                    menuElement.setId(cursorQuery.getString(columnIndexOrThrow));
                    menuElement.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    menuElement.setDescription(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    menuElement.setPricing(pricing);
                    menuElement.setMenuItemImages(arrayList2);
                    arrayList.add(menuElement);
                }
                this.__db.setTransactionSuccessful();
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
                this.__db.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                cursorQuery.close();
                roomSQLiteQueryAcquire.release();
                throw th;
            }
        } catch (Throwable th2) {
            this.__db.endTransaction();
            throw th2;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    private void __fetchRelationshipMenuItemImageAscomDisneyCruiseDisneycruiseModelMenuItemImage(final ArrayMap<String, ArrayList<MenuItemImage>> _map) {
        ArrayList<MenuItemImage> arrayList;
        Set<String> setKeySet = _map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (_map.getSize() > 999) {
            RelationUtil.recursiveFetchArrayMap(_map, true, new Function1() { // from class: com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f$0.lambda$__fetchRelationshipMenuItemImageAscomDisneyCruiseDisneycruiseModelMenuItemImage$0((ArrayMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `room_auto_generated_key`,`menu_item_image_id`,`menu_item_image_alt`,`menu_item_image_hex_character`,`menu_item_id` FROM `MenuItemImage` WHERE `menu_item_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, it.next());
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "menu_item_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.isNull(columnIndex) ? null : cursorQuery.getString(columnIndex);
                if (string != null && (arrayList = _map.get(string)) != null) {
                    MenuItemImage menuItemImage = new MenuItemImage(cursorQuery.isNull(1) ? null : cursorQuery.getString(1), cursorQuery.isNull(2) ? null : cursorQuery.getString(2), cursorQuery.isNull(3) ? null : cursorQuery.getString(3), cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                    menuItemImage.setRoomAutoGeneratedKey(cursorQuery.getInt(0));
                    arrayList.add(menuItemImage);
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$__fetchRelationshipMenuItemImageAscomDisneyCruiseDisneycruiseModelMenuItemImage$0(ArrayMap arrayMap) {
        __fetchRelationshipMenuItemImageAscomDisneyCruiseDisneycruiseModelMenuItemImage(arrayMap);
        return Unit.INSTANCE;
    }
}
