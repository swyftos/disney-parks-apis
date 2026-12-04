package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import java.util.concurrent.Executor;
import p112x.S;

/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class d implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageReader f7323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7324b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7325c = true;

    d(ImageReader imageReader) {
        this.f7323a = imageReader;
    }

    public static /* synthetic */ void b(final d dVar, Executor executor, final S.a aVar, ImageReader imageReader) {
        synchronized (dVar.f7324b) {
            try {
                if (!dVar.f7325c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.k(this.f7321a, aVar);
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

    @Override // p112x.S
    public Surface a() {
        Surface surface;
        synchronized (this.f7324b) {
            surface = this.f7323a.getSurface();
        }
        return surface;
    }

    @Override // p112x.S
    public n c() {
        Image imageAcquireLatestImage;
        synchronized (this.f7324b) {
            try {
                imageAcquireLatestImage = this.f7323a.acquireLatestImage();
            } catch (RuntimeException e5) {
                if (!l(e5)) {
                    throw e5;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // p112x.S
    public void close() {
        synchronized (this.f7324b) {
            this.f7323a.close();
        }
    }

    @Override // p112x.S
    public int d() {
        int imageFormat;
        synchronized (this.f7324b) {
            imageFormat = this.f7323a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // p112x.S
    public void e() {
        synchronized (this.f7324b) {
            this.f7325c = true;
            this.f7323a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // p112x.S
    public void f(final S.a aVar, final Executor executor) {
        synchronized (this.f7324b) {
            this.f7325c = false;
            this.f7323a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.b(this.f7318a, executor, aVar, imageReader);
                }
            }, p117y.l.a());
        }
    }

    @Override // p112x.S
    public int g() {
        int height;
        synchronized (this.f7324b) {
            height = this.f7323a.getHeight();
        }
        return height;
    }

    @Override // p112x.S
    public int h() {
        int maxImages;
        synchronized (this.f7324b) {
            maxImages = this.f7323a.getMaxImages();
        }
        return maxImages;
    }

    @Override // p112x.S
    public n i() {
        Image imageAcquireNextImage;
        synchronized (this.f7324b) {
            try {
                imageAcquireNextImage = this.f7323a.acquireNextImage();
            } catch (RuntimeException e5) {
                if (!l(e5)) {
                    throw e5;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }

    @Override // p112x.S
    public int j() {
        int width;
        synchronized (this.f7324b) {
            width = this.f7323a.getWidth();
        }
        return width;
    }
}
