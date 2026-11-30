package h7;

import android.view.Surface;
import e6.m0;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface l0 {

    public interface a {
        public static final a a = new C0214a();

        /* JADX INFO: renamed from: h7.l0$a$a, reason: collision with other inner class name */
        class C0214a implements a {
            C0214a() {
            }
        }

        default void a() {
        }

        default void b() {
        }

        default void c() {
        }

        default void onVideoSizeChanged(m0 m0Var) {
        }
    }

    public interface b {
        void a();

        void b(long j);
    }

    public static final class c extends Exception {
        public final androidx.media3.common.a a;

        public c(Throwable th2, androidx.media3.common.a aVar) {
            super(th2);
            this.a = aVar;
        }
    }

    void b();

    void d();

    boolean e(long j, b bVar);

    boolean f(androidx.media3.common.a aVar) throws c;

    void g();

    Surface getInputSurface();

    void h();

    void i();

    boolean isEnded();

    boolean isInitialized();

    void j(int i);

    void k(int i, androidx.media3.common.a aVar, long j, int i2, List<Object> list);

    void l(long j);

    void m(List<Object> list);

    boolean n(boolean z);

    void o(a aVar, Executor executor);

    void p();

    void q(boolean z);

    void r(boolean z);

    void release();

    void render(long j, long j2) throws c;

    void s(t tVar);

    void setPlaybackSpeed(float f);

    void t(Surface surface, h6.e0 e0Var);
}
