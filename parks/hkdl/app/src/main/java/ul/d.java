package ul;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseAdapter;
import com.disney.hkdlcore.views.bases.HKDLViewHolder;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.imagecard.ImageCardListDisplayModel;
import dl.OrderList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lul/d;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseAdapter;", "Ldl/g;", "Lcom/disney/hkdlfulfillment/view/order/list/d;", "viewModel", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "navigate", "<init>", "(Lcom/disney/hkdlfulfillment/view/order/list/d;Lkotlin/jvm/functions/Function1;)V", "a", "Lcom/disney/hkdlfulfillment/view/order/list/d;", "getViewModel", "()Lcom/disney/hkdlfulfillment/view/order/list/d;", "b", "Lkotlin/jvm/functions/Function1;", "getNavigate", "()Lkotlin/jvm/functions/Function1;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SuppressLint({"SetTextI18n"})
public final class d extends HKDLBaseAdapter<OrderList> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final com.disney.hkdlfulfillment.view.order.list.d viewModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1<OrderList, Unit> navigate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(final com.disney.hkdlfulfillment.view.order.list.d dVar, final Function1<? super OrderList, Unit> function1) {
        super(false, null, new Function2() { // from class: ul.a
            public final Object invoke(Object obj, Object obj2) {
                return d._init_$lambda$0((LayoutInflater) obj, ((Integer) obj2).intValue());
            }
        }, null, new Function3() { // from class: ul.b
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return d.N(dVar, function1, (HKDLViewHolder) obj, (OrderList) obj2, ((Integer) obj3).intValue());
            }
        }, 11, null);
        Intrinsics.checkNotNullParameter(dVar, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "navigate");
        this.viewModel = dVar;
        this.navigate = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N(com.disney.hkdlfulfillment.view.order.list.d dVar, final Function1 function1, HKDLViewHolder hKDLViewHolder, final OrderList orderList, int i) throws NoWhenBranchMatchedException {
        String strG;
        Intrinsics.checkNotNullParameter(hKDLViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(orderList, "model");
        s9.a binding = hKDLViewHolder.getBinding();
        Intrinsics.checkNotNull(binding, "null cannot be cast to non-null type com.disney.hkdlfulfillment.databinding.CommerceOrderHistoryItemBinding");
        gl.e eVar = (gl.e) binding;
        ImageCardListDisplayModel imageListDisplayModel = orderList.getImageListDisplayModel();
        if (imageListDisplayModel != null) {
            eVar.b.bind(imageListDisplayModel);
        }
        LinearLayout root = eVar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        kl.g.r(root, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        TextView textView = eVar.f;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDate");
        kl.g.r(textView, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_DATE, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        TextView textView2 = eVar.g;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvItemSize");
        kl.g.r(textView2, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_NO_OF_ITEM, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        TextView textView3 = eVar.i;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvPrice");
        kl.g.r(textView3, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_PRICE, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        TextView textView4 = eVar.h;
        Intrinsics.checkNotNullExpressionValue(textView4, "tvPaymentStatus");
        kl.g.r(textView4, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_LBL_STATUS, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        ImageView imageView = eVar.c;
        Intrinsics.checkNotNullExpressionValue(imageView, "imgArrow");
        kl.g.r(imageView, bl.a.GENERAL_CON_ORDER_LIST_CON_ORDER_ITEM_NUM_OF_ITEM_BTN_ARROW, MapsKt.mapOf(TuplesKt.to("{# of item}", String.valueOf(i))));
        eVar.getRoot().setOnClickListener(new View.OnClickListener() { // from class: ul.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.O(function1, orderList, view);
            }
        });
        View view = eVar.e;
        Intrinsics.checkNotNullExpressionValue(view, "topSeparator");
        ViewKt.visibleGone(view, i != 0);
        eVar.f.setText(kl.g.v(orderList.getCreatedDatetime()));
        OrderStatus status = orderList.getStatus();
        if (status != null) {
            Context context = eVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strG = dl.h.g(status, context);
        } else {
            strG = null;
        }
        TextView textView5 = eVar.g;
        int itemCount = orderList.getItemCount();
        Context context2 = eVar.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView5.setText(itemCount + ViewKt.localize(context2, "page_detail.label.item_label.text"));
        boolean z = (dVar.V(orderList.e()) && orderList.getPrice() == 0.0d) ? false : true;
        TextView textView6 = eVar.d;
        Intrinsics.checkNotNullExpressionValue(textView6, "textSeparator");
        ViewKt.visibleGone(textView6, z);
        TextView textView7 = eVar.i;
        Intrinsics.checkNotNullExpressionValue(textView7, "tvPrice");
        ViewKt.visibleGone(textView7, z);
        if (z) {
            String strT = kl.g.t(orderList.getPrice(), dVar.getCommonResourceManager().getFeatureConfig().getDecimalPlace());
            TextView textView8 = eVar.i;
            Context context3 = eVar.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView8.setText(ViewKt.localize(context3, "page_detail.label.hkd.text") + strT);
        }
        TextView textView9 = eVar.h;
        SpannableString spannableString = new SpannableString(strG == null ? C4Constants.LogDomain.DEFAULT : strG);
        String strValueOf = String.valueOf(strG);
        Context context4 = eVar.getRoot().getContext();
        OrderStatus status2 = orderList.getStatus();
        textView9.setText(kl.g.o(spannableString, TuplesKt.to(strValueOf, CollectionsKt.listOf(new ForegroundColorSpan(androidx.core.content.a.getColor(context4, status2 != null ? dl.h.a(status2) : R.color.hyperion_cool_gray_400))))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(Function1 function1, OrderList orderList, View view) {
        function1.invoke(orderList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.a _init_$lambda$0(LayoutInflater layoutInflater, int i) {
        Intrinsics.checkNotNullParameter(layoutInflater, "<this>");
        gl.e eVarC = gl.e.c(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(eVarC, "inflate(...)");
        return eVarC;
    }
}
