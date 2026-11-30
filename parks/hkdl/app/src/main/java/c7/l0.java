package c7;

import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import x5.m0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface l0 {

    public interface a {
        public static final a a = new C0064a();

        /* JADX INFO: renamed from: c7.l0$a$a, reason: collision with other inner class name */
        class C0064a implements a {
            C0064a() {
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

    void d(long j, long j2) throws c;

    void e(t tVar);

    void f();

    void g(a aVar, Executor executor);

    boolean h(androidx.media3.common.a aVar) throws c;

    void i();

    boolean isEnded();

    boolean isInitialized();

    Surface j();

    void k();

    void l();

    void m(int i);

    void n(int i, androidx.media3.common.a aVar, long j, int i2, List<Object> list);

    void o(long j);

    void p(List<Object> list);

    boolean q(boolean z);

    void r(Surface surface, z5.h0 h0Var);

    void release();

    void s(float f);

    void t();

    void u(boolean z);

    void v(boolean z);

    boolean w(long j, b bVar);
}
