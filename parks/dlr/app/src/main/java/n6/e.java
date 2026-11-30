package n6;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import m6.k2;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface e {

    public interface a {
        void a();

        void b();

        void c();

        void onPositionAdvancing(long j);

        void onReleased();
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

    void b(e6.y yVar);

    default void c(k2 k2Var) {
    }

    int d();

    void e(int i, int i2);

    boolean f();

    void g(int i);

    int getAudioSessionId();

    e6.y getPlaybackParameters();

    long getPositionUs();

    void h();

    boolean i(ByteBuffer byteBuffer, int i, long j) throws b;

    void j(a aVar);

    void k(float f);

    boolean l();

    long m();

    void pause();

    void play();

    void release();

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void setVolume(float f);

    void stop();
}
