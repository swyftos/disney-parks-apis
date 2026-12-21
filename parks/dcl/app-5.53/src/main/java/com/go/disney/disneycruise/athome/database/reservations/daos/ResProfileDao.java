package com.go.disney.disneycruise.athome.database.reservations.daos;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.entities.ResProfileEntity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ResProfileDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\tH'J\"\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H'J\u000e\u0010\u000f\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResProfileDao;", "", "addResProfileEntities", "", "resProfileEntities", "", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResProfileEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResProfileEntity", "Lkotlinx/coroutines/flow/Flow;", AnalyticsConstants.EVENT_ID, "", "getAllResProfileEntities", "getResProfileEntitiesByIds", "ids", "deleteAllResProfileEntities", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteResProfileEntity", "resProfileEntity", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/ResProfileEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ResProfileDao {
    Object addResProfileEntities(List<ResProfileEntity> list, Continuation<? super Unit> continuation);

    Object deleteAllResProfileEntities(Continuation<? super Unit> continuation);

    Object deleteResProfileEntity(ResProfileEntity resProfileEntity, Continuation<? super Unit> continuation);

    Flow<List<ResProfileEntity>> getAllResProfileEntities();

    Flow<List<ResProfileEntity>> getResProfileEntitiesByIds(List<String> ids);

    Flow<ResProfileEntity> getResProfileEntity(String id);
}
