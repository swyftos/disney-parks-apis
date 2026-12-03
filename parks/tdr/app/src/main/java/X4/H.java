package X4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class H<TResult, TContinuationResult> implements InterfaceC0763g<TContinuationResult>, InterfaceC0762f, InterfaceC0760d, I {
    private final Executor a;
    private final InterfaceC0765i b;
    private final O c;

    public H(Executor executor, InterfaceC0765i interfaceC0765i, O o) {
        this.a = executor;
        this.b = interfaceC0765i;
        this.c = o;
    }

    @Override // X4.InterfaceC0760d
    public final void a() {
        this.c.w();
    }

    @Override // X4.InterfaceC0762f
    public final void b(Exception exc) {
        this.c.u(exc);
    }

    @Override // X4.I
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // X4.I
    public final void d(AbstractC0766j abstractC0766j) {
        this.a.execute(new G(this, abstractC0766j));
    }

    @Override // X4.InterfaceC0763g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.v(tcontinuationresult);
    }
}
