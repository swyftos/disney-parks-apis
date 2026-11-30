package yj;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class bm {
    public final ej.t a;
    public final Handler b;
    public long c;
    public long d;

    public bm(ej.t tVar, Handler handler, long j) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(handler, "uiHandler");
        this.a = tVar;
        this.b = handler;
        this.c = j;
    }

    public final void a(Runnable runnable, long j) {
        if (this.a.a() - this.d > j) {
            this.d = this.a.a();
            this.b.post(runnable);
        }
    }
}
