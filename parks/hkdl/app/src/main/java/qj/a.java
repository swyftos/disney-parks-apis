package qj;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import xi.c;
import yj.ic;
import yj.yc;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lqj/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ yc a;

    public a(yc ycVar) {
        this.a = ycVar;
    }

    public final void onStop(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        super.onStop(e0Var);
        yc ycVar = this.a;
        ycVar.getClass();
        if (c.a(ni.a.INSTANCE.a(), "log_monitoring")) {
            i.d(ycVar.c, (CoroutineContext) null, (r0) null, new ic(ycVar, null), 3, (Object) null);
        }
    }
}
