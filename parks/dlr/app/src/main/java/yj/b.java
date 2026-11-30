package yj;

import ak.a2;
import ak.d5;
import ak.s9;
import ak.u8;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lyj/b;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements DefaultLifecycleObserver {
    public final /* synthetic */ d5 a;

    public b(d5 d5Var) {
        this.a = d5Var;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.l;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.FOREGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        a2 a2Var = this.a.l;
        synchronized (a2Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            u8 u8Var = u8.BACKGROUND;
            a2Var.a.b(new s9(jCurrentTimeMillis, u8Var));
            a2Var.b.f("Session Replay state event added: " + u8Var);
        }
        this.a.p();
    }
}
