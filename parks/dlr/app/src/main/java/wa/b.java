package wa;

import java.util.concurrent.Executor;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.v1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface b {
    default l0 a() {
        return v1.b(d());
    }

    default void b(Runnable runnable) {
        d().execute(runnable);
    }

    Executor c();

    a d();
}
