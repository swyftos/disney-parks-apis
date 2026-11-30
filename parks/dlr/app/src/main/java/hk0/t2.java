package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t2 extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(o7 o7Var, boolean z) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        nc ncVar = this.l.n;
        s9 s9Var = null;
        if (ncVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            ncVar = null;
        }
        if (ncVar.h.a > 0) {
            o7 o7Var = this.l;
            nc ncVar2 = o7Var.n;
            if (ncVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar2 = null;
            }
            if ((ncVar2.h.a & 4) <= 0) {
                o7Var.P();
            }
            o7Var.G = true;
            if (((Boolean) o7Var.O.getValue()).booleanValue()) {
                m3 m3Var = o7Var.e;
                v0 message = v0.l;
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNull(null);
                throw null;
            }
            m3 m3Var2 = o7Var.e;
            s message2 = s.l;
            m3Var2.getClass();
            Intrinsics.checkNotNullParameter(message2, "message");
            wc wcVar = o7Var.A;
            Intrinsics.checkNotNull(wcVar);
            s9 s9Var2 = o7Var.m;
            if (s9Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                s9Var2 = null;
            }
            nc ncVar3 = o7Var.n;
            if (ncVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar3 = null;
            }
            wcVar.c(s9Var2, ncVar3.i);
            j4 j4Var = o7Var.B;
            if (j4Var != null) {
                s9 s9Var3 = o7Var.m;
                if (s9Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                } else {
                    s9Var = s9Var3;
                }
                j4Var.i(s9Var);
            }
        } else {
            o7 o7Var2 = this.l;
            m3 m3Var3 = o7Var2.e;
            u1 message3 = new u1(o7Var2);
            m3Var3.getClass();
            Intrinsics.checkNotNullParameter(message3, "message");
            nc ncVar4 = o7Var2.n;
            if (ncVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                ncVar4 = null;
            }
            if (ncVar4.l) {
                o7Var2.G = true;
                j4 j4Var2 = o7Var2.B;
                if (j4Var2 != null) {
                    s9 s9Var4 = o7Var2.m;
                    if (s9Var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                    } else {
                        s9Var = s9Var4;
                    }
                    j4Var2.i(s9Var);
                }
                o7Var2.P();
            } else {
                o7Var2.P();
                o7Var2.G = true;
                j4 j4Var3 = o7Var2.B;
                if (j4Var3 != null) {
                    s9 s9Var5 = o7Var2.m;
                    if (s9Var5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scheduler");
                    } else {
                        s9Var = s9Var5;
                    }
                    j4Var3.i(s9Var);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
