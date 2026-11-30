package com.disney.commerce.hkdlcommercelib.models.enums;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.extensions.ViewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0002\u001a\n\u0010\n\u001a\u00020\t*\u00020\u0002¨\u0006\u000b"}, d2 = {"readableShort", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/enums/OrderStatus;", "context", "Landroid/content/Context;", "readableFull", "drawable", "Landroid/graphics/drawable/Drawable;", "color", C4Constants.LogDomain.DEFAULT, "paymentStatusColor", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OrderStatusKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
                iArr[OrderStatus.PAYMENT_PARTIALLY_FAILED.ordinal()] = 7;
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
                iArr[OrderStatus.REFUND_REQUESTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.REFUND_MANUAL_REQUESTED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int color(OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
                return R.color.hyperion_green_600;
            case 2:
            case 3:
            case 6:
            case 7:
                return R.color.hyperion_cool_gray_600;
            case 4:
            case 5:
                return R.color.hyperion_orange_400;
            case 8:
            case 9:
            case 10:
            case 11:
                return R.color.hyperion_cool_gray_600;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Drawable drawable(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
            case 2:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
                numValueOf = null;
                break;
            case 3:
                numValueOf = Integer.valueOf(R.drawable.inside_out_sad_cry);
                break;
            case 4:
                numValueOf = Integer.valueOf(R.drawable.inside_out_sad_cry);
                break;
            case 5:
                numValueOf = Integer.valueOf(R.drawable.inside_out_sad_cry);
                break;
            case 7:
                numValueOf = Integer.valueOf(R.drawable.inside_out_disgust);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf != null) {
            return a.getDrawable(context, numValueOf.intValue());
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int paymentStatusColor(OrderStatus orderStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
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
    public static final String readableFull(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
                return ViewKt.localize(context, "page_confirm.title.ordersuccess_title.text");
            case 2:
                return ViewKt.localize(context, "page_confirm.title.orderpending_title.text");
            case 3:
                return ViewKt.localize(context, "page_confirm.title.paymentcancelled.text");
            case 4:
                return ViewKt.localize(context, "page_confirm.title.payfail_title.text");
            case 5:
                return ViewKt.localize(context, "page_confirm.title.unavailable.text");
            case 6:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 7:
                return ViewKt.localize(context, "page_confirm.title.paypartialfail.text");
            case 8:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 9:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 10:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            case 11:
                return ViewKt.localize(context, "page_confirm.title.refundrequest.text");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String readableShort(OrderStatus orderStatus, Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(orderStatus, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        switch (WhenMappings.$EnumSwitchMapping$0[orderStatus.ordinal()]) {
            case 1:
                return ViewKt.localize(context, "page_detail.title.confirm.text");
            case 2:
                return ViewKt.localize(context, "page_detail.title.pending.text");
            case 3:
                return ViewKt.localize(context, "page_detail.title.cancel.text");
            case 4:
                return ViewKt.localize(context, "page_detail.title.pay_fail.text");
            case 5:
                return ViewKt.localize(context, "page_detail.title.not_available.text");
            case 6:
                return ViewKt.localize(context, "page_detail.title.refund_request.text");
            case 7:
                return ViewKt.localize(context, "page_detail.title.pay_partial_fail.text");
            case 8:
                return ViewKt.localize(context, "page_detail.title.refund_request.text");
            case 9:
                return ViewKt.localize(context, "page_detail.title.refund_request.text");
            case 10:
                return ViewKt.localize(context, "page_detail.title.refund_request.text");
            case 11:
                return ViewKt.localize(context, "page_detail.title.refund_request.text");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
