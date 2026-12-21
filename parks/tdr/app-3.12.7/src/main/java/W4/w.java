package W4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class w<TResult, TContinuationResult> implements InterfaceC1999g<TContinuationResult>, InterfaceC1998f, InterfaceC1996d, H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1995c f12711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f12712c;

    public w(Executor executor, InterfaceC1995c interfaceC1995c, N n10) {
        this.f12710a = executor;
        this.f12711b = interfaceC1995c;
        this.f12712c = n10;
    }

    @Override // W4.InterfaceC1996d
    public final void a() {
        this.f12712c.w();
    }

    @Override // W4.InterfaceC1998f
    public final void b(Exception exc) {
        this.f12712c.u(exc);
    }

    @Override // W4.H
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // W4.H
    public final void d(AbstractC2002j abstractC2002j) {
        this.f12710a.execute(new v(this, abstractC2002j));
    }

    @Override // W4.InterfaceC1999g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f12712c.v(tcontinuationresult);
    }
}
