package h6;

import android.media.AudioDeviceInfo;
import g6.k2;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface v {

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final boolean d;
        public final boolean e;
        public final int f;

        public a(int i, int i2, int i3, boolean z, boolean z2, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = z;
            this.e = z2;
            this.f = i4;
        }
    }

    public interface d {
        default void a(long j) {
        }

        default void b(a aVar) {
        }

        default void c(Exception exc) {
        }

        default void d(a aVar) {
        }

        default void e() {
        }

        void f(int i, long j, long j2);

        default void g() {
        }

        default void h() {
        }

        void i();

        default void j() {
        }

        default void onAudioSessionIdChanged(int i) {
        }

        void onSkipSilenceEnabledChanged(boolean z);
    }

    public static final class e extends Exception {
        public final long a;
        public final long b;

        public e(long j, long j2) {
            super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
            this.a = j;
            this.b = j2;
        }
    }

    public static final class f extends Exception {
        public final int a;
        public final boolean b;
        public final androidx.media3.common.a c;

        public f(int i, androidx.media3.common.a aVar, boolean z) {
            super("AudioTrack write failed: " + i);
            this.b = z;
            this.a = i;
            this.c = aVar;
        }
    }

    void A(boolean z);

    boolean a(androidx.media3.common.a aVar);

    void b(x5.y yVar);

    x5.y c();

    void d(float f2);

    default void e(z5.i iVar) {
    }

    default void f(int i, int i2) {
    }

    void flush();

    default void g(k2 k2Var) {
    }

    long h();

    default void i(int i) {
    }

    boolean isEnded();

    void j();

    default void k(int i) {
    }

    void l(androidx.media3.common.a aVar, int i, int[] iArr) throws b;

    void m();

    void n(x5.c cVar);

    int o(androidx.media3.common.a aVar);

    void p(d dVar);

    void pause();

    void play();

    default h6.d q(androidx.media3.common.a aVar) {
        return h6.d.d;
    }

    boolean r();

    default void release() {
    }

    void reset();

    void s(int i);

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    default void t(h6.f fVar) {
        throw new UnsupportedOperationException("AudioSink doesn't support setAudioOutputProvider");
    }

    void u(x5.d dVar);

    boolean v(ByteBuffer byteBuffer, long j, int i) throws c, f;

    void w() throws f;

    long x(boolean z);

    default void y(long j) {
    }

    void z();

    public static final class b extends Exception {
        public final androidx.media3.common.a a;

        public b(Throwable th2, androidx.media3.common.a aVar) {
            super(th2);
            this.a = aVar;
        }

        public b(String str, androidx.media3.common.a aVar) {
            super(str);
            this.a = aVar;
        }
    }

    public static final class c extends Exception {
        public final int a;
        public final boolean b;
        public final androidx.media3.common.a c;

        public c(String str, int i, androidx.media3.common.a aVar, boolean z, Throwable th2) {
            super(str, th2);
            this.a = i;
            this.b = z;
            this.c = aVar;
        }

        public c(int i, int i2, int i3, int i4, int i5, androidx.media3.common.a aVar, boolean z, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(")");
            sb.append(" ");
            sb.append(aVar);
            sb.append(z ? " (recoverable)" : "");
            this(sb.toString(), i, aVar, z, exc);
        }
    }
}
