package n6;

import android.media.AudioDeviceInfo;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.ByteBuffer;
import m6.k2;

/* JADX INFO: loaded from: classes13.dex */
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
        default void a(a aVar) {
        }

        default void b(a aVar) {
        }

        default void c() {
        }

        default void d() {
        }

        default void e() {
        }

        default void onAudioSessionIdChanged(int i) {
        }

        default void onAudioSinkError(Exception exc) {
        }

        default void onOffloadBufferEmptying() {
        }

        default void onPositionAdvancing(long j) {
        }

        void onPositionDiscontinuity();

        void onSkipSilenceEnabledChanged(boolean z);

        void onUnderrun(int i, long j, long j2);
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

    boolean a(androidx.media3.common.a aVar);

    void b(e6.y yVar);

    default void c(k2 k2Var) {
    }

    default void d(h6.g gVar) {
    }

    void disableTunneling();

    default void e(int i, int i2) {
    }

    void enableTunnelingV21();

    long f();

    void flush();

    default void g(int i) {
    }

    long getCurrentPositionUs(boolean z);

    e6.y getPlaybackParameters();

    void h(e6.d dVar);

    boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) throws f, c;

    void handleDiscontinuity();

    boolean hasPendingData();

    default void i(int i) {
    }

    boolean isEnded();

    void j(androidx.media3.common.a aVar, int i, int[] iArr) throws b;

    default void k(n6.f fVar) {
        throw new UnsupportedOperationException("AudioSink doesn't support setAudioOutputProvider");
    }

    int l(androidx.media3.common.a aVar);

    default n6.d m(androidx.media3.common.a aVar) {
        return n6.d.d;
    }

    void n(e6.c cVar);

    void o(d dVar);

    default void p(long j) {
    }

    void pause();

    void play();

    void playToEndOfStream() throws f;

    default void release() {
    }

    void reset();

    void setAudioSessionId(int i);

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    void setSkipSilenceEnabled(boolean z);

    void setVolume(float f2);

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
            sb.append(z ? " (recoverable)" : ResidentOffersDataFactory.EMPTY_STRING);
            this(sb.toString(), i, aVar, z, exc);
        }
    }
}
