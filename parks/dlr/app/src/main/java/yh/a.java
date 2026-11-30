package yh;

import ak.xd;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lyh/a;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements DefaultLifecycleObserver {
    public final /* synthetic */ xd a;

    public a(xd xdVar) {
        this.a = xdVar;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        e0Var.getLifecycle().d(this);
        this.a.a();
    }
}
