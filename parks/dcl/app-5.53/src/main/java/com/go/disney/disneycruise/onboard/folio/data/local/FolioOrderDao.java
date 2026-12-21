package com.go.disney.disneycruise.onboard.folio.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FolioOrderDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0002\u0010\tJ\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011H'J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00132\u0006\u0010\r\u001a\u00020\u000eH'J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0015\u001a\u00020\u0016H'J\b\u0010\u0017\u001a\u00020\u0005H'J\b\u0010\u0018\u001a\u00020\u0005H'J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH'J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013H'J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\bH§@¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioOrderDao;", "", "<init>", "()V", "setOrdersFromHome", "", "orders", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setOrders", "insertOrders", "getOrders", "personId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentOrders", "Landroidx/lifecycle/LiveData;", "getRecentOrdersForHomeScreen", "Lkotlinx/coroutines/flow/Flow;", "getSelectedOrder", "orderId", "", "deleteOrders", "deleteLoggedInGuestOrders", "getRecentOrdersCount", "", "updateOrder", "order", "(Lcom/go/disney/disneycruise/onboard/model/folio/Order;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class FolioOrderDao {
    public abstract void deleteLoggedInGuestOrders();

    public abstract void deleteLoggedInGuestOrders(long personId);

    public abstract void deleteOrders();

    public abstract Object getOrders(long j, Continuation<? super List<Order>> continuation);

    public abstract LiveData<List<Order>> getRecentOrders();

    public abstract Flow<Integer> getRecentOrdersCount();

    public abstract Flow<List<Order>> getRecentOrdersForHomeScreen(long personId);

    public abstract LiveData<Order> getSelectedOrder(String orderId);

    public abstract Object insertOrders(List<Order> list, Continuation<? super Unit> continuation);

    public Object setOrders(List<Order> list, Continuation<? super Unit> continuation) {
        return setOrders$suspendImpl(this, list, continuation);
    }

    public Object setOrdersFromHome(List<Order> list, Continuation<? super Unit> continuation) {
        return setOrdersFromHome$suspendImpl(this, list, continuation);
    }

    public abstract Object updateOrder(Order order, Continuation<? super Unit> continuation);

    static /* synthetic */ Object setOrdersFromHome$suspendImpl(FolioOrderDao folioOrderDao, List<Order> list, Continuation<? super Unit> continuation) {
        Object objInsertOrders;
        folioOrderDao.deleteLoggedInGuestOrders();
        return (list == null || (objInsertOrders = folioOrderDao.insertOrders(list, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertOrders;
    }

    static /* synthetic */ Object setOrders$suspendImpl(FolioOrderDao folioOrderDao, List<Order> list, Continuation<? super Unit> continuation) {
        Object objInsertOrders;
        folioOrderDao.deleteOrders();
        return (list == null || (objInsertOrders = folioOrderDao.insertOrders(list, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertOrders;
    }
}
