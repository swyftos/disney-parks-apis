package com.go.disney.disneycruise.util;

import android.content.Context;
import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtilsImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

/* JADX INFO: compiled from: DbCipherUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010\u0018J\u001f\u0010,\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b+\u0010\u0018J\u001d\u0010.\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0019¢\u0006\u0004\b.\u0010(R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00190/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/util/DbCipherUtils;", "", "<init>", "()V", "Ljava/io/File;", "databaseFile", "newFile", "", "replaceDatabaseWithEncryptedFile", "(Ljava/io/File;Ljava/io/File;)V", "Landroid/content/Context;", "context", "Ljava/lang/Exception;", "Lkotlin/Exception;", AnalyticsConstants.WEB_FLOW_ERROR, "handleEncryptFailure", "(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Ljava/lang/Exception;)V", "Lnet/zetetic/database/sqlcipher/SQLiteDatabase;", "db", "tablesToMigrate", "(Lnet/zetetic/database/sqlcipher/SQLiteDatabase;)V", "dbFile", "", "tryOpenWithStoredPassword", "(Ljava/io/File;Landroid/content/Context;)Z", "", "password", "tryOpenDatabase", "(Ljava/io/File;Ljava/lang/String;)Z", "Lcom/go/disney/disneycruise/util/EncryptionState;", "encryptionState", "Lcom/go/disney/disneycruise/util/EncryptionType;", "encryptionType", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;", "getCipherSupportFactory", "(Ljava/lang/String;Lcom/go/disney/disneycruise/util/EncryptionState;Lcom/go/disney/disneycruise/util/EncryptionType;Landroid/content/Context;)Landroidx/sqlite/db/SupportSQLiteOpenHelper$Factory;", "encrypt", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)V", "databaseName", "deleteDatabaseIfExists", "(Landroid/content/Context;Ljava/lang/String;)V", "isAlreadyEncrypted$dcl_commons_release", "isAlreadyEncrypted", "isValidDatabase$dcl_commons_release", "isValidDatabase", "dbName", "fixCorruptDB", "", "TABLES_EXCLUDE", "[Ljava/lang/String;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nDbCipherUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DbCipherUtils.kt\ncom/go/disney/disneycruise/util/DbCipherUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1863#2,2:229\n*S KotlinDebug\n*F\n+ 1 DbCipherUtils.kt\ncom/go/disney/disneycruise/util/DbCipherUtils\n*L\n133#1:229,2\n*E\n"})
public final class DbCipherUtils {
    public static final DbCipherUtils INSTANCE = new DbCipherUtils();
    private static final String[] TABLES_EXCLUDE = {"table", "sqlite_%", "room_%", "android_%"};
    public static final int $stable = 8;

    private DbCipherUtils() {
    }

    public final SupportSQLiteOpenHelper.Factory getCipherSupportFactory(String password, EncryptionState encryptionState, EncryptionType encryptionType, Context context) {
        Intrinsics.checkNotNullParameter(encryptionState, "encryptionState");
        Intrinsics.checkNotNullParameter(encryptionType, "encryptionType");
        Intrinsics.checkNotNullParameter(context, "context");
        if (password == null) {
            try {
                password = new CryptoSecurityUtilsImpl().getPassword(context);
            } catch (Exception e) {
                DLog.e("Error creating SupportOpenHelperFactory: " + e.getMessage(), new Object[0]);
                return null;
            }
        }
        byte[] bytes = password.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new SupportOpenHelperFactory(bytes);
    }

    public final void encrypt(Context context, File databaseFile, String password) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        SqlCipherLibrary.INSTANCE.ensureLoaded();
        File fileCreateTempFile = File.createTempFile("sqlcipherutils", "tmp", context.getCacheDir());
        if (databaseFile.exists()) {
            try {
                SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databaseFile.getAbsolutePath(), "", (SQLiteDatabase.CursorFactory) null, 0, (DatabaseErrorHandler) null, (SQLiteDatabaseHook) null);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("ATTACH DATABASE '%s' AS encrypted KEY '%s';", Arrays.copyOf(new Object[]{fileCreateTempFile.getAbsolutePath(), password}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sQLiteDatabaseOpenDatabase.rawExecSQL(str, new Object[0]);
                Intrinsics.checkNotNull(sQLiteDatabaseOpenDatabase);
                tablesToMigrate(sQLiteDatabaseOpenDatabase);
                sQLiteDatabaseOpenDatabase.rawExecSQL("SELECT sqlcipher_export('encrypted')", new Object[0]);
                sQLiteDatabaseOpenDatabase.rawExecSQL("DETACH DATABASE encrypted;", new Object[0]);
                sQLiteDatabaseOpenDatabase.close();
                Intrinsics.checkNotNull(fileCreateTempFile);
                replaceDatabaseWithEncryptedFile(databaseFile, fileCreateTempFile);
            } catch (Exception e) {
                Intrinsics.checkNotNull(fileCreateTempFile);
                handleEncryptFailure(context, databaseFile, fileCreateTempFile, e);
            }
        }
    }

    private final void replaceDatabaseWithEncryptedFile(File databaseFile, File newFile) {
        if (!databaseFile.delete()) {
            DLog.e("failed to delete original database: " + databaseFile.getAbsolutePath(), new Object[0]);
        }
        if (newFile.renameTo(databaseFile)) {
            return;
        }
        DLog.e("failed to rename temp file to database: " + databaseFile.getAbsolutePath(), new Object[0]);
    }

    private final void handleEncryptFailure(Context context, File databaseFile, File newFile, Exception error) {
        DLog.e("encrypt failed, deleting database: " + error.getMessage(), new Object[0]);
        if (isAlreadyEncrypted$dcl_commons_release(databaseFile, context)) {
            DLog.e("encrypt aborted delete; database is already encrypted", new Object[0]);
            return;
        }
        if (!newFile.delete()) {
            DLog.e("failed to delete temp file: " + newFile.getAbsolutePath(), new Object[0]);
        }
        if (databaseFile.delete()) {
            return;
        }
        DLog.e("failed to delete database file: " + databaseFile.getAbsolutePath(), new Object[0]);
    }

    private final void tablesToMigrate(SQLiteDatabase db) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = db.rawQuery("SELECT name FROM sqlite_master WHERE type =? and name NOT LIKE ? and name NOT LIKE ? and name NOT LIKE ?; ", TABLES_EXCLUDE);
                ArrayList arrayList = new ArrayList();
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        String string = cursorRawQuery.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        arrayList.add(string);
                    } while (cursorRawQuery.moveToNext());
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    db.execSQL("DROP TABLE IF EXISTS `" + ((String) it.next()) + '`');
                }
                cursorRawQuery.close();
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                DLog.e(message, new Object[0]);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final void deleteDatabaseIfExists(Context context, String databaseName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        File databasePath = context.getDatabasePath(databaseName);
        if (!databasePath.exists() || databasePath.delete()) {
            return;
        }
        DLog.e("failed to delete database: " + databaseName, new Object[0]);
    }

    public final boolean isAlreadyEncrypted$dcl_commons_release(File dbFile, Context context) {
        Intrinsics.checkNotNullParameter(dbFile, "dbFile");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            SqlCipherLibrary.INSTANCE.ensureLoaded();
            return tryOpenWithStoredPassword(dbFile, context) || tryOpenDatabase(dbFile, new CryptoSecurityUtilsImpl().getPassword(context));
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isValidDatabase$dcl_commons_release(File dbFile, Context context) {
        Intrinsics.checkNotNullParameter(dbFile, "dbFile");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            SqlCipherLibrary.INSTANCE.ensureLoaded();
            return tryOpenDatabase(dbFile, "") || tryOpenWithStoredPassword(dbFile, context) || tryOpenDatabase(dbFile, new CryptoSecurityUtilsImpl().getPassword(context));
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean tryOpenWithStoredPassword(File dbFile, Context context) {
        String str = "";
        try {
            String string = new CryptoSecurityUtilsImpl().getEncryptedSharedPreferences(context, "DATABASE_ENCRYPT_PREFERENCES").getString("PASSWORD_ENCRYPTED", "");
            if (string != null) {
                str = string;
            }
            if (str.length() <= 0) {
                return false;
            }
            boolean zTryOpenDatabase = tryOpenDatabase(dbFile, str);
            if (!zTryOpenDatabase) {
                return zTryOpenDatabase;
            }
            DLog.d("Database validated with stored password", new Object[0]);
            return zTryOpenDatabase;
        } catch (Exception e) {
            DLog.d("tryOpenWithStoredPassword failed: " + e.getMessage(), new Object[0]);
            return false;
        }
    }

    private final boolean tryOpenDatabase(File dbFile, String password) {
        try {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(dbFile.getAbsolutePath(), password, (SQLiteDatabase.CursorFactory) null, 1, (DatabaseErrorHandler) null, (SQLiteDatabaseHook) null);
            int version = sQLiteDatabaseOpenDatabase.getVersion();
            sQLiteDatabaseOpenDatabase.close();
            return version >= 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void fixCorruptDB(Context context, String dbName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        File databasePath = context.getDatabasePath(dbName);
        if (databasePath.exists()) {
            Intrinsics.checkNotNull(databasePath);
            if (isValidDatabase$dcl_commons_release(databasePath, context)) {
                return;
            }
            DLog.d("Corrupted or incompatible database detected, deleting: " + new Regex("[^a-zA-Z0-9._-]").replace(dbName, "-") + ". This can happen after an app update that changes the SQLCipher library version.", new Object[0]);
            context.deleteDatabase(dbName);
        }
    }
}
