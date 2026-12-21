package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptedDatabaseFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabaseFactory;", "", "<init>", "()V", "getDatabaseEncrypted", "Lcom/go/disney/disneycruise/util/encrypt/EncryptableDatabase;", "encryptedDatabase", "Lcom/go/disney/disneycruise/util/encrypt/EncryptedDatabase;", "context", "Landroid/content/Context;", "databaseName", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class EncryptedDatabaseFactory {
    public static final EncryptedDatabaseFactory INSTANCE = new EncryptedDatabaseFactory();

    private EncryptedDatabaseFactory() {
    }

    public final EncryptableDatabase getDatabaseEncrypted(EncryptedDatabase encryptedDatabase, Context context, String databaseName) {
        Intrinsics.checkNotNullParameter(encryptedDatabase, "encryptedDatabase");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        if (encryptedDatabase instanceof EncryptedDatabase.ChatDatabase) {
            return new ChatEncryptableDatabase(context, databaseName, new DatabaseAccessFactoryImpl());
        }
        if (encryptedDatabase instanceof EncryptedDatabase.OnBoardFolioDatabase) {
            return new OnBoardFolioEncryptableDatabase(context, databaseName, new DatabaseAccessFactoryImpl());
        }
        if (encryptedDatabase instanceof EncryptedDatabase.MoreScreenDatabase) {
            return new MoreScreenEncryptableDatabase(context, databaseName, new DatabaseAccessFactoryImpl());
        }
        if (encryptedDatabase instanceof EncryptedDatabase.ReservationsDatabase) {
            return new ReservationsEncryptableDatabase(context, databaseName, new DatabaseAccessFactoryImpl());
        }
        throw new NoWhenBranchMatchedException();
    }
}
