package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
        if (C0322x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.EXPOSURE_METRICS)) {
            C0210l5.a aVar = (C0210l5.a) E1.a(j0.f, 23);
            aVar.k = j0.j.pixelsToDp(iIntValue);
            aVar.l = j0.j.pixelsToDp(iIntValue2);
            aVar.m = jLongValue;
            j0.c.a(aVar);
            j0.l.i("Scroll view event deltaX: " + iIntValue + " deltaY: " + iIntValue2 + " duration: " + jLongValue);
        }
        return Unit.INSTANCE;
    }
}
