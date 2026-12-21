package com.mrousavy.camera.core;

import android.location.Location;
import android.media.AudioManager;
import android.media.MediaActionSound;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.Camera;
import androidx.camera.core.ImageCapture;
import com.mrousavy.camera.core.extensions.ImageCapture_takePictureKt$takePicture$2$1;
import com.mrousavy.camera.core.extensions.PhotoFileInfo;
import com.mrousavy.camera.core.types.Flash;
import com.mrousavy.camera.core.types.Orientation;
import com.mrousavy.camera.core.types.TakePhotoOptions;
import com.mrousavy.camera.core.utils.FileUtils;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u0005\"\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"takePhoto", "Lcom/mrousavy/camera/core/Photo;", "Lcom/mrousavy/camera/core/CameraSession;", "options", "Lcom/mrousavy/camera/core/types/TakePhotoOptions;", "(Lcom/mrousavy/camera/core/CameraSession;Lcom/mrousavy/camera/core/types/TakePhotoOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSilent", "", "Landroid/media/AudioManager;", "(Landroid/media/AudioManager;)Z", "react-native-vision-camera_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraSession+Photo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraSession+Photo.kt\ncom/mrousavy/camera/core/CameraSession_PhotoKt\n+ 2 ImageCapture+takePicture.kt\ncom/mrousavy/camera/core/extensions/ImageCapture_takePictureKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,46:1\n30#2:47\n32#2,20:57\n76#2:77\n351#3,9:48\n360#3,2:78\n*S KotlinDebug\n*F\n+ 1 CameraSession+Photo.kt\ncom/mrousavy/camera/core/CameraSession_PhotoKt\n*L\n27#1:47\n27#1:57,20\n27#1:77\n27#1:48,9\n27#1:78,2\n*E\n"})
public final class CameraSession_PhotoKt {

    /* JADX INFO: renamed from: com.mrousavy.camera.core.CameraSession_PhotoKt$takePhoto$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CameraSession_PhotoKt.takePhoto(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Nullable
    public static final Object takePhoto(@NotNull CameraSession cameraSession, @NotNull TakePhotoOptions takePhotoOptions, @NotNull Continuation<? super Photo> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean z;
        ImageCapture imageCapture;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Camera camera = cameraSession.getCamera();
            if (camera == null) {
                throw new CameraNotReadyError();
            }
            CameraConfiguration configuration = cameraSession.getConfiguration();
            if (configuration == null) {
                throw new CameraNotReadyError();
            }
            CameraConfiguration.Output<CameraConfiguration.Photo> photo = configuration.getPhoto();
            CameraConfiguration.Output.Enabled enabled = photo instanceof CameraConfiguration.Output.Enabled ? (CameraConfiguration.Output.Enabled) photo : null;
            if (enabled == null) {
                throw new PhotoNotEnabledError();
            }
            ImageCapture photoOutput = cameraSession.getPhotoOutput();
            if (photoOutput == null) {
                throw new PhotoNotEnabledError();
            }
            if (takePhotoOptions.getFlash() != Flash.OFF && !camera.getCameraInfo().hasFlashUnit()) {
                throw new FlashUnavailableError();
            }
            photoOutput.setFlashMode(takePhotoOptions.getFlash().toFlashMode());
            ?? r9 = (!takePhotoOptions.getEnableShutterSound() || isSilent(cameraSession.getAudioManager())) ? 0 : 1;
            boolean zIsMirrored = ((CameraConfiguration.Photo) enabled.getConfig()).isMirrored();
            File file = takePhotoOptions.getFile().getFile();
            Intrinsics.checkNotNullExpressionValue(file, "<get-file>(...)");
            MetadataProvider metadataProvider = cameraSession.getMetadataProvider();
            CameraSession.Callback callback = cameraSession.getCallback();
            ExecutorService cameraExecutor = CameraQueues.INSTANCE.getCameraExecutor();
            anonymousClass1.L$0 = photoOutput;
            anonymousClass1.L$1 = photoOutput;
            anonymousClass1.L$2 = file;
            anonymousClass1.L$3 = metadataProvider;
            anonymousClass1.L$4 = callback;
            anonymousClass1.L$5 = cameraExecutor;
            anonymousClass1.I$0 = r9;
            anonymousClass1.Z$0 = zIsMirrored;
            anonymousClass1.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
            cancellableContinuationImpl.initCancellability();
            MediaActionSound mediaActionSound = r9 != 0 ? new MediaActionSound() : null;
            if (mediaActionSound != null) {
                mediaActionSound.load(0);
            }
            ImageCapture.OutputFileOptions.Builder builder = new ImageCapture.OutputFileOptions.Builder(file);
            ImageCapture.Metadata metadata = new ImageCapture.Metadata();
            Location location = metadataProvider.getLocation();
            AnonymousClass1 anonymousClass2 = anonymousClass1;
            if (location != null) {
                Log.i("ImageCapture", "Setting Photo Location to " + location.getLatitude() + ", " + location.getLongitude() + "...");
                metadata.setLocation(metadataProvider.getLocation());
            }
            metadata.setReversedHorizontal(zIsMirrored);
            builder.setMetadata(metadata);
            ImageCapture.OutputFileOptions outputFileOptionsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(outputFileOptionsBuild, "build(...)");
            photoOutput.takePicture(outputFileOptionsBuild, cameraExecutor, new ImageCapture_takePictureKt$takePicture$2$1(r9, mediaActionSound, callback, cancellableContinuationImpl, file, outputFileOptionsBuild));
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = zIsMirrored;
            obj = result;
            imageCapture = photoOutput;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = anonymousClass1.Z$0;
            imageCapture = (ImageCapture) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            z = z2;
        }
        PhotoFileInfo photoFileInfo = (PhotoFileInfo) obj;
        FileUtils.Companion companion = FileUtils.INSTANCE;
        String path = photoFileInfo.getUri().getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        Size imageSize = companion.getImageSize(path);
        Orientation orientationFromSurfaceRotation = Orientation.INSTANCE.fromSurfaceRotation(imageCapture.getTargetRotation());
        String path2 = photoFileInfo.getUri().getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        return new Photo(path2, imageSize.getWidth(), imageSize.getHeight(), orientationFromSurfaceRotation, z);
    }

    private static final boolean isSilent(AudioManager audioManager) {
        return audioManager.getRingerMode() != 2;
    }
}
