package androidx.media3.common.audio;

import K0.r;
import N0.G;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import u5.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f9845a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f9846a;

        public UnhandledAudioFormatException(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public UnhandledAudioFormatException(String str, a aVar) {
            super(str + " " + aVar);
            this.f9846a = aVar;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f9847e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f9851d;

        public a(r rVar) {
            this(rVar.f1885C, rVar.f1884B, rVar.f1886D);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9848a == aVar.f9848a && this.f9849b == aVar.f9849b && this.f9850c == aVar.f9850c;
        }

        public int hashCode() {
            return k.b(new Object[]{Integer.valueOf(this.f9848a), Integer.valueOf(this.f9849b), Integer.valueOf(this.f9850c)});
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f9848a + ", channelCount=" + this.f9849b + ", encoding=" + this.f9850c + ']';
        }

        public a(int i5, int i6, int i7) {
            this.f9848a = i5;
            this.f9849b = i6;
            this.f9850c = i7;
            this.f9851d = G.C0(i7) ? G.f0(i7, i6) : -1;
        }
    }

    boolean a();

    void c();

    boolean d();

    ByteBuffer e();

    void f(ByteBuffer byteBuffer);

    void flush();

    void g();

    a h(a aVar) throws UnhandledAudioFormatException;
}
