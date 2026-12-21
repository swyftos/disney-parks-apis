package com.go.disney.disneycruise.athome.database.reservations.daos;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.entities.ReservationItemEntity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ReservationItemDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f2\u0006\u0010\r\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH'J\b\u0010\u0012\u001a\u00020\u0003H'J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\fH'J\u000e\u0010\u0014\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/daos/ReservationItemDao;", "", "addReservationItemEntities", "", "reservationItemEntities", "", "Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addReservationItemEntity", "reservationItemEntity", "(Lcom/go/disney/disneycruise/athome/database/reservations/entities/ReservationItemEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReservationItemEntity", "Lkotlinx/coroutines/flow/Flow;", AnalyticsConstants.EVENT_ID, "", "getSelectedReservationItemEntity", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSelectedReservation", "setNoSelectedReservations", "getAllReservationItemEntities", "deleteAllReservationItemEntities", "deleteReservationItemEntity", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ReservationItemDao {
    Object addReservationItemEntities(List<ReservationItemEntity> list, Continuation<? super Unit> continuation);

    Object addReservationItemEntity(ReservationItemEntity reservationItemEntity, Continuation<? super Unit> continuation);

    Object deleteAllReservationItemEntities(Continuation<? super Unit> continuation);

    Object deleteReservationItemEntity(ReservationItemEntity reservationItemEntity, Continuation<? super Unit> continuation);

    Flow<List<ReservationItemEntity>> getAllReservationItemEntities();

    Flow<ReservationItemEntity> getReservationItemEntity(String id);

    Object getSelectedReservationItemEntity(Continuation<? super ReservationItemEntity> continuation);

    void setNoSelectedReservations();

    void setSelectedReservation(String id);
}
