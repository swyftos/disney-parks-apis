package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.db.entities.RefreshData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillRefreshDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDrillRefreshDataProvider;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "Lcom/disney/cruise/disneycruise/db/entities/RefreshData;", "<init>", "()V", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterDrillRefreshDataProvider extends DatabaseHandler<RefreshData> {
    private MusterDatabase dbRoom;

    public MusterDrillRefreshDataProvider() {
        super(false, null, 3, null);
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super RefreshData> continuation) {
        MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
        Context applicationContext = DclApplication.getInstance().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        MusterDatabase companion2 = companion.getInstance(applicationContext);
        this.dbRoom = companion2;
        if (companion2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            companion2 = null;
        }
        return companion2.musterDrillRefreshDataDao().getRefreshData(continuation);
    }
}
