package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kp extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        o7 o7Var = this.l;
        sj sjVar = o7Var.C;
        u4 u4Var = null;
        if (sjVar != null) {
            w3 w3Var = o7Var.x;
            if (w3Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muxer");
                w3Var = null;
            }
            sjVar.d.getClass();
            m3.b("set muxer", new Object[0]);
            sjVar.e = (k8) com.google.common.base.s.s(w3Var);
        }
        o7 o7Var2 = this.l;
        x8 x8Var = o7Var2.D;
        if (x8Var != null) {
            w3 w3Var2 = o7Var2.x;
            if (w3Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("muxer");
                w3Var2 = null;
            }
            x8Var.d.getClass();
            m3.b("set muxer", new Object[0]);
            x8Var.e = (k8) com.google.common.base.s.s(w3Var2);
        }
        o7 o7Var3 = this.l;
        bm bmVar = o7Var3.E;
        if (bmVar != null) {
            x8 x8Var2 = o7Var3.D;
            if (x8Var2 == null) {
                x8Var2 = null;
            }
            bmVar.j = x8Var2;
        }
        u4 u4Var2 = u4.NOT_EARLY_SETUP;
        u4 u4Var3 = o7Var3.o;
        if (u4Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
        } else {
            u4Var = u4Var3;
        }
        if (u4Var2 == u4Var) {
            o7.f(this.l);
        }
        return Unit.INSTANCE;
    }
}
