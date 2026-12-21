package com.disney.cruise.disneycruise.db.dao;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.MusterDrill;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusterDrillContentDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/db/dao/MusterDrillContentDao;", "", "insertMusterDrillContent", "", "musterDrillContent", "Lcom/disney/cruise/disneycruise/db/entities/MusterDrill;", "(Lcom/disney/cruise/disneycruise/db/entities/MusterDrill;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMusterDrillContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMusterDrillContent", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MusterDrillContentDao {
    Object deleteMusterDrillContent(Continuation<? super Unit> continuation);

    Object getMusterDrillContent(Continuation<? super MusterDrill> continuation);

    Object insertMusterDrillContent(MusterDrill musterDrill, Continuation<? super Unit> continuation);
}
