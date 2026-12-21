package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p261u.H;
import p261u.M;
import p300x.w0;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f16666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0194a[] f16667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f16668c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    private static final class C0194a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f16669a;

        C0194a(Image.Plane plane) {
            this.f16669a = plane;
        }

        @Override // androidx.camera.core.n.a
        public int a() {
            return this.f16669a.getRowStride();
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer b() {
            return this.f16669a.getBuffer();
        }

        @Override // androidx.camera.core.n.a
        public int c() {
            return this.f16669a.getPixelStride();
        }
    }

    a(Image image) {
        this.f16666a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f16667b = new C0194a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f16667b[i10] = new C0194a(planes[i10]);
            }
        } else {
            this.f16667b = new C0194a[0];
        }
        this.f16668c = M.e(w0.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.n
    public H K0() {
        return this.f16668c;
    }

    @Override // androidx.camera.core.n
    public void Q(Rect rect) {
        this.f16666a.setCropRect(rect);
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        return this.f16666a;
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f16666a.close();
    }

    @Override // androidx.camera.core.n
    public int e() {
        return this.f16666a.getFormat();
    }

    @Override // androidx.camera.core.n
    public int g() {
        return this.f16666a.getHeight();
    }

    @Override // androidx.camera.core.n
    public int j() {
        return this.f16666a.getWidth();
    }

    @Override // androidx.camera.core.n
    public n.a[] j0() {
        return this.f16667b;
    }
}
