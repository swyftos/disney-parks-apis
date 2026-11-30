package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MobileOrderHomeListFragment$setUpArrivalWindowFilters$2$1$1$1 extends FunctionReferenceImpl implements Function1<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j, Unit> {
    MobileOrderHomeListFragment$setUpArrivalWindowFilters$2$1$1$1(Object obj) {
        super(1, obj, MobileOrderHomeListFragment.class, "updateArrivalWindowType", "updateArrivalWindowType(Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/TabModel;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "p0");
        ((MobileOrderHomeListFragment) ((CallableReference) this).receiver).updateArrivalWindowType(jVar);
    }
}
