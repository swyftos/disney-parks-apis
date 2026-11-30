package h6;

import android.media.AudioDeviceInfo;
import g6.k2;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface e {

    public interface a {
        void a(long j);

        void b();

        void c();

        void d();

        void e();
    }

    public static final class b extends Exception {
        public final int a;
        public final boolean b;

        public b(int i, boolean z) {
            super("AudioOutput write failed: " + i);
            this.b = z;
            this.a = i;
        }
    }

    void b(x5.y yVar);

    x5.y c();

    void d(float f);

    void f(int i, int i2);

    default void g(k2 k2Var) {
    }

    int getAudioSessionId();

    long h();

    boolean i();

    void j(int i);

    void k();

    boolean l(ByteBuffer byteBuffer, int i, long j) throws b;

    void m(a aVar);

    int n();

    void o(float f);

    boolean p();

    void pause();

    void play();

    long q();

    void release();

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void stop();
}
