package androidx.camera.core.internal;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.ImageProxyBundle;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.ExifOutputStream;
import androidx.camera.core.internal.compat.ImageWriterCompat;
import androidx.camera.core.internal.utils.ImageUtil;
import com.google.common.util.concurrent.p;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ExecutionException;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class YuvToJpegProcessor implements CaptureProcessor {
    private static final String TAG = "YuvToJpegProcessor";
    private static final Rect UNINITIALIZED_RECT = new Rect(0, 0, 0, 0);
    private ImageWriter mImageWriter;
    private final int mMaxImages;
    private final int mQuality;
    private final Object mLock = new Object();
    private boolean mClosed = false;
    private int mProcessingImages = 0;
    private Rect mImageRect = UNINITIALIZED_RECT;

    public YuvToJpegProcessor(int i6, int i7) {
        this.mQuality = i6;
        this.mMaxImages = i7;
    }

    private static ExifData getExifData(ImageProxy imageProxy) {
        ExifData.Builder builderBuilderForDevice = ExifData.builderForDevice();
        imageProxy.getImageInfo().populateExifData(builderBuilderForDevice);
        return builderBuilderForDevice.setImageWidth(imageProxy.getWidth()).setImageHeight(imageProxy.getHeight()).build();
    }

    public void close() {
        synchronized (this.mLock) {
            try {
                if (!this.mClosed) {
                    this.mClosed = true;
                    if (this.mProcessingImages != 0 || this.mImageWriter == null) {
                        Logger.d(TAG, "close() called while processing. Will close after completion.");
                    } else {
                        Logger.d(TAG, "No processing in progress. Closing immediately.");
                        this.mImageWriter.close();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onOutputSurface(Surface surface, int i6) {
        j.m(i6 == 256, "YuvToJpegProcessor only supports JPEG output format.");
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    Logger.w(TAG, "Cannot set output surface. Processor is closed.");
                } else {
                    if (this.mImageWriter != null) {
                        throw new IllegalStateException("Output surface already set.");
                    }
                    this.mImageWriter = ImageWriterCompat.newInstance(surface, this.mMaxImages, i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.CaptureProcessor
    public void onResolutionUpdate(Size size) {
        synchronized (this.mLock) {
            this.mImageRect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016f  */
    /* JADX WARN: Code duplicated, block: B:107:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0194  */
    /* JADX WARN: Code duplicated, block: B:119:0x0199  */
    /* JADX WARN: Code duplicated, block: B:121:0x019e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0181 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x012b A[Catch: all -> 0x0114, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0114, blocks: (B:47:0x00eb, B:80:0x012b), top: B:138:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x015a A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:88:0x0152, B:90:0x015a, B:95:0x0162), top: B:127:0x0152 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0165  */
    /* JADX WARN: Code duplicated, block: B:99:0x016a  */
    @Override // androidx.camera.core.impl.CaptureProcessor
    public void process(ImageProxyBundle imageProxyBundle) throws Throwable {
        ImageWriter imageWriter;
        boolean z6;
        Rect rect;
        Image imageDequeueInputImage;
        int i6;
        int i7;
        Image imageDequeueInputImage2;
        List<Integer> captureIds = imageProxyBundle.getCaptureIds();
        boolean z7 = false;
        j.b(captureIds.size() == 1, "Processing image bundle have single capture id, but found " + captureIds.size());
        p<ImageProxy> imageProxy = imageProxyBundle.getImageProxy(captureIds.get(0).intValue());
        j.a(imageProxy.isDone());
        synchronized (this.mLock) {
            try {
                imageWriter = this.mImageWriter;
                z6 = this.mClosed;
                rect = this.mImageRect;
                if (!z6) {
                    this.mProcessingImages++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ImageProxy imageProxy2 = null;
        try {
            try {
                ImageProxy imageProxy3 = (ImageProxy) imageProxy.get();
                try {
                    try {
                        if (z6) {
                            Logger.w(TAG, "Image enqueued for processing on closed processor.");
                            imageProxy3.close();
                            synchronized (this.mLock) {
                                if (!z6) {
                                    try {
                                        int i8 = this.mProcessingImages;
                                        this.mProcessingImages = i8 - 1;
                                        if (i8 == 0 && this.mClosed) {
                                            z7 = true;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                            if (!z7) {
                                return;
                            }
                        } else {
                            imageDequeueInputImage = imageWriter.dequeueInputImage();
                            try {
                                ImageProxy imageProxy4 = (ImageProxy) imageProxy.get();
                                try {
                                    j.m(imageProxy4.getFormat() == 35, "Input image is not expected YUV_420_888 image format");
                                    YuvImage yuvImage = new YuvImage(ImageUtil.yuv_420_888toNv21(imageProxy4), 17, imageProxy4.getWidth(), imageProxy4.getHeight(), null);
                                    ByteBuffer buffer = imageDequeueInputImage.getPlanes()[0].getBuffer();
                                    int iPosition = buffer.position();
                                    yuvImage.compressToJpeg(rect, this.mQuality, new ExifOutputStream(new ByteBufferOutputStream(buffer), getExifData(imageProxy4)));
                                    imageProxy4.close();
                                    try {
                                        buffer.limit(buffer.position());
                                        buffer.position(iPosition);
                                        imageWriter.queueInputImage(imageDequeueInputImage);
                                        synchronized (this.mLock) {
                                            if (!z6) {
                                                try {
                                                    int i9 = this.mProcessingImages;
                                                    this.mProcessingImages = i9 - 1;
                                                    if (i9 == 0 && this.mClosed) {
                                                        z7 = true;
                                                    }
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                        }
                                        if (!z7) {
                                            return;
                                        }
                                    } catch (InterruptedException | ExecutionException e7) {
                                        e = e7;
                                        if (!z6) {
                                            Logger.e(TAG, "Failed to process YUV -> JPEG", e);
                                            imageDequeueInputImage2 = imageWriter.dequeueInputImage();
                                            try {
                                                ByteBuffer buffer2 = imageDequeueInputImage2.getPlanes()[0].getBuffer();
                                                buffer2.rewind();
                                                buffer2.limit(0);
                                                imageWriter.queueInputImage(imageDequeueInputImage2);
                                                imageDequeueInputImage = imageDequeueInputImage2;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                imageDequeueInputImage = imageDequeueInputImage2;
                                                synchronized (this.mLock) {
                                                    if (!z6) {
                                                        try {
                                                            i6 = this.mProcessingImages;
                                                            this.mProcessingImages = i6 - 1;
                                                            if (i6 == 0 && this.mClosed) {
                                                                z7 = true;
                                                            }
                                                        } catch (Throwable th5) {
                                                            throw th5;
                                                        }
                                                    }
                                                }
                                                if (imageDequeueInputImage != null) {
                                                    imageDequeueInputImage.close();
                                                }
                                                if (imageProxy2 != null) {
                                                    imageProxy2.close();
                                                }
                                                if (z7) {
                                                    imageWriter.close();
                                                    Logger.d(TAG, "Closed after completion of last image processed.");
                                                }
                                                throw th;
                                            }
                                        }
                                        synchronized (this.mLock) {
                                            if (!z6) {
                                                try {
                                                    i7 = this.mProcessingImages;
                                                    this.mProcessingImages = i7 - 1;
                                                    if (i7 == 0 && this.mClosed) {
                                                        z7 = true;
                                                    }
                                                } catch (Throwable th6) {
                                                    throw th6;
                                                }
                                            }
                                        }
                                        if (imageDequeueInputImage != null) {
                                            imageDequeueInputImage.close();
                                        }
                                        if (imageProxy2 != null) {
                                            imageProxy2.close();
                                        }
                                        if (z7) {
                                            imageWriter.close();
                                            Logger.d(TAG, "Closed after completion of last image processed.");
                                            return;
                                        }
                                        return;
                                    }
                                } catch (InterruptedException | ExecutionException e8) {
                                    e = e8;
                                    imageProxy2 = imageProxy4;
                                } catch (Throwable th7) {
                                    th = th7;
                                    imageProxy2 = imageProxy4;
                                    synchronized (this.mLock) {
                                        if (!z6) {
                                            i6 = this.mProcessingImages;
                                            this.mProcessingImages = i6 - 1;
                                            if (i6 == 0) {
                                                z7 = true;
                                            }
                                        }
                                        if (imageDequeueInputImage != null) {
                                            imageDequeueInputImage.close();
                                        }
                                        if (imageProxy2 != null) {
                                            imageProxy2.close();
                                        }
                                        if (z7) {
                                            imageWriter.close();
                                            Logger.d(TAG, "Closed after completion of last image processed.");
                                        }
                                        throw th;
                                    }
                                }
                            } catch (InterruptedException | ExecutionException e9) {
                                e = e9;
                                imageProxy2 = imageProxy3;
                                if (!z6) {
                                    Logger.e(TAG, "Failed to process YUV -> JPEG", e);
                                    imageDequeueInputImage2 = imageWriter.dequeueInputImage();
                                    ByteBuffer buffer3 = imageDequeueInputImage2.getPlanes()[0].getBuffer();
                                    buffer3.rewind();
                                    buffer3.limit(0);
                                    imageWriter.queueInputImage(imageDequeueInputImage2);
                                    imageDequeueInputImage = imageDequeueInputImage2;
                                }
                                synchronized (this.mLock) {
                                    if (!z6) {
                                        i7 = this.mProcessingImages;
                                        this.mProcessingImages = i7 - 1;
                                        if (i7 == 0) {
                                            z7 = true;
                                        }
                                    }
                                    if (imageDequeueInputImage != null) {
                                        imageDequeueInputImage.close();
                                    }
                                    if (imageProxy2 != null) {
                                        imageProxy2.close();
                                    }
                                    if (z7) {
                                        imageWriter.close();
                                        Logger.d(TAG, "Closed after completion of last image processed.");
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                imageProxy2 = imageProxy3;
                                synchronized (this.mLock) {
                                    if (!z6) {
                                        i6 = this.mProcessingImages;
                                        this.mProcessingImages = i6 - 1;
                                        if (i6 == 0) {
                                            z7 = true;
                                        }
                                    }
                                    if (imageDequeueInputImage != null) {
                                        imageDequeueInputImage.close();
                                    }
                                    if (imageProxy2 != null) {
                                        imageProxy2.close();
                                    }
                                    if (z7) {
                                        imageWriter.close();
                                        Logger.d(TAG, "Closed after completion of last image processed.");
                                    }
                                    throw th;
                                }
                            }
                        }
                        imageWriter.close();
                        Logger.d(TAG, "Closed after completion of last image processed.");
                    } catch (Throwable th9) {
                        th = th9;
                        imageDequeueInputImage = null;
                    }
                } catch (InterruptedException | ExecutionException e10) {
                    e = e10;
                    imageDequeueInputImage = null;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (InterruptedException | ExecutionException e11) {
            e = e11;
            imageDequeueInputImage = null;
        } catch (Throwable th11) {
            th = th11;
            imageDequeueInputImage = null;
        }
    }

    private static final class ByteBufferOutputStream extends OutputStream {
        private final ByteBuffer mByteBuffer;

        ByteBufferOutputStream(ByteBuffer byteBuffer) {
            this.mByteBuffer = byteBuffer;
        }

        @Override // java.io.OutputStream
        public void write(int i6) throws IOException {
            if (!this.mByteBuffer.hasRemaining()) {
                throw new EOFException("Output ByteBuffer has no bytes remaining.");
            }
            this.mByteBuffer.put((byte) i6);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            int i8;
            bArr.getClass();
            if (i6 < 0 || i6 > bArr.length || i7 < 0 || (i8 = i6 + i7) > bArr.length || i8 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i7 == 0) {
                return;
            }
            if (this.mByteBuffer.remaining() >= i7) {
                this.mByteBuffer.put(bArr, i6, i7);
                return;
            }
            throw new EOFException("Output ByteBuffer has insufficient bytes remaining.");
        }
    }
}
