package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class u implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1995c f12706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f12707c;

    public u(Executor executor, InterfaceC1995c interfaceC1995c, N n10) {
        this.f12705a = executor;
        this.f12706b = interfaceC1995c;
        this.f12707c = n10;
    }

    @Override // W4.H
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        this.f12705a.execute(new t(this, abstractC2002j));
    }
}
