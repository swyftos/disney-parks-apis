package wj;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yj.a2;
import yj.ml;
import yj.s9;
import yj.u8;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lwj/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ ml a;

    public a(ml mlVar) {
        this.a = mlVar;
    }

    public final void onStart(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.i;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.FOREGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
    }

    public final void onStop(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.i;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.BACKGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
        this.a.p();
    }
}
