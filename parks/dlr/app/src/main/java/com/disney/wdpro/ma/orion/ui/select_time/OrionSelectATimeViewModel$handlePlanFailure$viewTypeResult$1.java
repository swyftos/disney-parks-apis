package com.disney.wdpro.ma.orion.ui.select_time;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectATimeViewModel$handlePlanFailure$viewTypeResult$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionSelectATimeViewModel$handlePlanFailure$viewTypeResult$1(Object obj) {
        super(0, obj, OrionSelectATimeViewModel.class, "retryPlansCall", "retryPlansCall()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m935invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m935invoke() {
        ((OrionSelectATimeViewModel) ((CallableReference) this).receiver).retryPlansCall();
    }
}
