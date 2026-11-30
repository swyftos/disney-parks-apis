package com.disney.wdpro.ma.orion.ui.select_time;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$3 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionSelectATimeViewModel$displayGuestsAndTimes$screenState$3(Object obj) {
        super(0, obj, OrionSelectATimeViewModel.class, "onContainerStateChange", "onContainerStateChange()V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke() throws NoWhenBranchMatchedException {
        m932invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m932invoke() throws NoWhenBranchMatchedException {
        ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).onContainerStateChange();
    }
}
