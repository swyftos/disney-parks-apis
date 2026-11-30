package com.disney.wdpro.dinecheckin.walkup.search;

import androidx.lifecycle.s0;
import com.disney.wdpro.facilityui.event.i;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WalkUpSearchViewModel$waitTimesObserver$1 implements s0, FunctionAdapter {
    final /* synthetic */ WalkUpSearchViewModel $tmp0;

    WalkUpSearchViewModel$waitTimesObserver$1(WalkUpSearchViewModel walkUpSearchViewModel) {
        this.$tmp0 = walkUpSearchViewModel;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, WalkUpSearchViewModel.class, "handleWaitTimesEvent", "handleWaitTimesEvent$dinecheckin_release(Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final void onChanged(i iVar) {
        this.$tmp0.handleWaitTimesEvent$dinecheckin_release(iVar);
    }
}
