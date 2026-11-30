package io.flutter.plugins.camera.media;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.camera.types.CameraCaptureProperties;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class ImageStreamReader {
    private static final String TAG = "ImageStreamReader";
    private final int dartImageFormat;
    public Handler handler;
    private final ImageReader imageReader;
    private final ImageStreamReaderUtils imageStreamReaderUtils;
    private Map<String, Object> latestImageBufferHardReference;

    public ImageStreamReader(ImageReader imageReader, int i, ImageStreamReaderUtils imageStreamReaderUtils) {
        this.latestImageBufferHardReference = null;
        this.imageReader = imageReader;
        this.dartImageFormat = i;
        this.imageStreamReaderUtils = imageStreamReaderUtils;
    }

    public static int computeStreamImageFormat(int i) {
        if (i == 17) {
            return 35;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeListener$1(CameraCaptureProperties cameraCaptureProperties, EventChannel.EventSink eventSink, ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (imageAcquireNextImage == null) {
            return;
        }
        onImageAvailable(imageAcquireNextImage, cameraCaptureProperties, eventSink);
    }

    public void close() {
        this.imageReader.close();
    }

    public Surface getSurface() {
        return this.imageReader.getSurface();
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [io.flutter.plugins.camera.media.ImageStreamReader$1] */
    public void onImageAvailable(Image image, CameraCaptureProperties cameraCaptureProperties, final EventChannel.EventSink eventSink) {
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(image.getWidth()));
        map.put("height", Integer.valueOf(image.getHeight()));
        try {
            try {
                if (this.dartImageFormat == 17) {
                    map.put("planes", parsePlanesForNv21(image));
                } else {
                    map.put("planes", parsePlanesForYuvOrJpeg(image));
                }
            } catch (IllegalStateException e) {
                Handler handler = this.handler;
                if (handler == null) {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.post(new Runnable() { // from class: io.flutter.plugins.camera.media.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        eventSink.error("IllegalStateException", "Caught IllegalStateException: " + e.getMessage(), null);
                    }
                });
            }
            image.close();
            map.put("format", Integer.valueOf(this.dartImageFormat));
            map.put("lensAperture", cameraCaptureProperties.getLastLensAperture());
            map.put("sensorExposureTime", cameraCaptureProperties.getLastSensorExposureTime());
            Integer lastSensorSensitivity = cameraCaptureProperties.getLastSensorSensitivity();
            map.put("sensorSensitivity", lastSensorSensitivity == null ? null : Double.valueOf(lastSensorSensitivity.intValue()));
            Handler handler2 = this.handler;
            if (handler2 == null) {
                handler2 = new Handler(Looper.getMainLooper());
            }
            this.latestImageBufferHardReference = map;
            handler2.post(new Runnable() { // from class: io.flutter.plugins.camera.media.ImageStreamReader.1
                public WeakReference<Map<String, Object>> weakImageBuffer;

                @Override // java.lang.Runnable
                public void run() {
                    Map<String, Object> map2 = this.weakImageBuffer.get();
                    if (map2 == null) {
                        LogInstrumentation.d(ImageStreamReader.TAG, "Image buffer was dropped by garbage collector.");
                    } else {
                        eventSink.success(map2);
                    }
                }

                public Runnable withImageBuffer(Map<String, Object> map2) {
                    this.weakImageBuffer = new WeakReference<>(map2);
                    return this;
                }
            }.withImageBuffer(map));
        } catch (Throwable th) {
            image.close();
            throw th;
        }
    }

    public List<Map<String, Object>> parsePlanesForNv21(Image image) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferYuv420ThreePlanesToNV21 = this.imageStreamReaderUtils.yuv420ThreePlanesToNV21(image.getPlanes(), image.getWidth(), image.getHeight());
        HashMap map = new HashMap();
        map.put("bytesPerRow", Integer.valueOf(image.getWidth()));
        map.put("bytesPerPixel", 1);
        map.put("bytes", byteBufferYuv420ThreePlanesToNV21.array());
        arrayList.add(map);
        return arrayList;
    }

    public List<Map<String, Object>> parsePlanesForYuvOrJpeg(Image image) {
        ArrayList arrayList = new ArrayList();
        for (Image.Plane plane : image.getPlanes()) {
            ByteBuffer buffer = plane.getBuffer();
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr, 0, iRemaining);
            HashMap map = new HashMap();
            map.put("bytesPerRow", Integer.valueOf(plane.getRowStride()));
            map.put("bytesPerPixel", Integer.valueOf(plane.getPixelStride()));
            map.put("bytes", bArr);
            arrayList.add(map);
        }
        return arrayList;
    }

    public void removeListener(Handler handler) {
        this.imageReader.setOnImageAvailableListener(null, handler);
    }

    public void subscribeListener(final CameraCaptureProperties cameraCaptureProperties, final EventChannel.EventSink eventSink, Handler handler) {
        this.imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: io.flutter.plugins.camera.media.b
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                this.a.lambda$subscribeListener$1(cameraCaptureProperties, eventSink, imageReader);
            }
        }, handler);
    }

    public ImageStreamReader(int i, int i2, int i3, int i4) {
        this.latestImageBufferHardReference = null;
        this.dartImageFormat = i3;
        this.imageReader = ImageReader.newInstance(i, i2, computeStreamImageFormat(i3), i4);
        this.imageStreamReaderUtils = new ImageStreamReaderUtils();
    }
}
