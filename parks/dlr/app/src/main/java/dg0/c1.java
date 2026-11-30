package dg0;

import android.os.Handler;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 implements i {
    public final Handler a = new Handler();

    @Override // dg0.i
    public final Handler a() {
        return this.a;
    }

    @Override // dg0.i
    public final void b(Runnable runnable) {
        this.a.post(runnable);
    }
}
