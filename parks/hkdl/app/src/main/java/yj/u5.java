package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class u5 extends FunctionReferenceImpl implements Function3<Integer, Integer, Long, Unit> {
    public u5(t6 t6Var) {
        super(3, t6Var, t6.class, "dispatchScrollEvent", "dispatchScrollEvent(IIJ)V", 0);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        long jLongValue = ((Number) obj3).longValue();
        t6 t6Var = (t6) ((CallableReference) this).receiver;
        t6Var.getClass();
        if (xi.c.a(ni.a.INSTANCE.a(), "exposure_metrics")) {
            v7.a aVar = (v7.a) q7.b(t6Var.f, 23);
            aVar.k = t6Var.j.t(iIntValue);
            aVar.l = t6Var.j.t(iIntValue2);
            aVar.m = jLongValue;
            t6Var.c.b(aVar);
            t6Var.l.j("Scroll view event deltaX: " + iIntValue + " deltaY: " + iIntValue2 + " duration: " + jLongValue);
        }
        return Unit.INSTANCE;
    }
}
