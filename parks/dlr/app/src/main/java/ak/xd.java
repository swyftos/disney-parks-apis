package ak;

import android.os.Build;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class xd {

    @NotNull
    public final lh a;

    @NotNull
    public final mb b;

    @NotNull
    public final ma c;

    @NotNull
    public final bc d;

    @NotNull
    public final h9 e;

    @NotNull
    public final p3 f;

    @NotNull
    public final z6 g;

    @NotNull
    public final u0 h;

    @NotNull
    public final zm0.d0<t1> i;

    @NotNull
    public final i8 j;

    @NotNull
    public final CoroutineContext k;

    @NotNull
    public final cj.c l;
    public final int m;

    @NotNull
    public final yh.a n;

    public xd(lh lhVar, mb mbVar, ma maVar, bc bcVar, h9 h9Var, p3 p3Var, z6 z6Var, u0 u0Var, zm0.d0 d0Var, i8 i8Var) {
        CoroutineContext coroutineContextPlus = kotlinx.coroutines.i2.b((kotlinx.coroutines.f2) null, 1, (Object) null).plus(kotlinx.coroutines.g1.a());
        Intrinsics.checkNotNullParameter(lhVar, "regularSnapshotCaptureUseCase");
        Intrinsics.checkNotNullParameter(mbVar, "scrollViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(maVar, "recyclerViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(bcVar, "composeScrollUseCase");
        Intrinsics.checkNotNullParameter(h9Var, "verticalComposeLazyUseCase");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(z6Var, "snapshotConfigCreator");
        Intrinsics.checkNotNullParameter(u0Var, "navigator");
        Intrinsics.checkNotNullParameter(d0Var, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(coroutineContextPlus, "coroutineContext");
        this.a = lhVar;
        this.b = mbVar;
        this.c = maVar;
        this.d = bcVar;
        this.e = h9Var;
        this.f = p3Var;
        this.g = z6Var;
        this.h = u0Var;
        this.i = d0Var;
        this.j = i8Var;
        this.k = coroutineContextPlus;
        this.l = new cj.c("OverlayViewModel");
        this.m = Build.VERSION.SDK_INT;
        this.n = new yh.a(this);
    }

    public final void a() {
        kotlinx.coroutines.i2.i(this.k, (CancellationException) null, 1, (Object) null);
        mb mbVar = this.b;
        mbVar.c.a.set(false);
        mbVar.e = null;
        kotlinx.coroutines.i.d(kotlinx.coroutines.q0.a(kotlinx.coroutines.g1.c()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h8(mbVar, null), 3, (Object) null);
        this.i.h(t1.c.a);
    }
}
