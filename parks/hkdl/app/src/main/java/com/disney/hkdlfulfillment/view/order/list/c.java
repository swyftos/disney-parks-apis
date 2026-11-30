package com.disney.hkdlfulfillment.view.order.list;

import androidx.navigation.n0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.route.IRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/list/c;", "Lnl/a;", "<init>", "()V", "Landroidx/navigation/n0;", "navController", "Lcom/disney/hkdlcore/views/bases/route/IRoute;", "route", C4Constants.LogDomain.DEFAULT, "(Landroidx/navigation/n0;Lcom/disney/hkdlcore/views/bases/route/IRoute;)Z", "b", "a", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c extends nl.a {
    @Override // nl.a, com.disney.hkdlcore.views.bases.route.IRouter
    public boolean route(n0 navController, IRoute route) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        if (super.route(navController, route)) {
            return true;
        }
        if (!(route instanceof Companion.OrderDetail)) {
            return false;
        }
        Companion.OrderDetail orderDetail = (Companion.OrderDetail) route;
        b.a aVarA = b.a(orderDetail.getOrderId(), orderDetail.getEntryPoint());
        Intrinsics.checkNotNullExpressionValue(aVarA, "actionOrderHistoryListFr…istoryDetailFragment(...)");
        navController.M(aVarA);
        return true;
    }
}
