package com.disney.hkdluilib.view.selfie;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.media.ExifInterface;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.e0;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewCameraSelfieBinding;
import com.disney.hkdluilib.view.scanner.CameraSelfieState;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.common.util.concurrent.p;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.io.File;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!JW\u0010*\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020%0$2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e0$2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010(2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\n0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/disney/hkdluilib/view/selfie/SelfieView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "bindCameraPreview", "(Landroidx/camera/lifecycle/ProcessCameraProvider;Landroidx/lifecycle/e0;)V", "retakePhoto", "()V", "flipCamera", "(Landroidx/lifecycle/e0;)V", "takePhoto", "", "isActive", "setAvailableCameraState", "(Z)V", "Landroid/graphics/Bitmap;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "", "angle", "rotateImage", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "mirrorImage", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;", "cameraState", "Lkotlin/Function1;", "", "imageCompressFunction", "onTakePhoto", "Lkotlin/Function0;", "onClickPermissionButton", "bind", "(Lcom/disney/hkdluilib/view/scanner/CameraSelfieState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/e0;)V", "Landroidx/camera/core/ImageCapture;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "Lcom/google/common/util/concurrent/p;", "cameraProviderFuture", "Lcom/google/common/util/concurrent/p;", "currentBitmap", "Landroid/graphics/Bitmap;", "confirmHints", "Ljava/lang/String;", "cameraHints", "lensFacing", "I", "Lcom/disney/hkdluilib/databinding/ViewCameraSelfieBinding;", "binding", "Lcom/disney/hkdluilib/databinding/ViewCameraSelfieBinding;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfieView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfieView.kt\ncom/disney/hkdluilib/view/selfie/SelfieView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,297:1\n257#2,2:298\n257#2,2:300\n257#2,2:302\n257#2,2:304\n257#2,2:306\n257#2,2:308\n257#2,2:310\n257#2,2:312\n257#2,2:314\n257#2,2:316\n257#2,2:318\n257#2,2:320\n257#2,2:322\n257#2,2:324\n257#2,2:326\n257#2,2:328\n257#2,2:330\n257#2,2:332\n*S KotlinDebug\n*F\n+ 1 SelfieView.kt\ncom/disney/hkdluilib/view/selfie/SelfieView\n*L\n51#1:298,2\n70#1:300,2\n71#1:302,2\n72#1:304,2\n73#1:306,2\n75#1:308,2\n80#1:310,2\n81#1:312,2\n256#1:314,2\n257#1:316,2\n258#1:318,2\n261#1:320,2\n262#1:322,2\n266#1:324,2\n267#1:326,2\n268#1:328,2\n271#1:330,2\n272#1:332,2\n*E\n"})
public final class SelfieView extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewCameraSelfieBinding binding;
    private String cameraHints;
    private p<ProcessCameraProvider> cameraProviderFuture;
    private String confirmHints;
    private Bitmap currentBitmap;
    private ImageCapture imageCapture;
    private int lensFacing;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelfieView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bind$default(SelfieView selfieView, CameraSelfieState cameraSelfieState, Function1 function1, Function1 function2, Function0 function0, e0 e0Var, int i, Object obj) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        if ((i & 8) != 0) {
            function0 = null;
        }
        selfieView.bind(cameraSelfieState, function1, function2, function0, e0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(boolean z, SelfieView selfieView, View view) {
        if (z) {
            selfieView.takePhoto();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(boolean z, SelfieView selfieView, e0 e0Var, View view) throws ExecutionException, InterruptedException {
        if (z) {
            selfieView.flipCamera(e0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2(SelfieView selfieView, Function1 function1, Function1 function2, View view) {
        Bitmap bitmap = selfieView.currentBitmap;
        if (bitmap != null) {
            function1.invoke(function2.invoke(bitmap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void bindCameraPreview(ProcessCameraProvider cameraProvider, e0 lifecycleOwner) {
        cameraProvider.unbindAll();
        ImageCapture imageCaptureBuild = new ImageCapture.Builder().setTargetResolution(new Size(1080, 1080)).setCaptureMode(1).build();
        Intrinsics.checkNotNullExpressionValue(imageCaptureBuild, "build(...)");
        this.imageCapture = imageCaptureBuild;
        this.binding.preview.setImplementationMode(PreviewView.ImplementationMode.PERFORMANCE);
        UseCase useCaseBuild = new Preview.Builder().build();
        Intrinsics.checkNotNullExpressionValue(useCaseBuild, "build(...)");
        CameraSelector cameraSelectorBuild = new CameraSelector.Builder().requireLensFacing(this.lensFacing).build();
        Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "build(...)");
        useCaseBuild.setSurfaceProvider(this.binding.preview.getSurfaceProvider());
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCapture");
            imageCapture = null;
        }
        cameraProvider.bindToLifecycle(lifecycleOwner, cameraSelectorBuild, new UseCase[]{useCaseBuild, imageCapture});
    }

    private final void flipCamera(e0 lifecycleOwner) throws ExecutionException, InterruptedException {
        this.lensFacing = this.lensFacing == 1 ? 0 : 1;
        Object obj = this.cameraProviderFuture.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        bindCameraPreview((ProcessCameraProvider) obj, lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap mirrorImage(Bitmap source) {
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retakePhoto() {
        this.currentBitmap = null;
        setAvailableCameraState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAvailableCameraState(boolean isActive) {
        if (isActive) {
            this.binding.preview.setVisibility(0);
            ImageView imageView = this.binding.avatar;
            Intrinsics.checkNotNullExpressionValue(imageView, "avatar");
            imageView.setVisibility(0);
            ImageView imageView2 = this.binding.takePictureButton;
            Intrinsics.checkNotNullExpressionValue(imageView2, "takePictureButton");
            imageView2.setVisibility(0);
            ImageView imageView3 = this.binding.flipCameraButton;
            Intrinsics.checkNotNullExpressionValue(imageView3, "flipCameraButton");
            imageView3.setVisibility(0);
            ImageView imageView4 = this.binding.capturedImage;
            Intrinsics.checkNotNullExpressionValue(imageView4, "capturedImage");
            imageView4.setVisibility(8);
            LinearLayout linearLayout = this.binding.confirmBottomButtonVC;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "confirmBottomButtonVC");
            linearLayout.setVisibility(8);
            this.binding.cameraHints.setText(this.cameraHints);
            return;
        }
        this.binding.preview.setVisibility(4);
        ImageView imageView5 = this.binding.avatar;
        Intrinsics.checkNotNullExpressionValue(imageView5, "avatar");
        imageView5.setVisibility(8);
        ImageView imageView6 = this.binding.takePictureButton;
        Intrinsics.checkNotNullExpressionValue(imageView6, "takePictureButton");
        imageView6.setVisibility(8);
        ImageView imageView7 = this.binding.flipCameraButton;
        Intrinsics.checkNotNullExpressionValue(imageView7, "flipCameraButton");
        imageView7.setVisibility(8);
        ImageView imageView8 = this.binding.capturedImage;
        Intrinsics.checkNotNullExpressionValue(imageView8, "capturedImage");
        imageView8.setVisibility(0);
        LinearLayout linearLayout2 = this.binding.confirmBottomButtonVC;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "confirmBottomButtonVC");
        linearLayout2.setVisibility(0);
        this.binding.cameraHints.setText(this.confirmHints);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void takePhoto() {
        final File file = new File(getContext().getCacheDir(), "temp_photo_" + System.currentTimeMillis() + ".jpg");
        ImageCapture.OutputFileOptions outputFileOptionsBuild = new ImageCapture.OutputFileOptions.Builder(file).build();
        Intrinsics.checkNotNullExpressionValue(outputFileOptionsBuild, "build(...)");
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageCapture");
            imageCapture = null;
        }
        imageCapture.takePicture(outputFileOptionsBuild, androidx.core.content.a.getMainExecutor(getContext()), new ImageCapture.OnImageSavedCallback() { // from class: com.disney.hkdluilib.view.selfie.SelfieView.takePhoto.1
            public void onError(ImageCaptureException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                file.delete();
            }

            public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
                Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
                try {
                    Bitmap bitmapDecodeFile = BitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath());
                    int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
                    if (attributeInt == 3) {
                        SelfieView selfieView = this;
                        Intrinsics.checkNotNull(bitmapDecodeFile);
                        bitmapDecodeFile = selfieView.rotateImage(bitmapDecodeFile, 180.0f);
                    } else if (attributeInt == 6) {
                        SelfieView selfieView2 = this;
                        Intrinsics.checkNotNull(bitmapDecodeFile);
                        bitmapDecodeFile = selfieView2.rotateImage(bitmapDecodeFile, 90.0f);
                    } else if (attributeInt == 8) {
                        SelfieView selfieView3 = this;
                        Intrinsics.checkNotNull(bitmapDecodeFile);
                        bitmapDecodeFile = selfieView3.rotateImage(bitmapDecodeFile, 270.0f);
                    }
                    if (this.lensFacing == 0) {
                        SelfieView selfieView4 = this;
                        Intrinsics.checkNotNull(bitmapDecodeFile);
                        bitmapDecodeFile = selfieView4.mirrorImage(bitmapDecodeFile);
                    }
                    this.currentBitmap = bitmapDecodeFile;
                    this.binding.capturedImage.setImageBitmap(bitmapDecodeFile);
                    this.setAvailableCameraState(false);
                } finally {
                    file.delete();
                }
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(CameraSelfieState cameraState, final Function1<? super Bitmap, String> imageCompressFunction, final Function1<? super String, Unit> onTakePhoto, final Function0<Unit> onClickPermissionButton, final e0 lifecycleOwner) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(imageCompressFunction, "imageCompressFunction");
        Intrinsics.checkNotNullParameter(onTakePhoto, "onTakePhoto");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        final boolean z = androidx.core.content.a.checkSelfPermission(this.binding.getRoot().getContext(), "android.permission.CAMERA") == 0;
        if (z) {
            Object obj = this.cameraProviderFuture.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            bindCameraPreview((ProcessCameraProvider) obj, lifecycleOwner);
        }
        setVisibility(0);
        HyperionButton hyperionButton = this.binding.permissionDeniedButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "permissionDeniedButton");
        boolean z2 = cameraState instanceof CameraSelfieState.PermissionDenied;
        hyperionButton.setVisibility(z2 ? 0 : 8);
        TextView textView = this.binding.permissionDeniedLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "permissionDeniedLabel");
        textView.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.binding.permissionDeniedContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "permissionDeniedContainer");
        linearLayout.setVisibility(z2 ? 0 : 8);
        TextView textView2 = this.binding.disabledLabel;
        Intrinsics.checkNotNullExpressionValue(textView2, "disabledLabel");
        boolean z3 = cameraState instanceof CameraSelfieState.Disabled;
        textView2.setVisibility(z3 ? 0 : 8);
        if (cameraState instanceof CameraSelfieState.AvailableToUseCamera) {
            CameraSelfieState.AvailableToUseCamera availableToUseCamera = (CameraSelfieState.AvailableToUseCamera) cameraState;
            this.confirmHints = availableToUseCamera.getConfirmHints();
            this.cameraHints = availableToUseCamera.getCameraHints();
            TextView textView3 = this.binding.cameraHints;
            Intrinsics.checkNotNullExpressionValue(textView3, "cameraHints");
            textView3.setVisibility(0);
            View view = this.binding.cameraAreaBackground;
            Intrinsics.checkNotNullExpressionValue(view, "cameraAreaBackground");
            view.setVisibility(0);
            this.binding.cameraHints.setText(this.cameraHints);
            this.binding.retake.setText(availableToUseCamera.getRetakeLabel());
            this.binding.confirmButton.setText(availableToUseCamera.getConfirmLabel());
            setAvailableCameraState(true);
            this.binding.takePictureButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.selfie.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SelfieView.bind$lambda$0(z, this, view2);
                }
            });
            this.binding.flipCameraButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.selfie.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws ExecutionException, InterruptedException {
                    SelfieView.bind$lambda$1(z, this, lifecycleOwner, view2);
                }
            });
            this.binding.confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.selfie.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SelfieView.bind$lambda$2(this.a, onTakePhoto, imageCompressFunction, view2);
                }
            });
            this.binding.retake.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.selfie.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.retakePhoto();
                }
            });
        } else if (z3) {
            this.binding.disabledLabel.setText(((CameraSelfieState.Disabled) cameraState).getDisabledLabel());
        } else {
            if (!z2) {
                throw new NoWhenBranchMatchedException();
            }
            CameraSelfieState.PermissionDenied permissionDenied = (CameraSelfieState.PermissionDenied) cameraState;
            this.binding.permissionDeniedLabel.setText(permissionDenied.getPermissionLabel());
            this.binding.permissionDeniedButton.setText(permissionDenied.getButtonLabel());
            this.binding.permissionDeniedButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.selfie.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SelfieView.bind$lambda$4(onClickPermissionButton, view2);
                }
            });
        }
        ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: com.disney.hkdluilib.view.selfie.SelfieView$bind$paddingProvider$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), this.this$0.getResources().getDimension(R.dimen.radius_16));
            }
        };
        this.binding.preview.setOutlineProvider(viewOutlineProvider);
        this.binding.preview.setClipToOutline(true);
        this.binding.capturedImage.setOutlineProvider(viewOutlineProvider);
        this.binding.capturedImage.setClipToOutline(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SelfieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SelfieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.confirmHints = "";
        this.cameraHints = "";
        ViewCameraSelfieBinding viewCameraSelfieBindingInflate = ViewCameraSelfieBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCameraSelfieBindingInflate, "inflate(...)");
        this.binding = viewCameraSelfieBindingInflate;
        setVisibility(8);
        p<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(this.binding.getRoot().getContext());
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
        this.cameraProviderFuture = processCameraProvider;
    }

    public /* synthetic */ SelfieView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
