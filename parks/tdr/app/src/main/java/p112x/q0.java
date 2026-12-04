package p112x;

import android.util.Size;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p098u.InterfaceC1393n;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface q0 {
    void a();

    void b();

    void c();

    default Set<Integer> d() {
        return Collections.EMPTY_SET;
    }

    int e(w0 w0Var, a aVar);

    void f(l0 l0Var);

    default Map<Integer, List<Size>> g(Size size) {
        return Collections.EMPTY_MAP;
    }

    w h(InterfaceC1393n interfaceC1393n, f0 f0Var);

    int i(boolean z4, w0 w0Var, a aVar);

    void j(k kVar);

    default int k(k kVar, w0 w0Var, a aVar) {
        return -1;
    }

    /* JADX INFO: compiled from: SessionProcessor.java */
    public interface a {
        default void a(int i5) {
        }

        default void b(int i5) {
        }

        default void e(int i5) {
        }

        default void onCaptureProcessProgressed(int i5) {
        }

        default void onCaptureSequenceAborted(int i5) {
        }

        default void c(int i5, long j5) {
        }

        default void d(long j5, int i5, r rVar) {
        }
    }
}
