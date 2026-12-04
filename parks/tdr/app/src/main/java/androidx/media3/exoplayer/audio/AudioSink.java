package androidx.media3.exoplayer.audio;

import K0.C0396c;
import K0.C0398e;
import K0.r;
import K0.z;
import N0.InterfaceC0576c;
import S0.u1;
import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f10279c;

        public InitializationException(int i5, int i6, int i7, int i8, r rVar, boolean z4, Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i5);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i6);
            sb.append(", ");
            sb.append(i7);
            sb.append(", ");
            sb.append(i8);
            sb.append(")");
            sb.append(" ");
            sb.append(rVar);
            sb.append(z4 ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.f10277a = i5;
            this.f10278b = z4;
            this.f10279c = rVar;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10281b;

        public UnexpectedDiscontinuityException(long j5, long j6) {
            super("Unexpected audio track timestamp discontinuity: expected " + j6 + ", got " + j5);
            this.f10280a = j5;
            this.f10281b = j6;
        }
    }

    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f10284c;

        public WriteException(int i5, r rVar, boolean z4) {
            super("AudioTrack write failed: " + i5);
            this.f10283b = z4;
            this.f10282a = i5;
            this.f10284c = rVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f10289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10290f;

        public a(int i5, int i6, int i7, boolean z4, boolean z5, int i8) {
            this.f10285a = i5;
            this.f10286b = i6;
            this.f10287c = i7;
            this.f10288d = z4;
            this.f10289e = z5;
            this.f10290f = i8;
        }
    }

    void B();

    int C(r rVar);

    void D(boolean z4);

    boolean b(r rVar);

    void c();

    boolean d();

    void e(C0398e c0398e);

    void flush();

    boolean g();

    void h(int i5);

    void i(b bVar);

    void k();

    void l(r rVar, int i5, int[] iArr) throws ConfigurationException;

    void m();

    void n(C0396c c0396c);

    z o();

    boolean p(ByteBuffer byteBuffer, long j5, int i5) throws WriteException, InitializationException;

    void q() throws WriteException;

    default d r(r rVar) {
        return d.f10425d;
    }

    long u(boolean z4);

    void w();

    void x(float f5);

    void y();

    void z(z zVar);

    public static final class ConfigurationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f10276a;

        public ConfigurationException(Throwable th, r rVar) {
            super(th);
            this.f10276a = rVar;
        }

        public ConfigurationException(String str, r rVar) {
            super(str);
            this.f10276a = rVar;
        }
    }

    public interface b {
        void d(boolean z4);

        void h(int i5, long j5, long j6);

        void j();

        default void f() {
        }

        default void g() {
        }

        default void i() {
        }

        default void k() {
        }

        default void a(long j5) {
        }

        default void b(a aVar) {
        }

        default void c(a aVar) {
        }

        default void e(Exception exc) {
        }
    }

    default void a() {
    }

    default void A(u1 u1Var) {
    }

    default void f(AudioDeviceInfo audioDeviceInfo) {
    }

    default void j(int i5) {
    }

    default void t(InterfaceC0576c interfaceC0576c) {
    }

    default void v(long j5) {
    }

    default void s(int i5, int i6) {
    }
}
