package com.disney.cruise.disneycruise.db.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.model.ScheduleMenu;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ScheduleMenuDao_Impl implements ScheduleMenuDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ScheduleMenu> __deletionAdapterOfScheduleMenu;
    private final EntityInsertionAdapter<ScheduleMenu> __insertionAdapterOfScheduleMenu;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<ScheduleMenu> __updateAdapterOfScheduleMenu;

    public ScheduleMenuDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfScheduleMenu = new EntityInsertionAdapter<ScheduleMenu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ScheduleMenu` (`schedule_menu_id`,`schedule_time_id`,`venue_id`,`activity_id`,`menu_id`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ScheduleMenu entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getScheduleTimeId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getScheduleTimeId());
                }
                if (entity.getVenueId() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getVenueId());
                }
                if (entity.getActivityId() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getActivityId());
                }
                if (entity.getMenuId() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getMenuId());
                }
            }
        };
        this.__deletionAdapterOfScheduleMenu = new EntityDeletionOrUpdateAdapter<ScheduleMenu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `ScheduleMenu` WHERE `schedule_menu_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final ScheduleMenu entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__updateAdapterOfScheduleMenu = new EntityDeletionOrUpdateAdapter<ScheduleMenu>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `ScheduleMenu` SET `schedule_menu_id` = ?,`schedule_time_id` = ?,`venue_id` = ?,`activity_id` = ?,`menu_id` = ? WHERE `schedule_menu_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final ScheduleMenu entity) {
                statement.bindLong(1, entity.getId());
                if (entity.getScheduleTimeId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getScheduleTimeId());
                }
                if (entity.getVenueId() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getVenueId());
                }
                if (entity.getActivityId() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getActivityId());
                }
                if (entity.getMenuId() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getMenuId());
                }
                statement.bindLong(6, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Delete from ScheduleMenu";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<ScheduleMenu> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfScheduleMenu.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
