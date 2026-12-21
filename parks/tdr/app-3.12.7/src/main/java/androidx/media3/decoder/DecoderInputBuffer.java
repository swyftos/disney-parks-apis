package androidx.media3.decoder;

import J0.r;
import J0.v;
import P0.a;
import P0.c;
import com.disney.id.android.Guest;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f19316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f19317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f19318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f19321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f19322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f19323i;

    public static final class InsufficientCapacityException extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f19325b;

        public InsufficientCapacityException(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f19324a = i10;
            this.f19325b = i11;
        }
    }

    static {
        v.a("media3.decoder");
    }

    public DecoderInputBuffer(int i10) {
        this(i10, 0);
    }

    private ByteBuffer s(int i10) {
        int i11 = this.f19322h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f19318d;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static DecoderInputBuffer w() {
        return new DecoderInputBuffer(0);
    }

    @Override // P0.a
    public void k() {
        super.k();
        ByteBuffer byteBuffer = this.f19318d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f19321g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f19319e = false;
    }

    @EnsuresNonNull({Guest.DATA})
    public void t(int i10) {
        int i11 = i10 + this.f19323i;
        ByteBuffer byteBuffer = this.f19318d;
        if (byteBuffer == null) {
            this.f19318d = s(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f19318d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferS = s(i12);
        byteBufferS.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferS.put(byteBuffer);
        }
        this.f19318d = byteBufferS;
    }

    public final void u() {
        ByteBuffer byteBuffer = this.f19318d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f19321g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean v() {
        return l(1073741824);
    }

    @EnsuresNonNull({"supplementalData"})
    public void x(int i10) {
        ByteBuffer byteBuffer = this.f19321g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f19321g = ByteBuffer.allocate(i10);
        } else {
            this.f19321g.clear();
        }
    }

    public DecoderInputBuffer(int i10, int i11) {
        this.f19317c = new c();
        this.f19322h = i10;
        this.f19323i = i11;
    }
}
