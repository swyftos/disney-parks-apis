package i00;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Li00/g;", "Lcom/disney/wdpro/commons/adapter/a;", "Li00/h$c;", "Li00/h;", "Li00/h$b;", "<init>", "()V", "holder", "item", "", "b", "(Li00/h$c;Li00/h$b;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class g implements com.disney.wdpro.commons.adapter.a<h.c, h.ItemSummary> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(h.c holder, h.ItemSummary item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = ((RecyclerView.f0) holder).itemView.getContext();
        String string = context.getResources().getString(rx.j.opp_dine_accessibility_order_packaging_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CharSequence charSequenceO = new k70.d(context).e(context.getString(rx.j.opp_dine_order_detail_item_summary)).o();
        Intrinsics.checkNotNull(charSequenceO);
        holder.h(charSequenceO);
        CharSequence charSequenceO2 = new k70.d(context).e(item != null ? item.getPackagingOption() : null).l(string).o();
        Intrinsics.checkNotNull(charSequenceO2);
        holder.g(charSequenceO2);
    }
}
