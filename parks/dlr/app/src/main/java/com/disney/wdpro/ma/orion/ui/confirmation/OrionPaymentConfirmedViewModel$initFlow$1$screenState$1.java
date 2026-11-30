package com.disney.wdpro.ma.orion.ui.confirmation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionPaymentConfirmedViewModel$initFlow$1$screenState$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    OrionPaymentConfirmedViewModel$initFlow$1$screenState$1(Object obj) {
        super(1, obj, OrionPaymentConfirmedViewModel.class, "onPartyContainerStateChanged", "onPartyContainerStateChanged(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((OrionPaymentConfirmedViewModel) ((CallableReference) this).receiver).onPartyContainerStateChanged(z);
    }
}
