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
import dg0.b2;
import dg0.f5;
import dg0.i6;
import dg0.l0;
import dg0.l3;
import dg0.m5;
import dg0.o2;
import dg0.p;
import dg0.p4;
import dg0.q4;
import dg0.t3;
import dg0.v2;
import dg0.x3;
import dg0.x4;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class RecognizerRunnerView extends CameraViewGroup implements d0 {
    private final MicroblinkDeviceManager L;
    private FrameAnalyzers M;
    private com.microblink.blinkcard.view.f N;
    private NativeRecognizerWrapper O;
    private RecognitionProcessCallback Q;
    private ig0.b R;
    private RecognizerBundle S;
    private Rectangle T;
    private Rectangle V;
    private boolean W;
    private final AtomicBoolean h0;
    private final AtomicBoolean m0;
    private ig0.d n0;
    private qf0.b o0;
    private final IlIIIIIllI p0;
    private final AtomicReference q0;
    private final AtomicBoolean r0;
    private final AtomicInteger s0;
    private ig0.c t0;
    private final c u0;
    private final g v0;
    private final i w0;
    private final a x0;

    public RecognizerRunnerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = null;
        this.O = null;
        this.T = Rectangle.b();
        this.V = Rectangle.b();
        this.W = false;
        this.h0 = new AtomicBoolean(true);
        this.m0 = new AtomicBoolean(false);
        this.o0 = new qf0.b();
        this.q0 = new AtomicReference(null);
        this.r0 = new AtomicBoolean(false);
        this.s0 = new AtomicInteger(0);
        this.u0 = new c(this);
        this.v0 = new g(this);
        this.w0 = new i(this);
        this.x0 = new a(this);
        this.p0 = new IlIIIIIllI(context);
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
    public void S(mf0.a aVar) {
        float fE;
        float fD;
        CameraType openedCameraType;
        com.microblink.blinkcard.util.b.a(this, "Preparing ROI from original ROI {} in orientation {}", this.T, aVar);
        Rectangle rectangle = this.T;
        if (rectangle != null) {
            float fE2 = rectangle.e();
            float f = this.T.f();
            float fD2 = this.T.d();
            float fC = this.T.c();
            if (aVar == mf0.a.ORIENTATION_LANDSCAPE_LEFT) {
                fE2 = 1.0f - (this.T.d() + this.T.e());
                fE = this.T.f();
                fD = this.T.c();
            } else {
                if (aVar == mf0.a.ORIENTATION_PORTRAIT) {
                    fD2 = this.T.c();
                    fC = this.T.d();
                    fE2 = this.T.f();
                    fE = this.T.e();
                    fD = this.T.d();
                } else if (aVar == mf0.a.ORIENTATION_PORTRAIT_UPSIDE) {
                    fD2 = this.T.c();
                    fC = this.T.d();
                    fE2 = 1.0f - (this.T.c() + this.T.f());
                    f = this.T.e();
                }
                openedCameraType = getOpenedCameraType();
                if (C()) {
                    fE2 = 1.0f - (fE2 + fD2);
                    if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                        f = 1.0f - (f + fC);
                    }
                } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                    f = 1.0f - (f + fC);
                }
                this.V = new Rectangle(fE2, f, fD2, fC);
            }
            f = 1.0f - (fD + fE);
            openedCameraType = getOpenedCameraType();
            if (C()) {
                fE2 = 1.0f - (fE2 + fD2);
                if (openedCameraType == CameraType.CAMERA_BACKFACE) {
                    f = 1.0f - (f + fC);
                }
            } else if (openedCameraType == CameraType.CAMERA_FRONTFACE) {
                f = 1.0f - (f + fC);
            }
            this.V = new Rectangle(fE2, f, fD2, fC);
        } else {
            this.V = Rectangle.b();
        }
        com.microblink.blinkcard.util.b.a(this, "Prepared ROI {}", this.V);
        if (this.i == 1.0f || !this.T.equals(Rectangle.b())) {
            this.Q.setVisiblePartRelativeDestination(null);
        }
    }

    static boolean W(RecognizerRunnerView recognizerRunnerView) {
        return recognizerRunnerView.i != 1.0f && recognizerRunnerView.T.equals(Rectangle.b());
    }

    static void Y(RecognizerRunnerView recognizerRunnerView) {
        if (recognizerRunnerView.s0.get() <= 0) {
            recognizerRunnerView.q0(true);
        }
    }

    static void g0(RecognizerRunnerView recognizerRunnerView) {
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
    public mf0.a getOrientationForRecognition() {
        mf0.a currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == mf0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (C()) {
            currentOrientation = currentOrientation.rotate180();
        }
        com.microblink.blinkcard.util.b.a(this, "Current orientation for recognition: {}", currentOrientation);
        return currentOrientation;
    }

    static RectF j0(RecognizerRunnerView recognizerRunnerView, RectF rectF) {
        float fWidth;
        float fHeight;
        float fD;
        float fC;
        if (recognizerRunnerView.i == 1.0f || !recognizerRunnerView.T.equals(Rectangle.b())) {
            fWidth = rectF.left + (rectF.width() * recognizerRunnerView.V.e());
            fHeight = rectF.top + (rectF.height() * recognizerRunnerView.V.f());
            fD = recognizerRunnerView.V.d() * rectF.width();
            fC = recognizerRunnerView.V.c() * rectF.height();
        } else {
            fWidth = 0.0f;
            fD = 1.0f;
            fC = 1.0f;
            fHeight = 0.0f;
        }
        RectF rectF2 = new RectF(fWidth, fHeight, fD + fWidth, fC + fHeight);
        com.microblink.blinkcard.util.b.k(recognizerRunnerView, "From visible {}, scanning region {} and zoomScale {}, calculated absolute region is {}", rectF, recognizerRunnerView.V, Float.valueOf(recognizerRunnerView.i), rectF2);
        return rectF2;
    }

    static void n0(RecognizerRunnerView recognizerRunnerView, String str) {
        if (recognizerRunnerView.h0.get()) {
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(recognizerRunnerView.getContext()).setCancelable(false).setTitle("Library information").setMessage(str).setNeutralButton("OK", new d(recognizerRunnerView)).create();
        if (recognizerRunnerView.d == BaseCameraView.d.RESUMED) {
            recognizerRunnerView.h0.set(true);
            i6 i6Var = (i6) recognizerRunnerView.q0.getAndSet(null);
            if (i6Var != null) {
                i6Var.b();
            }
            alertDialogCreate.show();
        }
    }

    static void o0(RecognizerRunnerView recognizerRunnerView, zf0.b bVar) {
        if (recognizerRunnerView.h0.get()) {
            com.microblink.blinkcard.util.b.g(recognizerRunnerView, "Recognition has been paused, will not raise scanning done event.", new Object[0]);
            return;
        }
        RecognitionProcessCallback recognitionProcessCallback = recognizerRunnerView.Q;
        if (recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().b || recognizerRunnerView.O == null) {
            return;
        }
        recognizerRunnerView.h0.set(true);
        i6 i6Var = (i6) recognizerRunnerView.q0.getAndSet(null);
        if (i6Var != null) {
            i6Var.b();
        }
        recognizerRunnerView.n0.b(bVar);
        SignedPayload signedPayloadLlIIlIlIIl = recognizerRunnerView.O.llIIlIlIIl(new t3(recognizerRunnerView.getContext(), 1));
        if (signedPayloadLlIIlIlIIl != null) {
            p4.a().b(1, bVar, signedPayloadLlIIlIlIIl);
        }
        if (recognizerRunnerView.s0.get() <= 0) {
            recognizerRunnerView.h0.set(false);
            recognizerRunnerView.w0();
        }
    }

    static void p0(RecognizerRunnerView recognizerRunnerView, boolean z) {
        if (recognizerRunnerView.O != null) {
            com.microblink.blinkcard.util.b.a(recognizerRunnerView, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper = recognizerRunnerView.O;
            x4 x4Var = nativeRecognizerWrapper.IllIIIIllI;
            if (x4Var != null) {
                x4Var.b(new v2(nativeRecognizerWrapper, z));
            } else {
                com.microblink.blinkcard.util.b.n(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
    }

    private void q0(boolean z) {
        this.s0.set(0);
        RecognitionProcessCallback recognitionProcessCallback = this.Q;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().a(false);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(false);
        }
        if (z && this.O != null) {
            com.microblink.blinkcard.util.b.a(this, "Resetting recognizer state!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.O;
            x4 x4Var = nativeRecognizerWrapper2.IllIIIIllI;
            if (x4Var != null) {
                x4Var.b(new v2(nativeRecognizerWrapper2, true));
            } else {
                com.microblink.blinkcard.util.b.n(nativeRecognizerWrapper2, "Unable to reset recognizers: processing thread is null", new Object[0]);
            }
        }
        this.h0.set(false);
        w0();
    }

    static boolean s0(RecognizerRunnerView recognizerRunnerView) {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        m5 m5Var;
        return recognizerRunnerView.a0() || (nativeRecognizerWrapper = recognizerRunnerView.O) == null || (m5Var = (m5) nativeRecognizerWrapper.llIIlIlIIl.get()) == m5.DONE || m5Var == m5.UNINITIALIZED;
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
                com.microblink.blinkcard.util.b.a(nativeRecognizerWrapper, "Scheduling timeout after {} miliseconds", Integer.valueOf(i));
                nativeRecognizerWrapper.IllIIIllII = new Timer();
                nativeRecognizerWrapper.IlIllIlIIl = false;
                nativeRecognizerWrapper.IllIIIllII.schedule(new f5(nativeRecognizerWrapper), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            com.microblink.blinkcard.util.b.a(this, "Before preparing for next recognition, recognizer state is: {}", (m5) nativeRecognizerWrapper.llIIlIlIIl.get());
        }
        NativeRecognizerWrapper nativeRecognizerWrapper2 = this.O;
        if (nativeRecognizerWrapper2 == null || ((m5) nativeRecognizerWrapper2.llIIlIlIIl.get()) != m5.DONE) {
            return;
        }
        NativeRecognizerWrapper nativeRecognizerWrapper3 = this.O;
        x4 x4Var = nativeRecognizerWrapper3.IllIIIIllI;
        if (x4Var != null) {
            x4Var.b(new dg0.h(nativeRecognizerWrapper3));
        } else {
            com.microblink.blinkcard.util.b.n(nativeRecognizerWrapper3, "Processing thread is null! Unable to prepare for next recognition!", new Object[0]);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void A(o2 o2Var) {
        super.A(o2Var);
        o2Var.d = new b(this);
    }

    public final void A0(boolean z) {
        if (this.s0.decrementAndGet() <= 0) {
            q0(z);
        }
        com.microblink.blinkcard.util.b.g(this, "resumeScanning: pause count is {}", Integer.valueOf(this.s0.get()));
    }

    public void Z(ig0.c cVar) {
        this.t0 = cVar;
        g();
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final void a() {
        i6 i6Var = (i6) this.q0.getAndSet(null);
        if (i6Var != null) {
            i6Var.b();
        }
    }

    public boolean a0() {
        RecognitionProcessCallback recognitionProcessCallback = this.Q;
        return recognitionProcessCallback == null || recognitionProcessCallback.getCancelDelegate().b;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_CREATE)
    public void create() {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("It is not allowed to call create() on already created view (state is " + this.d.name() + ")");
        }
        l3.b();
        FrameAnalyzers frameAnalyzers = this.M;
        if (frameAnalyzers == null) {
            RecognizerBundle recognizerBundle = this.S;
            b2 b2VarB = this.L.b();
            this.M = new FrameAnalyzers(recognizerBundle, b2VarB != null ? b2VarB.a : 1.0d);
        } else {
            frameAnalyzers.b(this.S);
        }
        this.Q = new RecognitionProcessCallback(this.u0, this.o0, this.V, this.S.k());
        setVisiblePartUpdateListener(new j(this));
        if (this.n0 == null) {
            throw new NullPointerException("Please set ScanResultListener with method setScanResultListener before calling create method!");
        }
        setCameraFrameFactory(new x3());
        super.create();
        IlIIIIIllI ilIIIIIllI = this.p0;
        if (ilIIIIIllI != null) {
            ilIIIIIllI.setVisibility(8);
            J(this.p0, false);
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean d() {
        try {
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                x4 x4Var = nativeRecognizerWrapper.IllIIIIllI;
                if (x4Var != null) {
                    x4Var.b(new v2(nativeRecognizerWrapper, true));
                } else {
                    com.microblink.blinkcard.util.b.n(nativeRecognizerWrapper, "Unable to reset recognizers: processing thread is null", new Object[0]);
                }
            }
            return l3.a;
        } catch (UnsatisfiedLinkError e) {
            com.microblink.blinkcard.util.b.c(this, e, "Unable to load native library", new Object[0]);
            throw e;
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_DESTROY)
    public final void destroy() {
        super.destroy();
        this.Q.dispose();
        this.Q = null;
        this.M.a();
        this.M = null;
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final mf0.b e() {
        return this.x0;
    }

    public RecognizerBundle getRecognizerBundle() {
        return this.S;
    }

    public ig0.d getScanResultListener() {
        return this.n0;
    }

    public Rectangle getScanningRegion() {
        return this.T;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final boolean p() {
        Recognizer<Recognizer.Result>[] recognizerArrL = this.S.l();
        if (recognizerArrL != null) {
            for (Recognizer<Recognizer.Result> recognizer : recognizerArrL) {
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
        this.h0.set(true);
        i6 i6Var = (i6) this.q0.getAndSet(null);
        if (i6Var != null) {
            i6Var.b();
        }
        RecognitionProcessCallback recognitionProcessCallback = this.Q;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.getCancelDelegate().a(true);
        }
        NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
        if (nativeRecognizerWrapper != null) {
            nativeRecognizerWrapper.IIlIIIllIl.set(true);
        }
        while (this.r0.get()) {
        }
        super.pause();
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    @t0(u.a.ON_RESUME)
    public final void resume() {
        if (this.d != BaseCameraView.d.STARTED) {
            throw new IllegalStateException("Cannot resume view that has not been started. Please call start() first. State is " + this.d.name());
        }
        com.microblink.blinkcard.util.b.g(this, "RecognizerRunner view resume: Context = {}", getContext());
        if (this.N == null) {
            super.resume();
        } else {
            this.d = BaseCameraView.d.RESUMED;
        }
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView
    protected final i s() {
        return this.w0;
    }

    public void setFrameRecognitionCallback(ig0.b bVar) {
        this.R = bVar;
    }

    public void setLifecycle(u uVar) {
        uVar.a(this);
    }

    public void setMetadataCallbacks(qf0.b bVar) {
        if (bVar == null) {
            bVar = new qf0.b();
        }
        this.o0 = bVar;
        RecognitionProcessCallback recognitionProcessCallback = this.Q;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setMetadataCallbacks(bVar);
        }
    }

    public void setRecognizerBundle(RecognizerBundle recognizerBundle) {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("Method setRecognizerBundle must be called before calling create()");
        }
        if (recognizerBundle != null) {
            this.S = recognizerBundle;
        }
    }

    public void setScanResultListener(ig0.d dVar) {
        if (this.d != BaseCameraView.d.DESTROYED) {
            throw new IllegalStateException("Method setScanResultListener must be called before calling create()");
        }
        this.n0 = dVar;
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
        com.microblink.blinkcard.util.b.g(this, "Loading Native Library!", new Object[0]);
        if (this.O == null) {
            this.O = NativeRecognizerWrapper.INSTANCE;
        }
        this.O.lIlIIIIlIl = this.v0;
        com.microblink.blinkcard.view.f fVar2 = null;
        try {
            boolean zC = RightsManager.c();
            MicroblinkDeviceManager microblinkDeviceManager = this.L;
            microblinkDeviceManager.getClass();
            if (q4.b() < 21) {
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
                        this.O.llIIlIlIIl(getContext(), this.S, this.u0);
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                } catch (NoSuchAlgorithmException e2) {
                    e2.printStackTrace();
                }
            } else if (!this.b) {
                this.O.llIIlIlIIl(getContext(), this.S, this.u0);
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
        com.microblink.blinkcard.util.b.g(this, "Not support reason: {}", fVar2);
        if (this.N == null || (bVar = this.a) == null) {
            return;
        }
        bVar.onError(new zf0.a(this.N));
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
    protected final void v() {
        if (getCameraViewState() != BaseCameraView.d.RESUMED) {
            com.microblink.blinkcard.util.b.l(this, "Camera preview started callback received after view was paused", new Object[0]);
            return;
        }
        mf0.a currentOrientation = getCurrentOrientation();
        if (currentOrientation == null || currentOrientation == mf0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getInitialOrientation();
        }
        if (currentOrientation == null || currentOrientation == mf0.a.ORIENTATION_UNKNOWN) {
            currentOrientation = getConfigurationOrientation() == 1 ? mf0.a.ORIENTATION_PORTRAIT : mf0.a.ORIENTATION_LANDSCAPE_RIGHT;
        }
        S(currentOrientation);
        this.Q.setScanningRegion(this.V);
        if (this.p0 != null) {
            if (RightsManager.c() && RightsManager.d(Right.ALLOW_REMOVE_DEMO_OVERLAY)) {
                B(new e(this));
            } else {
                B(new h(this));
            }
        }
        RecognitionProcessCallback recognitionProcessCallback = this.Q;
        if (recognitionProcessCallback != null) {
            recognitionProcessCallback.setCameraOptions(getOpenedCameraType() == CameraType.CAMERA_FRONTFACE, C());
        }
        if (this.s0.get() <= 0) {
            q0(true);
        }
    }

    @Override // com.microblink.blinkcard.view.CameraViewGroup, com.microblink.blinkcard.view.BaseCameraView
    protected final void x(Configuration configuration) {
        super.x(configuration);
        if (getOpenedCameraType() != null) {
            S(getCurrentOrientation());
            com.microblink.blinkcard.util.b.a(this, "Updated scanning region", new Object[0]);
            RecognitionProcessCallback recognitionProcessCallback = this.Q;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.setScanningRegion(this.V);
            }
        }
    }

    public final void y0() {
        if (this.s0.getAndIncrement() == 0) {
            this.h0.set(true);
            i6 i6Var = (i6) this.q0.getAndSet(null);
            if (i6Var != null) {
                i6Var.b();
            }
            RecognitionProcessCallback recognitionProcessCallback = this.Q;
            if (recognitionProcessCallback != null) {
                recognitionProcessCallback.getCancelDelegate().a(true);
            }
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                nativeRecognizerWrapper.IIlIIIllIl.set(true);
            }
        }
        com.microblink.blinkcard.util.b.g(this, "pauseScanning: pause count is {}", this.s0);
    }

    public void z0(RecognizerBundle recognizerBundle) {
        Recognizer<Recognizer.Result>[] recognizerArrL;
        if (recognizerBundle != null) {
            BaseCameraView.d dVar = this.d;
            if (dVar == BaseCameraView.d.DESTROYED || dVar == BaseCameraView.d.CREATED) {
                throw new IllegalStateException("Method must be called after calling start()");
            }
            Boolean boolL = l();
            if (boolL == null) {
                com.microblink.blinkcard.util.b.l(this, "Reconfiguring recognizers while camera is paused. Cannot perform autofocus check.", new Object[0]);
            } else if (!boolL.booleanValue() && (recognizerArrL = recognizerBundle.l()) != null) {
                for (Recognizer<Recognizer.Result> recognizer : recognizerArrL) {
                    if (recognizer != null && recognizer.k()) {
                        throw new lf0.a("New recognition settings require camera with autofocus, while opened camera does not support that!");
                    }
                }
            }
            this.S = recognizerBundle;
            this.M.b(recognizerBundle);
            NativeRecognizerWrapper nativeRecognizerWrapper = this.O;
            if (nativeRecognizerWrapper != null) {
                RecognizerBundle recognizerBundle2 = this.S;
                c cVar = this.u0;
                x4 x4Var = nativeRecognizerWrapper.IllIIIIllI;
                if (x4Var == null) {
                    throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
                }
                x4Var.b(new l0(nativeRecognizerWrapper, recognizerBundle2, cVar));
            }
        }
    }

    public RecognizerRunnerView(Context context) {
        this(context, null);
    }
}
