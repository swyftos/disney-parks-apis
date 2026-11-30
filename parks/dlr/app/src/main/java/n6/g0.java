package n6;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final /* synthetic */ class g0 implements Executor {
    public final /* synthetic */ Handler a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
