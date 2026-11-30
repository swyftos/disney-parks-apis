package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.util.SizeF;
import android.view.Surface;
import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class lr {
    public static final x4.i a = new x4.i(2);
    public static final x4.i b = new x4.i(8);
    public static final SizeF c = new SizeF(59.0f, 42.0f);

    public static final Bitmap a(Image image, Bitmap.Config config) {
        Image.Plane[] planes = image.getPlanes();
        vc0.i(planes, "planes");
        ByteBuffer buffer = planes[0].getBuffer();
        int pixelStride = planes[0].getPixelStride();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((planes[0].getRowStride() - (image.getWidth() * pixelStride)) / pixelStride) + image.getWidth(), image.getHeight(), config);
        vc0.i(bitmapCreateBitmap, "createBitmap(\n        wi…ght,\n        config\n    )");
        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
        try {
            Rect cropRect = image.getCropRect();
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, cropRect.left, cropRect.top, cropRect.width(), cropRect.height());
            vc0.i(bitmapCreateBitmap2, "createBitmap(bitmap, left, top, width(), height())");
            return bitmapCreateBitmap2;
        } finally {
            bitmapCreateBitmap.recycle();
        }
    }

    public static final Bitmap b(ImageProcessor imageProcessor, int i, int i2, int i3, ImageProcessor.c.f fVar) {
        Bitmap bitmapA;
        vc0.j(imageProcessor, "<this>");
        vc0.j(fVar, "purpose");
        ImageReader imageReaderNewInstance = ImageReader.newInstance(i, i2, 1, 1);
        vc0.i(imageReaderNewInstance, "newInstance(\n        wid…GBA_8888,\n        1\n    )");
        try {
            Surface surface = imageReaderNewInstance.getSurface();
            vc0.i(surface, "reader.surface");
            Closeable closeableConnectOutput = imageProcessor.connectOutput(dk0.b.e(surface, fVar, i3));
            while (true) {
                try {
                    if (Thread.interrupted()) {
                        try {
                            closeableConnectOutput.close();
                            Thread.currentThread().interrupt();
                            bitmapA = null;
                            break;
                        } catch (Throwable th) {
                            Thread.currentThread().interrupt();
                            throw th;
                        }
                    }
                    Image imageAcquireLatestImage = imageReaderNewInstance.acquireLatestImage();
                    if (imageAcquireLatestImage != null) {
                        try {
                            bitmapA = a(imageAcquireLatestImage, Bitmap.Config.ARGB_8888);
                            androidx.activity.l0.a(imageAcquireLatestImage);
                            break;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                sx.a(imageAcquireLatestImage, th2);
                                throw th3;
                            }
                        }
                    }
                    imageReaderNewInstance.close();
                    throw th;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        wd0.a(closeableConnectOutput, th4);
                        throw th5;
                    }
                }
            }
            wd0.a(closeableConnectOutput, null);
            imageReaderNewInstance.close();
            return bitmapA;
        } catch (Throwable th6) {
            imageReaderNewInstance.close();
            throw th6;
        }
    }

    public static final Bitmap c(ImageProcessor imageProcessor, ImageProcessor.Input input, boolean z, boolean z2, boolean z3, int i, long j, TimeUnit timeUnit, hx hxVar) throws IllegalAccessException, IOException, InvocationTargetException {
        Set setD;
        Set setSingleton;
        Bitmap bitmap;
        vc0.j(imageProcessor, "<this>");
        vc0.j(input, "connectedInput");
        vc0.j(timeUnit, "timeoutUnit");
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        b93 b93Var = new b93(input.getWidth(), input.getHeight(), input.getRotationDegrees(), input.c(), (yp2) hxVar.a(new Consumer() { // from class: com.snap.camerakit.internal.kr
            public final void accept(Object obj) {
                lr.d(atomicReference, countDownLatch, (Bitmap) obj);
            }
        }), z3, i);
        if (z && z2) {
            setD = bu5.d(ImageProcessor.Input.d.b.a, ImageProcessor.Input.d.c.a);
        } else {
            if (z) {
                setSingleton = Collections.singleton(ImageProcessor.Input.d.b.a);
                vc0.i(setSingleton, "singleton(element)");
            } else if (z2) {
                setSingleton = Collections.singleton(ImageProcessor.Input.d.c.a);
                vc0.i(setSingleton, "singleton(element)");
            } else {
                setD = d30.a;
            }
            setD = setSingleton;
        }
        Closeable closeableConnectInput = imageProcessor.connectInput(b93Var, setD);
        try {
            if (countDownLatch.await(j, timeUnit)) {
                bitmap = (Bitmap) atomicReference.get();
            } else {
                fu0.a.a("ImageProcessorsInternal", "Timed out while waiting to process frame for connected input.", new Object[0]);
                bitmap = null;
            }
            wd0.a(closeableConnectInput, null);
            return bitmap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wd0.a(closeableConnectInput, th);
                throw th2;
            }
        }
    }

    public static final void d(AtomicReference atomicReference, CountDownLatch countDownLatch, Bitmap bitmap) {
        vc0.j(atomicReference, "$processedBitmap");
        vc0.j(countDownLatch, "$latch");
        atomicReference.set(bitmap);
        countDownLatch.countDown();
    }
}
