package dl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import jl.OrderDetailModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a!\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/OrderStatus;", "Landroid/content/Context;", "context", C4Constants.LogDomain.DEFAULT, "g", "(Lcom/disney/hkdlfulfillment/data/model/OrderStatus;Landroid/content/Context;)Ljava/lang/String;", "f", "Ljl/f;", "order", C4Constants.LogDomain.DEFAULT, "b", "(Lcom/disney/hkdlfulfillment/data/model/OrderStatus;Landroid/content/Context;Ljl/f;)Ljava/lang/CharSequence;", "Landroid/graphics/drawable/Drawable;", "c", "(Lcom/disney/hkdlfulfillment/data/model/OrderStatus;Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", C4Constants.LogDomain.DEFAULT, "a", "(Lcom/disney/hkdlfulfillment/data/model/OrderStatus;)I", "e", C4Constants.LogDomain.DEFAULT, "d", "(Lcom/disney/hkdlfulfillment/data/model/OrderStatus;)Z", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class h {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OrderStatus.values().length];
            try {
                iArr[OrderStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderStatus.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderStatus.PAYMENT_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderStatus.PRODUCT_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrderStatus.MANUAL_REFUND_REQUESTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrderStatus.REFUND_REQUESTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrderStatus.ORDER_CANCEL_REQUESTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrderStatus.ORDER_MANUAL_CANCEL_REQUESTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrderStatus.REFUND_MANUAL_REQUESTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.PAYMENT_PARTIALLY_FAILED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int a(OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                return R.color.hyperion_green_600;
            case 2:
            case 3:
            case 6:
            case 11:
                return R.color.hyperion_cool_gray_600;
            case 4:
            case 5:
                return R.color.hyperion_orange_400;
            case 7:
            case 8:
            case 9:
            case 10:
                return R.color.hyperion_cool_gray_600;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final CharSequence b(OrderStatus orderStatus, Context context, OrderDetailModel orderDetailModel) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderDetailModel, "order");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                return ViewKt.localize(context, "store_confirm.text.ordersuccess.text");
            case 2:
                return ViewKt.localize(context, "page_confirm.text.orderpending.text");
            case 3:
                return ViewKt.localize(context, "page_confirm.text.paymentcancelled.text");
            case 4:
                return ViewKt.localize(context, "page_confirm.text.paymentfail.text");
            case 5:
                return ViewKt.localize(context, "page_confirm.text.unavailable.text");
            case 6:
                return ViewKt.localize(context, "page_confirm.text.refundrequest.text");
            case 7:
                return ViewKt.localize(context, "page_confirm.text.refundrequest.text");
            case 8:
                return ViewKt.localize(context, "page_confirm.text.refundrequest.text");
            case 9:
                return ViewKt.localize(context, "page_confirm.text.refundrequest.text");
            case 10:
                return ViewKt.localize(context, "page_confirm.text.refundrequest.text");
            case 11:
                return ViewKt.localize(context, "page_confirm.text.paypartialfail.text");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Drawable c(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
            case 2:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                numValueOf = null;
                break;
            case 3:
                numValueOf = Integer.valueOf(zk.b.f);
                break;
            case 4:
                numValueOf = Integer.valueOf(zk.b.f);
                break;
            case 5:
                numValueOf = Integer.valueOf(zk.b.f);
                break;
            case 11:
                numValueOf = Integer.valueOf(zk.b.e);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf != null) {
            return androidx.core.content.a.getDrawable(context, numValueOf.intValue());
        }
        return null;
    }

    public static final boolean d(OrderStatus orderStatus) {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        return orderStatus == OrderStatus.SUCCESS;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int e(OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                return R.color.hyperion_green_600;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return R.color.hyperion_slate_900;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String f(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                return ViewKt.localize(context, "store_confirm.title.ordersuccess_title.text");
            case 2:
                return ViewKt.localize(context, "page_confirm.title.orderpending_title.text");
            case 3:
                return ViewKt.localize(context, "page_confirm.title.paymentcancelled.text");
            case 4:
                return ViewKt.localize(context, "page_confirm.title.paymentfail_title.text");
            case 5:
                return ViewKt.localize(context, "page_confirm.title.unavailable.text");
            case 6:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 7:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 8:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 9:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 10:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 11:
                return ViewKt.localize(context, "page_confirm.title.paypartialfail.text");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String g(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (a.a[orderStatus.ordinal()]) {
            case 1:
                return ViewKt.localize(context, "page_confirm.title.ordersuccess_title.text");
            case 2:
                return ViewKt.localize(context, "page_confirm.title.orderpending_title.text");
            case 3:
                return ViewKt.localize(context, "page_confirm.title.paymentcancelled.text");
            case 4:
                return ViewKt.localize(context, "page_confirm.title.paymentfail_title.text");
            case 5:
                return ViewKt.localize(context, "page_confirm.title.unavailable.text");
            case 6:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 7:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 8:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 9:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 10:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 11:
                return ViewKt.localize(context, "page_detail.title.pay_partial_fail.text");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
