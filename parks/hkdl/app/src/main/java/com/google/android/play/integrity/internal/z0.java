package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class z0 extends w0 {
    final /* synthetic */ TaskCompletionSource g;
    final /* synthetic */ w0 h;
    final /* synthetic */ f i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z0(f fVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, w0 w0Var) {
        super(taskCompletionSource);
        this.g = taskCompletionSource2;
        this.h = w0Var;
        this.i = fVar;
    }

    @Override // com.google.android.play.integrity.internal.w0
    public final void b() {
        synchronized (this.i.f) {
            try {
                f.o(this.i, this.g);
                if (this.i.l.getAndIncrement() > 0) {
                    this.i.b.d("Already connected to the service.", new Object[0]);
                }
                f.q(this.i, this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
