package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.converters.MenuContentConverter;
import com.disney.cruise.disneycruise.feature.menu.model.MenuHeroImage;
import com.disney.cruise.disneycruise.feature.menu.model.MenuImages;
import com.disney.cruise.disneycruise.model.Menu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class MenuDao_Impl implements MenuDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Menu> __deletionAdapterOfMenu;
    private final EntityInsertionAdapter<Menu> __insertionAdapterOfMenu;
    private final MenuContentConverter __menuContentConverter = new MenuContentConverter();
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Menu> __updateAdapterOfMenu;

    public MenuDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMenu = new EntityInsertionAdapter<Menu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Menu` (`menu_id`,`menu_name`,`menu_type`,`menu_display_name`,`menu_item_imageshero`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Menu entity) {
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getType() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getType());
                }
                if (entity.getDisplayName() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getDisplayName());
                }
                MenuImages images = entity.getImages();
                if (images != null) {
                    String strFromMenuHeroImageObject = MenuDao_Impl.this.__menuContentConverter.fromMenuHeroImageObject(images.getHero());
                    if (strFromMenuHeroImageObject == null) {
                        statement.bindNull(5);
                        return;
                    } else {
                        statement.bindString(5, strFromMenuHeroImageObject);
                        return;
                    }
                }
                statement.bindNull(5);
            }
        };
        this.__deletionAdapterOfMenu = new EntityDeletionOrUpdateAdapter<Menu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Menu` WHERE `menu_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Menu entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfMenu = new EntityDeletionOrUpdateAdapter<Menu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Menu` SET `menu_id` = ?,`menu_name` = ?,`menu_type` = ?,`menu_display_name` = ?,`menu_item_imageshero` = ? WHERE `menu_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Menu entity) {
                String strFromMenuHeroImageObject;
                statement.bindString(1, entity.getId());
                if (entity.getName() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getName());
                }
                if (entity.getType() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getType());
                }
                if (entity.getDisplayName() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getDisplayName());
                }
                MenuImages images = entity.getImages();
                if (images == null || (strFromMenuHeroImageObject = MenuDao_Impl.this.__menuContentConverter.fromMenuHeroImageObject(images.getHero())) == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, strFromMenuHeroImageObject);
                }
                statement.bindString(6, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.MenuDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Delete from menu";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Menu> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMenu.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.MenuDao
    public List<Menu> getAll() {
        MenuImages menuImages;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM menu", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_type");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_display_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "menu_item_imageshero");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                    menuImages = null;
                } else {
                    menuImages = new MenuImages(this.__menuContentConverter.fromMenuHeroImageString(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                }
                Menu menu = new Menu();
                menu.setId(cursorQuery.getString(columnIndexOrThrow));
                menu.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                menu.setType(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                menu.setDisplayName(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                menu.setImages(menuImages);
                arrayList.add(menu);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.disney.cruise.disneycruise.db.dao.MenuDao
    public MenuHeroImage getMenuHeroUrlByMenuId(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT menu_item_imageshero FROM menu WHERE menu_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        this.__db.assertNotSuspendingTransaction();
        MenuHeroImage menuHeroImageFromMenuHeroImageString = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                if (!cursorQuery.isNull(0)) {
                    string = cursorQuery.getString(0);
                }
                menuHeroImageFromMenuHeroImageString = this.__menuContentConverter.fromMenuHeroImageString(string);
            }
            return menuHeroImageFromMenuHeroImageString;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
