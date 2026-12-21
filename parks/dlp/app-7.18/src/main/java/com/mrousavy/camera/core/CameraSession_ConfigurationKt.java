package com.mrousavy.camera.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.util.Range;
import androidx.annotation.OptIn;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraState;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.ZoomState;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.video.Recorder;
import androidx.camera.video.VideoCapture;
import androidx.lifecycle.Lifecycle;
import com.mrousavy.camera.core.extensions.CameraInfo_idKt;
import com.mrousavy.camera.core.extensions.CameraSelector_byIdKt;
import com.mrousavy.camera.core.extensions.CameraSelector_withExtensionKt;
import com.mrousavy.camera.core.extensions.DynamicRange_isSDRKt;
import com.mrousavy.camera.core.extensions.ImageAnalysis_Builder_setTargetFrameRateKt;
import com.mrousavy.camera.core.extensions.ResolutionSelector_forSizeKt;
import com.mrousavy.camera.core.extensions.StateError_toCameraErrorKt;
import com.mrousavy.camera.core.types.CameraDeviceFormat;
import com.mrousavy.camera.core.types.PixelFormat;
import com.mrousavy.camera.core.types.Torch;
import com.mrousavy.camera.core.types.VideoStabilizationMode;
import com.mrousavy.camera.core.utils.CamcorderProfileUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\f0\tH\u0002\u001a\u0014\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001\u001a\"\u0010\u0011\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0081@¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0000\u001a\u0014\u0010\u0017\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0010H\u0000¨\u0006\u0018"}, d2 = {"assertFormatRequirement", "", "propName", "", "format", "Lcom/mrousavy/camera/core/types/CameraDeviceFormat;", "throwIfNotMet", "Lcom/mrousavy/camera/core/CameraError;", "requirement", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "configureOutputs", "Lcom/mrousavy/camera/core/CameraSession;", "configuration", "Lcom/mrousavy/camera/core/CameraConfiguration;", "configureCamera", "provider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "(Lcom/mrousavy/camera/core/CameraSession;Landroidx/camera/lifecycle/ProcessCameraProvider;Lcom/mrousavy/camera/core/CameraConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configureSideProps", "config", "configureIsActive", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraSession+Configuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraSession+Configuration.kt\ncom/mrousavy/camera/core/CameraSession_ConfigurationKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,350:1\n1755#2,3:351\n37#3,2:354\n37#3,2:356\n*S KotlinDebug\n*F\n+ 1 CameraSession+Configuration.kt\ncom/mrousavy/camera/core/CameraSession_ConfigurationKt\n*L\n249#1:351,3\n277#1:354,2\n282#1:356,2\n*E\n"})
public final class CameraSession_ConfigurationKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.core.CameraSession_ConfigurationKt$configureCamera$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraSession_ConfigurationKt.configureCamera(null, null, null, this);
        }
    }

    private static final void assertFormatRequirement(String str, CameraDeviceFormat cameraDeviceFormat, CameraError cameraError, Function1 function1) throws CameraError {
        if (cameraDeviceFormat == null) {
            throw new PropRequiresFormatToBeNonNullError(str);
        }
        if (!((Boolean) function1.invoke(cameraDeviceFormat)).booleanValue()) {
            throw cameraError;
        }
    }

    @OptIn(markerClass = {ExperimentalGetImage.class})
    @SuppressLint({"RestrictedApi"})
    public static final void configureOutputs(@NotNull CameraSession cameraSession, @NotNull final CameraConfiguration cameraConfiguration) throws CameraError {
        Intrinsics.checkNotNullParameter(cameraSession, "<this>");
        Intrinsics.checkNotNullParameter(cameraConfiguration, "configuration");
        String cameraId = cameraConfiguration.getCameraId();
        Intrinsics.checkNotNull(cameraId);
        Log.i(CameraSession.TAG, "Creating new Outputs for Camera #" + cameraId + "...");
        final Range<Integer> targetFpsRange = cameraConfiguration.getTargetFpsRange();
        CameraDeviceFormat format = cameraConfiguration.getFormat();
        Log.i(CameraSession.TAG, "Using FPS Range: " + targetFpsRange);
        CameraConfiguration.Output<CameraConfiguration.Photo> photo = cameraConfiguration.getPhoto();
        CameraConfiguration.Output.Enabled enabled = photo instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) photo : null;
        CameraConfiguration.Output<CameraConfiguration.Video> video = cameraConfiguration.getVideo();
        CameraConfiguration.Output.Enabled enabled2 = video instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) video : null;
        CameraConfiguration.Output<CameraConfiguration.Preview> preview = cameraConfiguration.getPreview();
        CameraConfiguration.Output.Enabled enabled3 = preview instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) preview : null;
        if (enabled3 != null) {
            Log.i(CameraSession.TAG, "Creating Preview output...");
            Preview.Builder builder = new Preview.Builder();
            if (cameraConfiguration.getVideoStabilizationMode().isAtLeast(VideoStabilizationMode.CINEMATIC)) {
                assertFormatRequirement("videoStabilizationMode", format, new InvalidVideoStabilizationMode(cameraConfiguration.getVideoStabilizationMode()), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$2$lambda$0(cameraConfiguration, (CameraDeviceFormat) obj));
                    }
                });
                builder.setPreviewStabilizationEnabled(true);
            }
            if (targetFpsRange != null) {
                Object upper = targetFpsRange.getUpper();
                Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                assertFormatRequirement("fps", format, new InvalidFpsError(((Number) upper).intValue()), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$2$lambda$1(targetFpsRange, (CameraDeviceFormat) obj));
                    }
                });
                builder.setTargetFrameRate(targetFpsRange);
            }
            if (format != null) {
                ResolutionSelector resolutionSelectorBuild = ResolutionSelector_forSizeKt.forSize(new ResolutionSelector.Builder(), enabled2 != null ? format.getVideoSize() : format.getPhotoSize()).setAllowedResolutionMode(0).build();
                Intrinsics.checkNotNullExpressionValue(resolutionSelectorBuild, "build(...)");
                builder.setResolutionSelector(resolutionSelectorBuild);
            }
            Preview previewBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(previewBuild, "build(...)");
            previewBuild.setSurfaceProvider(((CameraConfiguration.Preview) enabled3.getConfig()).getSurfaceProvider());
            cameraSession.setPreviewOutput$react_native_vision_camera_release(previewBuild);
        } else {
            cameraSession.setPreviewOutput$react_native_vision_camera_release(null);
        }
        if (enabled != null) {
            Log.i(CameraSession.TAG, "Creating Photo output...");
            ImageCapture.Builder builder2 = new ImageCapture.Builder();
            builder2.setCaptureMode(((CameraConfiguration.Photo) enabled.getConfig()).getPhotoQualityBalance().toCaptureMode());
            if (format != null) {
                Log.i(CameraSession.TAG, "Photo size: " + format.getPhotoSize());
                ResolutionSelector resolutionSelectorBuild2 = ResolutionSelector_forSizeKt.forSize(new ResolutionSelector.Builder(), format.getPhotoSize()).setAllowedResolutionMode(1).build();
                Intrinsics.checkNotNullExpressionValue(resolutionSelectorBuild2, "build(...)");
                builder2.setResolutionSelector(resolutionSelectorBuild2);
            }
            ImageCapture imageCaptureBuild = builder2.build();
            Intrinsics.checkNotNullExpressionValue(imageCaptureBuild, "build(...)");
            cameraSession.setPhotoOutput$react_native_vision_camera_release(imageCaptureBuild);
        } else {
            cameraSession.setPhotoOutput$react_native_vision_camera_release(null);
        }
        if (enabled2 != null) {
            Log.i(CameraSession.TAG, "Creating Video output...");
            Recorder recorderOutput$react_native_vision_camera_release = cameraSession.getRecorderOutput();
            if (cameraSession.getRecording() != null && recorderOutput$react_native_vision_camera_release != null) {
                Log.i(CameraSession.TAG, "Re-using active Recorder because we are currently recording...");
            } else {
                Log.i(CameraSession.TAG, "Creating new Recorder...");
                Recorder.Builder builder3 = new Recorder.Builder();
                if (format != null) {
                    builder3.setQualitySelector(format.getVideoQualitySelector());
                }
                Double bitRateOverride = ((CameraConfiguration.Video) enabled2.getConfig()).getBitRateOverride();
                if (bitRateOverride != null) {
                    builder3.setTargetVideoEncodingBitRate((int) (bitRateOverride.doubleValue() * ((double) 1000000)));
                }
                Double bitRateMultiplier = ((CameraConfiguration.Video) enabled2.getConfig()).getBitRateMultiplier();
                if (bitRateMultiplier != null) {
                    double dDoubleValue = bitRateMultiplier.doubleValue();
                    if (format == null) {
                        throw new PropRequiresFormatToBeNonNullError("videoBitRate");
                    }
                    Integer recommendedBitRate = CamcorderProfileUtils.INSTANCE.getRecommendedBitRate(cameraId, format.getVideoSize());
                    if (recommendedBitRate != null) {
                        builder3.setTargetVideoEncodingBitRate((int) (((double) recommendedBitRate.intValue()) * dDoubleValue));
                    }
                }
                recorderOutput$react_native_vision_camera_release = builder3.build();
                Intrinsics.checkNotNull(recorderOutput$react_native_vision_camera_release);
            }
            VideoCapture.Builder builder4 = new VideoCapture.Builder(recorderOutput$react_native_vision_camera_release);
            if (((CameraConfiguration.Video) enabled2.getConfig()).isMirrored()) {
                builder4.setMirrorMode(1);
            } else {
                builder4.setMirrorMode(0);
            }
            if (cameraConfiguration.getVideoStabilizationMode().isAtLeast(VideoStabilizationMode.STANDARD)) {
                assertFormatRequirement("videoStabilizationMode", format, new InvalidVideoStabilizationMode(cameraConfiguration.getVideoStabilizationMode()), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$11$lambda$8(cameraConfiguration, (CameraDeviceFormat) obj));
                    }
                });
                builder4.setVideoStabilizationEnabled(true);
            }
            if (targetFpsRange != null) {
                Object upper2 = targetFpsRange.getUpper();
                Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
                assertFormatRequirement("fps", format, new InvalidFpsError(((Number) upper2).intValue()), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$11$lambda$9(targetFpsRange, (CameraDeviceFormat) obj));
                    }
                });
                builder4.setTargetFrameRate(targetFpsRange);
            }
            if (((CameraConfiguration.Video) enabled2.getConfig()).getEnableHdr()) {
                assertFormatRequirement("videoHdr", format, new InvalidVideoHdrError(), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$11$lambda$10((CameraDeviceFormat) obj));
                    }
                });
                builder4.setDynamicRange(DynamicRange.HDR_UNSPECIFIED_10_BIT);
            }
            if (format != null) {
                Log.i(CameraSession.TAG, "Video size: " + format.getVideoSize());
                ResolutionSelector resolutionSelectorBuild3 = ResolutionSelector_forSizeKt.forSize(new ResolutionSelector.Builder(), format.getVideoSize()).setAllowedResolutionMode(0).build();
                Intrinsics.checkNotNullExpressionValue(resolutionSelectorBuild3, "build(...)");
                builder4.setResolutionSelector(resolutionSelectorBuild3);
            }
            VideoCapture<Recorder> videoCaptureBuild = builder4.build();
            Intrinsics.checkNotNullExpressionValue(videoCaptureBuild, "build(...)");
            cameraSession.setVideoOutput$react_native_vision_camera_release(videoCaptureBuild);
            cameraSession.setRecorderOutput$react_native_vision_camera_release(recorderOutput$react_native_vision_camera_release);
        } else {
            cameraSession.setVideoOutput$react_native_vision_camera_release(null);
            cameraSession.setRecorderOutput$react_native_vision_camera_release(null);
        }
        CameraConfiguration.Output<CameraConfiguration.FrameProcessor> frameProcessor = cameraConfiguration.getFrameProcessor();
        CameraConfiguration.Output.Enabled enabled4 = frameProcessor instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) frameProcessor : null;
        if (enabled4 != null) {
            PixelFormat pixelFormat = ((CameraConfiguration.FrameProcessor) enabled4.getConfig()).getPixelFormat();
            Log.i(CameraSession.TAG, "Creating " + pixelFormat + " Frame Processor output...");
            ImageAnalysis.Builder builder5 = new ImageAnalysis.Builder();
            builder5.setBackpressureStrategy(1);
            builder5.setOutputImageFormat(pixelFormat.toImageAnalysisFormat());
            if (targetFpsRange != null) {
                Object upper3 = targetFpsRange.getUpper();
                Intrinsics.checkNotNullExpressionValue(upper3, "getUpper(...)");
                assertFormatRequirement("fps", format, new InvalidFpsError(((Number) upper3).intValue()), new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$13$lambda$12(targetFpsRange, (CameraDeviceFormat) obj));
                    }
                });
                ImageAnalysis_Builder_setTargetFrameRateKt.setTargetFrameRate(builder5, targetFpsRange);
            }
            if (format != null) {
                Log.i(CameraSession.TAG, "Frame Processor size: " + format.getVideoSize());
                ResolutionSelector resolutionSelectorBuild4 = ResolutionSelector_forSizeKt.forSize(new ResolutionSelector.Builder(), format.getVideoSize()).setAllowedResolutionMode(0).build();
                Intrinsics.checkNotNullExpressionValue(resolutionSelectorBuild4, "build(...)");
                builder5.setResolutionSelector(resolutionSelectorBuild4);
            }
            ImageAnalysis imageAnalysisBuild = builder5.build();
            Intrinsics.checkNotNullExpressionValue(imageAnalysisBuild, "build(...)");
            imageAnalysisBuild.setAnalyzer(CameraQueues.INSTANCE.getVideoQueue().getExecutor(), new FrameProcessorPipeline(cameraSession.getCallback()));
            cameraSession.setFrameProcessorOutput$react_native_vision_camera_release(imageAnalysisBuild);
        } else {
            cameraSession.setFrameProcessorOutput$react_native_vision_camera_release(null);
        }
        CameraConfiguration.Output<CameraConfiguration.CodeScanner> codeScanner = cameraConfiguration.getCodeScanner();
        CameraConfiguration.Output.Enabled enabled5 = codeScanner instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) codeScanner : null;
        if (enabled5 != null) {
            Log.i(CameraSession.TAG, "Creating CodeScanner output...");
            ImageAnalysis imageAnalysisBuild2 = new ImageAnalysis.Builder().build();
            Intrinsics.checkNotNullExpressionValue(imageAnalysisBuild2, "build(...)");
            imageAnalysisBuild2.setAnalyzer(CameraQueues.INSTANCE.getAnalyzerExecutor(), new CodeScannerPipeline((CameraConfiguration.CodeScanner) enabled5.getConfig(), cameraSession.getCallback()));
            cameraSession.setCodeScannerOutput$react_native_vision_camera_release(imageAnalysisBuild2);
        } else {
            cameraSession.setCodeScannerOutput$react_native_vision_camera_release(null);
        }
        Log.i(CameraSession.TAG, "Successfully created new Outputs for Camera #" + cameraConfiguration.getCameraId() + "!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$2$lambda$0(CameraConfiguration cameraConfiguration, CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return cameraDeviceFormat.getVideoStabilizationModes().contains(cameraConfiguration.getVideoStabilizationMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$2$lambda$1(Range range, CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= cameraDeviceFormat.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= cameraDeviceFormat.getMaxFps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$11$lambda$8(CameraConfiguration cameraConfiguration, CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return cameraDeviceFormat.getVideoStabilizationModes().contains(cameraConfiguration.getVideoStabilizationMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$11$lambda$9(Range range, CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= cameraDeviceFormat.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= cameraDeviceFormat.getMaxFps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$11$lambda$10(CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return cameraDeviceFormat.getSupportsVideoHdr();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureOutputs$lambda$13$lambda$12(Range range, CameraDeviceFormat cameraDeviceFormat) {
        Intrinsics.checkNotNullParameter(cameraDeviceFormat, "it");
        return ((double) ((Number) range.getLower()).intValue()) >= cameraDeviceFormat.getMinFps() && ((double) ((Number) range.getUpper()).intValue()) <= cameraDeviceFormat.getMaxFps();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0193  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:62:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f9  */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"RestrictedApi"})
    @Nullable
    public static final Object configureCamera(@NotNull CameraSession cameraSession, @NotNull ProcessCameraProvider processCameraProvider, @NotNull CameraConfiguration cameraConfiguration, @NotNull Continuation<? super Unit> continuation) throws NoCameraDeviceError, PhotoHdrAndVideoHdrNotSupportedSimultaneously, LowLightBoostNotSupportedWithHdr, NoOutputsError {
        AnonymousClass1 anonymousClass1;
        CameraSelector cameraSelectorBuild;
        int i;
        int i2;
        int i3;
        int i4;
        List<? extends UseCase> list;
        CameraConfiguration cameraConfiguration2;
        final CameraSession cameraSession2;
        ProcessCameraProvider processCameraProvider2;
        CameraConfiguration cameraConfiguration3;
        CameraSession cameraSession3;
        ProcessCameraProvider processCameraProvider3;
        List<? extends UseCase> list2;
        int i5;
        int i6;
        int i7;
        boolean z;
        List<? extends UseCase> list3;
        CameraConfiguration cameraConfiguration4;
        Object objWithExtension;
        ProcessCameraProvider processCameraProvider4;
        CameraSession cameraSession4;
        CameraConfiguration cameraConfiguration5;
        List<? extends UseCase> list4;
        Camera camera$react_native_vision_camera_release;
        String id;
        CameraInfo cameraInfo;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i8 = anonymousClass1.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i8 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = anonymousClass1.label;
        if (i9 != 0) {
            if (i9 == 1) {
                i7 = anonymousClass1.I$2;
                i5 = anonymousClass1.I$1;
                i6 = anonymousClass1.I$0;
                list2 = (List) anonymousClass1.L$3;
                CameraConfiguration cameraConfiguration6 = (CameraConfiguration) anonymousClass1.L$2;
                processCameraProvider3 = (ProcessCameraProvider) anonymousClass1.L$1;
                cameraSession3 = (CameraSession) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                cameraConfiguration3 = cameraConfiguration6;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list4 = (List) anonymousClass1.L$3;
                cameraConfiguration5 = (CameraConfiguration) anonymousClass1.L$2;
                processCameraProvider4 = (ProcessCameraProvider) anonymousClass1.L$1;
                cameraSession4 = (CameraSession) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            list = list4;
            cameraConfiguration2 = cameraConfiguration5;
            processCameraProvider2 = processCameraProvider4;
            cameraSelectorBuild = (CameraSelector) obj;
            cameraSession2 = cameraSession4;
            if (!cameraSession2.getCurrentUseCases$react_native_vision_camera_release().isEmpty()) {
                int size = cameraSession2.getCurrentUseCases$react_native_vision_camera_release().size();
                camera$react_native_vision_camera_release = cameraSession2.getCamera();
                if (camera$react_native_vision_camera_release != null || (cameraInfo = camera$react_native_vision_camera_release.getCameraInfo()) == null) {
                    id = null;
                } else {
                    id = CameraInfo_idKt.getId(cameraInfo);
                }
                Log.i(CameraSession.TAG, "Unbinding " + size + " use-cases for Camera #" + id + "...");
                UseCase[] useCaseArr = (UseCase[]) cameraSession2.getCurrentUseCases$react_native_vision_camera_release().toArray(new UseCase[0]);
                processCameraProvider2.unbind((UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length));
            }
            Log.i(CameraSession.TAG, "Binding " + list.size() + " use-cases...");
            UseCase[] useCaseArr2 = (UseCase[]) list.toArray(new UseCase[0]);
            cameraSession2.setCamera$react_native_vision_camera_release(processCameraProvider2.bindToLifecycle(cameraSession2, cameraSelectorBuild, (UseCase[]) Arrays.copyOf(useCaseArr2, useCaseArr2.length)));
            cameraSession2.getCallback().onInitialized();
            cameraSession2.setCurrentUseCases$react_native_vision_camera_release(list);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Camera camera$react_native_vision_camera_release2 = cameraSession2.getCamera();
            Intrinsics.checkNotNull(camera$react_native_vision_camera_release2);
            camera$react_native_vision_camera_release2.getCameraInfo().getCameraState().observe(cameraSession2, new CameraSession_ConfigurationKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj2) {
                    return CameraSession_ConfigurationKt.configureCamera$lambda$15(booleanRef, cameraSession2, (CameraState) obj2);
                }
            }));
            Log.i(CameraSession.TAG, "Successfully bound Camera #" + cameraConfiguration2.getCameraId() + "!");
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Log.i(CameraSession.TAG, "Binding Camera #" + cameraConfiguration.getCameraId() + "...");
        cameraSession.checkCameraPermission$react_native_vision_camera_release();
        List<? extends UseCase> listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new UseCase[]{cameraSession.getPreviewOutput(), cameraSession.getPhotoOutput(), cameraSession.getVideoOutput$react_native_vision_camera_release(), cameraSession.getFrameProcessorOutput(), cameraSession.getCodeScannerOutput()});
        if (listListOfNotNull.isEmpty()) {
            throw new NoOutputsError();
        }
        String cameraId = cameraConfiguration.getCameraId();
        if (cameraId == null) {
            throw new NoCameraDeviceError();
        }
        cameraSelectorBuild = CameraSelector_byIdKt.byId(new CameraSelector.Builder(), cameraId).build();
        Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "build(...)");
        if (!listListOfNotNull.isEmpty()) {
            Iterator<T> it = listListOfNotNull.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = 0;
                    break;
                }
                DynamicRange dynamicRange = ((UseCase) it.next()).getCurrentConfig().getDynamicRange();
                Intrinsics.checkNotNullExpressionValue(dynamicRange, "getDynamicRange(...)");
                if (!DynamicRange_isSDRKt.isSDR(dynamicRange)) {
                    i = 1;
                    break;
                }
            }
        } else {
            i = 0;
            break;
        }
        int i10 = (cameraSession.getCodeScannerOutput() == null && cameraSession.getFrameProcessorOutput() == null) ? 0 : 1;
        CameraConfiguration.Output<CameraConfiguration.Photo> photo = cameraConfiguration.getPhoto();
        CameraConfiguration.Output.Enabled enabled = photo instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) photo : null;
        i2 = (enabled == null || !((CameraConfiguration.Photo) enabled.getConfig()).getEnableHdr()) ? 0 : 1;
        if (i2 == 0) {
            i3 = i10;
            i4 = i;
            list = listListOfNotNull;
            cameraConfiguration2 = cameraConfiguration;
            cameraSession2 = cameraSession;
            processCameraProvider2 = processCameraProvider;
        } else {
            if (i != 0) {
                throw new PhotoHdrAndVideoHdrNotSupportedSimultaneously();
            }
            Context context$react_native_vision_camera_release = cameraSession.getContext();
            anonymousClass1.L$0 = cameraSession;
            anonymousClass1.L$1 = processCameraProvider;
            cameraConfiguration3 = cameraConfiguration;
            anonymousClass1.L$2 = cameraConfiguration3;
            anonymousClass1.L$3 = listListOfNotNull;
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i10;
            anonymousClass1.I$2 = i2;
            anonymousClass1.label = 1;
            int i11 = i2;
            int i12 = i10;
            int i13 = i;
            Object objWithExtension2 = CameraSelector_withExtensionKt.withExtension(cameraSelectorBuild, context$react_native_vision_camera_release, processCameraProvider, i10, 2, "HDR", anonymousClass1);
            if (objWithExtension2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            cameraSession3 = cameraSession;
            processCameraProvider3 = processCameraProvider;
            list2 = listListOfNotNull;
            obj = objWithExtension2;
            i5 = i12;
            i6 = i13;
            i7 = i11;
        }
        if (!cameraConfiguration2.getEnableLowLightBoost()) {
            if (i4 == 0) {
                throw new LowLightBoostNotSupportedWithHdr();
            }
            if (i2 == 0) {
                throw new LowLightBoostNotSupportedWithHdr();
            }
            Context context$react_native_vision_camera_release2 = cameraSession2.getContext();
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            anonymousClass1.L$0 = cameraSession2;
            anonymousClass1.L$1 = processCameraProvider2;
            anonymousClass1.L$2 = cameraConfiguration2;
            anonymousClass1.L$3 = list;
            anonymousClass1.label = 2;
            list3 = list;
            cameraConfiguration4 = cameraConfiguration2;
            objWithExtension = CameraSelector_withExtensionKt.withExtension(cameraSelectorBuild, context$react_native_vision_camera_release2, processCameraProvider2, z, 3, "NIGHT", anonymousClass1);
            if (objWithExtension == coroutine_suspended) {
                return coroutine_suspended;
            }
            processCameraProvider4 = processCameraProvider2;
            cameraSession4 = cameraSession2;
            obj = objWithExtension;
            cameraConfiguration5 = cameraConfiguration4;
            list4 = list3;
            list = list4;
            cameraConfiguration2 = cameraConfiguration5;
            processCameraProvider2 = processCameraProvider4;
            cameraSelectorBuild = (CameraSelector) obj;
            cameraSession2 = cameraSession4;
        }
        if (!cameraSession2.getCurrentUseCases$react_native_vision_camera_release().isEmpty()) {
            int size2 = cameraSession2.getCurrentUseCases$react_native_vision_camera_release().size();
            camera$react_native_vision_camera_release = cameraSession2.getCamera();
            if (camera$react_native_vision_camera_release != null) {
                id = null;
            } else {
                id = null;
            }
            Log.i(CameraSession.TAG, "Unbinding " + size2 + " use-cases for Camera #" + id + "...");
            UseCase[] useCaseArr3 = (UseCase[]) cameraSession2.getCurrentUseCases$react_native_vision_camera_release().toArray(new UseCase[0]);
            processCameraProvider2.unbind((UseCase[]) Arrays.copyOf(useCaseArr3, useCaseArr3.length));
        }
        Log.i(CameraSession.TAG, "Binding " + list.size() + " use-cases...");
        UseCase[] useCaseArr4 = (UseCase[]) list.toArray(new UseCase[0]);
        cameraSession2.setCamera$react_native_vision_camera_release(processCameraProvider2.bindToLifecycle(cameraSession2, cameraSelectorBuild, (UseCase[]) Arrays.copyOf(useCaseArr4, useCaseArr4.length)));
        cameraSession2.getCallback().onInitialized();
        cameraSession2.setCurrentUseCases$react_native_vision_camera_release(list);
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Camera camera$react_native_vision_camera_release3 = cameraSession2.getCamera();
        Intrinsics.checkNotNull(camera$react_native_vision_camera_release3);
        camera$react_native_vision_camera_release3.getCameraInfo().getCameraState().observe(cameraSession2, new CameraSession_ConfigurationKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return CameraSession_ConfigurationKt.configureCamera$lambda$15(booleanRef2, cameraSession2, (CameraState) obj2);
            }
        }));
        Log.i(CameraSession.TAG, "Successfully bound Camera #" + cameraConfiguration2.getCameraId() + "!");
        return Unit.INSTANCE;
        i2 = i7;
        i3 = i5;
        i4 = i6;
        cameraSelectorBuild = (CameraSelector) obj;
        cameraSession2 = cameraSession3;
        cameraConfiguration2 = cameraConfiguration3;
        processCameraProvider2 = processCameraProvider3;
        list = list2;
        if (!cameraConfiguration2.getEnableLowLightBoost()) {
            if (i4 == 0) {
                throw new LowLightBoostNotSupportedWithHdr();
            }
            if (i2 == 0) {
                throw new LowLightBoostNotSupportedWithHdr();
            }
            Context context$react_native_vision_camera_release3 = cameraSession2.getContext();
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            anonymousClass1.L$0 = cameraSession2;
            anonymousClass1.L$1 = processCameraProvider2;
            anonymousClass1.L$2 = cameraConfiguration2;
            anonymousClass1.L$3 = list;
            anonymousClass1.label = 2;
            list3 = list;
            cameraConfiguration4 = cameraConfiguration2;
            objWithExtension = CameraSelector_withExtensionKt.withExtension(cameraSelectorBuild, context$react_native_vision_camera_release3, processCameraProvider2, z, 3, "NIGHT", anonymousClass1);
            if (objWithExtension == coroutine_suspended) {
                return coroutine_suspended;
            }
            processCameraProvider4 = processCameraProvider2;
            cameraSession4 = cameraSession2;
            obj = objWithExtension;
            cameraConfiguration5 = cameraConfiguration4;
            list4 = list3;
            list = list4;
            cameraConfiguration2 = cameraConfiguration5;
            processCameraProvider2 = processCameraProvider4;
            cameraSelectorBuild = (CameraSelector) obj;
            cameraSession2 = cameraSession4;
        }
        if (!cameraSession2.getCurrentUseCases$react_native_vision_camera_release().isEmpty()) {
            int size3 = cameraSession2.getCurrentUseCases$react_native_vision_camera_release().size();
            camera$react_native_vision_camera_release = cameraSession2.getCamera();
            if (camera$react_native_vision_camera_release != null) {
                id = null;
            } else {
                id = null;
            }
            Log.i(CameraSession.TAG, "Unbinding " + size3 + " use-cases for Camera #" + id + "...");
            UseCase[] useCaseArr5 = (UseCase[]) cameraSession2.getCurrentUseCases$react_native_vision_camera_release().toArray(new UseCase[0]);
            processCameraProvider2.unbind((UseCase[]) Arrays.copyOf(useCaseArr5, useCaseArr5.length));
        }
        Log.i(CameraSession.TAG, "Binding " + list.size() + " use-cases...");
        UseCase[] useCaseArr6 = (UseCase[]) list.toArray(new UseCase[0]);
        cameraSession2.setCamera$react_native_vision_camera_release(processCameraProvider2.bindToLifecycle(cameraSession2, cameraSelectorBuild, (UseCase[]) Arrays.copyOf(useCaseArr6, useCaseArr6.length)));
        cameraSession2.getCallback().onInitialized();
        cameraSession2.setCurrentUseCases$react_native_vision_camera_release(list);
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        Camera camera$react_native_vision_camera_release4 = cameraSession2.getCamera();
        Intrinsics.checkNotNull(camera$react_native_vision_camera_release4);
        camera$react_native_vision_camera_release4.getCameraInfo().getCameraState().observe(cameraSession2, new CameraSession_ConfigurationKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mrousavy.camera.core.CameraSession_ConfigurationKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj2) {
                return CameraSession_ConfigurationKt.configureCamera$lambda$15(booleanRef3, cameraSession2, (CameraState) obj2);
            }
        }));
        Log.i(CameraSession.TAG, "Successfully bound Camera #" + cameraConfiguration2.getCameraId() + "!");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureCamera$lambda$15(Ref.BooleanRef booleanRef, CameraSession cameraSession, CameraState cameraState) {
        Log.i(CameraSession.TAG, "Camera State: " + cameraState.getType() + " (has error: " + (cameraState.getError() != null) + ")");
        boolean z = cameraState.getType() == CameraState.Type.OPEN;
        if (z != booleanRef.element) {
            if (z) {
                cameraSession.getCallback().onStarted();
            } else {
                cameraSession.getCallback().onStopped();
            }
            booleanRef.element = z;
        }
        CameraState.StateError error = cameraState.getError();
        if (error != null) {
            cameraSession.getCallback().onError(StateError_toCameraErrorKt.toCameraError(error));
        }
        return Unit.INSTANCE;
    }

    public static final void configureSideProps(@NotNull CameraSession cameraSession, @NotNull CameraConfiguration cameraConfiguration) throws CameraNotReadyError, FlashUnavailableError {
        Intrinsics.checkNotNullParameter(cameraSession, "<this>");
        Intrinsics.checkNotNullParameter(cameraConfiguration, "config");
        Camera camera$react_native_vision_camera_release = cameraSession.getCamera();
        if (camera$react_native_vision_camera_release == null) {
            throw new CameraNotReadyError();
        }
        ZoomState zoomState = (ZoomState) camera$react_native_vision_camera_release.getCameraInfo().getZoomState().getValue();
        if (!Intrinsics.areEqual(zoomState != null ? Float.valueOf(zoomState.getZoomRatio()) : null, cameraConfiguration.getZoom())) {
            camera$react_native_vision_camera_release.getCameraControl().setZoomRatio(cameraConfiguration.getZoom());
        }
        Integer num = (Integer) camera$react_native_vision_camera_release.getCameraInfo().getTorchState().getValue();
        boolean z = num != null && num.intValue() == 1;
        boolean z2 = cameraConfiguration.getTorch() == Torch.ON;
        if (z != z2) {
            if (z2 && !camera$react_native_vision_camera_release.getCameraInfo().hasFlashUnit()) {
                throw new FlashUnavailableError();
            }
            camera$react_native_vision_camera_release.getCameraControl().enableTorch(z2);
        }
        int exposureCompensationIndex = camera$react_native_vision_camera_release.getCameraInfo().getExposureState().getExposureCompensationIndex();
        Double exposure = cameraConfiguration.getExposure();
        int iRoundToInt = exposure != null ? MathKt.roundToInt(exposure.doubleValue()) : 0;
        if (exposureCompensationIndex != iRoundToInt) {
            camera$react_native_vision_camera_release.getCameraControl().setExposureCompensationIndex(iRoundToInt);
        }
    }

    public static final void configureIsActive(@NotNull CameraSession cameraSession, @NotNull CameraConfiguration cameraConfiguration) {
        Intrinsics.checkNotNullParameter(cameraSession, "<this>");
        Intrinsics.checkNotNullParameter(cameraConfiguration, "config");
        if (cameraConfiguration.isActive()) {
            cameraSession.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
            cameraSession.getLifecycleRegistry().setCurrentState(Lifecycle.State.RESUMED);
        } else {
            cameraSession.getLifecycleRegistry().setCurrentState(Lifecycle.State.STARTED);
            cameraSession.getLifecycleRegistry().setCurrentState(Lifecycle.State.CREATED);
        }
    }
}
