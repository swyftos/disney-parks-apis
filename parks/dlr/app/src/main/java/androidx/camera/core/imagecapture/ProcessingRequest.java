package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureStage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class ProcessingRequest {
    static final int PROGRESS_NOT_RECEIVED = -1;
    private final TakePictureCallback mCallback;
    final com.google.common.util.concurrent.p<Void> mCaptureFuture;
    private final Rect mCropRect;
    private final int mJpegQuality;
    private int mLastCaptureProcessProgressed;
    private final ImageCapture.OutputFileOptions mOutputFileOptions;
    private final int mRequestId;
    private final int mRotationDegrees;
    private final Matrix mSensorToBufferTransform;
    private final List<Integer> mStageIds;
    private final String mTagBundleKey;

    ProcessingRequest(CaptureBundle captureBundle, ImageCapture.OutputFileOptions outputFileOptions, Rect rect, int i6, int i7, Matrix matrix, TakePictureCallback takePictureCallback, com.google.common.util.concurrent.p<Void> pVar) {
        this(captureBundle, outputFileOptions, rect, i6, i7, matrix, takePictureCallback, pVar, 0);
    }

    com.google.common.util.concurrent.p<Void> getCaptureFuture() {
        return this.mCaptureFuture;
    }

    Rect getCropRect() {
        return this.mCropRect;
    }

    int getJpegQuality() {
        return this.mJpegQuality;
    }

    ImageCapture.OutputFileOptions getOutputFileOptions() {
        return this.mOutputFileOptions;
    }

    public int getRequestId() {
        return this.mRequestId;
    }

    int getRotationDegrees() {
        return this.mRotationDegrees;
    }

    Matrix getSensorToBufferTransform() {
        return this.mSensorToBufferTransform;
    }

    List<Integer> getStageIds() {
        return this.mStageIds;
    }

    String getTagBundleKey() {
        return this.mTagBundleKey;
    }

    boolean isAborted() {
        return this.mCallback.isAborted();
    }

    boolean isInMemoryCapture() {
        return getOutputFileOptions() == null;
    }

    void onCaptureFailure(ImageCaptureException imageCaptureException) {
        this.mCallback.onCaptureFailure(imageCaptureException);
    }

    void onCaptureProcessProgressed(int i6) {
        if (this.mLastCaptureProcessProgressed != i6) {
            this.mLastCaptureProcessProgressed = i6;
            this.mCallback.onCaptureProcessProgressed(i6);
        }
    }

    void onCaptureStarted() {
        this.mCallback.onCaptureStarted();
    }

    void onFinalResult(ImageCapture.OutputFileResults outputFileResults) {
        this.mCallback.onFinalResult(outputFileResults);
    }

    void onImageCaptured() {
        if (this.mLastCaptureProcessProgressed != -1) {
            onCaptureProcessProgressed(100);
        }
        this.mCallback.onImageCaptured();
    }

    void onPostviewBitmapAvailable(Bitmap bitmap) {
        this.mCallback.onPostviewBitmapAvailable(bitmap);
    }

    void onProcessFailure(ImageCaptureException imageCaptureException) {
        this.mCallback.onProcessFailure(imageCaptureException);
    }

    ProcessingRequest(CaptureBundle captureBundle, ImageCapture.OutputFileOptions outputFileOptions, Rect rect, int i6, int i7, Matrix matrix, TakePictureCallback takePictureCallback, com.google.common.util.concurrent.p<Void> pVar, int i8) {
        this.mLastCaptureProcessProgressed = -1;
        this.mRequestId = i8;
        this.mOutputFileOptions = outputFileOptions;
        this.mJpegQuality = i7;
        this.mRotationDegrees = i6;
        this.mCropRect = rect;
        this.mSensorToBufferTransform = matrix;
        this.mCallback = takePictureCallback;
        this.mTagBundleKey = String.valueOf(captureBundle.hashCode());
        this.mStageIds = new ArrayList();
        List<CaptureStage> captureStages = captureBundle.getCaptureStages();
        Objects.requireNonNull(captureStages);
        Iterator<CaptureStage> it = captureStages.iterator();
        while (it.hasNext()) {
            this.mStageIds.add(Integer.valueOf(it.next().getId()));
        }
        this.mCaptureFuture = pVar;
    }

    void onFinalResult(ImageProxy imageProxy) {
        this.mCallback.onFinalResult(imageProxy);
    }
}
