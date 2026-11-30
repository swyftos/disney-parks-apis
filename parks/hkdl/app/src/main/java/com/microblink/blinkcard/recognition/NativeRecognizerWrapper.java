package com.microblink.blinkcard.recognition;

import android.content.Context;
import androidx.camera.view.i;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.view.recognition.g;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import tg0.b;
import tg0.c;
import xg0.a5;
import xg0.h6;
import xg0.i1;
import xg0.j6;
import xg0.k0;
import xg0.k3;
import xg0.l0;
import xg0.l5;
import xg0.m5;
import xg0.p0;
import xg0.q;
import xg0.s3;
import xg0.w;
import xg0.w4;
import xg0.x3;
import zg0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum NativeRecognizerWrapper {
    INSTANCE;

    public final w4 IllIIIIllI;
    public volatile NativeLibraryInfo llIIIlllll;
    public final AtomicReference llIIlIlIIl = new AtomicReference(l5.UNINITIALIZED);
    public volatile boolean IlIllIlIIl = false;
    public Timer IllIIIllII = null;
    public g lIlIIIIlIl = null;
    public RecognizerBundle llIIlIIlll = null;
    public final AtomicBoolean IIlIIIllIl = new AtomicBoolean(false);
    public final i1 lIIIIIllll = new i1(this);
    public final a5 lllIIIlIlI = new a5(this);
    public int IlIllIlllI = 0;
    public long lllIlIlIIl = 0;

    static {
        k3.a();
    }

    NativeRecognizerWrapper() {
        this.IllIIIIllI = null;
        w4 w4Var = new w4("Recognition");
        this.IllIIIIllI = w4Var;
        w4Var.start();
    }

    private static native SignedPayload buildPingData(long j, String str, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long initNativeRecognizers(long j, long[] jArr, boolean z, String str, String str2);

    private static native long nativeConstruct();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int recognize(long j, long j2, long j3, long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int recognizeString(long j, String str, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void resetRecognizers(long j, boolean z);

    private static native void terminateNativeRecognizers(long j);

    private static native String updateRecognizers(long j, long[] jArr, boolean z);

    public final void IlIllIlIIl() {
        e.k(this, "Terminating native library, state was: {}", ((l5) this.llIIlIlIIl.get()).name());
        this.llIIlIIlll = null;
        Object obj = this.llIIlIlIIl.get();
        l5 l5Var = l5.UNINITIALIZED;
        if (obj != l5Var) {
            e.k(this, "Calling native terminate...", new Object[0]);
            terminateNativeRecognizers(this.lllIlIlIIl);
            this.lllIlIlIIl = 0L;
            this.llIIlIlIIl.set(l5Var);
        }
    }

    public final void IllIIIllII() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        g gVar = this.lIlIIIIlIl;
        if (gVar != null) {
            h6 h6VarB = gVar.b();
            if (h6VarB != null) {
                e.a(this, "Obtained already best frame ID {} from provider. Starting recognition...", Long.valueOf(h6VarB.d()));
                this.llIIlIlIIl.set(l5.DISPATCH_READY);
                llIIlIlIIl(h6VarB, this.lIlIIIIlIl.d(), this.lIlIIIIlIl.c(), this.lIlIIIIlIl.a(), this.lIlIIIIlIl.e(), false);
                return;
            }
            nativeRecognizerWrapper = this;
            e.a(nativeRecognizerWrapper, "Provider still does not have best frame available. Will wait for it to dispatch a frame", new Object[0]);
        } else {
            nativeRecognizerWrapper = this;
        }
        e.a(nativeRecognizerWrapper, "Transitioned to state READY", new Object[0]);
        nativeRecognizerWrapper.llIIlIlIIl.set(l5.READY);
    }

    public static long[] llIIlIlIIl(Recognizer[] recognizerArr) {
        long[] jArr = new long[recognizerArr.length];
        for (int i = 0; i < recognizerArr.length; i++) {
            Recognizer recognizer = recognizerArr[i];
            if (recognizer != null) {
                jArr[i] = recognizer.c();
            } else {
                jArr[i] = 0;
            }
        }
        return jArr;
    }

    public final void llIIlIlIIl(Context context, RecognizerBundle recognizerBundle, p0 p0Var) {
        int i = this.IlIllIlllI + 1;
        this.IlIllIlllI = i;
        e.a(this, "Active instances: {}", Integer.valueOf(i));
        if (!i.a(this.llIIlIlIIl, l5.UNINITIALIZED, l5.PRE_INIT)) {
            e.l(this, "Will not initialize native recognizer because it is already initialized, state is {}", this.llIIlIlIIl);
            w4 w4Var = this.IllIIIIllI;
            if (w4Var != null) {
                w4Var.b(new l0(this, recognizerBundle, p0Var));
                return;
            }
            throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
        }
        k3.b();
        if (this.lllIlIlIIl == 0) {
            this.lllIlIlIIl = nativeConstruct();
        }
        if (MicroblinkDeviceManager.a(context) != null) {
            this.IIlIIIllIl.set(false);
            e.a(this, "Posting init task to RecognitionQueue...", new Object[0]);
            this.IllIIIIllI.b(new x3(this, context, p0Var, recognizerBundle));
            return;
        }
        throw new NullPointerException("Device manager was not initialised!");
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, p0 p0Var) {
        l5 l5Var = (l5) nativeRecognizerWrapper.llIIlIlIIl.get();
        if (l5Var == l5.UNINITIALIZED || l5Var == l5.PRE_INIT || l5Var == l5.INITIALIZING) {
            return;
        }
        String strUpdateRecognizers = updateRecognizers(nativeRecognizerWrapper.lllIlIlIIl, llIIlIlIIl(recognizerBundle.m()), recognizerBundle.s());
        nativeRecognizerWrapper.llIIlIIlll = recognizerBundle;
        if (strUpdateRecognizers != null) {
            e.b(nativeRecognizerWrapper, "Failed to reconfigure native recognizers!", new Object[0]);
            e.b(nativeRecognizerWrapper, "Reason: {}", strUpdateRecognizers);
            nativeRecognizerWrapper.IlIllIlIIl();
            p0Var.a(new c(strUpdateRecognizers));
        }
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, m5 m5Var, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var) {
        if (nativeRecognizerWrapper.lllIlIlIIl == 0) {
            e.l(nativeRecognizerWrapper, "Reconfiguration or initialisation has failed. Cannot recognise input data!", new Object[0]);
            return;
        }
        nativeRecognizerWrapper.llIIlIlIIl.set(l5.WORKING);
        recognitionProcessCallback.setNativeRecognizerWrapper(nativeRecognizerWrapper);
        int iA = m5Var.a(recognitionProcessCallback);
        recognitionProcessCallback.setNativeRecognizerWrapper(null);
        nativeRecognizerWrapper.llIIlIlIIl.set(l5.DONE);
        if (k0Var != null) {
            b bVarFromNativeRecognitionState = b.fromNativeRecognitionState(iA);
            if (nativeRecognizerWrapper.IlIllIlIIl) {
                k0Var.d(bVarFromNativeRecognitionState);
                return;
            } else {
                k0Var.c(bVarFromNativeRecognitionState);
                return;
            }
        }
        nativeRecognizerWrapper.IllIIIllII();
    }

    public final void llIIlIlIIl(h6 h6Var, RecognizerBundle recognizerBundle, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var, p0 p0Var, boolean z) {
        w4 w4Var = this.IllIIIIllI;
        if (w4Var != null) {
            w4Var.b(new j6(this, z, recognizerBundle, p0Var, h6Var, recognitionProcessCallback, k0Var));
        } else {
            e.n(this, "Processing thread is null! Unable to perform recognition!", new Object[0]);
        }
    }

    public final void llIIlIlIIl() {
        int i = this.IlIllIlllI - 1;
        this.IlIllIlllI = i;
        if (i > 0) {
            e.g(this, "Still having {} instances running, will not terminate native recognizer", Integer.valueOf(i));
            return;
        }
        this.IIlIIIllIl.set(true);
        Timer timer = this.IllIIIllII;
        if (timer != null) {
            timer.cancel();
        }
        this.IlIllIlIIl = false;
        this.IllIIIllII = null;
        if (this.IllIIIIllI != null) {
            e.k(this, "Dispatching termination task. State was: {}", this.llIIlIlIIl);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.IllIIIIllI.b(new w(this, countDownLatch));
            e.g(this, "Waiting for native library to terminate...", new Object[0]);
            try {
                countDownLatch.await();
                e.g(this, "Native library has terminated.", new Object[0]);
                return;
            } catch (InterruptedException e) {
                e.m(this, e, "Interrupted while waiting for native library to terminate.", new Object[0]);
                return;
            }
        }
        e.l(this, "Library is already terminated or is terminating. State: {}", this.llIIlIlIIl);
    }

    public final SignedPayload llIIlIlIIl(s3 s3Var) {
        return buildPingData(this.lllIlIlIIl, s3Var.b, q.b(s3Var.a));
    }
}
