package androidx.media3.common.audio;

import J0.r;
import M0.G;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p254t5.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f19197a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f19198a;

        public UnhandledAudioFormatException(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public UnhandledAudioFormatException(String str, a aVar) {
            super(str + " " + aVar);
            this.f19198a = aVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f19199e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19203d;

        public a(r rVar) {
            this(rVar.f3440C, rVar.f3439B, rVar.f3441D);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f19200a == aVar.f19200a && this.f19201b == aVar.f19201b && this.f19202c == aVar.f19202c;
        }

        public int hashCode() {
            return k.b(Integer.valueOf(this.f19200a), Integer.valueOf(this.f19201b), Integer.valueOf(this.f19202c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f19200a + ", channelCount=" + this.f19201b + ", encoding=" + this.f19202c + ']';
        }

        public a(int i10, int i11, int i12) {
            this.f19200a = i10;
            this.f19201b = i11;
            this.f19202c = i12;
            this.f19203d = G.C0(i12) ? G.f0(i12, i11) : -1;
        }
    }

    boolean a();

    void b();

    boolean d();

    ByteBuffer e();

    void f(ByteBuffer byteBuffer);

    void flush();

    void g();

    a h(a aVar) throws UnhandledAudioFormatException;
}
