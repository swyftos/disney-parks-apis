package jl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.hkdluilib.view.column.OrderItemRowDisplayModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Ljl/c;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "displayModel", "containerContentDescription", "<init>", "(Ljava/lang/String;Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "()Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "c", "getContainerContentDescription", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyOrderItemModel {
    public static final int d = OrderItemRowDisplayModel.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final OrderItemRowDisplayModel displayModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String containerContentDescription;

    public MyOrderItemModel(String str, OrderItemRowDisplayModel orderItemRowDisplayModel, String str2) {
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(orderItemRowDisplayModel, "displayModel");
        this.orderId = str;
        this.displayModel = orderItemRowDisplayModel;
        this.containerContentDescription = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OrderItemRowDisplayModel getDisplayModel() {
        return this.displayModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyOrderItemModel)) {
            return false;
        }
        MyOrderItemModel myOrderItemModel = (MyOrderItemModel) other;
        return Intrinsics.areEqual(this.orderId, myOrderItemModel.orderId) && Intrinsics.areEqual(this.displayModel, myOrderItemModel.displayModel) && Intrinsics.areEqual(this.containerContentDescription, myOrderItemModel.containerContentDescription);
    }

    public int hashCode() {
        int iHashCode = ((this.orderId.hashCode() * 31) + this.displayModel.hashCode()) * 31;
        String str = this.containerContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MyOrderItemModel(orderId=" + this.orderId + ", displayModel=" + this.displayModel + ", containerContentDescription=" + this.containerContentDescription + ")";
    }
}
