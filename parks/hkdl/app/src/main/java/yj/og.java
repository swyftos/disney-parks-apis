package yj;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class og extends g2<k7.c> {
    public final w0 e;
    public final vg f;
    public final v g;
    public final aj.c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(w0 w0Var, ln0.d0 d0Var, vg vgVar, p3 p3Var, v vVar) {
        super(d0Var, p3Var);
        Intrinsics.checkNotNullParameter(w0Var, "screenGraphProducer");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(vVar, "composeScreenGraphGenerator");
        this.e = w0Var;
        this.f = vgVar;
        this.g = vVar;
        this.h = new aj.c("RegularScreenRecorder");
    }

    @Override // yj.g2
    public final aj.c a() {
        return this.h;
    }

    @Override // yj.g2
    public final void d(k7 k7Var) {
        Intrinsics.checkNotNullParameter((k7.c) k7Var, "context");
    }

    @Override // yj.g2
    public final Object f(k7 k7Var, ContinuationImpl continuationImpl) {
        w0 w0Var = this.e;
        ViewGroup viewGroupE = e();
        Intrinsics.checkNotNull(viewGroupE);
        String strI = i();
        Intrinsics.checkNotNull(strI);
        Object objA = w0Var.a(viewGroupE, strI, h(), ((rm) this.b).f, this.f, this.g, continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // yj.g2
    public final boolean g(k7 k7Var) {
        Intrinsics.checkNotNullParameter((k7.c) k7Var, "context");
        return true;
    }

    @Override // yj.g2
    public final void j() {
    }
}
