package androidx.media3.decoder;

import K0.r;
import K0.v;
import Q0.a;
import Q0.c;
import com.disney.id.android.Guest;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f9964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f9965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f9966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f9969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9971i;

    public static final class InsufficientCapacityException extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9973b;

        public InsufficientCapacityException(int i5, int i6) {
            super("Buffer too small (" + i5 + " < " + i6 + ")");
            this.f9972a = i5;
            this.f9973b = i6;
        }
    }

    static {
        v.a("media3.decoder");
    }

    public DecoderInputBuffer(int i5) {
        this(i5, 0);
    }

    private ByteBuffer s(int i5) {
        int i6 = this.f9970h;
        if (i6 == 1) {
            return ByteBuffer.allocate(i5);
        }
        if (i6 == 2) {
            return ByteBuffer.allocateDirect(i5);
        }
        ByteBuffer byteBuffer = this.f9966d;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i5);
    }

    public static DecoderInputBuffer w() {
        return new DecoderInputBuffer(0);
    }

    @Override // Q0.a
    public void k() {
        super.k();
        ByteBuffer byteBuffer = this.f9966d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f9969g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f9967e = false;
    }

    @EnsuresNonNull({Guest.DATA})
    public void t(int i5) {
        int i6 = i5 + this.f9971i;
        ByteBuffer byteBuffer = this.f9966d;
        if (byteBuffer == null) {
            this.f9966d = s(i6);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i7 = i6 + iPosition;
        if (iCapacity >= i7) {
            this.f9966d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferS = s(i7);
        byteBufferS.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferS.put(byteBuffer);
        }
        this.f9966d = byteBufferS;
    }

    public final void u() {
        ByteBuffer byteBuffer = this.f9966d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f9969g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean v() {
        return l(1073741824);
    }

    @EnsuresNonNull({"supplementalData"})
    public void x(int i5) {
        ByteBuffer byteBuffer = this.f9969g;
        if (byteBuffer == null || byteBuffer.capacity() < i5) {
            this.f9969g = ByteBuffer.allocate(i5);
        } else {
            this.f9969g.clear();
        }
    }

    public DecoderInputBuffer(int i5, int i6) {
        this.f9965c = new c();
        this.f9970h = i5;
        this.f9971i = i6;
    }
}
