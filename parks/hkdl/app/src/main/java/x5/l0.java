package x5;

import android.content.Context;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface l0 {

    public interface a {
        l0 a(Context context, g gVar, j jVar, b bVar, Executor executor, long j6, boolean z6);
    }

    public interface b {
    }

    boolean a(int i6);

    void b();

    Surface c(int i6);

    void d(int i6, int i7, androidx.media3.common.a aVar, List<Object> list, long j6);

    void e(List<Object> list);

    void f(long j6);

    void flush();

    int g(int i6);

    void h(int i6) throws j0;

    void i(i0 i0Var);

    void initialize() throws j0;

    void j(c0 c0Var);

    void release();
}
