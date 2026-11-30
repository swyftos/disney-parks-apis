package e6;

import java.nio.ByteBuffer;
import x5.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f extends e6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.media3.common.a f12203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f12204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f12205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f12207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f12208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f12209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f12210i;

    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12212b;

        public a(int i6, int i7) {
            super("Buffer too small (" + i6 + " < " + i7 + ")");
            this.f12211a = i6;
            this.f12212b = i7;
        }
    }

    static {
        s.a("media3.decoder");
    }

    public f(int i6) {
        this(i6, 0);
    }

    private ByteBuffer r(int i6) {
        int i7 = this.f12209h;
        if (i7 == 1) {
            return ByteBuffer.allocate(i6);
        }
        if (i7 == 2) {
            return ByteBuffer.allocateDirect(i6);
        }
        ByteBuffer byteBuffer = this.f12205d;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i6);
    }

    public static f v() {
        return new f(0);
    }

    @Override // e6.a
    public void g() {
        super.g();
        ByteBuffer byteBuffer = this.f12205d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f12208g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f12206e = false;
    }

    public void s(int i6) {
        int i7 = i6 + this.f12210i;
        ByteBuffer byteBuffer = this.f12205d;
        if (byteBuffer == null) {
            this.f12205d = r(i7);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i8 = i7 + iPosition;
        if (iCapacity >= i8) {
            this.f12205d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferR = r(i8);
        byteBufferR.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferR.put(byteBuffer);
        }
        this.f12205d = byteBufferR;
    }

    public final void t() {
        ByteBuffer byteBuffer = this.f12205d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f12208g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean u() {
        return h(1073741824);
    }

    public void w(int i6) {
        ByteBuffer byteBuffer = this.f12208g;
        if (byteBuffer == null || byteBuffer.capacity() < i6) {
            this.f12208g = ByteBuffer.allocate(i6);
        } else {
            this.f12208g.clear();
        }
    }

    public f(int i6, int i7) {
        this.f12204c = new c();
        this.f12209h = i6;
        this.f12210i = i7;
    }
}
