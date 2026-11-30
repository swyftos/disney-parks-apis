package l6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class w implements Executor {
    public final /* synthetic */ h6.p a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
