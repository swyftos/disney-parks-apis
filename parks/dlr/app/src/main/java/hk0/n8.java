package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n8 extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;
    public final /* synthetic */ sj p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(o7 o7Var, sj sjVar) {
        super(0);
        this.l = o7Var;
        this.p = sjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in {
        u4 u4Var = u4.EARLY_SETUP_AND_START;
        u4 u4Var2 = this.l.o;
        if (u4Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("earlyInitRecorderMode");
            u4Var2 = null;
        }
        if (u4Var != u4Var2) {
            sj sjVar = this.p;
            sjVar.d.getClass();
            m3.b("start encoder", new Object[0]);
            sjVar.f.u();
        }
        this.l.v();
        return Unit.INSTANCE;
    }
}
