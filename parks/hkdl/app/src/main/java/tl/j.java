package tl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import dh.y;
import java.util.ArrayList;
import java.util.Date;
import jl.OrderProduct;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ug.m;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltl/j;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Ljl/h;", "<init>", "()V", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderProductAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderProductAdapter.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderProductAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,122:1\n327#2,4:123\n*S KotlinDebug\n*F\n+ 1 OrderProductAdapter.kt\ncom/disney/hkdlfulfillment/view/order/detail/OrderProductAdapter\n*L\n47#1:123,4\n*E\n"})
public class j extends HKDLBaseAdapter<OrderProduct> {
    public static final int a = HKDLBaseAdapter.$stable;

    public j() {
        super(false, null, new Function2() { // from class: tl.h
            public final Object invoke(Object obj, Object obj2) {
                return j._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: tl.i
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j.M((HKDLViewHolder) obj, (OrderProduct) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(HKDLViewHolder hKDLViewHolder, OrderProduct orderProduct, int i) {
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(orderProduct, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.hkdlfulfillment.databinding.CommerceOrderDetailItemBinding");
        gl.d dVar = (gl.d) binding;
        ImageView imageView = dVar.f;
        Intrinsics.checkNotNullExpressionValue(imageView, "productImage");
        kl.g.r(imageView, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_IMG_PRODUCT, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        com.bumptech.glide.b.t(dVar.f.getContext()).n(orderProduct.getThumbnailUrl()).y0(new m[]{new dh.i(), new y(dVar.f.getResources().getDimensionPixelSize(j70.d.pMid))}).e0(j70.c.white).O0(dVar.f);
        ImageView imageView2 = dVar.f;
        Intrinsics.checkNotNullExpressionValue(imageView2, "productImage");
        kl.g.r(imageView2, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_DISCOUNT, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        if (orderProduct.getIsProjectRalph()) {
            LinearLayout linearLayout = dVar.e;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "productDetailContainer");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.setMarginEnd(0);
            linearLayout.setLayoutParams(bVar);
        }
        TextView textView = dVar.g;
        Intrinsics.checkNotNullExpressionValue(textView, "productTitle");
        kl.g.r(textView, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_ITEM_NAME, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        dVar.g.setText(orderProduct.getProductName());
        TextView textView2 = dVar.d;
        Intrinsics.checkNotNullExpressionValue(textView2, "productDesc");
        kl.g.r(textView2, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_ITEM_OPTION, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        dVar.d.setText(orderProduct.getItemOption());
        TextView textView3 = dVar.d;
        String itemOption = orderProduct.getItemOption();
        textView3.setVisibility((itemOption == null || !(StringsKt.isBlank(itemOption) ^ true) || orderProduct.getIsProjectRalph()) ? 8 : 0);
        Context context = dVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLocalize = ViewKt.localize(context, "common.label.ticket.text");
        String ticketAlias = orderProduct.getDetail().getTicketAlias();
        if (ticketAlias == null) {
            ticketAlias = C4Constants.LogDomain.DEFAULT;
        }
        ArrayList arrayList = new ArrayList();
        if (orderProduct.getIsProjectRalph() && !StringsKt.isBlank(ticketAlias)) {
            arrayList.add(strLocalize + ticketAlias);
        }
        TextView textView4 = dVar.h;
        Intrinsics.checkNotNullExpressionValue(textView4, "productValidDate");
        kl.g.r(textView4, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_VALID_TILL, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        Context context2 = dVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strLocalize2 = ViewKt.localize(context2, "common.label.valid_until_date.text");
        Date validUntil = orderProduct.getValidUntil();
        Context context3 = dVar.h.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        String strJoinToString$default = strLocalize2 + " " + kl.g.u(validUntil, context3);
        arrayList.add(strJoinToString$default);
        TextView textView5 = dVar.h;
        if (orderProduct.getIsProjectRalph()) {
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        textView5.setText(strJoinToString$default);
        TextView textView6 = dVar.i;
        Intrinsics.checkNotNullExpressionValue(textView6, "quantity");
        kl.g.r(textView6, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_QUANTITY, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        dVar.i.setText("x" + orderProduct.getQuantity());
        dVar.i.setVisibility(orderProduct.getIsProjectRalph() ? 8 : 0);
        TextView textView7 = dVar.c;
        Intrinsics.checkNotNullExpressionValue(textView7, "price");
        kl.g.r(textView7, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_PRICE, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        Context context4 = hKDLViewHolder.getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        String str = ViewKt.localize(context4, "page_detail.label.hkd.text") + orderProduct.getTotalPrice();
        dVar.c.setText(str);
        dVar.c.setVisibility(orderProduct.getIsProjectRalph() ? 8 : 0);
        TextView textView8 = dVar.b;
        if (Intrinsics.areEqual(StringsKt.toDoubleOrNull(orderProduct.getTotalPrice()), 0.0d)) {
            str = "-";
        }
        textView8.setText(str);
        dVar.b.setVisibility(orderProduct.getIsProjectRalph() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        gl.d dVarC = gl.d.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        return dVarC;
    }
}
