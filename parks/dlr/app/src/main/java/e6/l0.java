package e6;

import android.content.Context;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
public interface l0 {

    public interface a {
        l0 a(Context context, g gVar, j jVar, b bVar, Executor executor, long j, boolean z);
    }

    public interface b {
    }

    void b();

    boolean c(int i);

    Surface d(int i);

    void e(c0 c0Var);

    void f(int i, int i2, androidx.media3.common.a aVar, List<Object> list, long j);

    void flush();

    void g(List<Object> list);

    void h(long j);

    void i(i0 i0Var);

    void initialize() throws j0;

    int j(int i);

    void k(int i) throws j0;

    void release();
}
