package Xa;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\t*\f\b\u0007\u0010\n\"\u00020\u00012\u00020\u0001¨\u0006\u000b"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "LXa/n0;", "c", "(Ljava/util/concurrent/ExecutorService;)LXa/n0;", "Ljava/util/concurrent/Executor;", "LXa/I;", "b", "(Ljava/util/concurrent/Executor;)LXa/I;", "a", "(LXa/I;)Ljava/util/concurrent/Executor;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0555p0 {
    public static final Executor a(I i) {
        Executor executor;
        AbstractC0551n0 abstractC0551n0 = i instanceof AbstractC0551n0 ? (AbstractC0551n0) i : null;
        return (abstractC0551n0 == null || (executor = abstractC0551n0.getExecutor()) == null) ? new Z(i) : executor;
    }

    public static final I b(Executor executor) {
        I i;
        Z z = executor instanceof Z ? (Z) executor : null;
        return (z == null || (i = z.dispatcher) == null) ? new C0553o0(executor) : i;
    }

    public static final AbstractC0551n0 c(ExecutorService executorService) {
        return new C0553o0(executorService);
    }
}
