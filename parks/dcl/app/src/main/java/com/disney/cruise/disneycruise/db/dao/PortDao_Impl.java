package com.disney.cruise.disneycruise.db.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.onboard.data.content.model.ImageAsset;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class PortDao_Impl implements PortDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Port> __deletionAdapterOfPort;
    private final EntityInsertionAdapter<Port> __insertionAdapterOfPort;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Port> __updateAdapterOfPort;

    public PortDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPort = new EntityInsertionAdapter<Port>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.PortDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Port` (`port_primaryKey`,`port_id`,`port_name`,`port_mapAvailable`,`port_mapType`,`port_hero_image_id`,`port_hero_image_url`,`port_thumbnail_image_id`,`port_thumbnail_image_url`,`port_map_image_id`,`port_map_image_url`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Port port) {
                supportSQLiteStatement.bindLong(1, port.getPrimaryKey());
                if (port.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, port.getId());
                }
                if (port.getName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, port.getName());
                }
                supportSQLiteStatement.bindLong(4, port.isMapAvailable() ? 1L : 0L);
                if (port.getMapType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, port.getMapType());
                }
                Port.Images images = port.getImages();
                if (images != null) {
                    ImageAsset hero = images.getHero();
                    if (hero != null) {
                        if (hero.getId() == null) {
                            supportSQLiteStatement.bindNull(6);
                        } else {
                            supportSQLiteStatement.bindString(6, hero.getId());
                        }
                        if (hero.getUrl() == null) {
                            supportSQLiteStatement.bindNull(7);
                        } else {
                            supportSQLiteStatement.bindString(7, hero.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(6);
                        supportSQLiteStatement.bindNull(7);
                    }
                    ImageAsset thumbnail = images.getThumbnail();
                    if (thumbnail != null) {
                        if (thumbnail.getId() == null) {
                            supportSQLiteStatement.bindNull(8);
                        } else {
                            supportSQLiteStatement.bindString(8, thumbnail.getId());
                        }
                        if (thumbnail.getUrl() == null) {
                            supportSQLiteStatement.bindNull(9);
                        } else {
                            supportSQLiteStatement.bindString(9, thumbnail.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(8);
                        supportSQLiteStatement.bindNull(9);
                    }
                    ImageAsset map = images.getMap();
                    if (map != null) {
                        if (map.getId() == null) {
                            supportSQLiteStatement.bindNull(10);
                        } else {
                            supportSQLiteStatement.bindString(10, map.getId());
                        }
                        if (map.getUrl() == null) {
                            supportSQLiteStatement.bindNull(11);
                            return;
                        } else {
                            supportSQLiteStatement.bindString(11, map.getUrl());
                            return;
                        }
                    }
                    supportSQLiteStatement.bindNull(10);
                    supportSQLiteStatement.bindNull(11);
                    return;
                }
                supportSQLiteStatement.bindNull(6);
                supportSQLiteStatement.bindNull(7);
                supportSQLiteStatement.bindNull(8);
                supportSQLiteStatement.bindNull(9);
                supportSQLiteStatement.bindNull(10);
                supportSQLiteStatement.bindNull(11);
            }
        };
        this.__deletionAdapterOfPort = new EntityDeletionOrUpdateAdapter<Port>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.PortDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Port` WHERE `port_primaryKey` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Port entity) {
                statement.bindLong(1, entity.getPrimaryKey());
            }
        };
        this.__updateAdapterOfPort = new EntityDeletionOrUpdateAdapter<Port>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.PortDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Port` SET `port_primaryKey` = ?,`port_id` = ?,`port_name` = ?,`port_mapAvailable` = ?,`port_mapType` = ?,`port_hero_image_id` = ?,`port_hero_image_url` = ?,`port_thumbnail_image_id` = ?,`port_thumbnail_image_url` = ?,`port_map_image_id` = ?,`port_map_image_url` = ? WHERE `port_primaryKey` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Port port) {
                supportSQLiteStatement.bindLong(1, port.getPrimaryKey());
                if (port.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, port.getId());
                }
                if (port.getName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, port.getName());
                }
                supportSQLiteStatement.bindLong(4, port.isMapAvailable() ? 1L : 0L);
                if (port.getMapType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, port.getMapType());
                }
                Port.Images images = port.getImages();
                if (images != null) {
                    ImageAsset hero = images.getHero();
                    if (hero != null) {
                        if (hero.getId() == null) {
                            supportSQLiteStatement.bindNull(6);
                        } else {
                            supportSQLiteStatement.bindString(6, hero.getId());
                        }
                        if (hero.getUrl() == null) {
                            supportSQLiteStatement.bindNull(7);
                        } else {
                            supportSQLiteStatement.bindString(7, hero.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(6);
                        supportSQLiteStatement.bindNull(7);
                    }
                    ImageAsset thumbnail = images.getThumbnail();
                    if (thumbnail != null) {
                        if (thumbnail.getId() == null) {
                            supportSQLiteStatement.bindNull(8);
                        } else {
                            supportSQLiteStatement.bindString(8, thumbnail.getId());
                        }
                        if (thumbnail.getUrl() == null) {
                            supportSQLiteStatement.bindNull(9);
                        } else {
                            supportSQLiteStatement.bindString(9, thumbnail.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(8);
                        supportSQLiteStatement.bindNull(9);
                    }
                    ImageAsset map = images.getMap();
                    if (map != null) {
                        if (map.getId() == null) {
                            supportSQLiteStatement.bindNull(10);
                        } else {
                            supportSQLiteStatement.bindString(10, map.getId());
                        }
                        if (map.getUrl() == null) {
                            supportSQLiteStatement.bindNull(11);
                        } else {
                            supportSQLiteStatement.bindString(11, map.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(10);
                        supportSQLiteStatement.bindNull(11);
                    }
                } else {
                    supportSQLiteStatement.bindNull(6);
                    supportSQLiteStatement.bindNull(7);
                    supportSQLiteStatement.bindNull(8);
                    supportSQLiteStatement.bindNull(9);
                    supportSQLiteStatement.bindNull(10);
                    supportSQLiteStatement.bindNull(11);
                }
                supportSQLiteStatement.bindLong(12, port.getPrimaryKey());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.PortDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Port";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Port> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPort.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.disney.cruise.disneycruise.db.dao.PortDao
    public String getNameById(final String portId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Port.port_name FROM Port WHERE Port.port_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, portId);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
