package wh;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yj.xd;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lwh/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ xd a;

    public a(xd xdVar) {
        this.a = xdVar;
    }

    public final void onStop(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        e0Var.getLifecycle().d(this);
        this.a.a();
    }
}
