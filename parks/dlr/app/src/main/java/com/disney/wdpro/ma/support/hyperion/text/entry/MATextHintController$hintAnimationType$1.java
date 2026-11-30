package com.disney.wdpro.ma.support.hyperion.text.entry;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class MATextHintController$hintAnimationType$1 extends FunctionReferenceImpl implements Function2<Float, Float, Unit> {
    MATextHintController$hintAnimationType$1(Object obj) {
        super(2, obj, MATextHintController.class, "translateAndScaleWithAnimation", "translateAndScaleWithAnimation(FF)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        ((MATextHintController) ((CallableReference) this).receiver).translateAndScaleWithAnimation(f, f2);
    }
}
