package com.disney.hkdluilib.view.scanner;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewCameraTicketBinding;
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
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001a\u00020\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b$\u0010%Jm\u0010,\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u001b2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00152\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/disney/hkdluilib/view/scanner/CameraScanTicketView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/View;", "view", "", "isViewUpperThanCaptureArea", "marginTopInPx", "isVisible", "", "setViewMarginUnderCameraCaptureAreaView", "(Landroid/view/View;ZIZ)V", "", "label", "Lkotlin/Function0;", "onClickManualInput", "bindManualInput", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "Lkotlin/Function1;", "onScanCode", "Landroidx/lifecycle/e0;", "lifecycleOwner", "bindCameraPreview", "(Landroidx/camera/lifecycle/ProcessCameraProvider;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/e0;)V", "Lcom/disney/hkdluilib/view/scanner/FloatingPromptDisplayModel;", "floatingPromptDisplayModel", "onPromptShown", "showScanPrompt", "(Lcom/disney/hkdluilib/view/scanner/FloatingPromptDisplayModel;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/hkdluilib/view/scanner/CameraState;", "cameraState", "Lcom/disney/hkdluilib/view/scanner/CameraAccessibility;", "cameraAccessibility", "onClickPermissionButton", "manualInputLabel", "bind", "(Lcom/disney/hkdluilib/view/scanner/CameraState;Lcom/disney/hkdluilib/view/scanner/CameraAccessibility;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/lifecycle/e0;)V", "Lcom/google/common/util/concurrent/p;", "cameraProviderFuture", "Lcom/google/common/util/concurrent/p;", "Lcom/disney/hkdluilib/databinding/ViewCameraTicketBinding;", "binding", "Lcom/disney/hkdluilib/databinding/ViewCameraTicketBinding;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCameraScanTicketView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraScanTicketView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanTicketView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,233:1\n257#2,2:234\n257#2,2:236\n257#2,2:238\n257#2,2:240\n257#2,2:242\n257#2,2:244\n257#2,2:246\n257#2,2:248\n257#2,2:250\n257#2,2:252\n*S KotlinDebug\n*F\n+ 1 CameraScanTicketView.kt\ncom/disney/hkdluilib/view/scanner/CameraScanTicketView\n*L\n35#1:234,2\n104#1:236,2\n115#1:238,2\n116#1:240,2\n117#1:242,2\n118#1:244,2\n119#1:246,2\n120#1:248,2\n189#1:250,2\n90#1:252,2\n*E\n"})
public final class CameraScanTicketView extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewCameraTicketBinding binding;
    private p<ProcessCameraProvider> cameraProviderFuture;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraScanTicketView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bind$default(CameraScanTicketView cameraScanTicketView, CameraState cameraState, CameraAccessibility cameraAccessibility, Function1 function1, Function0 function0, String str, Function0 function2, e0 e0Var, int i, Object obj) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        if ((i & 2) != 0) {
            cameraAccessibility = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            function2 = null;
        }
        cameraScanTicketView.bind(cameraState, cameraAccessibility, function1, function0, str, function2, e0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2(Function0 function0, View view) {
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
        useCaseBuild2.setAnalyzer(androidx.core.content.a.getMainExecutor(this.binding.getRoot().getContext()), new QRCodeImageAnalyzer(new QRCodeFoundListener() { // from class: com.disney.hkdluilib.view.scanner.CameraScanTicketView.bindCameraPreview.1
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

    private final void bindManualInput(String label, final Function0<Unit> onClickManualInput) {
        TextView textView = this.binding.manualInput;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(m.b(label) ? 0 : 8);
        textView.setText(label);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.scanner.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraScanTicketView.bindManualInput$lambda$0$0(onClickManualInput, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void bindManualInput$default(CameraScanTicketView cameraScanTicketView, String str, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        cameraScanTicketView.bindManualInput(str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindManualInput$lambda$0$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setViewMarginUnderCameraCaptureAreaView(final View view, final boolean isViewUpperThanCaptureArea, final int marginTopInPx, final boolean isVisible) {
        this.binding.cameraCaptureAreaView.postDelayed(new Runnable() { // from class: com.disney.hkdluilib.view.scanner.b
            @Override // java.lang.Runnable
            public final void run() {
                CameraScanTicketView.setViewMarginUnderCameraCaptureAreaView$lambda$0(view, isViewUpperThanCaptureArea, this, marginTopInPx, isVisible);
            }
        }, 550L);
    }

    static /* synthetic */ void setViewMarginUnderCameraCaptureAreaView$default(CameraScanTicketView cameraScanTicketView, View view, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        cameraScanTicketView.setViewMarginUnderCameraCaptureAreaView(view, z, i, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewMarginUnderCameraCaptureAreaView$lambda$0(View view, boolean z, CameraScanTicketView cameraScanTicketView, int i, boolean z2) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int rectangleTop = (int) (z ? cameraScanTicketView.binding.cameraCaptureAreaView.getRectangleTop() : cameraScanTicketView.binding.cameraCaptureAreaView.getRectangleBottom());
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(view.getLeft(), view.getTop() + rectangleTop + i, view.getRight(), view.getBottom());
            view.setLayoutParams(marginLayoutParams);
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showScanPrompt$lambda$0$0(CameraScanTicketView cameraScanTicketView, Function0 function0) {
        cameraScanTicketView.binding.cameraCaptureAreaView.setBorderColor(j70.c.white);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(CameraState cameraState, CameraAccessibility cameraAccessibility, Function1<? super String, Unit> onScanCode, final Function0<Unit> onClickPermissionButton, String manualInputLabel, final Function0<Unit> onClickManualInput, e0 lifecycleOwner) throws ExecutionException, NoWhenBranchMatchedException, InterruptedException {
        Intrinsics.checkNotNullParameter(cameraState, "cameraState");
        Intrinsics.checkNotNullParameter(onScanCode, "onScanCode");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        setVisibility(0);
        boolean z = cameraState instanceof CameraState.AvailableToUseCamera;
        this.binding.overlay.setBackgroundTintList(ColorStateList.valueOf(androidx.core.content.a.getColor(getContext(), z ? R.color.hyperion_slate_900_80_opacity : j70.c.hyperion_blue_900)));
        HyperionButton hyperionButton = this.binding.permissionDeniedButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "permissionDeniedButton");
        boolean z2 = cameraState instanceof CameraState.PermissionDenied;
        hyperionButton.setVisibility(z2 ? 0 : 8);
        TextView textView = this.binding.permissionDeniedLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "permissionDeniedLabel");
        textView.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.binding.permissionDeniedContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "permissionDeniedContainer");
        linearLayout.setVisibility(z2 ? 0 : 8);
        TextView textView2 = this.binding.disabledLabel;
        Intrinsics.checkNotNullExpressionValue(textView2, "disabledLabel");
        boolean z3 = cameraState instanceof CameraState.Disabled;
        textView2.setVisibility(z3 ? 0 : 8);
        CameraCaptureAreaView cameraCaptureAreaView = this.binding.cameraCaptureAreaView;
        Intrinsics.checkNotNullExpressionValue(cameraCaptureAreaView, "cameraCaptureAreaView");
        cameraCaptureAreaView.setVisibility(z ? 0 : 8);
        TextView textView3 = this.binding.scanPrompt;
        Intrinsics.checkNotNullExpressionValue(textView3, "scanPrompt");
        textView3.setVisibility(z ? 0 : 8);
        bindManualInput(manualInputLabel, onClickManualInput);
        if (cameraAccessibility != null) {
            ViewCameraTicketBinding viewCameraTicketBinding = this.binding;
            viewCameraTicketBinding.scanPrompt.setContentDescription(cameraAccessibility.getScanPromptContentDescription());
            viewCameraTicketBinding.cameraCaptureAreaView.setContentDescription(cameraAccessibility.getScanningContentDescription());
            viewCameraTicketBinding.scanHints.setContentDescription(cameraAccessibility.getScanningTextContentDescription());
            viewCameraTicketBinding.disabledLabel.setContentDescription(cameraAccessibility.getDescriptionContentDescription());
            viewCameraTicketBinding.permissionDeniedLabel.setContentDescription(cameraAccessibility.getDescriptionContentDescription());
            viewCameraTicketBinding.permissionDeniedButton.setContentDescription(cameraAccessibility.getDeniedBtnContentDescription());
            viewCameraTicketBinding.manualInput.setContentDescription(cameraAccessibility.getManualInputBtnContentDescription());
        }
        if (z) {
            this.binding.scanHints.setText(((CameraState.AvailableToUseCamera) cameraState).getCameraHints());
            TextView textView4 = this.binding.scanHints;
            Intrinsics.checkNotNullExpressionValue(textView4, "scanHints");
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            setViewMarginUnderCameraCaptureAreaView$default(this, textView4, false, (int) CameraCaptureAreaViewKt.dpToPx(16, context), false, 8, null);
            TextView textView5 = this.binding.scanPrompt;
            Intrinsics.checkNotNullExpressionValue(textView5, "scanPrompt");
            Context context2 = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            setViewMarginUnderCameraCaptureAreaView$default(this, textView5, true, -((int) CameraCaptureAreaViewKt.dpToPx(42, context2)), false, 8, null);
            this.binding.manualInput.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.scanner.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraScanTicketView.bind$lambda$1(onClickManualInput, view);
                }
            });
        } else if (z3) {
            this.binding.disabledLabel.setText(((CameraState.Disabled) cameraState).getDisabledLabel());
        } else {
            if (!z2) {
                throw new NoWhenBranchMatchedException();
            }
            CameraState.PermissionDenied permissionDenied = (CameraState.PermissionDenied) cameraState;
            this.binding.permissionDeniedLabel.setText(permissionDenied.getPermissionLabel());
            this.binding.permissionDeniedButton.setText(permissionDenied.getButtonLabel());
            this.binding.permissionDeniedButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdluilib.view.scanner.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraScanTicketView.bind$lambda$2(onClickPermissionButton, view);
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
        CameraScanViewKt.slideUpWithFadeOut(textView, (5 & 1) != 0 ? 100L : 0L, (5 & 2) != 0 ? 1500L : floatingPromptDisplayModel.getDisplayDuration(), (5 & 4) != 0 ? 500L : 0L, (5 & 8) != 0 ? null : new Function0() { // from class: com.disney.hkdluilib.view.scanner.c
            public final Object invoke() {
                return CameraScanTicketView.showScanPrompt$lambda$0$0(this.a, onPromptShown);
            }
        });
        if (floatingPromptDisplayModel.isValid()) {
            this.binding.cameraCaptureAreaView.setBorderColor(j70.c.white);
        } else {
            this.binding.cameraCaptureAreaView.setBorderColor(j70.c.hyperion_orange_700);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraScanTicketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CameraScanTicketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewCameraTicketBinding viewCameraTicketBindingInflate = ViewCameraTicketBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewCameraTicketBindingInflate, "inflate(...)");
        this.binding = viewCameraTicketBindingInflate;
        setVisibility(8);
        p<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(this.binding.getRoot().getContext());
        Intrinsics.checkNotNullExpressionValue(processCameraProvider, "getInstance(...)");
        this.cameraProviderFuture = processCameraProvider;
    }

    public /* synthetic */ CameraScanTicketView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
