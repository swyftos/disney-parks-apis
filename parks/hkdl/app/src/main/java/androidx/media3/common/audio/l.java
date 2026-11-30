package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f8807a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f8808e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f8812d;

        public a(androidx.media3.common.a aVar) {
            this(aVar.H, aVar.G, aVar.I);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8809a == aVar.f8809a && this.f8810b == aVar.f8810b && this.f8811c == aVar.f8811c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f8809a), Integer.valueOf(this.f8810b), Integer.valueOf(this.f8811c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f8809a + ", channelCount=" + this.f8810b + ", encoding=" + this.f8811c + ']';
        }

        public a(int i6, int i7, int i8) {
            this.f8809a = i6;
            this.f8810b = i7;
            this.f8811c = i8;
            this.f8812d = t0.J0(i8) ? t0.n0(i8, i7) : -1;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f8813b = new b(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f8814a;

        public b(long j6) {
            com.google.common.base.p.d(j6 >= 0);
            this.f8814a = j6;
        }
    }

    public static final class c extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f8815a;

        public c(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public c(String str, a aVar) {
            super(str + " " + aVar);
            this.f8815a = aVar;
        }
    }

    a configure(a aVar) throws c;

    @Deprecated
    default void flush() {
        throw new IllegalStateException("AudioProcessor must implement at least one #flush() overload.");
    }

    default long getDurationAfterProcessorApplied(long j6) {
        return j6;
    }

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();

    default void flush(b bVar) {
        flush();
    }
}
