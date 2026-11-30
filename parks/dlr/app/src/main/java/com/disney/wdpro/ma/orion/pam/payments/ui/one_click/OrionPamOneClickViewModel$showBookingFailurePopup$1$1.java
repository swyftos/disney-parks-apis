package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPamOneClickViewModel$showBookingFailurePopup$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    OrionPamOneClickViewModel$showBookingFailurePopup$1$1(Object obj) {
        super(0, obj, OrionPamOneClickViewModel.class, "onStartOverClick", "onStartOverClick()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m142invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m142invoke() {
        ((OrionPamOneClickViewModel) ((CallableReference) this).receiver).onStartOverClick();
    }
}
