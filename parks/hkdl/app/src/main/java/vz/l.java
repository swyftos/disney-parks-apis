package vz;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lvz/l;", "Lcom/disney/wdpro/commons/adapter/a;", "Lvz/m$c;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "holder", "item", "", "b", "(Lvz/m$c;Lcom/disney/wdpro/commons/adapter/g;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class l implements com.disney.wdpro.commons.adapter.a<m.c, com.disney.wdpro.commons.adapter.g> {
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(m.c holder, com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        k70.d dVarA = new k70.d(((RecyclerView.f0) holder).itemView.getContext()).e(holder.getBinding().newOrderButtonLayout.oppDineCreateNewOrderCta.getText().toString()).j(rx.j.accessibility_button_suffix).a(rx.j.opp_dine_accessibility_create_new_order_btn_hint);
        Intrinsics.checkNotNullExpressionValue(dVarA, "append(...)");
        holder.i(dVarA.toString());
    }
}
