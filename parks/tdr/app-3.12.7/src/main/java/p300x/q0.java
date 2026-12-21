package p300x;

import android.util.Size;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.w;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p261u.InterfaceC5142n;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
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

    w h(InterfaceC5142n interfaceC5142n, f0 f0Var);

    int i(boolean z10, w0 w0Var, a aVar);

    void j(k kVar);

    default int k(k kVar, w0 w0Var, a aVar) {
        return -1;
    }

    /* JADX INFO: compiled from: SessionProcessor.java */
    public interface a {
        default void a(int i10) {
        }

        default void b(int i10) {
        }

        default void e(int i10) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }

        default void onCaptureSequenceAborted(int i10) {
        }

        default void c(int i10, long j10) {
        }

        default void d(long j10, int i10, r rVar) {
        }
    }
}
