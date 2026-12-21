package com.go.disney.disneycruise.util.encrypt;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.EncryptionState;
import com.go.disney.disneycruise.util.EncryptionType;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardFolioEncryptableDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/util/encrypt/OnBoardFolioEncryptableDatabase;", "Lcom/go/disney/disneycruise/util/encrypt/EncryptableDatabase;", "Landroid/content/Context;", "context", "", "databaseName", "Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactory;", "database", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactory;)V", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "Lcom/go/disney/disneycruise/util/EncryptionState;", "getEncryptionState", "()Lcom/go/disney/disneycruise/util/EncryptionState;", "Lcom/go/disney/disneycruise/util/EncryptionType;", "getEncryptionType", "()Lcom/go/disney/disneycruise/util/EncryptionType;", "Ljava/lang/String;", "Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactory;", "getDatabase", "()Lcom/go/disney/disneycruise/util/encrypt/DatabaseAccessFactory;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardFolioEncryptableDatabase extends EncryptableDatabase {
    private final DatabaseAccessFactory database;
    private final String databaseName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnBoardFolioEncryptableDatabase(Context context, String str, DatabaseAccessFactory databaseAccessFactory) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "databaseName");
        Intrinsics.checkNotNullParameter(databaseAccessFactory, "database");
        this.databaseName = str;
        this.database = databaseAccessFactory;
    }

    @Override // com.go.disney.disneycruise.util.encrypt.EncryptableDatabase
    public File getFile() {
        File databasePath = getContext().getDatabasePath(this.databaseName);
        Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
        return databasePath;
    }

    @Override // com.go.disney.disneycruise.util.encrypt.EncryptableDatabase
    public EncryptionState getEncryptionState() {
        return this.database.getEncryptionState(getContext(), getFile());
    }

    @Override // com.go.disney.disneycruise.util.encrypt.EncryptableDatabase
    public EncryptionType getEncryptionType() {
        return this.database.getEncryptionType(getContext(), getFile(), getPassword());
    }
}
