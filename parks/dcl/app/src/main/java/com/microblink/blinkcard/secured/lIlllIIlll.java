package com.microblink.blinkcard.secured;

import android.content.Context;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.licence.LicenceManager;
import com.microblink.blinkcard.recognition.NativeRecognizerWrapper;
import com.microblink.blinkcard.recognition.RecognizerError;
import com.microblink.blinkcard.settings.NativeLibraryInfo;
import com.microblink.blinkcard.util.FileLog;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lIlllIIlll implements Runnable {
    public final /* synthetic */ IIllIlIIII IlIllIlIIl;
    public final /* synthetic */ RecognizerBundle IllIIIllII;
    public final /* synthetic */ NativeRecognizerWrapper llIIIlllll;
    public final /* synthetic */ Context llIIlIlIIl;

    public lIlllIIlll(NativeRecognizerWrapper nativeRecognizerWrapper, Context context, IIllIlIIII iIllIlIIII, RecognizerBundle recognizerBundle) {
        this.llIIIlllll = nativeRecognizerWrapper;
        this.llIIlIlIIl = context;
        this.IlIllIlIIl = iIllIlIIII;
        this.IllIIIllII = recognizerBundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeRecognizerWrapper nativeRecognizerWrapper;
        try {
            (LicenceManager.llIIlIlIIl() ? lIIlIIIlII.llIIlIlIIl : lIlIIIIIll.llIIlIlIIl).llIIlIlIIl(this.llIIlIlIIl);
            NativeRecognizerWrapper nativeRecognizerWrapper2 = this.llIIIlllll;
            Log.d(nativeRecognizerWrapper2, "Initializing library from state: {}", ((lllIlIIIII) nativeRecognizerWrapper2.llIIlIlIIl.get()).name());
            if (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.llIIIlllll.llIIlIlIIl, lllIlIIIII.PRE_INIT, lllIlIIIII.INITIALIZING)) {
                NativeRecognizerWrapper nativeRecognizerWrapper3 = this.llIIIlllll;
                Log.w(nativeRecognizerWrapper3, "Library is already initialized (state: {})", ((lllIlIIIII) nativeRecognizerWrapper3.llIIlIlIIl.get()).name());
                return;
            }
            Log.v(this.llIIIlllll, "Calling native init...", new Object[0]);
            Log.i(this, "Native context ptr: {}", Long.valueOf(this.llIIIlllll.lllIlIlIIl));
            this.llIIIlllll.llIIIlllll = new NativeLibraryInfo(NativeRecognizerWrapper.initNativeRecognizers(this.llIIIlllll.lllIlIlIIl, NativeRecognizerWrapper.llIIlIlIIl(this.IllIIIllII.getRecognizers()), this.IllIIIllII.shouldAllowMultipleScanResultsOnSingleImage(), FileLog.getLogFolder(this.llIIlIlIIl), "microblink/blinkcard"));
            NativeRecognizerWrapper nativeRecognizerWrapper4 = this.llIIIlllll;
            nativeRecognizerWrapper4.llIIlIIlll = this.IllIIIllII;
            if (nativeRecognizerWrapper4.llIIIlllll.IlIllIlIIl()) {
                Log.d(this.llIIIlllll, "Native library has initialized.", new Object[0]);
                this.llIIIlllll.IllIIIllII();
                return;
            }
            Log.e(this.llIIIlllll, "Failed to initialize native library!", new Object[0]);
            NativeRecognizerWrapper nativeRecognizerWrapper5 = this.llIIIlllll;
            Log.e(nativeRecognizerWrapper5, "Reason: {}", nativeRecognizerWrapper5.llIIIlllll.llIIlIlIIl());
            synchronized (this.llIIIlllll) {
                nativeRecognizerWrapper = this.llIIIlllll;
                nativeRecognizerWrapper.IlIllIlllI = 0;
            }
            nativeRecognizerWrapper.IlIllIlIIl();
            this.IlIllIlIIl.onRecognizerError(new RecognizerError(this.llIIIlllll.llIIIlllll.llIIlIlIIl()));
        } catch (Exception e) {
            this.IlIllIlIIl.onRecognizerError(e);
        }
    }
}
