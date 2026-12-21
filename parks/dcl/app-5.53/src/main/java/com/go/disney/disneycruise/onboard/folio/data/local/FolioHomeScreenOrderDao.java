package com.go.disney.disneycruise.onboard.folio.data.local;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.HomeScreenOrder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FolioHomeScreenOrderDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0002\u0010\tJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\fH'J\b\u0010\r\u001a\u00020\u0005H'J\"\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H§@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioHomeScreenOrderDao;", "", "<init>", "()V", "setOrders", "", "orders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/HomeScreenOrder;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertOrders", "getRecentOrdersForHomeScreen", "Lkotlinx/coroutines/flow/Flow;", "deleteOrders", "updateOrder", "orderId", "", "gratuityEligible", "", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class FolioHomeScreenOrderDao {
    public abstract void deleteOrders();

    public abstract Flow<List<HomeScreenOrder>> getRecentOrdersForHomeScreen();

    public abstract Object insertOrders(List<HomeScreenOrder> list, Continuation<? super Unit> continuation);

    public Object setOrders(List<HomeScreenOrder> list, Continuation<? super Unit> continuation) {
        return setOrders$suspendImpl(this, list, continuation);
    }

    public abstract Object updateOrder(String str, Boolean bool, Continuation<? super Unit> continuation);

    static /* synthetic */ Object setOrders$suspendImpl(FolioHomeScreenOrderDao folioHomeScreenOrderDao, List<HomeScreenOrder> list, Continuation<? super Unit> continuation) {
        Object objInsertOrders;
        folioHomeScreenOrderDao.deleteOrders();
        return (list == null || (objInsertOrders = folioHomeScreenOrderDao.insertOrders(list, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertOrders;
    }
}
