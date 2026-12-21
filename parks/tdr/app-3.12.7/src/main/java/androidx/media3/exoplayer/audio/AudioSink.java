package androidx.media3.exoplayer.audio;

import J0.C0884c;
import J0.C0886e;
import J0.r;
import J0.z;
import M0.InterfaceC1468c;
import R0.u1;
import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f19631c;

        public InitializationException(int i10, int i11, int i12, int i13, r rVar, boolean z10, Exception exc) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(")");
            sb2.append(" ");
            sb2.append(rVar);
            sb2.append(z10 ? " (recoverable)" : "");
            super(sb2.toString(), exc);
            this.f19629a = i10;
            this.f19630b = z10;
            this.f19631c = rVar;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f19633b;

        public UnexpectedDiscontinuityException(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f19632a = j10;
            this.f19633b = j11;
        }
    }

    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f19635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r f19636c;

        public WriteException(int i10, r rVar, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f19635b = z10;
            this.f19634a = i10;
            this.f19636c = rVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f19640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f19641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f19642f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f19637a = i10;
            this.f19638b = i11;
            this.f19639c = i12;
            this.f19640d = z10;
            this.f19641e = z11;
            this.f19642f = i13;
        }
    }

    void A();

    void B(boolean z10);

    int D(r rVar);

    void b();

    boolean c(r rVar);

    boolean d();

    boolean f();

    void flush();

    void g(int i10);

    void h(b bVar);

    void j();

    boolean k(ByteBuffer byteBuffer, long j10, int i10) throws WriteException, InitializationException;

    default d l(r rVar) {
        return d.f19777d;
    }

    void m();

    void n(z zVar);

    void o(r rVar, int i10, int[] iArr) throws ConfigurationException;

    z p();

    void q() throws WriteException;

    void r(C0886e c0886e);

    void u(C0884c c0884c);

    long v(boolean z10);

    void x();

    void y();

    void z(float f10);

    public static final class ConfigurationException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f19628a;

        public ConfigurationException(Throwable th, r rVar) {
            super(th);
            this.f19628a = rVar;
        }

        public ConfigurationException(String str, r rVar) {
            super(str);
            this.f19628a = rVar;
        }
    }

    public interface b {
        void e(boolean z10);

        void h(int i10, long j10, long j11);

        void j();

        default void c() {
        }

        default void g() {
        }

        default void i() {
        }

        default void k() {
        }

        default void a(long j10) {
        }

        default void b(a aVar) {
        }

        default void d(a aVar) {
        }

        default void f(Exception exc) {
        }
    }

    default void a() {
    }

    default void C(u1 u1Var) {
    }

    default void e(AudioDeviceInfo audioDeviceInfo) {
    }

    default void i(int i10) {
    }

    default void t(InterfaceC1468c interfaceC1468c) {
    }

    default void w(long j10) {
    }

    default void s(int i10, int i11) {
    }
}
