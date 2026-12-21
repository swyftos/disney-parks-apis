package com.microblink.blinkcard.recognition.callback;

import androidx.annotation.Keep;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.metadata.detection.quad.DisplayableQuadDetection;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.llllllIlll;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseRecognitionProcessCallback {

    @Deprecated
    static final int DETECTION_METADATA = 3;

    @Deprecated
    static final int GLARE_METADATA = 5;

    @Deprecated
    static final int IMAGE_METADATA = 0;
    private static final int NO_MIRROR = 0;

    @Deprecated
    static final int OCR_METADATA = 2;

    @Deprecated
    static final int PARTIAL_RESULT_METADATA = 4;

    @Deprecated
    static final int TEXT_METADATA = 1;
    private static final int XY_MIRROR = 3;
    private static final int X_MIRROR = 1;
    private static final int Y_MIRROR = 2;
    NativeCancelDelegate mCancelDelegate = new NativeCancelDelegate();
    private llllllIlll mLicenseInformationCallback;
    MetadataCallbacks mMetadataCallbacks;
    long mNativeContext;
    NativeRecognizerWrapper mNativeRecognizerWrapper;

    static {
        lIlIIllIll.IlIllIlIIl();
    }

    BaseRecognitionProcessCallback(llllllIlll llllllilll, Rectangle rectangle, RecognizerBundle.RecognitionDebugMode recognitionDebugMode) {
        this.mNativeContext = 0L;
        this.mLicenseInformationCallback = llllllilll;
        this.mNativeContext = nativeConstruct(recognitionDebugMode.ordinal());
        setScanningRegion(rectangle);
        setVisiblePartRelativeDestination(null);
    }

    private native long nativeConstruct(int i);

    private static native void nativeDestruct(long j);

    private static native void nativeSetBaseCallbacks(long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    private static native void nativeSetMirrorType(long j, int i);

    private static native void nativeSetScanningRegion(long j, float f, float f2, float f3, float f4);

    private static native void nativeSetVisiblePartRelativeDestination(long j, float f, float f2, float f3, float f4);

    public void dispose() {
        long j = this.mNativeContext;
        if (j != 0) {
            nativeDestruct(j);
            this.mNativeContext = 0L;
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        dispose();
    }

    public NativeCancelDelegate getCancelDelegate() {
        return this.mCancelDelegate;
    }

    public long getNativeContext() {
        return this.mNativeContext;
    }

    @Keep
    public void onDebugText(String str) {
        this.mMetadataCallbacks.getDebugTextCallback().onDebugText(str);
    }

    @Keep
    public void onDetectionFailed() {
        this.mMetadataCallbacks.getFailedDetectionCallback().onDetectionFailed();
    }

    @Keep
    public void onImage(long j) {
        Image imageBuildImageFromNativeContext = ImageBuilder.buildImageFromNativeContext(j, false, null);
        this.mMetadataCallbacks.getDebugImageCallback().onImageAvailable(imageBuildImageFromNativeContext);
        imageBuildImageFromNativeContext.dispose();
    }

    @Keep
    public void onLicenseInfo(String str) {
        this.mLicenseInformationCallback.onLicenseInformation(str);
    }

    @Keep
    public void onPointsDetection(int i, float[] fArr, float[] fArr2, int i2) {
        this.mMetadataCallbacks.getPointsDetectionCallback().onPointsDetection(new DisplayablePointsDetection(i, fArr, fArr2, i2));
    }

    @Keep
    public void onQuadDetection(int i, float[] fArr, float[] fArr2) {
        this.mMetadataCallbacks.getQuadDetectionCallback().onQuadDetection(new DisplayableQuadDetection(i, fArr, fArr2));
    }

    public void setCameraOptions(boolean z, boolean z2) {
        if (z) {
            nativeSetMirrorType(this.mNativeContext, z2 ? 1 : 2);
        } else if (z2) {
            nativeSetMirrorType(this.mNativeContext, 3);
        } else {
            nativeSetMirrorType(this.mNativeContext, 0);
        }
    }

    public void setMetadataCallbacks(MetadataCallbacks metadataCallbacks) {
        this.mMetadataCallbacks = metadataCallbacks;
        long j = this.mNativeContext;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = metadataCallbacks.getFailedDetectionCallback() != null;
        if (metadataCallbacks.getPointsDetectionCallback() != null) {
            z = true;
        }
        if (this.mMetadataCallbacks.getQuadDetectionCallback() == null) {
            z2 = z;
        }
        if (this.mMetadataCallbacks.getDebugTextCallback() == null) {
            z2 = z;
        }
        nativeSetBaseCallbacks(j, z3, z, z2, z2, this.mMetadataCallbacks.getDebugImageCallback() != null);
    }

    public void setNativeRecognizerWrapper(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.mNativeRecognizerWrapper = nativeRecognizerWrapper;
    }

    public void setScanningRegion(Rectangle rectangle) {
        if (rectangle == null) {
            rectangle = Rectangle.getDefaultROI();
        }
        nativeSetScanningRegion(this.mNativeContext, rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight());
    }

    public void setVisiblePartRelativeDestination(Rectangle rectangle) {
        if (rectangle == null) {
            rectangle = Rectangle.getDefaultROI();
        }
        nativeSetVisiblePartRelativeDestination(this.mNativeContext, rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight());
    }
}
