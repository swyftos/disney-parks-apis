package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final /* synthetic */ class H0 extends FunctionReferenceImpl implements Function3<Integer, Integer, Long, Unit> {
    public H0(Object obj) {
        super(3, obj, J0.class, "dispatchScrollEvent", "dispatchScrollEvent(IIJ)V", 0);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        J0 j0 = (J0) ((CallableReference) this).receiver;
        j0.getClass();
        if (C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.EXPOSURE_METRICS)) {
            C0240l5.a aVar = (C0240l5.a) E1.a(j0.f, 23);
            aVar.k = j0.j.pixelsToDp(iIntValue);
            aVar.l = j0.j.pixelsToDp(iIntValue2);
            aVar.m = jLongValue;
            j0.c.a(aVar);
            j0.l.i("Scroll view event deltaX: " + iIntValue + " deltaY: " + iIntValue2 + " duration: " + jLongValue);
        }
        return Unit.INSTANCE;
    }
}
