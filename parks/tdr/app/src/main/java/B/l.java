package B;

import androidx.camera.core.impl.v;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface l extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<Executor> f156d = androidx.camera.core.impl.k.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor V(Executor executor) {
        return (Executor) g(f156d, executor);
    }
}
