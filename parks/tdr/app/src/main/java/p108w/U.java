package p108w;

import G.B;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Objects;
import p098u.H;
import p112x.w0;
import p117y.h;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class U implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f20485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    n.a[] f20486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H f20487f;

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f20490c;

        a(int i5, int i6, ByteBuffer byteBuffer) {
            this.f20488a = i5;
            this.f20489b = i6;
            this.f20490c = byteBuffer;
        }

        @Override // androidx.camera.core.n.a
        public int a() {
            return this.f20488a;
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer b() {
            return this.f20490c;
        }

        @Override // androidx.camera.core.n.a
        public int c() {
            return this.f20489b;
        }
    }

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class b implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f20493c;

        b(long j5, int i5, Matrix matrix) {
            this.f20491a = j5;
            this.f20492b = i5;
            this.f20493c = matrix;
        }

        @Override // p098u.H
        public void a(h.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // p098u.H
        public w0 b() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // p098u.H
        public long c() {
            return this.f20491a;
        }

        @Override // p098u.H
        public int d() {
            return this.f20492b;
        }
    }

    public U(B<Bitmap> b5) {
        this(b5.c(), b5.b(), b5.f(), b5.g(), b5.a().c());
    }

    private void a() {
        synchronized (this.f20482a) {
            p062m0.h.j(this.f20486e != null, "The image is closed.");
        }
    }

    private static H c(long j5, int i5, Matrix matrix) {
        return new b(j5, i5, matrix);
    }

    private static n.a h(ByteBuffer byteBuffer, int i5, int i6) {
        return new a(i5, i6, byteBuffer);
    }

    @Override // androidx.camera.core.n
    public H J0() {
        H h5;
        synchronized (this.f20482a) {
            a();
            h5 = this.f20487f;
        }
        return h5;
    }

    @Override // androidx.camera.core.n
    public void N(Rect rect) {
        synchronized (this.f20482a) {
            try {
                a();
                if (rect != null) {
                    this.f20485d.set(rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        synchronized (this.f20482a) {
            a();
        }
        return null;
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f20482a) {
            a();
            this.f20486e = null;
        }
    }

    @Override // androidx.camera.core.n
    public int e() {
        synchronized (this.f20482a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.n
    public int g() {
        int i5;
        synchronized (this.f20482a) {
            a();
            i5 = this.f20484c;
        }
        return i5;
    }

    @Override // androidx.camera.core.n
    public n.a[] g0() {
        n.a[] aVarArr;
        synchronized (this.f20482a) {
            a();
            n.a[] aVarArr2 = this.f20486e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.n
    public int j() {
        int i5;
        synchronized (this.f20482a) {
            a();
            i5 = this.f20483b;
        }
        return i5;
    }

    public U(Bitmap bitmap, Rect rect, int i5, Matrix matrix, long j5) {
        this(ImageUtil.e(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i5, matrix, j5);
    }

    public U(ByteBuffer byteBuffer, int i5, int i6, int i7, Rect rect, int i8, Matrix matrix, long j5) {
        this.f20482a = new Object();
        this.f20483b = i6;
        this.f20484c = i7;
        this.f20485d = rect;
        this.f20487f = c(j5, i8, matrix);
        byteBuffer.rewind();
        this.f20486e = new n.a[]{h(byteBuffer, i6 * i5, i5)};
    }
}
