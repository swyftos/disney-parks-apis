package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G<TResult, TContinuationResult> implements InterfaceC1999g<TContinuationResult>, InterfaceC1998f, InterfaceC1996d, H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2001i f12672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f12673c;

    public G(Executor executor, InterfaceC2001i interfaceC2001i, N n10) {
        this.f12671a = executor;
        this.f12672b = interfaceC2001i;
        this.f12673c = n10;
    }

    @Override // W4.InterfaceC1996d
    public final void a() {
        this.f12673c.w();
    }

    @Override // W4.InterfaceC1998f
    public final void b(Exception exc) {
        this.f12673c.u(exc);
    }

    @Override // W4.H
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        this.f12671a.execute(new F(this, abstractC2002j));
    }

    @Override // W4.InterfaceC1999g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f12673c.v(tcontinuationresult);
    }
}
