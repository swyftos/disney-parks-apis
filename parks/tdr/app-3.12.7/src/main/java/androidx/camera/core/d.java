package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.concurrent.Executor;
import p300x.S;

/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class d implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageReader f16675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f16676b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16677c = true;

    d(ImageReader imageReader) {
        this.f16675a = imageReader;
    }

    public static /* synthetic */ void b(final d dVar, Executor executor, final S.a aVar, ImageReader imageReader) {
        synchronized (dVar.f16676b) {
            try {
                if (!dVar.f16677c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.k(this.f16673a, aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void k(d dVar, S.a aVar) {
        dVar.getClass();
        aVar.a(dVar);
    }

    private boolean l(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // p300x.S
    public Surface a() {
        Surface surface;
        synchronized (this.f16676b) {
            surface = this.f16675a.getSurface();
        }
        return surface;
    }

    @Override // p300x.S
    public n c() {
        Image imageAcquireLatestImage;
        synchronized (this.f16676b) {
            try {
                imageAcquireLatestImage = this.f16675a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!l(e10)) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // p300x.S
    public void close() {
        synchronized (this.f16676b) {
            this.f16675a.close();
        }
    }

    @Override // p300x.S
    public int d() {
        int imageFormat;
        synchronized (this.f16676b) {
            imageFormat = this.f16675a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // p300x.S
    public void e() {
        synchronized (this.f16676b) {
            this.f16677c = true;
            this.f16675a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // p300x.S
    public void f(final S.a aVar, final Executor executor) {
        synchronized (this.f16676b) {
            this.f16677c = false;
            this.f16675a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.b(this.f16670a, executor, aVar, imageReader);
                }
            }, p313y.l.a());
        }
    }

    @Override // p300x.S
    public int g() {
        int height;
        synchronized (this.f16676b) {
            height = this.f16675a.getHeight();
        }
        return height;
    }

    @Override // p300x.S
    public int h() {
        int maxImages;
        synchronized (this.f16676b) {
            maxImages = this.f16675a.getMaxImages();
        }
        return maxImages;
    }

    @Override // p300x.S
    public n i() {
        Image imageAcquireNextImage;
        synchronized (this.f16676b) {
            try {
                imageAcquireNextImage = this.f16675a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!l(e10)) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }

    @Override // p300x.S
    public int j() {
        int width;
        synchronized (this.f16676b) {
            width = this.f16675a.getWidth();
        }
        return width;
    }
}
