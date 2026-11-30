package vz;

import androidx.collection.m1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lvz/j;", "Lcom/disney/wdpro/commons/adapter/b;", "Lvz/g$c;", "cardWithButtonListener", "Lvz/d$a;", "cardListener", "Lvz/p$b;", "emptyViewActions", "Lvz/m$b;", "newOrderButtonActions", "<init>", "(Lvz/g$c;Lvz/d$a;Lvz/p$b;Lvz/m$b;)V", "Lvz/k;", "myOrdersViewModelWrapper", "", "I", "(Lvz/k;)V", "Lxz/b;", "oldRecyclerModel", "newRecyclerModel", "J", "(Lxz/b;Lxz/b;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class j extends com.disney.wdpro.commons.adapter.b {
    public j(g.c cVar, d.a aVar, p.b bVar, m.b bVar2) {
        Intrinsics.checkNotNullParameter(aVar, "cardListener");
        Intrinsics.checkNotNullParameter(bVar2, "newOrderButtonActions");
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.m(2200, new i());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(2201, new b(aVar));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(2202, new g(cVar, aVar));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(2203, new p(bVar));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(2204, new m(bVar2));
        m1 m1Var2 = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.m(2200, new h());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.m(2201, new a());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.m(2202, new a());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.m(2203, new o());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.m(2204, new l());
    }

    public final void I(k myOrdersViewModelWrapper) {
        Intrinsics.checkNotNullParameter(myOrdersViewModelWrapper, "myOrdersViewModelWrapper");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        throw null;
    }

    public final void J(xz.b oldRecyclerModel, xz.b newRecyclerModel) {
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(oldRecyclerModel);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, newRecyclerModel);
            notifyItemChanged(iIndexOf);
        }
    }
}
