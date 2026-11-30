package dl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.imagecard.ImageCardListDisplayModel;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dl.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b!\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010*\u001a\u0004\b\u001e\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b,\u0010\u0014R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/¨\u00060"}, d2 = {"Ldl/g;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "Ljava/util/Date;", "createdDatetime", C4Constants.LogDomain.DEFAULT, "price", C4Constants.LogDomain.DEFAULT, "itemCount", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "status", "Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;", "imageListDisplayModel", "salesChannel", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "<init>", "(Ljava/lang/String;Ljava/util/Date;DILcom/disney/hkdlfulfillment/data/model/OrderStatus;Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "c", "D", "f", "()D", "I", "e", "Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "g", "()Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;", "()Lcom/disney/hkdluilib/view/imagecard/ImageCardListDisplayModel;", "getSalesChannel", "h", "Ljava/util/List;", "()Ljava/util/List;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OrderList {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String orderId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date createdDatetime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final double price;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final int itemCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final OrderStatus status;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final ImageCardListDisplayModel imageListDisplayModel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String salesChannel;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final List<String> poiCode;

    public OrderList(String str, Date date, double d, int i, OrderStatus orderStatus, ImageCardListDisplayModel imageCardListDisplayModel, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(date, "createdDatetime");
        this.orderId = str;
        this.createdDatetime = date;
        this.price = d;
        this.itemCount = i;
        this.status = orderStatus;
        this.imageListDisplayModel = imageCardListDisplayModel;
        this.salesChannel = str2;
        this.poiCode = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getCreatedDatetime() {
        return this.createdDatetime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ImageCardListDisplayModel getImageListDisplayModel() {
        return this.imageListDisplayModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getItemCount() {
        return this.itemCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final List<String> e() {
        return this.poiCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderList)) {
            return false;
        }
        OrderList orderList = (OrderList) other;
        return Intrinsics.areEqual(this.orderId, orderList.orderId) && Intrinsics.areEqual(this.createdDatetime, orderList.createdDatetime) && Double.compare(this.price, orderList.price) == 0 && this.itemCount == orderList.itemCount && this.status == orderList.status && Intrinsics.areEqual(this.imageListDisplayModel, orderList.imageListDisplayModel) && Intrinsics.areEqual(this.salesChannel, orderList.salesChannel) && Intrinsics.areEqual(this.poiCode, orderList.poiCode);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.orderId.hashCode() * 31) + this.createdDatetime.hashCode()) * 31) + Double.hashCode(this.price)) * 31) + Integer.hashCode(this.itemCount)) * 31;
        OrderStatus orderStatus = this.status;
        int iHashCode2 = (iHashCode + (orderStatus == null ? 0 : orderStatus.hashCode())) * 31;
        ImageCardListDisplayModel imageCardListDisplayModel = this.imageListDisplayModel;
        int iHashCode3 = (iHashCode2 + (imageCardListDisplayModel == null ? 0 : imageCardListDisplayModel.hashCode())) * 31;
        String str = this.salesChannel;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.poiCode;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "OrderList(orderId=" + this.orderId + ", createdDatetime=" + this.createdDatetime + ", price=" + this.price + ", itemCount=" + this.itemCount + ", status=" + this.status + ", imageListDisplayModel=" + this.imageListDisplayModel + ", salesChannel=" + this.salesChannel + ", poiCode=" + this.poiCode + ")";
    }
}
