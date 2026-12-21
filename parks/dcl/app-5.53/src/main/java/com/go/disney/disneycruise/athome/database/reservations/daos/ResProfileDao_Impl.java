package com.go.disney.disneycruise.athome.database.reservations.daos;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.athome.database.reservations.Converters;
import com.go.disney.disneycruise.athome.database.reservations.entities.AvatarEntity;
import com.go.disney.disneycruise.athome.database.reservations.entities.ResProfileEntity;
import com.go.disney.disneycruise.athome.model.reservation.Media;
import com.go.disney.disneycruise.athome.model.reservation.Name;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ResProfileDao_Impl implements ResProfileDao {
    private final Converters __converters = new Converters();
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<ResProfileEntity> __deletionAdapterOfResProfileEntity;
    private final EntityInsertionAdapter<ResProfileEntity> __insertionAdapterOfResProfileEntity;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAllResProfileEntities;

    public ResProfileDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfResProfileEntity = new EntityInsertionAdapter<ResProfileEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.1
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `res_profile` (`id`,`name`,`character_large`,`type`,`media`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ResProfileEntity entity) {
                statement.bindString(1, entity.getId());
                String strFromName = ResProfileDao_Impl.this.__converters.fromName(entity.getName());
                if (strFromName == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, strFromName);
                }
                AvatarEntity avatar = entity.getAvatar();
                if (avatar != null) {
                    String strFromMedia = ResProfileDao_Impl.this.__converters.fromMedia(avatar.getCharacterLarge());
                    if (strFromMedia == null) {
                        statement.bindNull(3);
                    } else {
                        statement.bindString(3, strFromMedia);
                    }
                    if (avatar.getType() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, avatar.getType());
                    }
                    String strFromAvatarMedia = ResProfileDao_Impl.this.__converters.fromAvatarMedia(avatar.getMedia());
                    if (strFromAvatarMedia == null) {
                        statement.bindNull(5);
                        return;
                    } else {
                        statement.bindString(5, strFromAvatarMedia);
                        return;
                    }
                }
                statement.bindNull(3);
                statement.bindNull(4);
                statement.bindNull(5);
            }
        };
        this.__deletionAdapterOfResProfileEntity = new EntityDeletionOrUpdateAdapter<ResProfileEntity>(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.2
            protected String createQuery() {
                return "DELETE FROM `res_profile` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void bind(final SupportSQLiteStatement statement, final ResProfileEntity entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAllResProfileEntities = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.3
            public String createQuery() {
                return "DELETE FROM res_profile";
            }
        };
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Object addResProfileEntities(final List<ResProfileEntity> resProfileEntities, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ResProfileDao_Impl.this.__db.beginTransaction();
                try {
                    ResProfileDao_Impl.this.__insertionAdapterOfResProfileEntity.insert(resProfileEntities);
                    ResProfileDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ResProfileDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Object deleteResProfileEntity(final ResProfileEntity resProfileEntity, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.5
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                ResProfileDao_Impl.this.__db.beginTransaction();
                try {
                    ResProfileDao_Impl.this.__deletionAdapterOfResProfileEntity.handle(resProfileEntity);
                    ResProfileDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ResProfileDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Object deleteAllResProfileEntities(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.6
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = ResProfileDao_Impl.this.__preparedStmtOfDeleteAllResProfileEntities.acquire();
                try {
                    ResProfileDao_Impl.this.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        ResProfileDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ResProfileDao_Impl.this.__db.endTransaction();
                        ResProfileDao_Impl.this.__preparedStmtOfDeleteAllResProfileEntities.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        ResProfileDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ResProfileDao_Impl.this.__preparedStmtOfDeleteAllResProfileEntities.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Flow<ResProfileEntity> getResProfileEntity(final String id) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM res_profile WHERE id= ?", 1);
        roomSQLiteQueryAcquire.bindString(1, id);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"res_profile"}, new Callable<ResProfileEntity>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ResProfileEntity call() throws Exception {
                ResProfileEntity resProfileEntity = null;
                AvatarEntity avatarEntity = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(ResProfileDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppMeasurementSdk.ConditionalUserProperty.NAME);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "character_large");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.MEDIA);
                    if (cursorQuery.moveToFirst()) {
                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                        Name nameStringToName = ResProfileDao_Impl.this.__converters.stringToName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (!cursorQuery.isNull(columnIndexOrThrow3) || !cursorQuery.isNull(columnIndexOrThrow4) || !cursorQuery.isNull(columnIndexOrThrow5)) {
                            Media mediaStringToMedia = ResProfileDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                            String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                            if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                                string = cursorQuery.getString(columnIndexOrThrow5);
                            }
                            avatarEntity = new AvatarEntity(mediaStringToMedia, string3, ResProfileDao_Impl.this.__converters.stringToAvatarMedia(string));
                        }
                        resProfileEntity = new ResProfileEntity(string2, nameStringToName, avatarEntity);
                    }
                    return resProfileEntity;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Flow<List<ResProfileEntity>> getAllResProfileEntities() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM res_profile", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"res_profile"}, new Callable<List<ResProfileEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.8
            @Override // java.util.concurrent.Callable
            public List<ResProfileEntity> call() throws Exception {
                AvatarEntity avatarEntity;
                Cursor cursorQuery = DBUtil.query(ResProfileDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppMeasurementSdk.ConditionalUserProperty.NAME);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "character_large");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.MEDIA);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        Name nameStringToName = ResProfileDao_Impl.this.__converters.stringToName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5)) {
                            avatarEntity = null;
                        } else {
                            avatarEntity = new AvatarEntity(ResProfileDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3)), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), ResProfileDao_Impl.this.__converters.stringToAvatarMedia(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                        }
                        arrayList.add(new ResProfileEntity(string, nameStringToName, avatarEntity));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao
    public Flow<List<ResProfileEntity>> getResProfileEntitiesByIds(final List<String> ids) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM res_profile WHERE id IN (");
        int size = ids.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = ids.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, it.next());
            i++;
        }
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"res_profile"}, new Callable<List<ResProfileEntity>>() { // from class: com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl.9
            @Override // java.util.concurrent.Callable
            public List<ResProfileEntity> call() throws Exception {
                AvatarEntity avatarEntity;
                Cursor cursorQuery = DBUtil.query(ResProfileDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConstants.EVENT_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppMeasurementSdk.ConditionalUserProperty.NAME);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "character_large");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OnBoardMetricsAnalyticsConstants.MEDIA);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        Name nameStringToName = ResProfileDao_Impl.this.__converters.stringToName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (cursorQuery.isNull(columnIndexOrThrow3) && cursorQuery.isNull(columnIndexOrThrow4) && cursorQuery.isNull(columnIndexOrThrow5)) {
                            avatarEntity = null;
                        } else {
                            avatarEntity = new AvatarEntity(ResProfileDao_Impl.this.__converters.stringToMedia(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3)), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), ResProfileDao_Impl.this.__converters.stringToAvatarMedia(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5)));
                        }
                        arrayList.add(new ResProfileEntity(string, nameStringToName, avatarEntity));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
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
