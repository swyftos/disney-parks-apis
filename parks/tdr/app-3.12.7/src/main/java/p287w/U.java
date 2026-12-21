package p287w;

import G.B;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Objects;
import p261u.H;
import p300x.w0;
import p313y.h;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class U implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f57797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f57799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f57800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    n.a[] f57801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final H f57802f;

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f57803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f57804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f57805c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f57803a = i10;
            this.f57804b = i11;
            this.f57805c = byteBuffer;
        }

        @Override // androidx.camera.core.n.a
        public int a() {
            return this.f57803a;
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer b() {
            return this.f57805c;
        }

        @Override // androidx.camera.core.n.a
        public int c() {
            return this.f57804b;
        }
    }

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class b implements H {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f57806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f57807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f57808c;

        b(long j10, int i10, Matrix matrix) {
            this.f57806a = j10;
            this.f57807b = i10;
            this.f57808c = matrix;
        }

        @Override // p261u.H
        public void a(h.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // p261u.H
        public w0 b() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // p261u.H
        public long c() {
            return this.f57806a;
        }

        @Override // p261u.H
        public int d() {
            return this.f57807b;
        }
    }

    public U(B<Bitmap> b10) {
        this(b10.c(), b10.b(), b10.f(), b10.g(), b10.a().c());
    }

    private void a() {
        synchronized (this.f57797a) {
            p146l0.h.j(this.f57801e != null, "The image is closed.");
        }
    }

    private static H c(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static n.a h(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.n
    public H K0() {
        H h10;
        synchronized (this.f57797a) {
            a();
            h10 = this.f57802f;
        }
        return h10;
    }

    @Override // androidx.camera.core.n
    public void Q(Rect rect) {
        synchronized (this.f57797a) {
            try {
                a();
                if (rect != null) {
                    this.f57800d.set(rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        synchronized (this.f57797a) {
            a();
        }
        return null;
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f57797a) {
            a();
            this.f57801e = null;
        }
    }

    @Override // androidx.camera.core.n
    public int e() {
        synchronized (this.f57797a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.n
    public int g() {
        int i10;
        synchronized (this.f57797a) {
            a();
            i10 = this.f57799c;
        }
        return i10;
    }

    @Override // androidx.camera.core.n
    public int j() {
        int i10;
        synchronized (this.f57797a) {
            a();
            i10 = this.f57798b;
        }
        return i10;
    }

    @Override // androidx.camera.core.n
    public n.a[] j0() {
        n.a[] aVarArr;
        synchronized (this.f57797a) {
            a();
            n.a[] aVarArr2 = this.f57801e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    public U(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(ImageUtil.e(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public U(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f57797a = new Object();
        this.f57798b = i11;
        this.f57799c = i12;
        this.f57800d = rect;
        this.f57802f = c(j10, i13, matrix);
        byteBuffer.rewind();
        this.f57801e = new n.a[]{h(byteBuffer, i11 * i10, i10)};
    }
}
