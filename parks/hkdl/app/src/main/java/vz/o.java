package vz;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lvz/o;", "Lcom/disney/wdpro/commons/adapter/a;", "Lvz/p$c;", "Lvz/p;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "viewHolder", "recyclerModel", "", "b", "(Lvz/p$c;Lcom/disney/wdpro/commons/adapter/g;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class o implements com.disney.wdpro.commons.adapter.a<p.c, com.disney.wdpro.commons.adapter.g> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(p.c viewHolder, com.disney.wdpro.commons.adapter.g recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.k(new k70.d(((RecyclerView.f0) viewHolder).itemView.getContext()).a(rx.j.opp_dine_orders_list_create_new_order_btn_txt).j(rx.j.accessibility_button_suffix).a(rx.j.opp_dine_accessibility_create_new_order_btn_hint).toString());
    }
}
