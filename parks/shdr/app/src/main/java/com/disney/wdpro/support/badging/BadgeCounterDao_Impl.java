package com.disney.wdpro.support.badging;

import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class BadgeCounterDao_Impl implements BadgeCounterDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter __insertAdapterOfBadgeCounterEntity = new EntityInsertAdapter() { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.room.EntityInsertAdapter
        public void bind(SQLiteStatement sQLiteStatement, BadgeCounterEntity badgeCounterEntity) {
            if (badgeCounterEntity.getSubscriber() == null) {
                sQLiteStatement.bindNull(1);
            } else {
                sQLiteStatement.bindText(1, badgeCounterEntity.getSubscriber());
            }
            sQLiteStatement.bindLong(2, badgeCounterEntity.getMessages());
        }

        @Override // androidx.room.EntityInsertAdapter
        protected String createQuery() {
            return "INSERT OR REPLACE INTO `badge_counter` (`subscriber`,`messages`) VALUES (?,?)";
        }
    };

    /* JADX INFO: renamed from: $r8$lambda$VKmOSbwraZ92GEIyBgJVXZ-REag, reason: not valid java name */
    public static /* synthetic */ BadgeCounterEntity m2752$r8$lambda$VKmOSbwraZ92GEIyBgJVXZREag(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM badge_counter WHERE subscriber = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "subscriber");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "messages");
            BadgeCounterEntity badgeCounterEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                badgeCounterEntity = new BadgeCounterEntity(text, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
            }
            sQLiteStatementPrepare.close();
            return badgeCounterEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ BadgeCounterEntity $r8$lambda$_zJhrjewXLaX9wTw48r3_Xp7mhI(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM badge_counter WHERE subscriber = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.bindNull(1);
            } else {
                sQLiteStatementPrepare.bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "subscriber");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "messages");
            BadgeCounterEntity badgeCounterEntity = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                badgeCounterEntity = new BadgeCounterEntity(text, (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
            }
            sQLiteStatementPrepare.close();
            return badgeCounterEntity;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Object $r8$lambda$lXWsl2FaPo7ys9hnmbqHPfjr9Mw(BadgeCounterDao_Impl badgeCounterDao_Impl, BadgeCounterEntity badgeCounterEntity, SQLiteConnection sQLiteConnection) throws Exception {
        badgeCounterDao_Impl.__insertAdapterOfBadgeCounterEntity.insert(sQLiteConnection, badgeCounterEntity);
        return null;
    }

    public BadgeCounterDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public BadgeCounterEntity getBadgeCounter(final String str) {
        return (BadgeCounterEntity) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BadgeCounterDao_Impl.m2752$r8$lambda$VKmOSbwraZ92GEIyBgJVXZREag(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public LiveData getBadgeCounterById(final String str) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"badge_counter"}, false, new Function1() { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BadgeCounterDao_Impl.$r8$lambda$_zJhrjewXLaX9wTw48r3_Xp7mhI(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.disney.wdpro.support.badging.BadgeCounterDao
    public void insertBadgeCounter(final BadgeCounterEntity badgeCounterEntity) {
        badgeCounterEntity.getClass();
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.disney.wdpro.support.badging.BadgeCounterDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BadgeCounterDao_Impl.$r8$lambda$lXWsl2FaPo7ys9hnmbqHPfjr9Mw(this.f$0, badgeCounterEntity, (SQLiteConnection) obj);
            }
        });
    }
}
