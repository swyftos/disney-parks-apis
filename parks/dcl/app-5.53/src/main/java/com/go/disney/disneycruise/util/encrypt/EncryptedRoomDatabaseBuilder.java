package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.DbCipherUtils;
import com.go.disney.disneycruise.util.EncryptionState;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: EncryptedRoomDatabaseBuilder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0004\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0012JQ\u0010\u0004\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0014J?\u0010\u0015\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u0018JO\u0010\u0019\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u0002H\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedRoomDatabaseBuilder;", "", "<init>", "()V", "build", "T", "Landroidx/room/RoomDatabase;", "context", "Landroid/content/Context;", "databaseName", "", "encryptedDatabase", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "databaseClass", "Ljava/lang/Class;", "encryptIfPlaintext", "", "logLabel", "(Landroid/content/Context;Ljava/lang/String;Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;Ljava/lang/Class;ZLjava/lang/String;)Landroidx/room/RoomDatabase;", "Lkotlin/reflect/KClass;", "(Landroid/content/Context;Ljava/lang/String;Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;Lkotlin/reflect/KClass;ZLjava/lang/String;)Landroidx/room/RoomDatabase;", "buildRoomDatabase", "factory", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;)Landroidx/room/RoomDatabase;", "openOrRecreate", "database", "(Landroid/content/Context;Ljava/lang/String;Landroidx/room/RoomDatabase;Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;Ljava/lang/String;)Landroidx/room/RoomDatabase;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class EncryptedRoomDatabaseBuilder {
    public static final EncryptedRoomDatabaseBuilder INSTANCE = new EncryptedRoomDatabaseBuilder();

    private EncryptedRoomDatabaseBuilder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <T extends RoomDatabase> T build(Context context, String databaseName, EncryptedDatabase encryptedDatabase, Class<T> databaseClass, boolean encryptIfPlaintext, String logLabel) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        Intrinsics.checkNotNullParameter(encryptedDatabase, "encryptedDatabase");
        Intrinsics.checkNotNullParameter(databaseClass, "databaseClass");
        Intrinsics.checkNotNullParameter(logLabel, "logLabel");
        DbCipherUtils dbCipherUtils = DbCipherUtils.INSTANCE;
        dbCipherUtils.fixCorruptDB(context, databaseName);
        EncryptableDatabase databaseEncrypted = EncryptedDatabaseFactory.INSTANCE.getDatabaseEncrypted(encryptedDatabase, context, databaseName);
        if (encryptIfPlaintext && databaseEncrypted.getEncryptionState() == EncryptionState.UNENCRYPTED) {
            dbCipherUtils.encrypt(context, databaseEncrypted.getFile(), databaseEncrypted.getPassword());
        }
        SupportSQLiteOpenHelper.Factory cipherSupportFactory = dbCipherUtils.getCipherSupportFactory(databaseEncrypted.getPassword(), databaseEncrypted.getEncryptionState(), databaseEncrypted.getEncryptionType(), context);
        if (cipherSupportFactory == null) {
            dbCipherUtils.deleteDatabaseIfExists(context, databaseName);
        }
        EncryptedRoomDatabaseBuilder encryptedRoomDatabaseBuilder = INSTANCE;
        return (T) encryptedRoomDatabaseBuilder.openOrRecreate(context, databaseName, encryptedRoomDatabaseBuilder.buildRoomDatabase(context, databaseName, databaseClass, cipherSupportFactory), databaseClass, cipherSupportFactory, logLabel);
    }

    public static /* synthetic */ RoomDatabase build$default(Context context, String str, EncryptedDatabase encryptedDatabase, KClass kClass, boolean z, String str2, int i, Object obj) {
        if ((i & 16) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            str2 = JvmClassMappingKt.getJavaClass(kClass).getSimpleName();
        }
        return build(context, str, encryptedDatabase, kClass, z2, str2);
    }

    @JvmStatic
    public static final <T extends RoomDatabase> T build(Context context, String databaseName, EncryptedDatabase encryptedDatabase, KClass<T> databaseClass, boolean encryptIfPlaintext, String logLabel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        Intrinsics.checkNotNullParameter(encryptedDatabase, "encryptedDatabase");
        Intrinsics.checkNotNullParameter(databaseClass, "databaseClass");
        Intrinsics.checkNotNullParameter(logLabel, "logLabel");
        return (T) build(context, databaseName, encryptedDatabase, JvmClassMappingKt.getJavaClass(databaseClass), encryptIfPlaintext, logLabel);
    }

    private final <T extends RoomDatabase> T buildRoomDatabase(Context context, String databaseName, Class<T> databaseClass, SupportSQLiteOpenHelper.Factory factory) {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context, databaseClass, databaseName);
        if (factory != null) {
            builderDatabaseBuilder.openHelperFactory(factory);
        }
        return (T) builderDatabaseBuilder.fallbackToDestructiveMigration().build();
    }

    private final <T extends RoomDatabase> T openOrRecreate(Context context, String databaseName, T database, Class<T> databaseClass, SupportSQLiteOpenHelper.Factory factory, String logLabel) {
        try {
            database.getOpenHelper().getWritableDatabase();
            return database;
        } catch (Exception e) {
            DLog.w(e, logLabel + " incompatible after upgrade, recreating", new Object[0]);
            try {
                database.close();
            } catch (Exception unused) {
            }
            DbCipherUtils.INSTANCE.deleteDatabaseIfExists(context, databaseName);
            return (T) buildRoomDatabase(context, databaseName, databaseClass, factory);
        }
    }
}
