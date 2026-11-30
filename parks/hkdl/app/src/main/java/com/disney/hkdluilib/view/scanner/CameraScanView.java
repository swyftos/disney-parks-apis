package com.disney.hkdluilib.view.scanner;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.e0;
import com.disney.hkdluilib.databinding.ViewCameraBinding;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.common.util.concurrent.p;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\u0004\b\u0018\u0010\u0019JC\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraScanView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "Lkotlin/Function1;", "", "", "onScanCode", "Landroidx/lifecycle/e0;", "lifecycleOwner", "bindCameraPreview", "(Landroidx/camera/lifecycle/ProcessCameraProvider;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/e0;)V", "Lcom/disney/hkdluilib/view/scanner/FloatingPromptDisplayModel;", "floatingPromptDisplayModel", "Lkotlin/Function0;", "onPromptShown", "showScanPrompt", "(Lcom/disney/hkdluilib/view/scanner/FloatingPromptDisplayModel;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/hkdluilib/view/scanner/CameraState;", "cameraState", "onClickPermissionButton", "bind", "(Lcom/disney/hkdluilib/view/scanner/CameraState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/e0;)V", "Lcom/google/common/util/concurrent/p;", "cameraProviderFuture", "Lcom/google/common/util/concurrent/p;", "Lcom/disney/hkdluilib/databinding/ViewCameraBinding;", "binding", "Lcom/disney/hkdluilib/databinding/ViewCameraBinding;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraScanView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraScanView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,199:1\n257#2,2:200\n257#2,2:202\n257#2,2:204\n257#2,2:206\n257#2,2:208\n257#2,2:210\n257#2,2:212\n257#2,2:214\n257#2,2:216\n*S KotlinDebug\n*F\n+ 1 CameraScanView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanView\n*L\n39#1:200,2\n69#1:202,2\n70#1:204,2\n71#1:206,2\n72#1:208,2\n73#1:210,2\n74#1:212,2\n75#1:214,2\n90#1:216,2\n*E\n"})
public final class CameraScanView extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewCameraBinding binding;
    private p<ProcessCameraProvider> cameraProviderFuture;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraScanView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bind$default(CameraScanView cameraScanView, CameraState cameraState, Function1 function1, Function0 function0, e0 e0Var, int i, Object obj) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        if ((i & 4) != 0) {
            function0 = null;
        }
        cameraScanView.bind(cameraState, function1, function0, e0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(CameraScanView cameraScanView) {
        float rectangleBottom = cameraScanView.binding.cameraCaptureAreaView.getRectangleBottom();
        ViewCameraBinding viewCameraBinding = cameraScanView.binding;
        TextView textView = viewCameraBinding.scanHints;
        Context context = viewCameraBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setPadding(0, (int) (rectangleBottom + CameraCaptureAreaViewKt.dpToPx(16, context)), 0, 0);
        TextView textView2 = cameraScanView.binding.scanHints;
        Intrinsics.checkNotNullExpressionValue(textView2, "scanHints");
        CharSequence text = cameraScanView.binding.scanHints.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView2.setVisibility(text.length() > 0 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void bindCameraPreview(ProcessCameraProvider cameraProvider, final Function1<? super String, Unit> onScanCode, e0 lifecycleOwner) {
        cameraProvider.unbindAll();
        this.binding.preview.setImplementationMode(PreviewView.ImplementationMode.PERFORMANCE);
        UseCase useCaseBuild = new Preview.Builder().build();
        Intrinsics.checkNotNullExpressionValue(useCaseBuild, "build(...)");
        CameraSelector cameraSelectorBuild = new CameraSelector.Builder().requireLensFacing(1).build();
        Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "build(...)");
        useCaseBuild.setSurfaceProvider(this.binding.preview.getSurfaceProvider());
        UseCase useCaseBuild2 = new ImageAnalysis.Builder().build();
        Intrinsics.checkNotNullExpressionValue(useCaseBuild2, "build(...)");
        useCaseBuild2.setAnalyzer(androidx.core.content.a.getMainExecutor(this.binding.getRoot().getContext()), new QRCodeImageAnalyzer(new QRCodeFoundListener() { // from class: com.disney.hkdluilib.view.scanner.CameraScanView.bindCameraPreview.1
            @Override // com.disney.hkdluilib.view.scanner.QRCodeFoundListener
            public void onQRCodeFound(String qrCode) {
                Intrinsics.checkNotNullParameter(qrCode, "qrCode");
                onScanCode.invoke(qrCode);
            }

            @Override // com.disney.hkdluilib.view.scanner.QRCodeFoundListener
            public void qrCodeNotFound() {
            }
        }));
        cameraProvider.bindToLifecycle(lifecycleOwner, cameraSelectorBuild, new UseCase[]{useCaseBuild2, useCaseBuild});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showScanPrompt$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(CameraState cameraState, Function1<? super String, Unit> onScanCode, final Function0<Unit> onClickPermissionButton, e0 lifecycleOwner) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(onScanCode, "onScanCode");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        setVisibility(0);
        HyperionButton hyperionButton = this.binding.permissionDeniedButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "permissionDeniedButton");
        boolean z = cameraState instanceof CameraState.PermissionDenied;
        hyperionButton.setVisibility(z ? 0 : 8);
        TextView textView = this.binding.permissionDeniedLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "permissionDeniedLabel");
        textView.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.binding.permissionDeniedContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "permissionDeniedContainer");
        linearLayout.setVisibility(z ? 0 : 8);
        TextView textView2 = this.binding.disabledLabel;
        Intrinsics.checkNotNullExpressionValue(textView2, "disabledLabel");
        boolean z2 = cameraState instanceof CameraState.Disabled;
        textView2.setVisibility(z2 ? 0 : 8);
        CameraCaptureAreaView cameraCaptureAreaView = this.binding.cameraCaptureAreaView;
        Intrinsics.checkNotNullExpressionValue(cameraCaptureAreaView, "cameraCaptureAreaView");
        boolean z3 = cameraState instanceof CameraState.AvailableToUseCamera;
        cameraCaptureAreaView.setVisibility(z3 ? 0 : 8);
        TextView textView3 = this.binding.scanPrompt;
        Intrinsics.checkNotNullExpressionValue(textView3, "scanPrompt");
        textView3.setVisibility(z3 ? 0 : 8);
        if (z3) {
            this.binding.scanHints.setText(((CameraState.AvailableToUseCamera) cameraState).getCameraHints());
            this.binding.cameraCaptureAreaView.postDelayed(new Runnable() { // from class: com.disney.hkdluilib.view.scanner.f
                @Override // java.lang.Runnable
                public final void run() {
                    CameraScanView.bind$lambda$0(this.a);
                }
            }, 550L);
        } else if (z2) {
            this.binding.disabledLabel.setText(((CameraState.Disabled) cameraState).getDisabledLabel());
        } else {
            if (!z) {
                throw new NoWhenBranchMatchedException();
            }
            CameraState.PermissionDenied permissionDenied = (CameraState.PermissionDenied) cameraState;
            this.binding.permissionDeniedLabel.setText(permissionDenied.getPermissionLabel());
            this.binding.permissionDeniedButton.setText(permissionDenied.getButtonLabel());
            this.binding.permissionDeniedButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.scanner.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraScanView.bind$lambda$1(onClickPermissionButton, view);
                }
            });
        }
        if (androidx.core.content.a.checkSelfPermission(this.binding.getRoot().getContext(), "android.permission.CAMERA") == 0) {
            Object obj = this.cameraProviderFuture.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            bindCameraPreview((ProcessCameraProvider) obj, onScanCode, lifecycleOwner);
        }
    }

    public final void showScanPrompt(FloatingPromptDisplayModel floatingPromptDisplayModel, final Function0<Unit> onPromptShown) {
        Intrinsics.checkNotNullParameter(floatingPromptDisplayModel, "floatingPromptDisplayModel");
        Intrinsics.checkNotNullParameter(onPromptShown, "onPromptShown");
        TextView textView = this.binding.scanPrompt;
        textView.setText(floatingPromptDisplayModel.getMessage());
        textView.setBackgroundTintList(ColorStateList.valueOf(androidx.core.content.a.getColor(textView.getContext(), floatingPromptDisplayModel.isValid() ? floatingPromptDisplayModel.getValidColorRes() : floatingPromptDisplayModel.getInvalidColorRes())));
        Intrinsics.checkNotNull(textView);
        CameraScanViewKt.slideUpWithFadeOut(textView, (5 & 1) != 0 ? 100L : 0L, (5 & 2) != 0 ? 1500L : floatingPromptDisplayModel.getDisplayDuration(), (5 & 4) != 0 ? 500L : 0L, (5 & 8) != 0 ? null : new Function0() { // from class: com.disney.hkdluilib.view.scanner.h
            public final Object invoke() {
                return CameraScanView.showScanPrompt$lambda$0$0(onPromptShown);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraScanView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CameraScanView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewCameraBinding viewCameraBindingInflate = ViewCameraBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCameraBindingInflate, "inflate(...)");
        this.binding = viewCameraBindingInflate;
        setVisibility(8);
        p<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(this.binding.getRoot().getContext());
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
        this.cameraProviderFuture = processCameraProvider;
    }

    public /* synthetic */ CameraScanView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
