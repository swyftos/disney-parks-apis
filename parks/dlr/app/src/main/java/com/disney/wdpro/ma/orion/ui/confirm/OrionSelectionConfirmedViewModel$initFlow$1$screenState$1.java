package com.disney.wdpro.ma.orion.ui.confirm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class OrionSelectionConfirmedViewModel$initFlow$1$screenState$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    OrionSelectionConfirmedViewModel$initFlow$1$screenState$1(Object obj) {
        super(1, obj, OrionSelectionConfirmedViewModel.class, "onPartyContainerClicked", "onPartyContainerClicked(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((OrionSelectionConfirmedViewModel) ((CallableReference) this).receiver).onPartyContainerClicked(z);
    }
}
