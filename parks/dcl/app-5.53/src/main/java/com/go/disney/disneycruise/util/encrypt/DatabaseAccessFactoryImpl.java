package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.EncryptionState;
import com.go.disney.disneycruise.util.EncryptionType;
import com.go.disney.disneycruise.util.SqlCipherLibrary;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;

/* JADX INFO: compiled from: DatabaseAccessFactoryImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactoryImpl;", "Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactory;", "<init>", "()V", "getEncryptionType", "Lcom/go/disney/disneycruise/util/EncryptionType;", "context", "Landroid/content/Context;", "fileDB", "Ljava/io/File;", "password", "", "getEncryptionState", "Lcom/go/disney/disneycruise/util/EncryptionState;", "databaseFile", "getOpenDatabase", "Lnet/zetetic/database/sqlcipher/SQLiteDatabase;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DatabaseAccessFactoryImpl implements DatabaseAccessFactory {
    @Override // com.go.disney.disneycruise.util.encrypt.DatabaseAccessFactory
    public EncryptionType getEncryptionType(Context context, File fileDB, String password) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileDB, "fileDB");
        SqlCipherLibrary.INSTANCE.ensureLoaded();
        if (fileDB.exists()) {
            SQLiteDatabase openDatabase = null;
            try {
                openDatabase = getOpenDatabase(fileDB, password);
                return EncryptionType.ENCRYPTED_WITH_PASS;
            } catch (Exception unused) {
                return EncryptionType.ENCRYPTED_NO_PASS;
            } finally {
                if (openDatabase != null) {
                    openDatabase.close();
                }
            }
        }
        return EncryptionType.DOES_NOT_EXIST;
    }

    @Override // com.go.disney.disneycruise.util.encrypt.DatabaseAccessFactory
    public EncryptionState getEncryptionState(Context context, File databaseFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        SqlCipherLibrary.INSTANCE.ensureLoaded();
        if (databaseFile.exists()) {
            SQLiteDatabase openDatabase = null;
            try {
                try {
                    openDatabase = getOpenDatabase(databaseFile, "");
                    openDatabase.getVersion();
                    EncryptionState encryptionState = EncryptionState.UNENCRYPTED;
                    openDatabase.close();
                    return encryptionState;
                } catch (Exception unused) {
                    EncryptionState encryptionState2 = EncryptionState.ENCRYPTED;
                    if (openDatabase != null) {
                        openDatabase.close();
                    }
                    return encryptionState2;
                }
            } catch (Throwable th) {
                if (openDatabase != null) {
                    openDatabase.close();
                }
                throw th;
            }
        }
        return EncryptionState.DOES_NOT_EXIST;
    }

    private final SQLiteDatabase getOpenDatabase(File databaseFile, String password) {
        String absolutePath = databaseFile.getAbsolutePath();
        if (password == null) {
            password = "";
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(absolutePath, password, (SQLiteDatabase.CursorFactory) null, 1, (DatabaseErrorHandler) null, (SQLiteDatabaseHook) null);
        Intrinsics.checkNotNullExpressionValue(sQLiteDatabaseOpenDatabase, "openDatabase(...)");
        return sQLiteDatabaseOpenDatabase;
    }
}
