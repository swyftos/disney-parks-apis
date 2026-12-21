package com.microblink.blinkcard.fragment.overlay;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.microblink.blinkcard.fragment.LifecycleObserver;
import com.microblink.blinkcard.fragment.RecognizerRunnerFragment;
import com.microblink.blinkcard.fragment.overlay.components.ErrorDialogFactory;
import com.microblink.blinkcard.fragment.overlay.components.ScanSoundPlayer;
import com.microblink.blinkcard.fragment.overlay.components.TorchController;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.BaseCameraEventsListener;
import com.microblink.blinkcard.view.CameraEventsListener;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.microblink.blinkcard.view.recognition.ScanResultListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class BaseOverlayController implements ScanningOverlay {
    protected RecognizerRunnerFragment IllIIIllII;
    protected AlertDialog lIlIIIIlIl;
    protected RecognizerRunnerView llIIIlllll;
    protected final ScanResultListener llIIlIlIIl;
    protected OverlayState IlIllIlIIl = OverlayState.DESTROYED;
    protected final Handler IllIIIIllI = new Handler(Looper.getMainLooper());
    protected final ScanSoundPlayer llIIlIIlll = new ScanSoundPlayer();
    protected TorchController IIlIIIllIl = new TorchController();
    private final BaseCameraEventsListener lIIIIIllll = new CameraEventsListener() { // from class: com.microblink.blinkcard.fragment.overlay.BaseOverlayController.1
        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public void onAutofocusFailed() {
            BaseOverlayController.this.getClass();
        }

        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public void onAutofocusStarted(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.hardware.camera.AutofocusListener
        public void onAutofocusStopped(Rect[] rectArr) {
        }

        @Override // com.microblink.blinkcard.view.CameraEventsListener
        public void onCameraPermissionDenied() {
        }

        @Override // com.microblink.blinkcard.view.BaseCameraEventsListener
        public void onCameraPreviewStarted() {
            BaseOverlayController.this.IIlIIIllIl.onTorchSupportStatusAvailable();
            BaseOverlayController baseOverlayController = BaseOverlayController.this;
            if (baseOverlayController.IlIllIlIIl == OverlayState.RESUMED) {
                baseOverlayController.llIIIlllll.setMeteringAreas(new RectF[]{new Rectangle(0.33f, 0.33f, 0.33f, 0.33f).toRectF()}, true);
            }
        }

        @Override // com.microblink.blinkcard.view.BaseCameraEventsListener
        public void onCameraPreviewStopped() {
        }

        @Override // com.microblink.blinkcard.view.BaseCameraEventsListener
        public void onError(final Throwable th) {
            RecognizerRunnerFragment recognizerRunnerFragment = BaseOverlayController.this.IllIIIllII;
            if (recognizerRunnerFragment == null || recognizerRunnerFragment.getActivity() == null) {
                Log.w(this, "RecognizerRunnerFragment or Activity is null", new Object[0]);
                return;
            }
            BaseOverlayController.this.lIlIIIIlIl = new ErrorDialogFactory().createErrorDialog(BaseOverlayController.this.IllIIIllII.getActivity(), th, new Runnable() { // from class: com.microblink.blinkcard.fragment.overlay.BaseOverlayController.1.1
                @Override // java.lang.Runnable
                public void run() {
                    BaseOverlayController.this.onUnrecoverableError(th);
                    BaseOverlayController.this.IllIIIllII.getActivity().onBackPressed();
                }
            });
            BaseOverlayController baseOverlayController = BaseOverlayController.this;
            OverlayState overlayState = baseOverlayController.IlIllIlIIl;
            if (overlayState == OverlayState.RESUMED || overlayState == OverlayState.STARTED) {
                baseOverlayController.lIlIIIIlIl.show();
                BaseOverlayController.this.lIlIIIIlIl = null;
            }
        }
    };
    private final LifecycleObserver lllIIIlIlI = new LifecycleObserver() { // from class: com.microblink.blinkcard.fragment.overlay.BaseOverlayController.2
        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onConfigurationChanged(Configuration configuration) {
            BaseOverlayController.this.IllIIIllII();
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onCreate(Bundle bundle) {
            BaseOverlayController.this.IlIllIlIIl = OverlayState.CREATED;
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onDestroy() {
            BaseOverlayController baseOverlayController = BaseOverlayController.this;
            baseOverlayController.IlIllIlIIl = OverlayState.DESTROYED;
            baseOverlayController.llIIlIIlll.clear();
            BaseOverlayController baseOverlayController2 = BaseOverlayController.this;
            baseOverlayController2.IllIIIllII = null;
            baseOverlayController2.IllIIIIllI.removeCallbacksAndMessages(null);
            BaseOverlayController.this.llIIIlllll();
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onPause() {
            BaseOverlayController baseOverlayController = BaseOverlayController.this;
            baseOverlayController.IlIllIlIIl = OverlayState.STARTED;
            baseOverlayController.IllIIIIllI();
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onResume() {
            BaseOverlayController baseOverlayController = BaseOverlayController.this;
            baseOverlayController.IlIllIlIIl = OverlayState.RESUMED;
            AlertDialog alertDialog = baseOverlayController.lIlIIIIlIl;
            if (alertDialog != null) {
                alertDialog.show();
                BaseOverlayController.this.lIlIIIIlIl = null;
            }
            BaseOverlayController.this.lIlIIIIlIl();
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onSaveInstanceState(Bundle bundle) {
            BaseOverlayController.this.llIIlIIlll();
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onStart() {
            BaseOverlayController.this.IlIllIlIIl = OverlayState.STARTED;
        }

        @Override // com.microblink.blinkcard.fragment.LifecycleObserver
        public void onStop() {
            BaseOverlayController.this.IlIllIlIIl = OverlayState.CREATED;
        }
    };

    protected BaseOverlayController(ScanResultListener scanResultListener) {
        this.llIIlIlIIl = scanResultListener;
    }

    protected abstract boolean IIlIIIllIl();

    protected abstract int IlIllIlIIl();

    protected void IllIIIIllI() {
    }

    protected void IllIIIllII() {
    }

    public Context getContext() {
        RecognizerRunnerFragment recognizerRunnerFragment = this.IllIIIllII;
        if (recognizerRunnerFragment == null) {
            return null;
        }
        return recognizerRunnerFragment.getActivity();
    }

    protected void lIlIIIIlIl() {
    }

    protected void llIIIlllll() {
    }

    protected void llIIlIIlll() {
    }

    protected abstract int llIIlIlIIl();

    @Override // com.microblink.blinkcard.fragment.overlay.ScanningOverlay
    public void onFrameRecognitionDone(RecognitionSuccessType recognitionSuccessType) {
    }

    @Override // com.microblink.blinkcard.fragment.overlay.ScanningOverlay
    public void onRecognizerRunnerFragmentAttached(RecognizerRunnerFragment recognizerRunnerFragment, Activity activity) {
        this.IllIIIllII = recognizerRunnerFragment;
        recognizerRunnerFragment.setCameraEventsListener(this.lIIIIIllll);
        recognizerRunnerFragment.registerLifecycleObserver(this.lllIIIlIlI);
        recognizerRunnerFragment.setSplashScreenResourceId(IlIllIlIIl());
    }

    @Override // com.microblink.blinkcard.fragment.overlay.ScanningOverlay
    public void onRecognizerRunnerViewCreated(RecognizerRunnerFragment recognizerRunnerFragment) {
        this.llIIIlllll = recognizerRunnerFragment.getRecognizerRunnerView();
        this.llIIlIIlll.initialize(recognizerRunnerFragment.getActivity(), llIIlIlIIl());
    }

    @Override // com.microblink.blinkcard.view.recognition.ScanResultListener
    public void onUnrecoverableError(Throwable th) {
        this.llIIlIlIIl.onUnrecoverableError(th);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.ScanningOverlay
    public void pauseScanning() {
        RecognizerRunnerView recognizerRunnerView = this.llIIIlllll;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.pauseScanning();
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.ScanningOverlay
    public void resumeScanning() {
        RecognizerRunnerView recognizerRunnerView = this.llIIIlllll;
        if (recognizerRunnerView != null) {
            recognizerRunnerView.resumeScanning(IIlIIIllIl());
        }
    }
}
