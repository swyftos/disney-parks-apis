package xa0;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class l0 extends i0 {
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ i0 c;
    final /* synthetic */ s0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l0(s0 s0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, i0 i0Var) {
        super(taskCompletionSource);
        this.d = s0Var;
        this.b = taskCompletionSource2;
        this.c = i0Var;
    }

    @Override // xa0.i0
    public final void a() {
        synchronized (this.d.f) {
            try {
                s0.n(this.d, this.b);
                if (this.d.k.getAndIncrement() > 0) {
                    this.d.b.d("Already connected to the service.", new Object[0]);
                }
                s0.p(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
