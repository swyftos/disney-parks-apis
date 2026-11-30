package i00;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Li00/a;", "Lcom/disney/wdpro/commons/adapter/a;", "Li00/b$b;", "Li00/b;", "Lt00/o;", "<init>", "()V", "holder", "item", "", "b", "(Li00/b$b;Lt00/o;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseOrderDetailPaymentSummaryAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOrderDetailPaymentSummaryAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryAccessibilityDA\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1869#2,2:49\n*S KotlinDebug\n*F\n+ 1 BaseOrderDetailPaymentSummaryAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryAccessibilityDA\n*L\n34#1:49,2\n*E\n"})
public final class a implements com.disney.wdpro.commons.adapter.a<b.C0046b, t00.o> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(b.C0046b holder, t00.o item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.f0) holder).itemView.getContext();
        k70.d dVar = new k70.d(context);
        dVar.a(rx.j.opp_dine_payment_summary_view_title_text);
        holder.getHeader().setContentDescription(dVar.o());
        if (item.h()) {
            k70.d dVar2 = new k70.d(context);
            dVar2.e(context.getString(rx.j.opp_dine_accessibility_payment_method_type, holder.i(), holder.h()));
            holder.getCreditCardDetailContainer().setContentDescription(dVar2.o());
        }
        ArrayList arrayList = new ArrayList();
        if (item.j().booleanValue()) {
            List<dy.d> listG = item.g();
            Intrinsics.checkNotNullExpressionValue(listG, "getSvcPayments(...)");
            for (dy.d dVar3 : listG) {
                String string = Intrinsics.areEqual(dVar3.getPaymentType(), "disney_gift_card") ? context.getString(rx.j.opp_dine_order_detail_disney_gift_card_label) : context.getString(rx.j.opp_dine_order_detail_disney_rewards_card_label);
                Intrinsics.checkNotNull(string);
                k70.d dVar4 = new k70.d(context);
                dVar4.e(string);
                dVar3.a();
                dVar4.e("");
                arrayList.add(dVar4.o());
            }
            holder.r(arrayList);
        }
    }
}
