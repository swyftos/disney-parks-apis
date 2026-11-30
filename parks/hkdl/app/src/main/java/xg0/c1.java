package xg0;

import android.os.Handler;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c1 implements i {
    public final Handler a = new Handler();

    @Override // xg0.i
    public final Handler a() {
        return this.a;
    }

    @Override // xg0.i
    public final void b(Runnable runnable) {
        this.a.post(runnable);
    }
}
