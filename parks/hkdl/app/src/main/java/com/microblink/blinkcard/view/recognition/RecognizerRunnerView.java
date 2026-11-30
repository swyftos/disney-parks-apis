package com.microblink.blinkcard.view.recognition;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.hardware.camera.CameraType;
import com.microblink.blinkcard.licence.exception.InvalidLicenceKeyException;
import com.microblink.blinkcard.recognition.FrameAnalyzers;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.Right;
import com.microblink.blinkcard.recognition.RightsManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.IlIIIIIllI;
import com.microblink.blinkcard.view.BaseCameraView;
import com.microblink.blinkcard.view.CameraViewGroup;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import xg0.a2;
import xg0.e5;
import xg0.h6;
import xg0.k3;
import xg0.l0;
import xg0.l5;
import xg0.n2;
import xg0.o4;
import xg0.p;
import xg0.p4;
import xg0.s3;
import xg0.u2;
import xg0.w3;
import xg0.w4;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class RecognizerRunnerView extends CameraViewGroup implements d0 {
    private final MicroblinkDeviceManager L;
    private FrameAnalyzers M;
    private com.microblink.blinkcard.view.f N;
    private NativeRecognizerWrapper O;
    private RecognitionProcessCallback P;
    private ch0.b Q;
    private RecognizerBundle R;
    private Rectangle S;
    private Rectangle T;
    private boolean U;
    private final AtomicBoolean V;
    private final AtomicBoolean W;
    private ch0.d a0;
    private kg0.b b0;
    private final IlIIIIIllI c0;
    private final AtomicReference d0;
    private final AtomicBoolean e0;
    private final AtomicInteger f0;
    private ch0.c g0;
    private final c h0;
    private final g i0;
    private final i j0;
    private final a k0;

    public RecognizerRunnerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = null;
        this.O = null;
        this.S = Rectangle.b();
        this.T = Rectangle.b();
        this.U = false;
        this.V = new AtomicBoolean(true);
        this.W = new AtomicBoolean(false);
        this.b0 = new kg0.b();
        this.d0 = new AtomicReference(null);
        this.e0 = new AtomicBoolean(false);
        this.f0 = new AtomicInteger(0);
        this.h0 = new c(this);
        this.i0 = new g(this);
        this.j0 = new i(this);
        this.k0 = new a(this);
        this.c0 = new IlIIIIIllI(context);
        if (isInEditMode()) {
            return;
        }
        this.L = MicroblinkDeviceManager.a(context);
        if (!RightsManager.c()) {
            throw new InvalidLicenceKeyException("Please set valid license key before creating RecognizerRunnerView");
        }
        getContext().getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x009c  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a8 A[PHI: r0
  0x00a8: PHI (r0v12 float) = (r0v11 float), (r0v15 float) binds: [B:20:0x00a6, B:17:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    public void Q(gg0.a aVar) {
        float fE;
        float fD;
        CameraType openedCameraType;
        zg0.e.a(this, "Preparing ROI from original ROI {} in orientation {}", this.S, aVar);
        Rectangle rectangle = this.S;
        if (rectangle != null) {
            float fE2 = rectangle.e();
            float fG = this.S.g();
            float fD2 = this.S.d();
            float fC = this.S.c();
            if (aVar == gg0.a.ORIENTATION_LANDSCAPE_LEFT) {
                fE2 = 1.0f - (this.S.d() + this.S.e());
                fE = this.S.g();
                fD = this.S.c();
            } else {
                if (aVar == gg0.a.ORIENTATION_PORTRAIT) {
                    fD2 = this.S.c();
                    fC = this.S.d();
                    fE2 = this.S.g();
                    fE = this.S.e();
                    fD = this.S.d();
                } else if (aVar == gg0.a.ORIENTATION_PORTRAIT_UPSIDE) {
                    fD2 = this.S.c();
                    fC = this.S.d();
                    fE2 = 1.0f - (this.S.c() + this.S.g());
                    fG = this.S.e();
                }
                openedCameraType = getOpenedCameraType();
                if (B()) {
                    fE2 = 1.0f - (fE2 + fD2);
                    if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                        fG = 1.0f - (fG + fC);
                    }
                } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                    fG = 1.0f - (fG + fC);
                }
                this.T = new Rectangle(fE2, fG, fD2, fC);
            }
            fG = 1.0f - (fD + fE);
            openedCameraType = getOpenedCameraType();
            if (B()) {
                fE2 = 1.0f - (fE2 + fD2);
                if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                    fG = 1.0f - (fG + fC);
                }
            } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                fG = 1.0f - (fG + fC);
            }
            this.T = new Rectangle(fE2, fG, fD2, fC);
        } else {
            this.T = Rectangle.b();
        }
        zg0.e.a(this, "Prepared ROI {}", this.T);
        if (this.i == 1.0f || !this.S.equals(Rectangle.b())) {
            this.P.setVisiblePartRelativeDestination(null);
        }
    }

    static boolean U(RecognizerRunnerView recognizerRunnerView) {
        return recognizerRunnerView.i != 1.0f && recognizerRunnerView.S.equals(Rectangle.b());
    }

    static void W(RecognizerRunnerView recognizerRunnerView) {
        if (recognizerRunnerView.f0.get() <= 0) {
            recognizerRunnerView.o0(true);
        }
    }

    static void e0(RecognizerRunnerView recognizerRunnerView) {
        NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunnerView.O;
        if (nativeRecognizerWrapper != null) {
            Timer timer = nativeRecognizerWrapper.IllIIIllII;
            if (timer != null) {
                timer.cancel();
            }
            nativeRecognizerWrapper.IlIllIlIIl = false;
            nativeRecognizerWrapper.IllIIIllII = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public gg0.a getOrientationForRecognition() {
        gg0.a currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == gg0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (B()) {
            currentOrientation = currentOrientation.rotate180();
        }
        zg0.e.a(this, "Current orientation for recognition: {}", currentOrientation);
        return currentOrientation;
    }

    static RectF h0(RecognizerRunnerView recognizerRunnerView, RectF rectF) {
        float fWidth;
        float fHeight;
        float fD;
        float fC;
        if (recognizerRunnerView.i == 1.0f || !recognizerRunnerView.S.equals(Rectangle.b())) {
            fWidth = rectF.left + (rectF.width() * recognizerRunnerView.T.e());
            fHeight = rectF.top + (rectF.height() * recognizerRunnerView.T.g());
            fD = recognizerRunnerView.T.d() * rectF.width();
            fC = recognizerRunnerView.T.c() * rectF.height();
        } else {
            fWidth = 0.0f;
            fD = 1.0f;
            fC = 1.0f;
            fHeight = 0.0f;
        }
        RectF rectF2 = new RectF(fWidth, fHeight, fD + fWidth, fC + fHeight);
        zg0.e.k(recognizerRunnerView, "From visible {}, scanning region {} and zoomScale {}, calculated absolute region is {}", rectF, recognizerRunnerView.T, Float.valueOf(recognizerRunnerView.i), rectF2);
        return rectF2;
    }

    static void l0(RecognizerRunnerView recognizerRunnerView, String str) {
        if (recognizerRunnerView.V.get()) {
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(recognizerRunnerView.getContext()).setCancelable(false).setTitle("Library information").setMessage(str).setNeutralButton("OK", new d(recognizerRunnerView)).create();
        if (recognizerRunnerView.d == BaseCameraView.d.RESUMED) {
            recognizerRunnerView.V.set(true);
            h6 h6Var = (h6) recognizerRunnerView.d0.getAndSet(null);
            if (h6Var != null) {
                h6Var.b();
            }
            alertDialogCreate.show();
        }
    }

    static void m0(RecognizerRunnerView recognizerRunnerView, tg0.b bVar) {
        if (recognizerRunnerView.V.get()) {
            zg0.e.g(recognizerRunnerView, "Recognition has been paused, will not raise scanning done event.", new Object[0]);
            return;
        }
        RecognitionProcessCallback recognitionProcessCallback = recognizerRunnerView.P;
        if (recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().b || recognizerRunnerView.O == null) {
            return;
        }
        recognizerRunnerView.V.set(true);
        h6 h6Var = (h6) recognizerRunnerView.d0.getAndSet(null);
        if (h6Var != null) {
            h6Var.b();
        }
        recognizerRunnerView.a0.c(bVar);
        SignedPayload signedPayloadLlIIlIlIIl = recognizerRunnerView.O.llIIlIlIIl(new s3(recognizerRunnerView.getContext(), 1));
        if (signedPayloadLlIIlIlIIl != null) {
            o4.a().b(1, bVar, signedPayloadLlIIlIlIIl);
        }
        if (recognizerRunnerView.f0.get() <= 0) {
            recognizerRunnerView.V.set(false);
            recognizerRunnerView.u0();
        }
    }

    static void n0(RecognizerRunnerView recognizerRunnerView, boolean z) {
        if (recognizerRunnerView.O != null) {
            zg0.e.a(recognizerRunnerView, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunnerView.O;
            w4 w4Var = nativeRecognizerWrapper.IllIIIIllI;
            if (w4Var != null) {
                w4Var.b(new u2(nativeRecognizerWrapper, z));
            } else {
                zg0.e.n(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
    }

    private void o0(boolean z) {
        this.f0.set(0);
        RecognitionProcessCallback recognitionProcessCallback = this.P;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().a(false);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(false);
        }
        if (z && this.O != null) {
            zg0.e.a(this, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.O;
            w4 w4Var = nativeRecognizerWrapper2.IllIIIIllI;
            if (w4Var != null) {
                w4Var.b(new u2(nativeRecognizerWrapper2, true));
            } else {
                zg0.e.n(nativeRecognizerWrapper2, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
        this.V.set(false);
        u0();
    }

    static boolean q0(RecognizerRunnerView recognizerRunnerView) {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        l5 l5Var;
        return recognizerRunnerView.Y() || (nativeRecognizerWrapper = recognizerRunnerView.O) == null || (l5Var = (l5) nativeRecognizerWrapper.llIIlIlIIl.get()) == l5.DONE || l5Var == l5.UNINITIALIZED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecognitionTimeout(int i) {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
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
                zg0.e.a(nativeRecognizerWrapper, "Scheduling timeout after {} miliseconds", Integer.valueOf(i));
                nativeRecognizerWrapper.IllIIIllII = new Timer();
                nativeRecognizerWrapper.IlIllIlIIl = false;
                nativeRecognizerWrapper.IllIIIllII.schedule(new e5(nativeRecognizerWrapper), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            zg0.e.a(this, "Before preparing for next recognition, recognizer state is: {}", (l5) nativeRecognizerWrapper.llIIlIlIIl.get());
        }
        NativeRecognizerWrapper nativeRecognizerWrapper2 = this.O;
        if (nativeRecognizerWrapper2 == null || ((l5) nativeRecognizerWrapper2.llIIlIlIIl.get()) != l5.DONE) {
            return;
        }
        NativeRecognizerWrapper nativeRecognizerWrapper3 = this.O;
        w4 w4Var = nativeRecognizerWrapper3.IllIIIIllI;
        if (w4Var != null) {
            w4Var.b(new xg0.h(nativeRecognizerWrapper3));
        } else {
            zg0.e.n(nativeRecognizerWrapper3, "Processing thread is null! Unable to prepare for next recognition!", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void A(n2 n2Var) {
        super.A(n2Var);
        n2Var.d = new b(this);
    }

    public void X(ch0.c cVar) {
        this.g0 = cVar;
        g();
    }

    public boolean Y() {
        RecognitionProcessCallback recognitionProcessCallback = this.P;
        return recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().b;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void a() {
        h6 h6Var = (h6) this.d0.getAndSet(null);
        if (h6Var != null) {
            h6Var.b();
        }
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_CREATE)
    public void create() {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("It is not allowed to call create() on already created view (state is " + this.d.name() + ")");
        }
        k3.b();
        FrameAnalyzers frameAnalyzers = this.M;
        if (frameAnalyzers == null) {
            RecognizerBundle recognizerBundle = this.R;
            a2 a2VarB = this.L.b();
            this.M = new FrameAnalyzers(recognizerBundle, a2VarB != null ? a2VarB.a : 1.0d);
        } else {
            frameAnalyzers.b(this.R);
        }
        this.P = new RecognitionProcessCallback(this.h0, this.b0, this.T, this.R.l());
        setVisiblePartUpdateListener(new j(this));
        if (this.a0 == null) {
            throw new NullPointerException("Please set ScanResultListener with method setScanResultListener before calling create method!");
        }
        setCameraFrameFactory(new w3());
        super.create();
        IlIIIIIllI ilIIIIIllI = this.c0;
        if (ilIIIIIllI != null) {
            ilIIIIIllI.setVisibility(8);
            I(this.c0, false);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean d() {
        try {
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                w4 w4Var = nativeRecognizerWrapper.IllIIIIllI;
                if (w4Var != null) {
                    w4Var.b(new u2(nativeRecognizerWrapper, true));
                } else {
                    zg0.e.n(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
                }
            }
            return k3.a;
        } catch (UnsatisfiedLinkError e) {
            zg0.e.c(this, e, "Unable to load native library", new Object[0]);
            throw e;
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_DESTROY)
    public final void destroy() {
        super.destroy();
        this.P.dispose();
        this.P = null;
        this.M.a();
        this.M = null;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final gg0.b e() {
        return this.k0;
    }

    public RecognizerBundle getRecognizerBundle() {
        return this.R;
    }

    public ch0.d getScanResultListener() {
        return this.a0;
    }

    public Rectangle getScanningRegion() {
        return this.S;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean o() {
        Recognizer<Recognizer.Result>[] recognizerArrM = this.R.m();
        if (recognizerArrM != null) {
            for (Recognizer<Recognizer.Result> recognizer : recognizerArrM) {
                if (recognizer != null && recognizer.k()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_PAUSE)
    public final void pause() {
        if (this.d != BaseCameraView.d.RESUMED) {
            throw new IllegalStateException("Cannot pause view that has not been resumed. Please make sure that your view has been resumed with resume() method. State is " + this.d.name());
        }
        this.V.set(true);
        h6 h6Var = (h6) this.d0.getAndSet(null);
        if (h6Var != null) {
            h6Var.b();
        }
        RecognitionProcessCallback recognitionProcessCallback = this.P;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().a(true);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(true);
        }
        while (this.e0.get()) {
        }
        super.pause();
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final i r() {
        return this.j0;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_RESUME)
    public final void resume() {
        if (this.d != BaseCameraView.d.STARTED) {
            throw new IllegalStateException("Cannot resume view that has not been started. Please call start() first. State is " + this.d.name());
        }
        zg0.e.g(this, "RecognizerRunner view resume: Context = {}", getContext());
        if (this.N == null) {
            super.resume();
        } else {
            this.d = BaseCameraView.d.RESUMED;
        }
    }

    public void setFrameRecognitionCallback(ch0.b bVar) {
        this.Q = bVar;
    }

    public void setLifecycle(u uVar) {
        uVar.a(this);
    }

    public void setMetadataCallbacks(kg0.b bVar) {
        if (bVar == null) {
            bVar = new kg0.b();
        }
        this.b0 = bVar;
        RecognitionProcessCallback recognitionProcessCallback = this.P;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setMetadataCallbacks(bVar);
        }
    }

    public void setRecognizerBundle(RecognizerBundle recognizerBundle) {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("Method setRecognizerBundle must be called before calling create()");
        }
        if (recognizerBundle != null) {
            this.R = recognizerBundle;
        }
    }

    public void setScanResultListener(ch0.d dVar) {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("Method setScanResultListener must be called before calling create()");
        }
        this.a0 = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e3  */
    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_START)
    public final void start() {
        com.microblink.blinkcard.view.b bVar;
        com.microblink.blinkcard.view.f fVar;
        super.start();
        Context context = getContext();
        zg0.e.g(this, "Loading Native Library!", new Object[0]);
        if (this.O == null) {
            this.O = NativeRecognizerWrapper.INSTANCE;
        }
        this.O.lIlIIIIlIl = this.i0;
        com.microblink.blinkcard.view.f fVar2 = null;
        try {
            boolean zC = RightsManager.c();
            MicroblinkDeviceManager microblinkDeviceManager = this.L;
            microblinkDeviceManager.getClass();
            if (p4.b() < 21) {
                fVar = com.microblink.blinkcard.view.f.UNSUPPORTED_ANDROID_VERSION;
            } else if (microblinkDeviceManager.b.g()) {
                fVar = !MicroblinkDeviceManager.c ? com.microblink.blinkcard.view.f.UNSUPPORTED_PROCESSOR_ARCHITECTURE : null;
            } else {
                fVar = com.microblink.blinkcard.view.f.NO_CAMERA;
            }
            if (fVar != null) {
                fVar2 = fVar;
            } else if (!zC) {
                fVar2 = com.microblink.blinkcard.view.f.INVALID_OR_MISSING_LICENSE;
            } else if (!RightsManager.c() || !RightsManager.d(Right.ALLOW_CUSTOM_UI)) {
                String name = context.getClass().getName();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(name.getBytes("iso-8859-1"), 0, name.length());
                    byte[] bArrDigest = messageDigest.digest();
                    if (!p.a(bArrDigest, p.a) && !p.a(bArrDigest, p.b) && !p.a(bArrDigest, p.c) && !p.a(bArrDigest, p.d) && !p.a(bArrDigest, p.e) && !p.a(bArrDigest, p.f) && !p.a(bArrDigest, p.g) && !p.a(bArrDigest, p.h) && !p.a(bArrDigest, p.i) && !p.a(bArrDigest, p.j) && !p.a(bArrDigest, p.k)) {
                        fVar2 = com.microblink.blinkcard.view.f.CUSTOM_UI_FORBIDDEN;
                    } else if (!this.b) {
                        this.O.llIIlIlIIl(getContext(), this.R, this.h0);
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            } else if (!this.b) {
                this.O.llIIlIlIIl(getContext(), this.R, this.h0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.microblink.blinkcard.view.b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.onError(th);
            }
            this.b = true;
        }
        this.N = fVar2;
        zg0.e.g(this, "Not support reason: {}", fVar2);
        if (this.N == null || (bVar = this.a) == null) {
            return;
        }
        bVar.onError(new tg0.a(this.N));
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_STOP)
    public final void stop() {
        super.stop();
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.lIlIIIIlIl = null;
            nativeRecognizerWrapper.llIIlIlIIl();
            this.O = null;
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void u() {
        if (getCameraViewState() != BaseCameraView.d.RESUMED) {
            zg0.e.l(this, "Camera preview started callback received after view was paused", new Object[0]);
            return;
        }
        gg0.a currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == gg0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (currentOrientation == null || currentOrientation == gg0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getConfigurationOrientation() == 1 ? gg0.a.ORIENTATION_PORTRAIT : gg0.a.ORIENTATION_LANDSCAPE_RIGHT;
        }
        Q(currentOrientation);
        this.P.setScanningRegion(this.T);
        if (this.c0 != null) {
            if (RightsManager.c() && RightsManager.d(Right.ALLOW_REMOVE_DEMO_OVERLAY)) {
                z(new e(this));
            } else {
                z(new h(this));
            }
        }
        RecognitionProcessCallback recognitionProcessCallback = this.P;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setCameraOptions(getOpenedCameraType() == CameraType.CAMERA_FRONTFACE, B());
        }
        if (this.f0.get() <= 0) {
            o0(true);
        }
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final void w(Configuration configuration) {
        super.w(configuration);
        if (getOpenedCameraType() != null) {
            Q(getCurrentOrientation());
            zg0.e.a(this, "Updated scanning region", new Object[0]);
            RecognitionProcessCallback recognitionProcessCallback = this.P;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.setScanningRegion(this.T);
            }
        }
    }

    public final void w0() {
        if (this.f0.getAndIncrement() == 0) {
            this.V.set(true);
            h6 h6Var = (h6) this.d0.getAndSet(null);
            if (h6Var != null) {
                h6Var.b();
            }
            RecognitionProcessCallback recognitionProcessCallback = this.P;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.getCancelDelegate().a(true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                nativeRecognizerWrapper.IIlIIIllIl.set(true);
            }
        }
        zg0.e.g(this, "pauseScanning: pause count is {}", this.f0);
    }

    public void x0(RecognizerBundle recognizerBundle) {
        Recognizer<Recognizer.Result>[] recognizerArrM;
        if (recognizerBundle != null) {
            BaseCameraView.d dVar = this.d;
            if (dVar == BaseCameraView.d.DESTROYED || dVar == BaseCameraView.d.CREATED) {
                throw new IllegalStateException("Method must be called after calling start()");
            }
            Boolean boolL = l();
            if (boolL == null) {
                zg0.e.l(this, "Reconfiguring recognizers while camera is paused. Cannot perform autofocus check.", new Object[0]);
            } else if (!boolL.booleanValue() && (recognizerArrM = recognizerBundle.m()) != null) {
                for (Recognizer<Recognizer.Result> recognizer : recognizerArrM) {
                    if (recognizer != null && recognizer.k()) {
                        throw new fg0.a("New recognition settings require camera with autofocus, while opened camera does not support that!");
                    }
                }
            }
            this.R = recognizerBundle;
            this.M.b(recognizerBundle);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                RecognizerBundle recognizerBundle2 = this.R;
                c cVar = this.h0;
                w4 w4Var = nativeRecognizerWrapper.IllIIIIllI;
                if (w4Var == null) {
                    throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
                }
                w4Var.b(new l0(nativeRecognizerWrapper, recognizerBundle2, cVar));
            }
        }
    }

    public final void y0(boolean z) {
        if (this.f0.decrementAndGet() <= 0) {
            o0(z);
        }
        zg0.e.g(this, "resumeScanning: pause count is {}", Integer.valueOf(this.f0.get()));
    }

    public RecognizerRunnerView(Context context) {
        this(context, null);
    }
}
