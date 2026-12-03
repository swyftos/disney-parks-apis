package androidx.p005lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/SavedStateHandleAttacher;", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/C;", "provider", "<init>", "(Landroidx/lifecycle/C;)V", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "a", "Landroidx/lifecycle/C;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class SavedStateHandleAttacher implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C provider;

    public SavedStateHandleAttacher(C c5) {
        t.f(c5, "provider");
        this.provider = c5;
    }

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m source, AbstractC0862h.a event) {
        t.f(source, "source");
        t.f(event, "event");
        if (event == AbstractC0862h.a.ON_CREATE) {
            source.getLifecycle().c(this);
            this.provider.d();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
