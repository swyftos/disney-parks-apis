package com.microblink.blinkcard.view.recognition;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.AutoFocusRequiredButNotSupportedException;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.recognition.FeatureNotSupportedException;
import com.microblink.blinkcard.recognition.FrameAnalyzers;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.RecognitionSuccessType;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.IIIIlIlIII;
import com.microblink.blinkcard.secured.IIIlIIllII;
import com.microblink.blinkcard.secured.IIlIlIllll;
import com.microblink.blinkcard.secured.IlIIIIIllI;
import com.microblink.blinkcard.secured.IllIllIIll;
import com.microblink.blinkcard.secured.lIIIIIllIl;
import com.microblink.blinkcard.secured.lIIlIIIIlI;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.lIllIIlIII;
import com.microblink.blinkcard.secured.lIllIlllIl;
import com.microblink.blinkcard.secured.llIIllllII;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.secured.llIlIlllll;
import com.microblink.blinkcard.secured.llIlllIIll;
import com.microblink.blinkcard.secured.lllIlIIIII;
import com.microblink.blinkcard.secured.llllllIllI;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.BaseCameraView;
import com.microblink.blinkcard.view.CameraEventsListener;
import com.microblink.blinkcard.view.CameraViewGroup;
import com.microblink.blinkcard.view.NotSupportedReason;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class RecognizerRunnerView extends CameraViewGroup implements LifecycleObserver {
    private final IIlIIIllIl IIIIIllIll;
    private HighResImageListener IIIlIIlIll;
    private final IlIIIIIllI IIIllIIlIl;
    private boolean IIIlllIlII;
    private FrameAnalyzers IIlIIlIllI;
    private Rectangle IIllIIllll;
    private final IlIllIlllI IIllIllIII;
    private FrameRecognitionCallback IIllllIIlI;
    private RecognitionProcessCallback IlIIlllIll;
    private final MicroblinkDeviceManager IllIllIllI;
    private final AtomicBoolean IlllIlllll;
    private RecognizerBundle IlllllIIIl;
    private final AtomicBoolean lIIIIIllIl;
    private final llIIlIIlll lIIIllIIlI;
    private MetadataCallbacks lIIlllIIlI;
    private Rectangle lIlIllIIlI;
    private final AtomicReference lIlIllIIll;
    private ScanResultListener lIllIlIlIl;
    private NotSupportedReason llIIllIlII;
    private final AtomicInteger llIIlllIll;
    private final AtomicBoolean llIllllIIl;
    private NativeRecognizerWrapper lllIIIllII;
    private final lIlIIIIlIl llllllllll;

    public RecognizerRunnerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.llIIllIlII = null;
        this.lllIIIllII = null;
        this.IIllIIllll = Rectangle.getDefaultROI();
        this.lIlIllIIlI = Rectangle.getDefaultROI();
        this.IIIlllIlII = false;
        this.IlllIlllll = new AtomicBoolean(true);
        this.lIIIIIllIl = new AtomicBoolean(false);
        this.lIIlllIIlI = new MetadataCallbacks();
        this.lIlIllIIll = new AtomicReference(null);
        this.llIllllIIl = new AtomicBoolean(false);
        this.llIIlllIll = new AtomicInteger(0);
        this.IIllIllIII = new IlIllIlllI(this);
        this.llllllllll = new lIlIIIIlIl(this);
        this.lIIIllIIlI = new llIIlIIlll(this);
        this.IIIIIllIll = new IIlIIIllIl(this);
        this.IIIllIIlIl = new IlIIIIIllI(context);
        if (isInEditMode()) {
            return;
        }
        this.IllIllIllI = MicroblinkDeviceManager.llIIlIlIIl(context);
        if (!RightsManager.llIIIlllll()) {
            throw new InvalidLicenceKeyException("Please set valid license key before creating RecognizerRunnerView");
        }
        getContext().getApplicationContext();
    }

    static boolean IllIIIllII(RecognizerRunnerView recognizerRunnerView) {
        return recognizerRunnerView.lllIIIlIlI != 1.0f && recognizerRunnerView.IIllIIllll.equals(Rectangle.getDefaultROI());
    }

    static void IlllIIIllI(RecognizerRunnerView recognizerRunnerView) {
        if (recognizerRunnerView.llIIlllIll.get() <= 0) {
            recognizerRunnerView.llIIlIlIIl(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Orientation getOrientationForRecognition() {
        Orientation currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == Orientation.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (llIIlIlIIl()) {
            currentOrientation = currentOrientation.rotate180();
        }
        Log.d(this, "Current orientation for recognition: {}", currentOrientation);
        return currentOrientation;
    }

    static void llIIIlllll(RecognizerRunnerView recognizerRunnerView) {
        NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunnerView.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            Timer timer = nativeRecognizerWrapper.IllIIIllII;
            if (timer != null) {
                timer.cancel();
            }
            nativeRecognizerWrapper.IlIllIlIIl = false;
            nativeRecognizerWrapper.IllIIIllII = null;
        }
    }

    static boolean llIllIIlll(RecognizerRunnerView recognizerRunnerView) {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        lllIlIIIII llliliiiii;
        return recognizerRunnerView.isScanningPaused() || (nativeRecognizerWrapper = recognizerRunnerView.lllIIIllII) == null || (llliliiiii = (lllIlIIIII) nativeRecognizerWrapper.llIIlIlIIl.get()) == lllIlIIIII.DONE || llliliiiii == lllIlIIIII.UNINITIALIZED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecognitionTimeout(int i) {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            if (i == 0) {
                Timer timer = nativeRecognizerWrapper.IllIIIllII;
                if (timer != null) {
                    timer.cancel();
                }
                nativeRecognizerWrapper.IlIllIlIIl = false;
                nativeRecognizerWrapper.IllIIIllII = null;
                return;
            }
            if (nativeRecognizerWrapper.IllIIIllII == null) {
                Log.d(nativeRecognizerWrapper, "Scheduling timeout after {} miliseconds", Integer.valueOf(i));
                nativeRecognizerWrapper.IllIIIllII = new Timer();
                nativeRecognizerWrapper.IlIllIlIIl = false;
                nativeRecognizerWrapper.IllIIIllII.schedule(new llIlllIIll(nativeRecognizerWrapper), i);
            }
        }
    }

    public void captureHighResImage(HighResImageListener highResImageListener) {
        this.IIIlIIlIll = highResImageListener;
        IllIIIllII();
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void create() {
        if (this.llIIIlllll != BaseCameraView.CameraViewState.DESTROYED) {
            throw new IllegalStateException("It is not allowed to call create() on already created view (state is " + this.llIIIlllll.name() + ")");
        }
        lIlIIllIll.llIIlIlIIl();
        FrameAnalyzers frameAnalyzers = this.IIlIIlIllI;
        if (frameAnalyzers == null) {
            RecognizerBundle recognizerBundle = this.IlllllIIIl;
            IllIllIIll illIllIIllLlIIlIlIIl = this.IllIllIllI.llIIlIlIIl();
            this.IIlIIlIllI = new FrameAnalyzers(recognizerBundle, illIllIIllLlIIlIlIIl != null ? illIllIIllLlIIlIlIIl.llIIlIlIIl : 1.0d);
        } else {
            frameAnalyzers.llIIlIlIIl(this.IlllllIIIl);
        }
        this.IlIIlllIll = new RecognitionProcessCallback(this.IIllIllIII, this.lIIlllIIlI, this.lIlIllIIlI, this.IlllllIIIl.getRecognitionDebugMode());
        setVisiblePartUpdateListener(new llIIlIlIIl(this));
        if (this.lIllIlIlIl == null) {
            throw new NullPointerException("Please set ScanResultListener with method setScanResultListener before calling create method!");
        }
        setCameraFrameFactory(new lIllIlllIl());
        super.create();
        IlIIIIIllI ilIIIIIllI = this.IIIllIIlIl;
        if (ilIIIIIllI != null) {
            ilIIIIIllI.setVisibility(8);
            addChildView(this.IIIllIIlIl, false);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        super.destroy();
        this.IlIIlllIll.dispose();
        this.IlIIlllIll = null;
        this.IIlIIlIllI.llIIlIlIIl();
        this.IIlIIlIllI = null;
    }

    public RecognizerBundle getRecognizerBundle() {
        return this.IlllllIIIl;
    }

    public ScanResultListener getScanResultListener() {
        return this.lIllIlIlIl;
    }

    public Rectangle getScanningRegion() {
        return this.IIllIIllll;
    }

    public boolean isScanningPaused() {
        RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
        return recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().IlIllIlIIl;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pause() {
        if (this.llIIIlllll != BaseCameraView.CameraViewState.RESUMED) {
            throw new IllegalStateException("Cannot pause view that has not been resumed. Please make sure that your view has been resumed with resume() method. State is " + this.llIIIlllll.name());
        }
        this.IlllIlllll.set(true);
        llllllIllI llllllilli = (llllllIllI) this.lIlIllIIll.getAndSet(null);
        if (llllllilli != null) {
            llllllilli.IlIllIlIIl();
        }
        RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().llIIlIlIIl(true);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(true);
        }
        while (this.llIllllIIl.get()) {
        }
        super.pause();
    }

    public final void pauseScanning() {
        if (this.llIIlllIll.getAndIncrement() == 0) {
            this.IlllIlllll.set(true);
            llllllIllI llllllilli = (llllllIllI) this.lIlIllIIll.getAndSet(null);
            if (llllllilli != null) {
                llllllilli.IlIllIlIIl();
            }
            RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.getCancelDelegate().llIIlIlIIl(true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
            if (nativeRecognizerWrapper != null) {
                nativeRecognizerWrapper.IIlIIIllIl.set(true);
            }
        }
        Log.i(this, "pauseScanning: pause count is {}", this.llIIlllIll);
    }

    public void reconfigureRecognizers(RecognizerBundle recognizerBundle) {
        Recognizer<Recognizer.Result>[] recognizers;
        if (recognizerBundle != null) {
            BaseCameraView.CameraViewState cameraViewState = this.llIIIlllll;
            if (cameraViewState == BaseCameraView.CameraViewState.DESTROYED || cameraViewState == BaseCameraView.CameraViewState.CREATED) {
                throw new IllegalStateException("Method must be called after calling start()");
            }
            Boolean boolIsAutofocusSupported = isAutofocusSupported();
            if (boolIsAutofocusSupported == null) {
                Log.w(this, "Reconfiguring recognizers while camera is paused. Cannot perform autofocus check.", new Object[0]);
            } else if (!boolIsAutofocusSupported.booleanValue() && (recognizers = recognizerBundle.getRecognizers()) != null) {
                for (Recognizer<Recognizer.Result> recognizer : recognizers) {
                    if (recognizer != null && recognizer.requiresAutofocus()) {
                        throw new AutoFocusRequiredButNotSupportedException("New recognition settings require camera with autofocus, while opened camera does not support that!");
                    }
                }
            }
            this.IlllllIIIl = recognizerBundle;
            this.IIlIIlIllI.llIIlIlIIl(recognizerBundle);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
            if (nativeRecognizerWrapper != null) {
                RecognizerBundle recognizerBundle2 = this.IlllllIIIl;
                IlIllIlllI ilIllIlllI = this.IIllIllIII;
                llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
                if (llililllll == null) {
                    throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
                }
                llililllll.llIIlIlIIl(new IIlIlIllll(nativeRecognizerWrapper, recognizerBundle2, ilIllIlllI));
            }
        }
    }

    public final void resetRecognitionState() {
        resetRecognitionState(true);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume() {
        if (this.llIIIlllll != BaseCameraView.CameraViewState.STARTED) {
            throw new IllegalStateException("Cannot resume view that has not been started. Please call start() first. State is " + this.llIIIlllll.name());
        }
        Log.i(this, "RecognizerRunner view resume: Context = {}", getContext());
        if (this.llIIllIlII == null) {
            super.resume();
        } else {
            this.llIIIlllll = BaseCameraView.CameraViewState.RESUMED;
        }
    }

    public final void resumeScanning(boolean z) {
        if (this.llIIlllIll.decrementAndGet() <= 0) {
            llIIlIlIIl(z);
        }
        Log.i(this, "resumeScanning: pause count is {}", Integer.valueOf(this.llIIlllIll.get()));
    }

    public void setFrameRecognitionCallback(FrameRecognitionCallback frameRecognitionCallback) {
        this.IIllllIIlI = frameRecognitionCallback;
    }

    public void setLifecycle(Lifecycle lifecycle) {
        lifecycle.addObserver(this);
    }

    public void setMetadataCallbacks(MetadataCallbacks metadataCallbacks) {
        if (metadataCallbacks == null) {
            metadataCallbacks = new MetadataCallbacks();
        }
        this.lIIlllIIlI = metadataCallbacks;
        RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setMetadataCallbacks(metadataCallbacks);
        }
    }

    public void setRecognizerBundle(RecognizerBundle recognizerBundle) {
        if (this.llIIIlllll != BaseCameraView.CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setRecognizerBundle must be called before calling create()");
        }
        if (recognizerBundle != null) {
            this.IlllllIIIl = recognizerBundle;
        }
    }

    public void setScanResultListener(ScanResultListener scanResultListener) {
        if (this.llIIIlllll != BaseCameraView.CameraViewState.DESTROYED) {
            throw new IllegalStateException("Method setScanResultListener must be called before calling create()");
        }
        this.lIllIlIlIl = scanResultListener;
    }

    public final void setScanningRegion(Rectangle rectangle, boolean z) {
        this.IIllIIllll = rectangle;
        this.IIIlllIlII = z;
        if (rectangle != null && !rectangle.isRelative()) {
            throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f. Given region is " + rectangle);
        }
        if (getOpenedCameraType() != null) {
            IlIllIlIIl(getCurrentOrientation());
            Log.d(this, "Updated scanning region", new Object[0]);
            RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.setScanningRegion(this.lIlIllIIlI);
            }
        }
    }

    public boolean shouldRotateScanningRegion() {
        return this.IIIlllIlII;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3  */
    @Override // com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void start() {
        CameraEventsListener cameraEventsListener;
        NotSupportedReason notSupportedReason;
        super.start();
        Context context = getContext();
        Log.i(this, "Loading Native Library!", new Object[0]);
        if (this.lllIIIllII == null) {
            this.lllIIIllII = NativeRecognizerWrapper.INSTANCE;
        }
        this.lllIIIllII.lIlIIIIlIl = this.llllllllll;
        NotSupportedReason notSupportedReason2 = null;
        try {
            boolean zLlIIIlllll = RightsManager.llIIIlllll();
            MicroblinkDeviceManager microblinkDeviceManager = this.IllIllIllI;
            microblinkDeviceManager.getClass();
            if (llIIllllIl.IllIIIIllI() < 21) {
                notSupportedReason = NotSupportedReason.UNSUPPORTED_ANDROID_VERSION;
            } else if (microblinkDeviceManager.IlIllIlIIl.llIIlIlIIl()) {
                notSupportedReason = !MicroblinkDeviceManager.IllIIIllII ? NotSupportedReason.UNSUPPORTED_PROCESSOR_ARCHITECTURE : null;
            } else {
                notSupportedReason = NotSupportedReason.NO_CAMERA;
            }
            if (notSupportedReason != null) {
                notSupportedReason2 = notSupportedReason;
            } else if (!zLlIIIlllll) {
                notSupportedReason2 = NotSupportedReason.INVALID_OR_MISSING_LICENSE;
            } else if (!RightsManager.llIIIlllll() || !RightsManager.llIIlIlIIl(Right.ALLOW_CUSTOM_UI)) {
                String name = context.getClass().getName();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(name.getBytes("iso-8859-1"), 0, name.length());
                    byte[] bArrDigest = messageDigest.digest();
                    if (!IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.llIIlIlIIl) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.IlIllIlIIl) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.IllIIIllII) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.llIIIlllll) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.IllIIIIllI) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.lIlIIIIlIl) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.llIIlIIlll) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.IIlIIIllIl) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.lIIIIIllll) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.lllIIIlIlI) && !IIIlIIllII.llIIlIlIIl(bArrDigest, IIIlIIllII.IlIllIlllI)) {
                        notSupportedReason2 = NotSupportedReason.CUSTOM_UI_FORBIDDEN;
                    } else if (!this.IlIllIlIIl) {
                        this.lllIIIllII.llIIlIlIIl(getContext(), this.IlllllIIIl, this.IIllIllIII);
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            } else if (!this.IlIllIlIIl) {
                this.lllIIIllII.llIIlIlIIl(getContext(), this.IlllllIIIl, this.IIllIllIII);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            CameraEventsListener cameraEventsListener2 = this.llIIlIlIIl;
            if (cameraEventsListener2 != null) {
                cameraEventsListener2.onError(th);
            }
            this.IlIllIlIIl = true;
        }
        this.llIIllIlII = notSupportedReason2;
        Log.i(this, "Not support reason: {}", notSupportedReason2);
        if (this.llIIllIlII == null || (cameraEventsListener = this.llIIlIlIIl) == null) {
            return;
        }
        cameraEventsListener.onError(new FeatureNotSupportedException(this.llIIllIlII));
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stop() {
        super.stop();
        NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.lIlIIIIlIl = null;
            nativeRecognizerWrapper.llIIlIlIIl();
            this.lllIIIllII = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lllIlIlIIl() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            Log.d(this, "Before preparing for next recognition, recognizer state is: {}", (lllIlIIIII) nativeRecognizerWrapper.llIIlIlIIl.get());
        }
        NativeRecognizerWrapper nativeRecognizerWrapper2 = this.lllIIIllII;
        if (nativeRecognizerWrapper2 == null || ((lllIlIIIII) nativeRecognizerWrapper2.llIIlIlIIl.get()) != lllIlIIIII.DONE) {
            return;
        }
        NativeRecognizerWrapper nativeRecognizerWrapper3 = this.lllIIIllII;
        llIlIlllll llililllll = nativeRecognizerWrapper3.IllIIIIllI;
        if (llililllll != null) {
            llililllll.llIIlIlIIl(new IIIIlIlIII(nativeRecognizerWrapper3));
        } else {
            Log.wtf(nativeRecognizerWrapper3, "Processing thread is null! Unable to prepare for next recognition!", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void IIlIIIllIl() {
        llllllIllI llllllilli = (llllllIllI) this.lIlIllIIll.getAndSet(null);
        if (llllllilli != null) {
            llllllilli.IlIllIlIIl();
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean IlIllIlllI() {
        try {
            NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
            if (nativeRecognizerWrapper != null) {
                llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
                if (llililllll != null) {
                    llililllll.llIIlIlIIl(new lIIlIIIIlI(nativeRecognizerWrapper, true));
                } else {
                    Log.wtf(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
                }
            }
            return lIlIIllIll.llIIlIlIIl;
        } catch (UnsatisfiedLinkError e) {
            Log.e(this, e, "Unable to load native library", new Object[0]);
            throw e;
        }
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final OrientationChangeListener IllIIIIllI() {
        return this.IIIIIllIll;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean lIIIIIllll() {
        Recognizer<Recognizer.Result>[] recognizers = this.IlllllIIIl.getRecognizers();
        if (recognizers != null) {
            for (Recognizer<Recognizer.Result> recognizer : recognizers) {
                if (recognizer != null && recognizer.requiresAutofocus()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void llIIlIIlll() {
        if (getCameraViewState() != BaseCameraView.CameraViewState.RESUMED) {
            Log.w(this, "Camera preview started callback received after view was paused", new Object[0]);
            return;
        }
        Orientation currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == Orientation.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (currentOrientation == null || currentOrientation == Orientation.ORIENTATION_UNKNOWN) {
            currentOrientation = getConfigurationOrientation() == 1 ? Orientation.ORIENTATION_PORTRAIT : Orientation.ORIENTATION_LANDSCAPE_RIGHT;
        }
        IlIllIlIIl(currentOrientation);
        this.IlIIlllIll.setScanningRegion(this.lIlIllIIlI);
        if (this.IIIllIIlIl != null) {
            if (RightsManager.llIIIlllll() && RightsManager.llIIlIlIIl(Right.ALLOW_REMOVE_DEMO_OVERLAY)) {
                llIIlIlIIl(new IllIIIllII(this));
            } else {
                llIIlIlIIl(new llIIIlllll(this));
            }
        }
        RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setCameraOptions(getOpenedCameraType() == CameraType.CAMERA_FRONTFACE, llIIlIlIIl());
        }
        if (this.llIIlllIll.get() <= 0) {
            llIIlIlIIl(true);
        }
    }

    public final void resetRecognitionState(boolean z) {
        if (this.lllIIIllII != null) {
            Log.d(this, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
            llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new lIIlIIIIlI(nativeRecognizerWrapper, z));
            } else {
                Log.wtf(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x009c  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8 A[PHI: r0
  0x00a8: PHI (r0v12 float) = (r0v11 float), (r0v15 float) binds: [B:20:0x00a6, B:17:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    public void IlIllIlIIl(Orientation orientation) {
        float x;
        float width;
        CameraType openedCameraType;
        Log.d(this, "Preparing ROI from original ROI {} in orientation {}", this.IIllIIllll, orientation);
        Rectangle rectangle = this.IIllIIllll;
        if (rectangle != null) {
            float x2 = rectangle.getX();
            float y = this.IIllIIllll.getY();
            float width2 = this.IIllIIllll.getWidth();
            float height = this.IIllIIllll.getHeight();
            if (orientation == Orientation.ORIENTATION_LANDSCAPE_LEFT) {
                x2 = 1.0f - (this.IIllIIllll.getWidth() + this.IIllIIllll.getX());
                x = this.IIllIIllll.getY();
                width = this.IIllIIllll.getHeight();
            } else {
                if (orientation == Orientation.ORIENTATION_PORTRAIT) {
                    width2 = this.IIllIIllll.getHeight();
                    height = this.IIllIIllll.getWidth();
                    x2 = this.IIllIIllll.getY();
                    x = this.IIllIIllll.getX();
                    width = this.IIllIIllll.getWidth();
                } else if (orientation == Orientation.ORIENTATION_PORTRAIT_UPSIDE) {
                    width2 = this.IIllIIllll.getHeight();
                    height = this.IIllIIllll.getWidth();
                    x2 = 1.0f - (this.IIllIIllll.getHeight() + this.IIllIIllll.getY());
                    y = this.IIllIIllll.getX();
                }
                openedCameraType = getOpenedCameraType();
                if (llIIlIlIIl()) {
                    x2 = 1.0f - (x2 + width2);
                    if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                        y = 1.0f - (y + height);
                    }
                } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                    y = 1.0f - (y + height);
                }
                this.lIlIllIIlI = new Rectangle(x2, y, width2, height);
            }
            y = 1.0f - (width + x);
            openedCameraType = getOpenedCameraType();
            if (llIIlIlIIl()) {
                x2 = 1.0f - (x2 + width2);
                if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                    y = 1.0f - (y + height);
                }
            } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                y = 1.0f - (y + height);
            }
            this.lIlIllIIlI = new Rectangle(x2, y, width2, height);
        } else {
            this.lIlIllIIlI = Rectangle.getDefaultROI();
        }
        Log.d(this, "Prepared ROI {}", this.lIlIllIIlI);
        if (this.lllIIIlIlI == 1.0f || !this.IIllIIllll.equals(Rectangle.getDefaultROI())) {
            this.IlIIlllIll.setVisiblePartRelativeDestination(null);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void llIIlIlIIl(lIIIIIllIl liiiiillil) {
        super.llIIlIlIIl(liiiiillil);
        liiiiillil.llIIIlllll = new IlIllIlIIl(this);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final llIIlIIlll llIIIlllll() {
        return this.lIIIllIIlI;
    }

    static RectF llIIlIlIIl(RecognizerRunnerView recognizerRunnerView, RectF rectF) {
        float fWidth;
        float fHeight;
        float width;
        float height;
        if (recognizerRunnerView.lllIIIlIlI == 1.0f || !recognizerRunnerView.IIllIIllll.equals(Rectangle.getDefaultROI())) {
            fWidth = rectF.left + (rectF.width() * recognizerRunnerView.lIlIllIIlI.getX());
            fHeight = rectF.top + (rectF.height() * recognizerRunnerView.lIlIllIIlI.getY());
            width = recognizerRunnerView.lIlIllIIlI.getWidth() * rectF.width();
            height = recognizerRunnerView.lIlIllIIlI.getHeight() * rectF.height();
        } else {
            fWidth = 0.0f;
            width = 1.0f;
            height = 1.0f;
            fHeight = 0.0f;
        }
        RectF rectF2 = new RectF(fWidth, fHeight, width + fWidth, height + fHeight);
        Log.v(recognizerRunnerView, "From visible {}, scanning region {} and zoomScale {}, calculated absolute region is {}", rectF, recognizerRunnerView.lIlIllIIlI, Float.valueOf(recognizerRunnerView.lllIIIlIlI), rectF2);
        return rectF2;
    }

    private void llIIlIlIIl(boolean z) {
        this.llIIlllIll.set(0);
        RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().llIIlIlIIl(false);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.lllIIIllII;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(false);
        }
        if (z && this.lllIIIllII != null) {
            Log.d(this, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.lllIIIllII;
            llIlIlllll llililllll = nativeRecognizerWrapper2.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new lIIlIIIIlI(nativeRecognizerWrapper2, true));
            } else {
                Log.wtf(nativeRecognizerWrapper2, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
        this.IlllIlllll.set(false);
        lllIlIlIIl();
    }

    static void llIIlIlIIl(RecognizerRunnerView recognizerRunnerView, boolean z) {
        if (recognizerRunnerView.lllIIIllII != null) {
            Log.d(recognizerRunnerView, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunnerView.lllIIIllII;
            llIlIlllll llililllll = nativeRecognizerWrapper.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new lIIlIIIIlI(nativeRecognizerWrapper, z));
            } else {
                Log.wtf(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final void llIIlIlIIl(Configuration configuration) {
        super.llIIlIlIIl(configuration);
        if (getOpenedCameraType() != null) {
            IlIllIlIIl(getCurrentOrientation());
            Log.d(this, "Updated scanning region", new Object[0]);
            RecognitionProcessCallback recognitionProcessCallback = this.IlIIlllIll;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.setScanningRegion(this.lIlIllIIlI);
            }
        }
    }

    static void llIIlIlIIl(RecognizerRunnerView recognizerRunnerView, String str) {
        if (recognizerRunnerView.IlllIlllll.get()) {
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(recognizerRunnerView.getContext()).setCancelable(false).setTitle("Library information").setMessage(str).setNeutralButton("OK", new IllIIIIllI(recognizerRunnerView)).create();
        if (recognizerRunnerView.llIIIlllll == BaseCameraView.CameraViewState.RESUMED) {
            recognizerRunnerView.IlllIlllll.set(true);
            llllllIllI llllllilli = (llllllIllI) recognizerRunnerView.lIlIllIIll.getAndSet(null);
            if (llllllilli != null) {
                llllllilli.IlIllIlIIl();
            }
            alertDialogCreate.show();
        }
    }

    static void llIIlIlIIl(RecognizerRunnerView recognizerRunnerView, RecognitionSuccessType recognitionSuccessType) {
        if (!recognizerRunnerView.IlllIlllll.get()) {
            RecognitionProcessCallback recognitionProcessCallback = recognizerRunnerView.IlIIlllIll;
            if (recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().IlIllIlIIl || recognizerRunnerView.lllIIIllII == null) {
                return;
            }
            recognizerRunnerView.IlllIlllll.set(true);
            llllllIllI llllllilli = (llllllIllI) recognizerRunnerView.lIlIllIIll.getAndSet(null);
            if (llllllilli != null) {
                llllllilli.IlIllIlIIl();
            }
            recognizerRunnerView.lIllIlIlIl.onScanningDone(recognitionSuccessType);
            SignedPayload signedPayloadLlIIlIlIIl = recognizerRunnerView.lllIIIllII.llIIlIlIIl(new lIllIIlIII(recognizerRunnerView.getContext(), 1));
            if (signedPayloadLlIIlIlIIl != null) {
                llIIllllII.llIIlIlIIl().llIIlIlIIl(1, recognitionSuccessType, signedPayloadLlIIlIlIIl);
            }
            if (recognizerRunnerView.llIIlllIll.get() <= 0) {
                recognizerRunnerView.IlllIlllll.set(false);
                recognizerRunnerView.lllIlIlIIl();
                return;
            }
            return;
        }
        Log.i(recognizerRunnerView, "Recognition has been paused, will not raise scanning done event.", new Object[0]);
    }

    public RecognizerRunnerView(Context context) {
        this(context, null);
    }
}
