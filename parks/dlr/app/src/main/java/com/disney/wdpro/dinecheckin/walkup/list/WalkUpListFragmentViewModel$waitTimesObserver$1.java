package com.disney.wdpro.dinecheckin.walkup.list;

import androidx.lifecycle.s0;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WalkUpListFragmentViewModel$waitTimesObserver$1 implements s0, FunctionAdapter {
    final /* synthetic */ WalkUpListFragmentViewModel $tmp0;

    WalkUpListFragmentViewModel$waitTimesObserver$1(WalkUpListFragmentViewModel walkUpListFragmentViewModel) {
        this.$tmp0 = walkUpListFragmentViewModel;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, WalkUpListFragmentViewModel.class, "handleWaitTimesEvent", "handleWaitTimesEvent$dinecheckin_release(Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final void onChanged(com.disney.wdpro.facilityui.event.i iVar) {
        this.$tmp0.handleWaitTimesEvent$dinecheckin_release(iVar);
    }
}
