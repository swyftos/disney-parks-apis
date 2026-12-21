package com.disney.cruise.disneycruise.db.dao;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.entities.MusterDrillFlow;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusterDrillFlowDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J\b\u0010\u0007\u001a\u00020\u0003H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/db/dao/MusterDrillFlowDao;", "", "insertMusterDrillContent", "", "musterDrillContent", "Lcom/disney/cruise/disneycruise/db/entities/MusterDrillFlow;", "getMusterDrillFlowContent", "deleteMusterDrillFlowContent", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MusterDrillFlowDao {
    void deleteMusterDrillFlowContent();

    MusterDrillFlow getMusterDrillFlowContent();

    void insertMusterDrillContent(MusterDrillFlow musterDrillContent);
}
