package s6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class q implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
