package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.disney.cruise.disneycruise.model.VoyageDayPort;
import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VoyageDayDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/db/dao/VoyageDayDao;", "Lcom/go/disney/disneycruise/db/dao/BaseDao;", "Lcom/go/disney/disneycruise/onboard/data/content/model/VoyageCalendarDay;", "", "date", "Lcom/disney/cruise/disneycruise/model/VoyageDay;", "getByDate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LiveData;", "Lcom/disney/cruise/disneycruise/model/VoyageDayPort;", "getLiveDataVoyageByDate", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "getVoyageByDate", "(Ljava/lang/String;)Lcom/disney/cruise/disneycruise/model/VoyageDayPort;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface VoyageDayDao extends BaseDao<VoyageCalendarDay> {
    Object getByDate(String str, Continuation<? super VoyageDay> continuation);

    LiveData<VoyageDayPort> getLiveDataVoyageByDate(String date);

    VoyageDayPort getVoyageByDate(String date);
}
