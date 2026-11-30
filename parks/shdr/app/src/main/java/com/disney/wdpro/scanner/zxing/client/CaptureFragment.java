package com.disney.wdpro.scanner.zxing.client;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.scanner.zxing.client.managers.AmbientLightManager;
import com.disney.wdpro.scanner.zxing.client.managers.BeepManager;
import com.disney.wdpro.scanner.zxing.client.managers.ScanAreaManagerImpl;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R$color;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$layout;
import com.google.zxing.client.android.R$string;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public final class CaptureFragment extends Fragment implements TextureView.SurfaceTextureListener, Controller {
    private AmbientLightManager ambientLightManager;
    private ImageView barcodeScanAreaView;
    private BeepManager beepManager;
    private CameraManager cameraManager;
    Map<DecodeHintType, ?> decodeHints;
    private final ErrorHandler errorHandler = new ErrorHandler() { // from class: com.disney.wdpro.scanner.zxing.client.CaptureFragment.1
        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler
        public void reportCameraHardwareError(Throwable th) {
            CaptureFragment.this.reportCameraHardwareError(th);
        }

        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler
        public void reportTimeOut() {
            CaptureFragment.this.reportTimeOut();
        }

        @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler
        public void reportUnknownError(Throwable th) {
            CaptureFragment.this.reportUnknownError(th);
        }
    };
    private boolean flashOff;
    private CaptureFragmentHandler handler;
    private boolean hasSurface;
    private InactivityTimer inactivityTimer;
    private boolean isFlashIconDisplay;
    private boolean isTorchControlManual;
    private int previewHeight;
    private int previewWidth;
    private ScanAreaManager scanAreaManager;
    private ScanCallback scanCallback;
    private ImageButton scannerTorchIcon;
    private TextureView textureView;
    private String torchIconOffDescription;
    private String torchIconOnDescription;

    @Deprecated
    public CaptureFragment() {
    }

    private void adjustScanAreaViewSize(Rect rect) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        ViewGroup.LayoutParams layoutParams = this.barcodeScanAreaView.getLayoutParams();
        if (layoutParams.width == iWidth && layoutParams.height == iHeight) {
            return;
        }
        layoutParams.width = iWidth;
        layoutParams.height = iHeight;
        this.barcodeScanAreaView.requestLayout();
    }

    private static void drawLine(Canvas canvas, Paint paint, ResultPoint resultPoint, ResultPoint resultPoint2, float f) {
        if (resultPoint == null || resultPoint2 == null) {
            return;
        }
        canvas.drawLine(f * resultPoint.getX(), f * resultPoint.getY(), f * resultPoint2.getX(), f * resultPoint2.getY(), paint);
    }

    private void drawResultPoints(Bitmap bitmap, float f, Result result) {
        ResultPoint[] resultPoints = result.getResultPoints();
        if (resultPoints == null || resultPoints.length <= 0) {
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R$color.result_points));
        if (resultPoints.length == 2) {
            paint.setStrokeWidth(4.0f);
            drawLine(canvas, paint, resultPoints[0], resultPoints[1], f);
            return;
        }
        if (resultPoints.length == 4 && (result.getBarcodeFormat() == BarcodeFormat.UPC_A || result.getBarcodeFormat() == BarcodeFormat.EAN_13)) {
            drawLine(canvas, paint, resultPoints[0], resultPoints[1], f);
            drawLine(canvas, paint, resultPoints[2], resultPoints[3], f);
            return;
        }
        paint.setStrokeWidth(10.0f);
        for (ResultPoint resultPoint : resultPoints) {
            if (resultPoint != null) {
                canvas.drawPoint(resultPoint.getX() * f, resultPoint.getY() * f, paint);
            }
        }
    }

    private void exit() {
        stopAndReleaseResources();
        ScanCallback scanCallback = this.scanCallback;
        if (scanCallback != null) {
            scanCallback.onScanError(new Throwable("Unknown Error!"));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initCamera(TextureView textureView, int i, int i2) {
        if (textureView == null) {
            throw new IllegalStateException("No SurfaceHolder provided");
        }
        if (this.cameraManager.isOpen()) {
            return;
        }
        try {
            this.cameraManager.openAndAdjustSetting(getActivity(), textureView, i, i2);
            if (this.handler == null) {
                this.handler = new CaptureFragmentHandler(this, this.errorHandler, this.decodeHints, this.cameraManager);
            }
        } catch (IOException e) {
            reportCameraHardwareError(e);
        } catch (RuntimeException e2) {
            reportUnknownError(e2);
        }
    }

    private void initScanner() {
        adjustScanAreaViewSize(this.scanAreaManager.setAndGetScanAreaRect(new Point(this.previewWidth, this.previewHeight)));
        initCamera(this.textureView, this.previewWidth, this.previewHeight);
        if (this.cameraManager.hasFlash()) {
            updateTorch();
        } else {
            this.scannerTorchIcon.setVisibility(8);
            this.isTorchControlManual = false;
        }
        this.scannerTorchIcon.setVisibility(this.isFlashIconDisplay ? 0 : 8);
        Matrix previewCropMatrix = this.cameraManager.getPreviewCropMatrix(this.previewWidth, this.previewHeight);
        if (previewCropMatrix != null) {
            this.textureView.setTransform(previewCropMatrix);
        }
        resumeDecoding();
    }

    public static CaptureFragment newInstance() {
        CaptureFragment captureFragment = new CaptureFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("preferences_play_beep", true);
        bundle.putBoolean("preferences_auto_focus", true);
        bundle.putBoolean("preferences_disable_continuous_focus", true);
        bundle.putInt("SCANNER_TIME_OUT_IN_SECONDS", 90);
        captureFragment.setArguments(bundle);
        return captureFragment;
    }

    private void stopAndReleaseResources() {
        if (this.isTorchControlManual) {
            this.flashOff = false;
        }
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.quitSynchronously();
            this.handler = null;
        }
        this.inactivityTimer.onPause();
        this.ambientLightManager.stop();
        this.beepManager.close();
        this.cameraManager.closeDriver();
    }

    private void stopPreview() {
        if (!this.hasSurface) {
            this.textureView.setSurfaceTextureListener(null);
        }
        stopAndReleaseResources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTorch() {
        if (this.isTorchControlManual) {
            this.scannerTorchIcon.setContentDescription(this.flashOff ? this.torchIconOffDescription : this.torchIconOnDescription);
            this.scannerTorchIcon.setSelected(this.flashOff);
            this.cameraManager.setTorch(this.flashOff);
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.Controller
    public CameraManager getCameraManager() {
        return this.cameraManager;
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.Controller
    public Handler getHandler() {
        return this.handler;
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.Controller
    public void handleDecode(Result result, Bitmap bitmap, float f) {
        ScanCallback scanCallback;
        this.inactivityTimer.onPause();
        this.ambientLightManager.stop();
        boolean z = bitmap != null;
        if (z) {
            this.beepManager.playBeepSoundAndVibrate();
            drawResultPoints(bitmap, f, result);
        }
        if (!z || (scanCallback = this.scanCallback) == null) {
            return;
        }
        scanCallback.onScanSuccess(result, bitmap);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle arguments = getArguments();
        ComponentActivity activity = getActivity();
        activity.getWindow().addFlags(128);
        View viewInflate = layoutInflater.inflate(R$layout.capture, viewGroup, false);
        TextureView textureView = (TextureView) viewInflate.findViewById(R$id.preview_view);
        this.textureView = textureView;
        textureView.setSurfaceTextureListener(this);
        this.barcodeScanAreaView = (ImageView) viewInflate.findViewById(R$id.scanner_background_image);
        this.scannerTorchIcon = (ImageButton) viewInflate.findViewById(R$id.scanner_torch);
        this.hasSurface = false;
        this.inactivityTimer = new InactivityTimer(this.errorHandler, arguments.getInt("SCANNER_TIME_OUT_IN_SECONDS", 90));
        this.beepManager = new BeepManager(activity, arguments);
        this.ambientLightManager = new AmbientLightManager(activity, arguments);
        this.isTorchControlManual = FrontLightMode.MANUAL == FrontLightMode.readPref(arguments);
        this.torchIconOnDescription = arguments.getString("FLASH_ON_DESCRIPTION", getString(R$string.turn_on_flash));
        this.torchIconOffDescription = arguments.getString("FLASH_OFF_DESCRIPTION", getString(R$string.turn_off_flash));
        this.isFlashIconDisplay = arguments.getBoolean("FLASH_ICON_DISPLAY", true);
        if (this.isTorchControlManual) {
            this.scannerTorchIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.scanner.zxing.client.CaptureFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    CaptureFragment captureFragment = CaptureFragment.this;
                    captureFragment.flashOff = !captureFragment.flashOff;
                    CaptureFragment.this.updateTorch();
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        } else {
            this.scannerTorchIcon.setVisibility(8);
        }
        if (this.scanAreaManager == null) {
            this.scanAreaManager = new ScanAreaManagerImpl();
        }
        this.cameraManager = new CameraManager(this.scanAreaManager, arguments);
        if (this.scanAreaManager.showScanAreaOverlay()) {
            this.barcodeScanAreaView.setVisibility(0);
            this.barcodeScanAreaView.setImageResource(this.scanAreaManager.getScanAreaBackgroundDrawable());
        } else {
            this.barcodeScanAreaView.setVisibility(8);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.inactivityTimer.shutdown();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        stopPreview();
        super.onPause();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentPause(this);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.hasSurface) {
            try {
                initScanner();
            } catch (IllegalArgumentException unused) {
                exit();
                com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
                NBSFragmentSession.fragmentResumeEnd(this);
                return;
            }
        }
        this.beepManager.updatePrefs();
        this.ambientLightManager.start(this.cameraManager);
        this.inactivityTimer.onResume();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (this.hasSurface) {
            return;
        }
        this.hasSurface = true;
        this.previewHeight = i2;
        this.previewWidth = i;
        try {
            initScanner();
        } catch (IllegalArgumentException unused) {
            exit();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        stopPreview();
        this.hasSurface = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    public void pauseDecoding() {
        this.inactivityTimer.onPause();
        this.ambientLightManager.stop();
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessage(R$id.pause_preview);
        }
    }

    void reportCameraHardwareError(Throwable th) {
        if (this.scanCallback != null) {
            pauseDecoding();
            this.scanCallback.onScanError(th);
        }
    }

    void reportTimeOut() {
        if (this.scanCallback != null) {
            pauseDecoding();
            this.scanCallback.onScanTimeOut();
        }
    }

    void reportUnknownError(Throwable th) {
        if (this.scanCallback != null) {
            pauseDecoding();
            this.scanCallback.onScanError(th);
        }
    }

    public void restartPreviewAfterDelay(long j) {
        this.inactivityTimer.onResume();
        this.ambientLightManager.start(this.cameraManager);
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessageDelayed(R$id.restart_preview, j);
        }
    }

    public void resumeDecoding() {
        this.inactivityTimer.onResume();
        this.ambientLightManager.start(this.cameraManager);
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessage(R$id.resume_preview);
        }
    }

    public void setScanAreaManager(ScanAreaManager scanAreaManager) {
        this.scanAreaManager = scanAreaManager;
    }

    public void setScanCallback(ScanCallback scanCallback) {
        this.scanCallback = scanCallback;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
