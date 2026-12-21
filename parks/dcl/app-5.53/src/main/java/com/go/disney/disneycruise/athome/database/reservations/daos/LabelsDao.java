package com.go.disney.disneycruise.athome.database.reservations.daos;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.entities.ReservationListLabelsEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: LabelsDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bH'J\u000e\u0010\t\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/daos/LabelsDao;", "", "addLabelsEntities", "", "labels", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationListLabelsEntity;", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationListLabelsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLabelsEntities", "Lkotlinx/coroutines/flow/Flow;", "deleteLabels", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface LabelsDao {
    Object addLabelsEntities(ReservationListLabelsEntity reservationListLabelsEntity, Continuation<? super Unit> continuation);

    Object deleteLabels(Continuation<? super Unit> continuation);

    Flow<ReservationListLabelsEntity> getAllLabelsEntities();
}
