package p300x;

import android.view.Surface;
import androidx.camera.core.n;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface S {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void a(S s10);
    }

    Surface a();

    n c();

    void close();

    int d();

    void e();

    void f(a aVar, Executor executor);

    int g();

    int h();

    n i();

    int j();
}
