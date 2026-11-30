package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$5 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionPamPaymentConfirmedViewModel$initFlow$1$screenState$5(Object obj) {
        super(0, obj, OrionPamPaymentConfirmedViewModel.class, "handleViewMyDayAction", "handleViewMyDayAction()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m525invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m525invoke() {
        ((OrionPamPaymentConfirmedViewModel) ((CallableReference) this).receiver).handleViewMyDayAction();
    }
}
