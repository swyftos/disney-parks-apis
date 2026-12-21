package com.disney.cruise.disneycruise.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.dao.VoyageDayDao;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoyageDayDataProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0002H\u0094@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/VoyageDayDataProvider;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "Lcom/disney/cruise/disneycruise/model/VoyageDay;", "<init>", "()V", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class VoyageDayDataProvider extends DatabaseHandler<VoyageDay> {
    public VoyageDayDataProvider() {
        super(false, null, 3, null);
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super VoyageDay> continuation) throws Exception {
        VoyageDayDao voyageDayDao = DCLDatabaseManager.getInstance().getFrontDB().voyageDayDao();
        String localDate = DateUtils.formatLocalDate(OnBoardDateUtils.getCurrentDate());
        Intrinsics.checkNotNullExpressionValue(localDate, "formatLocalDate(...)");
        return voyageDayDao.getByDate(localDate, continuation);
    }
}
