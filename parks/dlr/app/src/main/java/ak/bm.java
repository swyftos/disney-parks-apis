package ak;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class bm {

    @NotNull
    public final gj.t a;

    @NotNull
    public final Handler b;
    public long c;
    public long d;

    public bm(@NotNull gj.t tVar, @NotNull Handler handler, long j) {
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
