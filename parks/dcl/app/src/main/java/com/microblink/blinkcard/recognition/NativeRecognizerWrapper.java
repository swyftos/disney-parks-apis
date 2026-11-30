package com.microblink.blinkcard.recognition;

import android.content.Context;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.entities.recognizers.SignedPayload;
import com.microblink.blinkcard.hardware.MicroblinkDeviceManager;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import com.microblink.blinkcard.secured.IIIlIllllI;
import com.microblink.blinkcard.secured.IIIllllllI;
import com.microblink.blinkcard.secured.IIlIlIlIlI;
import com.microblink.blinkcard.secured.IIlIlIllll;
import com.microblink.blinkcard.secured.IIllIlIIII;
import com.microblink.blinkcard.secured.IlIlIIlllI;
import com.microblink.blinkcard.secured.lIlIIllIll;
import com.microblink.blinkcard.secured.lIllIIlIII;
import com.microblink.blinkcard.secured.lIlllIIlll;
import com.microblink.blinkcard.secured.llIlIlllll;
import com.microblink.blinkcard.secured.llIllIlIII;
import com.microblink.blinkcard.secured.lllIlIIIII;
import com.microblink.blinkcard.secured.lllIlIIlIl;
import com.microblink.blinkcard.secured.llllllIllI;
import com.microblink.blinkcard.secured.lllllllIIl;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.recognition.lIlIIIIlIl;
import java.util.Timer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public enum NativeRecognizerWrapper {
    INSTANCE;

    public final llIlIlllll IllIIIIllI;
    public volatile NativeLibraryInfo llIIIlllll;
    public final AtomicReference llIIlIlIIl = new AtomicReference(lllIlIIIII.UNINITIALIZED);
    public volatile boolean IlIllIlIIl = false;
    public Timer IllIIIllII = null;
    public lIlIIIIlIl lIlIIIIlIl = null;
    public RecognizerBundle llIIlIIlll = null;
    public final AtomicBoolean IIlIIIllIl = new AtomicBoolean(false);
    public final IlIlIIlllI lIIIIIllll = new IlIlIIlllI(this);
    public final llIllIlIII lllIIIlIlI = new llIllIlIII(this);
    public int IlIllIlllI = 0;
    public long lllIlIlIIl = 0;

    static {
        lIlIIllIll.IlIllIlIIl();
    }

    NativeRecognizerWrapper() {
        this.IllIIIIllI = null;
        llIlIlllll llililllll = new llIlIlllll("Recognition");
        this.IllIIIIllI = llililllll;
        llililllll.start();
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
        Log.v(this, "Terminating native library, state was: {}", ((lllIlIIIII) this.llIIlIlIIl.get()).name());
        this.llIIlIIlll = null;
        Object obj = this.llIIlIlIIl.get();
        lllIlIIIII llliliiiii = lllIlIIIII.UNINITIALIZED;
        if (obj != llliliiiii) {
            Log.v(this, "Calling native terminate...", new Object[0]);
            terminateNativeRecognizers(this.lllIlIlIIl);
            this.lllIlIlIIl = 0L;
            this.llIIlIlIIl.set(llliliiiii);
        }
    }

    public final void IllIIIllII() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        lIlIIIIlIl liliiiilil = this.lIlIIIIlIl;
        if (liliiiilil != null) {
            llllllIllI llllllilliIllIIIIllI = liliiiilil.IllIIIIllI();
            if (llllllilliIllIIIIllI != null) {
                Log.d(this, "Obtained already best frame ID {} from provider. Starting recognition...", Long.valueOf(llllllilliIllIIIIllI.IllIIIIllI()));
                this.llIIlIlIIl.set(lllIlIIIII.DISPATCH_READY);
                llIIlIlIIl(llllllilliIllIIIIllI, this.lIlIIIIlIl.llIIIlllll(), this.lIlIIIIlIl.IllIIIllII(), this.lIlIIIIlIl.IlIllIlIIl(), this.lIlIIIIlIl.llIIlIlIIl(), false);
                return;
            }
            nativeRecognizerWrapper = this;
            Log.d(nativeRecognizerWrapper, "Provider still does not have best frame available. Will wait for it to dispatch a frame", new Object[0]);
        } else {
            nativeRecognizerWrapper = this;
        }
        Log.d(nativeRecognizerWrapper, "Transitioned to state READY", new Object[0]);
        nativeRecognizerWrapper.llIIlIlIIl.set(lllIlIIIII.READY);
    }

    public static long[] llIIlIlIIl(Recognizer[] recognizerArr) {
        long[] jArr = new long[recognizerArr.length];
        for (int i = 0; i < recognizerArr.length; i++) {
            Recognizer recognizer = recognizerArr[i];
            if (recognizer != null) {
                jArr[i] = recognizer.getNativeContext();
            } else {
                jArr[i] = 0;
            }
        }
        return jArr;
    }

    public final void llIIlIlIIl(Context context, RecognizerBundle recognizerBundle, IIllIlIIII iIllIlIIII) {
        int i = this.IlIllIlllI + 1;
        this.IlIllIlllI = i;
        Log.d(this, "Active instances: {}", Integer.valueOf(i));
        if (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.llIIlIlIIl, lllIlIIIII.UNINITIALIZED, lllIlIIIII.PRE_INIT)) {
            Log.w(this, "Will not initialize native recognizer because it is already initialized, state is {}", this.llIIlIlIIl);
            llIlIlllll llililllll = this.IllIIIIllI;
            if (llililllll != null) {
                llililllll.llIIlIlIIl(new IIlIlIllll(this, recognizerBundle, iIllIlIIII));
                return;
            }
            throw new IllegalStateException("Cannot reconfigure recognizers when they are not active. Please initialize first!");
        }
        lIlIIllIll.llIIlIlIIl();
        if (this.lllIlIlIIl == 0) {
            this.lllIlIlIIl = nativeConstruct();
        }
        if (MicroblinkDeviceManager.llIIlIlIIl(context) != null) {
            this.IIlIIIllIl.set(false);
            Log.d(this, "Posting init task to RecognitionQueue...", new Object[0]);
            this.IllIIIIllI.llIIlIlIIl(new lIlllIIlll(this, context, iIllIlIIII, recognizerBundle));
            return;
        }
        throw new NullPointerException("Device manager was not initialised!");
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, RecognizerBundle recognizerBundle, IIllIlIIII iIllIlIIII) {
        lllIlIIIII llliliiiii = (lllIlIIIII) nativeRecognizerWrapper.llIIlIlIIl.get();
        if (llliliiiii == lllIlIIIII.UNINITIALIZED || llliliiiii == lllIlIIIII.PRE_INIT || llliliiiii == lllIlIIIII.INITIALIZING) {
            return;
        }
        String strUpdateRecognizers = updateRecognizers(nativeRecognizerWrapper.lllIlIlIIl, llIIlIlIIl(recognizerBundle.getRecognizers()), recognizerBundle.shouldAllowMultipleScanResultsOnSingleImage());
        nativeRecognizerWrapper.llIIlIIlll = recognizerBundle;
        if (strUpdateRecognizers != null) {
            Log.e(nativeRecognizerWrapper, "Failed to reconfigure native recognizers!", new Object[0]);
            Log.e(nativeRecognizerWrapper, "Reason: {}", strUpdateRecognizers);
            nativeRecognizerWrapper.IlIllIlIIl();
            iIllIlIIII.onRecognizerError(new RecognizerError(strUpdateRecognizers));
        }
    }

    public static void llIIlIlIIl(NativeRecognizerWrapper nativeRecognizerWrapper, lllIlIIlIl llliliilil, RecognitionProcessCallback recognitionProcessCallback, IIlIlIlIlI iIlIlIlIlI) {
        if (nativeRecognizerWrapper.lllIlIlIIl == 0) {
            Log.w(nativeRecognizerWrapper, "Reconfiguration or initialisation has failed. Cannot recognise input data!", new Object[0]);
            return;
        }
        nativeRecognizerWrapper.llIIlIlIIl.set(lllIlIIIII.WORKING);
        recognitionProcessCallback.setNativeRecognizerWrapper(nativeRecognizerWrapper);
        int iLlIIlIlIIl = llliliilil.llIIlIlIIl(recognitionProcessCallback);
        recognitionProcessCallback.setNativeRecognizerWrapper(null);
        nativeRecognizerWrapper.llIIlIlIIl.set(lllIlIIIII.DONE);
        if (iIlIlIlIlI != null) {
            RecognitionSuccessType recognitionSuccessTypeFromNativeRecognitionState = RecognitionSuccessType.fromNativeRecognitionState(iLlIIlIlIIl);
            if (nativeRecognizerWrapper.IlIllIlIIl) {
                iIlIlIlIlI.onRecognitionDoneWithTimeout(recognitionSuccessTypeFromNativeRecognitionState);
                return;
            } else {
                iIlIlIlIlI.onRecognitionDone(recognitionSuccessTypeFromNativeRecognitionState);
                return;
            }
        }
        nativeRecognizerWrapper.IllIIIllII();
    }

    public final void llIIlIlIIl(llllllIllI llllllilli, RecognizerBundle recognizerBundle, RecognitionProcessCallback recognitionProcessCallback, IIlIlIlIlI iIlIlIlIlI, IIllIlIIII iIllIlIIII, boolean z) {
        llIlIlllll llililllll = this.IllIIIIllI;
        if (llililllll != null) {
            llililllll.llIIlIlIIl(new lllllllIIl(this, z, recognizerBundle, iIllIlIIII, llllllilli, recognitionProcessCallback, iIlIlIlIlI));
        } else {
            Log.wtf(this, "Processing thread is null! Unable to perform recognition!", new Object[0]);
        }
    }

    public final void llIIlIlIIl() {
        int i = this.IlIllIlllI - 1;
        this.IlIllIlllI = i;
        if (i > 0) {
            Log.i(this, "Still having {} instances running, will not terminate native recognizer", Integer.valueOf(i));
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
            Log.v(this, "Dispatching termination task. State was: {}", this.llIIlIlIIl);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.IllIIIIllI.llIIlIlIIl(new IIIllllllI(this, countDownLatch));
            Log.i(this, "Waiting for native library to terminate...", new Object[0]);
            try {
                countDownLatch.await();
                Log.i(this, "Native library has terminated.", new Object[0]);
                return;
            } catch (InterruptedException e) {
                Log.w(this, e, "Interrupted while waiting for native library to terminate.", new Object[0]);
                return;
            }
        }
        Log.w(this, "Library is already terminated or is terminating. State: {}", this.llIIlIlIIl);
    }

    public final SignedPayload llIIlIlIIl(lIllIIlIII lilliiliii) {
        return buildPingData(this.lllIlIlIIl, lilliiliii.IlIllIlIIl, IIIlIllllI.llIIlIlIIl(lilliiliii.llIIlIlIIl));
    }
}
