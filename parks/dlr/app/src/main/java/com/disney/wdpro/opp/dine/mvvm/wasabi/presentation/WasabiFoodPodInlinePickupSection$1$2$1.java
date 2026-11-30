package com.disney.wdpro.opp.dine.mvvm.wasabi.presentation;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class WasabiFoodPodInlinePickupSection$1$2$1 extends FunctionReferenceImpl implements Function2<Float, Double, Unit> {
    WasabiFoodPodInlinePickupSection$1$2$1(Object obj) {
        super(2, obj, VendedOrderDetailsViewModel.class, "onScreenMetrics", "onScreenMetrics(FD)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).floatValue(), ((Number) obj2).doubleValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, double d) {
        ((VendedOrderDetailsViewModel) ((CallableReference) this).receiver).onScreenMetrics(f, d);
    }
}
