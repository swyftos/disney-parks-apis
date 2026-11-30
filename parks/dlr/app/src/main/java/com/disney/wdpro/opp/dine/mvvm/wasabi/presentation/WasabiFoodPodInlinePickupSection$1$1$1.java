package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WasabiFoodPodInlinePickupSection$1$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    WasabiFoodPodInlinePickupSection$1$1$1(Object obj) {
        super(1, obj, VendedOrderDetailsViewModel.class, "onQrViewportSizePx", "onQrViewportSizePx(I)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((VendedOrderDetailsViewModel) ((CallableReference) this).receiver).onQrViewportSizePx(i);
    }
}
