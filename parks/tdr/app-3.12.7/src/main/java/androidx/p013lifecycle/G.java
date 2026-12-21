package androidx.p013lifecycle;

import android.os.Handler;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/G;", "", "Landroidx/lifecycle/m;", "provider", "<init>", "(Landroidx/lifecycle/m;)V", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "f", "(Landroidx/lifecycle/h$a;)V", "c", "()V", "b", "e", "d", "Landroidx/lifecycle/n;", "a", "Landroidx/lifecycle/n;", "registry", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Landroidx/lifecycle/G$a;", "Landroidx/lifecycle/G$a;", "lastDispatchRunnable", "Landroidx/lifecycle/h;", "()Landroidx/lifecycle/h;", "lifecycle", "lifecycle-service_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2341n registry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a lastDispatchRunnable;

    /* JADX INFO: compiled from: ServiceLifecycleDispatcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/G$a;", "Ljava/lang/Runnable;", "Landroidx/lifecycle/n;", "registry", "Landroidx/lifecycle/h$a;", "event", "<init>", "(Landroidx/lifecycle/n;Landroidx/lifecycle/h$a;)V", "Lza/G;", "run", "()V", "a", "Landroidx/lifecycle/n;", "b", "Landroidx/lifecycle/h$a;", "getEvent", "()Landroidx/lifecycle/h$a;", "", "c", "Z", "wasExecuted", "lifecycle-service_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C2341n registry;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final AbstractC2335h.a event;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean wasExecuted;

        public a(C2341n registry, AbstractC2335h.a event) {
            C4448t.f(registry, "registry");
            C4448t.f(event, "event");
            this.registry = registry;
            this.event = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.wasExecuted) {
                return;
            }
            this.registry.h(this.event);
            this.wasExecuted = true;
        }
    }

    public G(InterfaceC2340m provider) {
        C4448t.f(provider, "provider");
        this.registry = new C2341n(provider);
        this.handler = new Handler();
    }

    private final void f(AbstractC2335h.a event) {
        a aVar = this.lastDispatchRunnable;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.registry, event);
        this.lastDispatchRunnable = aVar2;
        Handler handler = this.handler;
        C4448t.c(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public AbstractC2335h a() {
        return this.registry;
    }

    public void b() {
        f(AbstractC2335h.a.ON_START);
    }

    public void c() {
        f(AbstractC2335h.a.ON_CREATE);
    }

    public void d() {
        f(AbstractC2335h.a.ON_STOP);
        f(AbstractC2335h.a.ON_DESTROY);
    }

    public void e() {
        f(AbstractC2335h.a.ON_START);
    }
}
