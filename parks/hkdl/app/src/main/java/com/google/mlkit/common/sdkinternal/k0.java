package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.Closeable;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class k0 implements Closeable {
    final /* synthetic */ o a;

    /* synthetic */ k0(o oVar, j0 j0Var) {
        this.a = oVar;
        Preconditions.checkState(((Thread) oVar.d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.d.set(null);
        this.a.d();
    }
}
