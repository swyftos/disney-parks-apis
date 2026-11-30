package yb;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import apptentive.com.android.feedback.Apptentive;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lyb/l;", "Lyb/q;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/u;", "lifecycle", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Landroidx/lifecycle/u;Lkotlinx/coroutines/f2;)V", "", "start", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "d", "Landroidx/lifecycle/e0;", "owner", "onDestroy", "(Landroidx/lifecycle/e0;)V", "Landroidx/lifecycle/u;", "b", "Lkotlinx/coroutines/f2;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class l implements q, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final androidx.lifecycle.u lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final f2 job;

    public l(@NotNull androidx.lifecycle.u uVar, @NotNull f2 f2Var) {
        this.lifecycle = uVar;
        this.job = f2Var;
    }

    @Override // yb.q
    @Nullable
    public Object a(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objA = okio.q.a(this.lifecycle, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // yb.q
    public void complete() {
        this.lifecycle.d(this);
    }

    public void d() {
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
    }

    public void onDestroy(@NotNull e0 owner) {
        d();
    }

    @Override // yb.q
    public void start() {
        this.lifecycle.a(this);
    }
}
