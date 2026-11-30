package androidx.p000work;

import androidx.view.m0;
import com.disney.wdpro.analytics.f;
import com.google.common.util.concurrent.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/work/f0;", "Landroidx/work/e0;", "Landroidx/lifecycle/m0;", "Landroidx/work/e0$b;", f.KEY_TRACK_STATE, "Lcom/google/common/util/concurrent/p;", "Landroidx/work/e0$b$c;", "future", "<init>", "(Landroidx/lifecycle/m0;Lcom/google/common/util/concurrent/p;)V", "c", "Landroidx/lifecycle/m0;", "d", "Lcom/google/common/util/concurrent/p;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class f0 implements e0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final m0<e0.b> state;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final p<e0.b.c> future;

    public f0(@NotNull m0<e0.b> m0Var, @NotNull p<e0.b.c> pVar) {
        Intrinsics.checkNotNullParameter(m0Var, f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(pVar, "future");
        this.state = m0Var;
        this.future = pVar;
    }
}
