package com.disney.cruise.disneycruise.db.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.converters.ScheduleTypeConverter;
import com.disney.cruise.disneycruise.db.entities.HeroImage;
import com.disney.cruise.disneycruise.db.entities.Icon;
import com.disney.cruise.disneycruise.db.entities.IconContentImage;
import com.disney.cruise.disneycruise.db.entities.Thumbnail;
import com.disney.cruise.disneycruise.model.Activity;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDao_Impl implements ActivityDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Activity> __deletionAdapterOfActivity;
    private final EntityInsertionAdapter<Activity> __insertionAdapterOfActivity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Activity> __updateAdapterOfActivity;

    public ActivityDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfActivity = new EntityInsertionAdapter<Activity>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ActivityDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Activity` (`activityId`,`activityName`,`activityType`,`activityDescription`,`activityCategories`,`activitySchedules`,`activityicon_id`,`activityicon_title`,`activityicon_hex_code`,`activitythumbnail_url`,`activityhero_image_url`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Activity entity) {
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
                if (entity.getDescription() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getDescription());
                }
                String strStringListToString = DBConverters.stringListToString(entity.getCategories());
                if (strStringListToString == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, strStringListToString);
                }
                statement.bindString(6, ScheduleTypeConverter.scheduleListToString(entity.getSchedules()));
                IconContentImage images = entity.getImages();
                if (images != null) {
                    Icon icon = images.getIcon();
                    if (icon != null) {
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
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        statement.bindNull(10);
                    } else {
                        statement.bindString(10, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero != null) {
                        if (hero.getUrl() == null) {
                            statement.bindNull(11);
                            return;
                        } else {
                            statement.bindString(11, hero.getUrl());
                            return;
                        }
                    }
                    statement.bindNull(11);
                    return;
                }
                statement.bindNull(7);
                statement.bindNull(8);
                statement.bindNull(9);
                statement.bindNull(10);
                statement.bindNull(11);
            }
        };
        this.__deletionAdapterOfActivity = new EntityDeletionOrUpdateAdapter<Activity>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ActivityDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Activity` WHERE `activityId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Activity entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfActivity = new EntityDeletionOrUpdateAdapter<Activity>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ActivityDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Activity` SET `activityId` = ?,`activityName` = ?,`activityType` = ?,`activityDescription` = ?,`activityCategories` = ?,`activitySchedules` = ?,`activityicon_id` = ?,`activityicon_title` = ?,`activityicon_hex_code` = ?,`activitythumbnail_url` = ?,`activityhero_image_url` = ? WHERE `activityId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Activity entity) {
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
                if (entity.getDescription() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getDescription());
                }
                String strStringListToString = DBConverters.stringListToString(entity.getCategories());
                if (strStringListToString == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, strStringListToString);
                }
                statement.bindString(6, ScheduleTypeConverter.scheduleListToString(entity.getSchedules()));
                IconContentImage images = entity.getImages();
                if (images != null) {
                    Icon icon = images.getIcon();
                    if (icon != null) {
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
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        statement.bindNull(10);
                    } else {
                        statement.bindString(10, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero == null || hero.getUrl() == null) {
                        statement.bindNull(11);
                    } else {
                        statement.bindString(11, hero.getUrl());
                    }
                } else {
                    statement.bindNull(7);
                    statement.bindNull(8);
                    statement.bindNull(9);
                    statement.bindNull(10);
                    statement.bindNull(11);
                }
                statement.bindString(12, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ActivityDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Activity";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Activity> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfActivity.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
