package wj;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yj.a2;
import yj.d5;
import yj.s9;
import yj.u8;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lwj/b;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements DefaultLifecycleObserver {
    public final /* synthetic */ d5 a;

    public b(d5 d5Var) {
        this.a = d5Var;
    }

    public final void onStart(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.l;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.FOREGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
    }

    public final void onStop(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.l;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.BACKGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
        this.a.o();
    }
}
