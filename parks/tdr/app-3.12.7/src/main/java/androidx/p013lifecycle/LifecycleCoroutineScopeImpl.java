package androidx.p013lifecycle;

import Ca.i;
import Xa.B0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\n8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/i;", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "Landroidx/lifecycle/h;", "a", "Landroidx/lifecycle/h;", "()Landroidx/lifecycle/h;", "lifecycle", "LCa/i;", "b", "LCa/i;", "getCoroutineContext", "()LCa/i;", "coroutineContext", "lifecycle-common"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class LifecycleCoroutineScopeImpl extends AbstractC2336i implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC2335h lifecycle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i coroutineContext;

    /* JADX INFO: renamed from: a, reason: from getter */
    public AbstractC2335h getLifecycle() {
        return this.lifecycle;
    }

    @Override // Xa.L
    public i getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.p013lifecycle.InterfaceC2338k
    public void h(InterfaceC2340m source, AbstractC2335h.a event) {
        C4448t.f(source, "source");
        C4448t.f(event, "event");
        if (getLifecycle().getState().compareTo(AbstractC2335h.b.DESTROYED) <= 0) {
            getLifecycle().c(this);
            B0.d(getCoroutineContext(), null, 1, null);
        }
    }
}
