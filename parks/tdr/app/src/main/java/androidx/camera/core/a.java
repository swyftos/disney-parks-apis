package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import p098u.H;
import p098u.M;
import p112x.w0;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f7314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0078a[] f7315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f7316c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    private static final class C0078a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f7317a;

        C0078a(Image.Plane plane) {
            this.f7317a = plane;
        }

        @Override // androidx.camera.core.n.a
        public int a() {
            return this.f7317a.getRowStride();
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer b() {
            return this.f7317a.getBuffer();
        }

        @Override // androidx.camera.core.n.a
        public int c() {
            return this.f7317a.getPixelStride();
        }
    }

    a(Image image) {
        this.f7314a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f7315b = new C0078a[planes.length];
            for (int i5 = 0; i5 < planes.length; i5++) {
                this.f7315b[i5] = new C0078a(planes[i5]);
            }
        } else {
            this.f7315b = new C0078a[0];
        }
        this.f7316c = M.e(w0.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.n
    public H J0() {
        return this.f7316c;
    }

    @Override // androidx.camera.core.n
    public void N(Rect rect) {
        this.f7314a.setCropRect(rect);
    }

    @Override // androidx.camera.core.n
    public Image Q0() {
        return this.f7314a;
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        this.f7314a.close();
    }

    @Override // androidx.camera.core.n
    public int e() {
        return this.f7314a.getFormat();
    }

    @Override // androidx.camera.core.n
    public int g() {
        return this.f7314a.getHeight();
    }

    @Override // androidx.camera.core.n
    public n.a[] g0() {
        return this.f7315b;
    }

    @Override // androidx.camera.core.n
    public int j() {
        return this.f7314a.getWidth();
    }
}
