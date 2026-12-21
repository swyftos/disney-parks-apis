package androidx.p013lifecycle;

import androidx.savedstate.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: SavedStateHandleController.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/k;", "", "key", "Landroidx/lifecycle/A;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/A;)V", "Landroidx/savedstate/a;", "registry", "Landroidx/lifecycle/h;", "lifecycle", "Lza/G;", "a", "(Landroidx/savedstate/a;Landroidx/lifecycle/h;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "Ljava/lang/String;", "b", "Landroidx/lifecycle/A;", "()Landroidx/lifecycle/A;", "", "<set-?>", "c", "Z", "d", "()Z", "isAttached", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class SavedStateHandleController implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final A handle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isAttached;

    public SavedStateHandleController(String key, A handle) {
        C4448t.f(key, "key");
        C4448t.f(handle, "handle");
        this.key = key;
        this.handle = handle;
    }

    public final void a(a registry, AbstractC2335h lifecycle) {
        C4448t.f(registry, "registry");
        C4448t.f(lifecycle, "lifecycle");
        if (this.isAttached) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.isAttached = true;
        lifecycle.a(this);
        registry.h(this.key, this.handle.getSavedStateProvider());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final A getHandle() {
        return this.handle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    @Override // androidx.p013lifecycle.InterfaceC2338k
    public void h(InterfaceC2340m source, AbstractC2335h.a event) {
        C4448t.f(source, "source");
        C4448t.f(event, "event");
        if (event == AbstractC2335h.a.ON_DESTROY) {
            this.isAttached = false;
            source.getLifecycle().c(this);
        }
    }
}
