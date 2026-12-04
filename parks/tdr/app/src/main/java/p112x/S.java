package p112x;

import android.view.Surface;
import androidx.camera.core.n;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface S {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    public interface a {
        void a(S s5);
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
