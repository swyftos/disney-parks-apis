package B;

import androidx.camera.core.impl.v;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface l extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.camera.core.impl.k.a<Executor> f430d = androidx.camera.core.impl.k.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor V(Executor executor) {
        return (Executor) g(f430d, executor);
    }
}
