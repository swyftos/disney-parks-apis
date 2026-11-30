package en0;

import bn0.m;
import com.disney.wdpro.dash.dao.f0;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Len0/k;", "Lkotlinx/coroutines/l0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "dispatchYield", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatch", "", "parallelism", "", f0.NAME_PROPERTY, "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/l0;", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k extends l0 {

    @NotNull
    public static final k f = new k();

    private k() {
    }

    @Override // kotlinx.coroutines.l0
    public void dispatch(@NotNull CoroutineContext context, @NotNull Runnable block) {
        c.l.Q(block, true, false);
    }

    @Override // kotlinx.coroutines.l0
    public void dispatchYield(@NotNull CoroutineContext context, @NotNull Runnable block) {
        c.l.Q(block, true, true);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    public l0 limitedParallelism(int parallelism, @Nullable String name) {
        m.a(parallelism);
        return parallelism >= j.d ? m.b(this, name) : super.limitedParallelism(parallelism, name);
    }

    @Override // kotlinx.coroutines.l0
    @NotNull
    /* JADX INFO: renamed from: toString */
    public String getCom.disney.wdpro.dash.dao.f0.NAME_PROPERTY java.lang.String() {
        return "Dispatchers.IO";
    }
}
