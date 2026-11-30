package el;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlfulfillment.data.model.MyExpOrderItem;
import com.disney.hkdlfulfillment.data.model.RedemptionOrder;
import java.util.Date;
import java.util.List;
import kl.d;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;)I", C4Constants.LogDomain.DEFAULT, "e", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;)Ljava/lang/String;", "a", "d", "Ljava/util/Date;", "f", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;)Ljava/util/Date;", "c", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {
    public static final String a(MyExpItem myExpItem) {
        RedemptionOrder redemptionOrder;
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        List<RedemptionOrder> redemptionOrders = myExpItem.getRedemptionOrders();
        if (redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null) {
            return null;
        }
        return redemptionOrder.getPickUpCounterCode();
    }

    public static final int b(MyExpItem myExpItem) {
        RedemptionOrder redemptionOrder;
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        List<RedemptionOrder> redemptionOrders = myExpItem.getRedemptionOrders();
        if (redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null) {
            return 10;
        }
        return redemptionOrder.getRedemptionStatus();
    }

    public static final String c(MyExpItem myExpItem) {
        List<String> fulfillmentLocations;
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        MyExpOrderItem myExpOrderItem = (MyExpOrderItem) CollectionsKt.firstOrNull(myExpItem.getMyExpOrderItems());
        if (myExpOrderItem == null || (fulfillmentLocations = myExpOrderItem.getFulfillmentLocations()) == null) {
            return null;
        }
        return (String) CollectionsKt.firstOrNull(fulfillmentLocations);
    }

    public static final String d(MyExpItem myExpItem) {
        RedemptionOrder redemptionOrder;
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        List<RedemptionOrder> redemptionOrders = myExpItem.getRedemptionOrders();
        if (redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null) {
            return null;
        }
        return redemptionOrder.getPickUpNumber();
    }

    public static final String e(MyExpItem myExpItem) {
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        MyExpOrderItem myExpOrderItem = (MyExpOrderItem) CollectionsKt.firstOrNull(myExpItem.getMyExpOrderItems());
        if (myExpOrderItem != null) {
            return myExpOrderItem.getThumbnailUrl();
        }
        return null;
    }

    public static final Date f(MyExpItem myExpItem) {
        RedemptionOrder redemptionOrder;
        String validTillDatetime;
        Intrinsics.checkNotNullParameter(myExpItem, "<this>");
        List<RedemptionOrder> redemptionOrders = myExpItem.getRedemptionOrders();
        if (redemptionOrders == null || (redemptionOrder = (RedemptionOrder) CollectionsKt.firstOrNull(redemptionOrders)) == null || (validTillDatetime = redemptionOrder.getValidTillDatetime()) == null) {
            return null;
        }
        return d.b(validTillDatetime, null, 1, null);
    }
}
