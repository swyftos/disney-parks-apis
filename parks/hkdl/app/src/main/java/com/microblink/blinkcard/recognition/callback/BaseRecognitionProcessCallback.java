package com.microblink.blinkcard.recognition.callback;

import androidx.annotation.Keep;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import kg0.b;
import ng0.a;
import xg0.i6;
import xg0.k3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
    private i6 mLicenseInformationCallback;
    b mMetadataCallbacks;
    long mNativeContext;
    NativeRecognizerWrapper mNativeRecognizerWrapper;

    static {
        k3.a();
    }

    BaseRecognitionProcessCallback(i6 i6Var, Rectangle rectangle, RecognizerBundle.c cVar) {
        this.mNativeContext = 0L;
        this.mLicenseInformationCallback = i6Var;
        this.mNativeContext = nativeConstruct(cVar.ordinal());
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
        this.mMetadataCallbacks.b().a(str);
    }

    @Keep
    public void onDetectionFailed() {
        this.mMetadataCallbacks.c().a();
    }

    @Keep
    public void onImage(long j) {
        Image imageBuildImageFromNativeContext = ImageBuilder.buildImageFromNativeContext(j, false, null);
        this.mMetadataCallbacks.a().a(imageBuildImageFromNativeContext);
        imageBuildImageFromNativeContext.b();
    }

    @Keep
    public void onLicenseInfo(String str) {
        this.mLicenseInformationCallback.b(str);
    }

    @Keep
    public void onPointsDetection(int i, float[] fArr, float[] fArr2, int i2) {
        this.mMetadataCallbacks.g().a(new DisplayablePointsDetection(i, fArr, fArr2, i2));
    }

    @Keep
    public void onQuadDetection(int i, float[] fArr, float[] fArr2) {
        this.mMetadataCallbacks.h().a(new a(i, fArr, fArr2));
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

    public void setMetadataCallbacks(b bVar) {
        this.mMetadataCallbacks = bVar;
        long j = this.mNativeContext;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = bVar.c() != null;
        if (bVar.g() != null) {
            z = true;
        }
        if (this.mMetadataCallbacks.h() == null) {
            z2 = z;
        }
        if (this.mMetadataCallbacks.b() == null) {
            z2 = z;
        }
        nativeSetBaseCallbacks(j, z3, z, z2, z2, this.mMetadataCallbacks.a() != null);
    }

    public void setNativeRecognizerWrapper(NativeRecognizerWrapper nativeRecognizerWrapper) {
        this.mNativeRecognizerWrapper = nativeRecognizerWrapper;
    }

    public void setScanningRegion(Rectangle rectangle) {
        if (rectangle == null) {
            rectangle = Rectangle.b();
        }
        nativeSetScanningRegion(this.mNativeContext, rectangle.e(), rectangle.g(), rectangle.d(), rectangle.c());
    }

    public void setVisiblePartRelativeDestination(Rectangle rectangle) {
        if (rectangle == null) {
            rectangle = Rectangle.b();
        }
        nativeSetVisiblePartRelativeDestination(this.mNativeContext, rectangle.e(), rectangle.g(), rectangle.d(), rectangle.c());
    }
}
