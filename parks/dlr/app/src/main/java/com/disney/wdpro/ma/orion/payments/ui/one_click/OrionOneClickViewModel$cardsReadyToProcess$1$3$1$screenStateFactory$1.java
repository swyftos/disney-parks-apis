package com.disney.wdpro.ma.orion.payments.ui.one_click;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$1(Object obj) {
        super(0, obj, OrionOneClickViewModel.class, "onDifferentPaymentMethod", "onDifferentPaymentMethod()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m21invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m21invoke() {
        ((OrionOneClickViewModel) ((CallableReference) this).receiver).onDifferentPaymentMethod();
    }
}
