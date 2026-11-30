package yb;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.d0;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010 ¨\u0006!"}, d2 = {"Lyb/v;", "Lyb/q;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lhb/s;", "imageLoader", "Lyb/f;", "initialRequest", "Lac/b;", "target", "Landroidx/lifecycle/u;", "lifecycle", "Lkotlinx/coroutines/f2;", "job", "<init>", "(Lhb/s;Lyb/f;Lac/b;Landroidx/lifecycle/u;Lkotlinx/coroutines/f2;)V", "", "e", "()V", "b", "start", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Landroidx/lifecycle/e0;", "owner", "onDestroy", "(Landroidx/lifecycle/e0;)V", "Lhb/s;", "Lyb/f;", "c", "Lac/b;", "Landroidx/lifecycle/u;", "Lkotlinx/coroutines/f2;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class v implements q, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final hb.s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ac.b<?> target;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final androidx.lifecycle.u lifecycle;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final f2 job;

    public v(@NotNull hb.s sVar, @NotNull ImageRequest imageRequest, @NotNull ac.b<?> bVar, @Nullable androidx.lifecycle.u uVar, @NotNull f2 f2Var) {
        this.imageLoader = sVar;
        this.initialRequest = imageRequest;
        this.target = bVar;
        this.lifecycle = uVar;
        this.job = f2Var;
    }

    @Override // yb.q
    @Nullable
    public Object a(@NotNull Continuation<? super Unit> continuation) {
        Object objA;
        androidx.lifecycle.u uVar = this.lifecycle;
        return (uVar == null || (objA = okio.q.a(uVar, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objA;
    }

    @Override // yb.q
    public void b() {
        if (this.target.getView().isAttachedToWindow()) {
            return;
        }
        x.a(this.target.getView()).c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    public void d() {
        androidx.lifecycle.u uVar;
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
        d0 d0Var = this.target;
        if ((d0Var instanceof d0) && (uVar = this.lifecycle) != null) {
            uVar.d(d0Var);
        }
        androidx.lifecycle.u uVar2 = this.lifecycle;
        if (uVar2 != null) {
            uVar2.d(this);
        }
    }

    public final void e() {
        this.imageLoader.b(this.initialRequest);
    }

    public void onDestroy(@NotNull e0 owner) {
        x.a(this.target.getView()).a();
    }

    @Override // yb.q
    public void start() {
        androidx.lifecycle.u uVar;
        androidx.lifecycle.u uVar2 = this.lifecycle;
        if (uVar2 != null) {
            uVar2.a(this);
        }
        d0 d0Var = this.target;
        if ((d0Var instanceof d0) && (uVar = this.lifecycle) != null) {
            okio.q.b(uVar, d0Var);
        }
        x.a(this.target.getView()).c(this);
    }
}
