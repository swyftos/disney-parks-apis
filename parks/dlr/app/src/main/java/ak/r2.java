package ak;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nStatusDialogManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatusDialogManager.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/statusdialog/StatusDialogManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class r2 implements ek {

    @NotNull
    public final jb a;

    @NotNull
    public final s7.f b;

    @Nullable
    public hj c;

    @Nullable
    public fi d;

    public r2(@NotNull jb jbVar, @NotNull s7.f fVar) {
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(fVar, "onDialogDismissed");
        this.a = jbVar;
        this.b = fVar;
    }

    @Override // ak.ek
    public final void a(@NotNull fi fiVar) {
        Intrinsics.checkNotNullParameter(fiVar, "callback");
        this.d = fiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull ContinuationImpl continuationImpl) {
        y0 y0Var;
        hj hjVar;
        if (continuationImpl instanceof y0) {
            y0Var = (y0) continuationImpl;
            int i = y0Var.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                y0Var.s = i - Integer.MIN_VALUE;
            } else {
                y0Var = new y0(this, continuationImpl);
            }
        } else {
            y0Var = new y0(this, continuationImpl);
        }
        Object obj = y0Var.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = y0Var.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            hj hjVar2 = new hj();
            Activity activity = this.a.a.get();
            if (activity != null) {
                y0Var.o = hjVar2;
                y0Var.p = this;
                y0Var.s = 1;
                if (hjVar2.a(activity, this, y0Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            hjVar = hjVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = y0Var.p;
            hjVar = y0Var.o;
            ResultKt.throwOnFailure(obj);
        }
        this.c = hjVar;
        return Unit.INSTANCE;
    }

    @Override // ak.ek
    public final void a() {
        this.b.invoke();
        this.c = null;
        this.d = null;
    }
}
