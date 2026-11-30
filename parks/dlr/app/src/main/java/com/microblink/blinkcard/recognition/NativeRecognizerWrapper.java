package com.microblink.blinkcard.recognition;

import a0.d1;
import android.content.Context;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.util.b;
import com.microblink.blinkcard.view.recognition.g;
import dg0.b5;
import dg0.i1;
import dg0.i6;
import dg0.k0;
import dg0.k6;
import dg0.l0;
import dg0.l3;
import dg0.m5;
import dg0.n5;
import dg0.p0;
import dg0.q;
import dg0.t3;
import dg0.w;
import dg0.x4;
import dg0.y3;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import zf0.c;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public enum NativeRecognizerWrapper {
    INSTANCE;

    public final x4 IllIIIIllI;
    public volatile NativeLibraryInfo llIIIlllll;
    public final AtomicReference llIIlIlIIl = new AtomicReference(m5.UNINITIALIZED);
    public volatile boolean IlIllIlIIl = false;
    public Timer IllIIIllII = null;
    public g lIlIIIIlIl = null;
    public RecognizerBundle llIIlIIlll = null;
    public final AtomicBoolean IIlIIIllIl = new AtomicBoolean(false);
    public final i1 lIIIIIllll = new i1(this);
    public final b5 lllIIIlIlI = new b5(this);
    public int IlIllIlllI = 0;
    public long lllIlIlIIl = 0;

    static {
        l3.a();
    }

    NativeRecognizerWrapper() {
        this.IllIIIIllI = null;
        x4 x4Var = new x4("Recognition");
        this.IllIIIIllI = x4Var;
        x4Var.start();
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
        b.k(this, "Terminating native library, state was: {}", ((m5) this.llIIlIlIIl.get()).name());
        this.llIIlIIlll = null;
        Object obj = this.llIIlIlIIl.get();
        m5 m5Var = m5.UNINITIALIZED;
        if (obj != m5Var) {
            b.k(this, "Calling native terminate...", new Object[0]);
            terminateNativeRecognizers(this.lllIlIlIIl);
            this.lllIlIlIIl = 0L;
            this.llIIlIlIIl.set(m5Var);
        }
    }

    public final void IllIIIllII() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        g gVar = this.lIlIIIIlIl;
        if (gVar != null) {
            i6 i6VarB = gVar.b();
            if (i6VarB != null) {
                b.a(this, "Obtained already best frame ID {} from provider. Starting recognition...", Long.valueOf(i6VarB.d()));
                this.llIIlIlIIl.set(m5.DISPATCH_READY);
                llIIlIlIIl(i6VarB, this.lIlIIIIlIl.d(), this.lIlIIIIlIl.c(), this.lIlIIIIlIl.a(), this.lIlIIIIlIl.e(), false);
                return;
            }
            nativeRecognizerWrapper = this;
            b.a(nativeRecognizerWrapper, "Provider still does not have best frame available. Will wait for it to dispatch a frame", new Object[0]);
        } else {
            nativeRecognizerWrapper = this;
        }
        b.a(nativeRecognizerWrapper, "Transitioned to state READY", new Object[0]);
        nativeRecognizerWrapper.llIIlIlIIl.set(m5.READY);
    }

    public static long[] llIIlIlIIl(Recognizer[] recognizerArr) {
        long[] jArr = new long[recognizerArr.length];
        for (int i = 0; i < recognizerArr.length; i++) {
            Recognizer recognizer = recognizerArr[i];
            if (recognizer != null) {
                jArr[i] = recognizer.d();
            } else {
                jArr[i] = 0;
            }
        }
        return jArr;
    }

    public final void llIIlIlIIl(Context context, RecognizerBundle recognizerBundle, p0 p0Var) {
        int i = this.IlIllIlllI + 1;
        this.IlIllIlllI = i;
        b.a(this, "Active instances: {}", Integer.valueOf(i));
        if (!d1.a(this.llIIlIlIIl, m5.UNINITIALIZED, m5.PRE_INIT)) {
            b.l(this, "Will not initialize native recognizer because it is already initialized, state is {}", this.llIIlIlIIl);
            x4 x4Var = this.IllIIIIllI;
            if (x4Var != null) {
                x4Var.b(new l0(this, recognizerBundle, p0Var));
                return;
            }
            throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
        }
        l3.b();
        if (this.lllIlIlIIl == 0) {
            this.lllIlIlIIl = nativeConstruct();
        }
        if (MicroblinkDeviceManager.a(context) != null) {
            this.IIlIIIllIl.set(false);
            b.a(this, "Posting init task to RecognitionQueue...", new Object[0]);
            this.IllIIIIllI.b(new y3(this, context, p0Var, recognizerBundle));
            return;
        }
        throw new NullPointerException("Device manager was not initialised!");
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, p0 p0Var) {
        m5 m5Var = (m5) nativeRecognizerWrapper.llIIlIlIIl.get();
        if (m5Var == m5.UNINITIALIZED || m5Var == m5.PRE_INIT || m5Var == m5.INITIALIZING) {
            return;
        }
        String strUpdateRecognizers = updateRecognizers(nativeRecognizerWrapper.lllIlIlIIl, llIIlIlIIl(recognizerBundle.l()), recognizerBundle.r());
        nativeRecognizerWrapper.llIIlIIlll = recognizerBundle;
        if (strUpdateRecognizers != null) {
            b.b(nativeRecognizerWrapper, "Failed to reconfigure native recognizers!", new Object[0]);
            b.b(nativeRecognizerWrapper, "Reason: {}", strUpdateRecognizers);
            nativeRecognizerWrapper.IlIllIlIIl();
            p0Var.a(new c(strUpdateRecognizers));
        }
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, n5 n5Var, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var) {
        if (nativeRecognizerWrapper.lllIlIlIIl == 0) {
            b.l(nativeRecognizerWrapper, "Reconfiguration or initialisation has failed. Cannot recognise input data!", new Object[0]);
            return;
        }
        nativeRecognizerWrapper.llIIlIlIIl.set(m5.WORKING);
        recognitionProcessCallback.setNativeRecognizerWrapper(nativeRecognizerWrapper);
        int iA = n5Var.a(recognitionProcessCallback);
        recognitionProcessCallback.setNativeRecognizerWrapper(null);
        nativeRecognizerWrapper.llIIlIlIIl.set(m5.DONE);
        if (k0Var != null) {
            zf0.b bVarFromNativeRecognitionState = zf0.b.fromNativeRecognitionState(iA);
            if (nativeRecognizerWrapper.IlIllIlIIl) {
                k0Var.d(bVarFromNativeRecognitionState);
                return;
            } else {
                k0Var.b(bVarFromNativeRecognitionState);
                return;
            }
        }
        nativeRecognizerWrapper.IllIIIllII();
    }

    public final void llIIlIlIIl(i6 i6Var, RecognizerBundle recognizerBundle, RecognitionProcessCallback recognitionProcessCallback, k0 k0Var, p0 p0Var, boolean z) {
        x4 x4Var = this.IllIIIIllI;
        if (x4Var != null) {
            x4Var.b(new k6(this, z, recognizerBundle, p0Var, i6Var, recognitionProcessCallback, k0Var));
        } else {
            b.n(this, "Processing thread is null! Unable to perform recognition!", new Object[0]);
        }
    }

    public final void llIIlIlIIl() {
        int i = this.IlIllIlllI - 1;
        this.IlIllIlllI = i;
        if (i > 0) {
            b.g(this, "Still having {} instances running, will not terminate native recognizer", Integer.valueOf(i));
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
            b.k(this, "Dispatching termination task. State was: {}", this.llIIlIlIIl);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.IllIIIIllI.b(new w(this, countDownLatch));
            b.g(this, "Waiting for native library to terminate...", new Object[0]);
            try {
                countDownLatch.await();
                b.g(this, "Native library has terminated.", new Object[0]);
                return;
            } catch (InterruptedException e) {
                b.m(this, e, "Interrupted while waiting for native library to terminate.", new Object[0]);
                return;
            }
        }
        b.l(this, "Library is already terminated or is terminating. State: {}", this.llIIlIlIIl);
    }

    public final SignedPayload llIIlIlIIl(t3 t3Var) {
        return buildPingData(this.lllIlIlIIl, t3Var.b, q.b(t3Var.a));
    }
}
