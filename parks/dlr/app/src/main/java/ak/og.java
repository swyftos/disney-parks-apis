package ak;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class og extends g2<k7.c> {

    @NotNull
    public final w0 e;

    @NotNull
    public final vg f;

    @NotNull
    public final v g;

    @NotNull
    public final cj.c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(@NotNull w0 w0Var, @NotNull zm0.d0 d0Var, @NotNull vg vgVar, @NotNull p3 p3Var, @NotNull v vVar) {
        super(d0Var, p3Var);
        Intrinsics.checkNotNullParameter(w0Var, "screenGraphProducer");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(vgVar, "callback");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(vVar, "composeScreenGraphGenerator");
        this.e = w0Var;
        this.f = vgVar;
        this.g = vVar;
        this.h = new cj.c("RegularScreenRecorder");
    }

    @Override // ak.g2
    @NotNull
    public final cj.c a() {
        return this.h;
    }

    @Override // ak.g2
    public final void c(k7 k7Var) {
        Intrinsics.checkNotNullParameter((k7.c) k7Var, "context");
    }

    @Override // ak.g2
    public final Object f(k7 k7Var, ContinuationImpl continuationImpl) {
        w0 w0Var = this.e;
        ViewGroup viewGroupE = e();
        Intrinsics.checkNotNull(viewGroupE);
        String strI = i();
        Intrinsics.checkNotNull(strI);
        Object objA = w0Var.a(viewGroupE, strI, h(), ((rm) this.b).f, this.f, this.g, continuationImpl);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // ak.g2
    public final boolean g(k7 k7Var) {
        Intrinsics.checkNotNullParameter((k7.c) k7Var, "context");
        return true;
    }

    @Override // ak.g2
    public final void j() {
    }
}
