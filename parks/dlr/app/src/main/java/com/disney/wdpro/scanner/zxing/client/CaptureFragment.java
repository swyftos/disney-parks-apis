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
import androidx.fragment.app.Fragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.scanner.zxing.client.camera.CameraManager;
import com.disney.wdpro.scanner.zxing.client.camera.FrontLightMode;
import com.disney.wdpro.scanner.zxing.client.interfaces.Controller;
import com.disney.wdpro.scanner.zxing.client.interfaces.ErrorHandler;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCallback;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand;
import com.disney.wdpro.scanner.zxing.client.managers.AmbientLightManager;
import com.disney.wdpro.scanner.zxing.client.managers.BeepManager;
import com.disney.wdpro.scanner.zxing.client.managers.ScanAreaManagerImpl;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.google.zxing.e;
import com.google.zxing.r;
import com.google.zxing.t;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import fd0.a;
import fd0.c;
import fd0.d;
import fd0.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Instrumented
public final class CaptureFragment extends Fragment implements TextureView.SurfaceTextureListener, Controller, ScanCommand, TraceFieldInterface {
    private static final String TAG = "CaptureFragment";
    public Trace _nr_trace;
    private AmbientLightManager ambientLightManager;
    private ImageView barcodeScanAreaView;
    private BeepManager beepManager;
    private CameraManager cameraManager;
    Map<e, ?> decodeHints;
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
        ViewGroup.LayoutParams layoutParams = this.barcodeScanAreaView.getLayoutParams();
        if (layoutParams.width != iWidth) {
            layoutParams.width = iWidth;
            this.barcodeScanAreaView.requestLayout();
        }
    }

    private static void drawLine(Canvas canvas, Paint paint, t tVar, t tVar2, float f) {
        if (tVar == null || tVar2 == null) {
            return;
        }
        canvas.drawLine(f * tVar.c(), f * tVar.d(), f * tVar2.c(), f * tVar2.d(), paint);
    }

    private void drawResultPoints(Bitmap bitmap, float f, r rVar) {
        t[] tVarArrE = rVar.e();
        if (tVarArrE == null || tVarArrE.length <= 0) {
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(a.a));
        if (tVarArrE.length == 2) {
            paint.setStrokeWidth(4.0f);
            drawLine(canvas, paint, tVarArrE[0], tVarArrE[1], f);
            return;
        }
        if (tVarArrE.length == 4 && (rVar.b() == com.google.zxing.a.UPC_A || rVar.b() == com.google.zxing.a.EAN_13)) {
            drawLine(canvas, paint, tVarArrE[0], tVarArrE[1], f);
            drawLine(canvas, paint, tVarArrE[2], tVarArrE[3], f);
            return;
        }
        paint.setStrokeWidth(10.0f);
        for (t tVar : tVarArrE) {
            if (tVar != null) {
                canvas.drawPoint(tVar.c() * f, tVar.d() * f, paint);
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

    private void initCamera(TextureView textureView, int i, int i2) {
        if (textureView == null) {
            throw new IllegalStateException("No SurfaceHolder provided");
        }
        if (this.cameraManager.isOpen()) {
            LogInstrumentation.w(TAG, "initCamera() while already open -- late SurfaceView callback?");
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
            LogInstrumentation.w(TAG, "Unexpected error initializing camera", e2);
            reportUnknownError(e2);
        }
    }

    private void initScanner() throws IllegalArgumentException {
        adjustScanAreaViewSize(this.scanAreaManager.setAndGetScanAreaRect(new Point(this.previewWidth, this.previewHeight)));
        initCamera(this.textureView, this.previewWidth, this.previewHeight);
        if (this.cameraManager.hasFlash()) {
            updateTorch();
        } else {
            this.scannerTorchIcon.setVisibility(8);
            this.isTorchControlManual = false;
        }
        Matrix previewCropMatrix = this.cameraManager.getPreviewCropMatrix(this.previewWidth, this.previewHeight);
        if (previewCropMatrix != null) {
            this.textureView.setTransform(previewCropMatrix);
        }
        resumeDecoding();
    }

    public static CaptureFragment newInstance() {
        CaptureFragment captureFragment = new CaptureFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(Constants.KEY_PLAY_BEEP, true);
        bundle.putBoolean(Constants.KEY_AUTO_FOCUS, true);
        bundle.putBoolean(Constants.KEY_DISABLE_CONTINUOUS_FOCUS, true);
        bundle.putInt(Constants.KEY_TIME_OUT_SECOND, 90);
        captureFragment.setArguments(bundle);
        return captureFragment;
    }

    private void stopAndReleaseResources() {
        LogInstrumentation.i(TAG, "*** INFO *** stopAndReleaseResources()");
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
    public void handleDecode(r rVar, Bitmap bitmap, float f) {
        ScanCallback scanCallback;
        this.inactivityTimer.onPause();
        this.ambientLightManager.stop();
        boolean z = bitmap != null;
        if (z) {
            this.beepManager.playBeepSoundAndVibrate();
            drawResultPoints(bitmap, f, rVar);
        }
        if (!z || (scanCallback = this.scanCallback) == null) {
            return;
        }
        scanCallback.onScanSuccess(rVar, bitmap);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "CaptureFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CaptureFragment#onCreateView", (ArrayList) null);
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle arguments = getArguments();
        androidx.fragment.app.r activity = getActivity();
        activity.getWindow().addFlags(128);
        View viewInflate = layoutInflater.inflate(d.a, viewGroup, false);
        this.textureView = (TextureView) viewInflate.findViewById(c.f);
        this.barcodeScanAreaView = (ImageView) viewInflate.findViewById(c.j);
        this.scannerTorchIcon = (ImageButton) viewInflate.findViewById(c.k);
        this.hasSurface = false;
        this.inactivityTimer = new InactivityTimer(this.errorHandler, arguments.getInt(Constants.KEY_TIME_OUT_SECOND, 90));
        this.beepManager = new BeepManager(activity, arguments);
        this.ambientLightManager = new AmbientLightManager(activity, arguments);
        this.isTorchControlManual = FrontLightMode.MANUAL == FrontLightMode.readPref(arguments);
        this.torchIconOnDescription = arguments.getString(Constants.FLASH_ON_DESCRIPTION, getString(f.c));
        this.torchIconOffDescription = arguments.getString(Constants.FLASH_OFF_DESCRIPTION, getString(f.b));
        if (this.isTorchControlManual) {
            this.scannerTorchIcon.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.scanner.zxing.client.CaptureFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CaptureFragment captureFragment = CaptureFragment.this;
                    captureFragment.flashOff = !captureFragment.flashOff;
                    CaptureFragment.this.updateTorch();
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
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        this.inactivityTimer.shutdown();
        this.barcodeScanAreaView.setImageDrawable(null);
        super.onDestroyView();
    }

    public void onPause() {
        LogInstrumentation.i(TAG, "*** INFO *** onPause()");
        stopPreview();
        super.onPause();
    }

    public void onResume() {
        LogInstrumentation.i(TAG, "*** INFO *** onResume()");
        super.onResume();
        if (this.hasSurface) {
            try {
                initScanner();
            } catch (IllegalArgumentException unused) {
                exit();
                return;
            }
        } else {
            this.textureView.setSurfaceTextureListener(this);
        }
        this.beepManager.updatePrefs();
        this.ambientLightManager.start(this.cameraManager);
        this.inactivityTimer.onResume();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (surfaceTexture == null) {
            LogInstrumentation.e(TAG, "*** WARNING *** onSurfaceTextureAvailable() gave us a null surface!");
        }
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureAvailable(" + i + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE + i2 + ")");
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
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureDestroyed()");
        stopPreview();
        this.hasSurface = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        LogInstrumentation.i(TAG, "*** INFO *** onSurfaceTextureSizeChanged(" + i + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE + i2 + ")");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand
    public void pauseDecoding() {
        this.inactivityTimer.onPause();
        this.ambientLightManager.stop();
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessage(c.e);
        }
    }

    void reportCameraHardwareError(Throwable th) {
        if (this.scanCallback != null) {
            LogInstrumentation.e(TAG, "*** ERROR ***  The camera hardware failed to open!");
            pauseDecoding();
            this.scanCallback.onScanError(th);
        }
    }

    void reportTimeOut() {
        if (this.scanCallback != null) {
            LogInstrumentation.i(TAG, "*** INFO ***  Scanner timed out without detecting a valid barcode!");
            pauseDecoding();
            this.scanCallback.onScanTimeOut();
        }
    }

    void reportUnknownError(Throwable th) {
        if (this.scanCallback != null) {
            LogInstrumentation.e(TAG, "*** ERROR ***  The camera failed to complete an operation!");
            pauseDecoding();
            this.scanCallback.onScanError(th);
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand
    public void restartPreviewAfterDelay(long j) {
        this.inactivityTimer.onResume();
        this.ambientLightManager.start(this.cameraManager);
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessageDelayed(c.h, j);
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand
    public void resumeDecoding() {
        this.inactivityTimer.onResume();
        this.ambientLightManager.start(this.cameraManager);
        CaptureFragmentHandler captureFragmentHandler = this.handler;
        if (captureFragmentHandler != null) {
            captureFragmentHandler.sendEmptyMessage(c.i);
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand
    public void setScanAreaManager(ScanAreaManager scanAreaManager) {
        this.scanAreaManager = scanAreaManager;
    }

    public void setScanCallback(ScanCallback scanCallback) {
        this.scanCallback = scanCallback;
    }

    public void setTorchIconContentDescription(int i, int i2) {
        setTorchIconContentDescription(getString(i), getString(i2));
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanCommand
    public void turnTorchOn(boolean z) {
        if (!this.isTorchControlManual || this.scannerTorchIcon == null) {
            return;
        }
        this.flashOff = z;
        updateTorch();
    }

    public void setTorchIconContentDescription(String str, String str2) {
        this.torchIconOnDescription = str;
        this.torchIconOffDescription = str2;
    }
}
