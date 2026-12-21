package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.image.highres.HighResImageWrapper;
import com.microblink.blinkcard.secured.lIllIIlIIl;
import com.microblink.blinkcard.secured.lIlllIlIlI;
import com.microblink.blinkcard.secured.llIIllllIl;
import com.microblink.blinkcard.secured.lllIlIIIII;
import com.microblink.blinkcard.secured.llllllIllI;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIIlll extends BaseCameraView.BaseCameraListener {
    public long IlIllIlIIl;
    public final /* synthetic */ RecognizerRunnerView IllIIIllII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llIIlIIlll(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.IllIIIllII = recognizerRunnerView;
        this.IlIllIlIIl = -1L;
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView.BaseCameraListener, com.microblink.blinkcard.secured.IlllllIIIl
    public final boolean canReceiveFrame() {
        RecognizerRunnerView recognizerRunnerView = this.IllIIIllII;
        Log.v(recognizerRunnerView, "Recognition paused: {}, Analyzing frame: {}, Camera view state: {}", Boolean.valueOf(recognizerRunnerView.IlllIlllll.get()), Boolean.valueOf(this.IllIIIllII.llIllllIIl.get()), ((BaseCameraView) this.IllIIIllII).llIIIlllll);
        return (this.IllIIIllII.IlllIlllll.get() || this.IllIIIllII.llIllllIIl.get() || ((BaseCameraView) this.IllIIIllII).llIIIlllll != BaseCameraView.CameraViewState.RESUMED) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x021f  */
    @Override // com.microblink.blinkcard.view.BaseCameraView.BaseCameraListener, com.microblink.blinkcard.secured.IlllllIIIl
    public final void onCameraFrame(llllllIllI llllllilli) {
        llllllIllI llllllilli2;
        if (this.IlIllIlIIl == -1) {
            this.IlIllIlIIl = System.currentTimeMillis();
        }
        if (llllllilli instanceof lIllIIlIIl) {
            lIllIIlIIl lilliiliil = (lIllIIlIIl) llllllilli;
            lIlllIlIlI lilllilili = new lIlllIlIlI(lilliiliil);
            RecognizerRunnerView recognizerRunnerView = this.IllIIIllII;
            lilllilili.llIIlIlIIl(RecognizerRunnerView.llIIlIlIIl(recognizerRunnerView, recognizerRunnerView.getVisiblePart()));
            lilllilili.IlIllIlIIl.lIlIIIIlIl = this.IllIIIllII.getOrientationForRecognition();
            if (lilllilili.IlIllIlIIl.llIIlIlIIl(this.IllIIIllII.IIlIIlIllI.llIIlIlIIl) && this.IllIIIllII.isCameraActive() && !RecognizerRunnerView.llIllIIlll(this.IllIIIllII) && this.IllIIIllII.lllIIIllII != null && ((lllIlIIIII) this.IllIIIllII.lllIIIllII.llIIlIlIIl.get()) == lllIlIIIII.READY) {
                this.IllIIIllII.lllIIIllII.llIIlIlIIl(lilllilili, this.IllIIIllII.IlllllIIIl, this.IllIIIllII.IlIIlllIll, this.IllIIIllII.IIllIllIII, this.IllIIIllII.IIllIllIII, false);
                return;
            } else {
                lilllilili.IlIllIlIIl.IlIllIlIIl();
                lilliiliil.IlIllIlIIl();
                return;
            }
        }
        if (llIIllllIl.IllIIIllII == 1) {
            if (!this.IllIIIllII.isCameraActive() || RecognizerRunnerView.llIllIIlll(this.IllIIIllII) || this.IllIIIllII.lllIIIllII == null || ((lllIlIIIII) this.IllIIIllII.lllIIIllII.llIIlIlIIl.get()) != lllIlIIIII.READY) {
                llllllilli.IlIllIlIIl();
                return;
            }
            RecognizerRunnerView recognizerRunnerView2 = this.IllIIIllII;
            llllllilli.llIIlIlIIl(RecognizerRunnerView.llIIlIlIIl(recognizerRunnerView2, recognizerRunnerView2.getVisiblePart()));
            llllllilli.llIIlIlIIl(this.IllIIIllII.getOrientationForRecognition());
            if (!llllllilli.llIIlIlIIl(this.IllIIIllII.IIlIIlIllI.llIIlIlIIl)) {
                llllllilli.IlIllIlIIl();
                return;
            } else {
                Log.v(this.IllIIIllII, "Sending frame id {} to recognition", Long.valueOf(llllllilli.IllIIIIllI()));
                this.IllIIIllII.lllIIIllII.llIIlIlIIl(llllllilli, this.IllIIIllII.IlllllIIIl, this.IllIIIllII.IlIIlllIll, this.IllIIIllII.IIllIllIII, this.IllIIIllII.IIllIllIII, false);
                return;
            }
        }
        if (!this.IllIIIllII.llIllllIIl.compareAndSet(false, true)) {
            Log.i(this, "Frame analysis already in progress. Will skip it", new Object[0]);
            llllllilli.IlIllIlIIl();
            return;
        }
        RecognizerRunnerView recognizerRunnerView3 = this.IllIIIllII;
        llllllilli.llIIlIlIIl(RecognizerRunnerView.llIIlIlIIl(recognizerRunnerView3, recognizerRunnerView3.getVisiblePart()));
        llllllilli.llIIlIlIIl(this.IllIIIllII.getOrientationForRecognition());
        if (!llllllilli.llIIlIlIIl(this.IllIIIllII.IIlIIlIllI.llIIlIlIIl)) {
            llllllilli.IlIllIlIIl();
            this.IllIIIllII.llIllllIIl.set(false);
            return;
        }
        Log.v(this.IllIIIllII, "Calculating quality of frame id {}", Long.valueOf(llllllilli.IllIIIIllI()));
        double dLlIIIlllll = llllllilli.llIIIlllll();
        Log.v(this.IllIIIllII, "Finished quality calculation of frame id {}, quality is {}", Long.valueOf(llllllilli.IllIIIIllI()), Double.valueOf(dLlIIIlllll));
        if (dLlIIIlllll < 0.0d) {
            llllllilli = (llllllIllI) this.IllIIIllII.lIlIllIIll.getAndSet(llllllilli);
        } else {
            if (dLlIIIlllll > 15.0d) {
                this.IlIllIlIIl = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.IlIllIlIIl > 1500) {
                Log.w(this.IllIIIllII, "No good quality frame for more than 1.5 sec. Requesting autofocus", new Object[0]);
                this.IllIIIllII.focusCamera();
                this.IlIllIlIIl = System.currentTimeMillis();
            }
            llllllIllI llllllilli3 = (llllllIllI) this.IllIIIllII.lIlIllIIll.get();
            if (llllllilli3 == null) {
                if (this.IllIIIllII.lIlIllIIll.compareAndSet(null, llllllilli)) {
                    llllllilli = null;
                }
            } else if (dLlIIIlllll >= llllllilli3.llIIIlllll()) {
                if (this.IllIIIllII.lIlIllIIll.compareAndSet(llllllilli3, llllllilli)) {
                    llllllilli = llllllilli3;
                } else if (this.IllIIIllII.lIlIllIIll.compareAndSet(null, llllllilli)) {
                    llllllilli = null;
                }
            }
        }
        if (llllllilli != null) {
            llllllilli.IlIllIlIIl();
        }
        if (this.IllIIIllII.lllIIIllII != null) {
            RecognizerRunnerView recognizerRunnerView4 = this.IllIIIllII;
            Log.v(recognizerRunnerView4, "RecognizerRunner state is {}", (lllIlIIIII) recognizerRunnerView4.lllIIIllII.llIIlIlIIl.get());
        } else {
            Log.v(this.IllIIIllII, "RecognizerRunner is null", new Object[0]);
        }
        if (RecognizerRunnerView.llIllIIlll(this.IllIIIllII)) {
            Log.d(this.IllIIIllII, "Recognition is paused. Invalidating best frame", new Object[0]);
            llllllIllI llllllilli4 = (llllllIllI) this.IllIIIllII.lIlIllIIll.getAndSet(null);
            if (llllllilli4 != null) {
                llllllilli4.IlIllIlIIl();
            }
        } else if (this.IllIIIllII.isCameraActive() && this.IllIIIllII.lllIIIllII != null && ((lllIlIIIII) this.IllIIIllII.lllIIIllII.llIIlIlIIl.get()) == lllIlIIIII.READY && (llllllilli2 = (llllllIllI) this.IllIIIllII.lIlIllIIll.getAndSet(null)) != null) {
            Log.v(this.IllIIIllII, "Sending frame id {} to recognition", Long.valueOf(llllllilli2.IllIIIIllI()));
            this.IllIIIllII.lllIIIllII.llIIlIlIIl(llllllilli2, this.IllIIIllII.IlllllIIIl, this.IllIIIllII.IlIIlllIll, this.IllIIIllII.IIllIllIII, this.IllIIIllII.IIllIllIII, false);
        }
        this.IllIIIllII.llIllllIIl.set(false);
    }

    @Override // com.microblink.blinkcard.view.BaseCameraView.BaseCameraListener, com.microblink.blinkcard.secured.IlllllIIIl
    public final void onHighResFrame(llllllIllI llllllilli) {
        if (this.IllIIIllII.IIIlIIlIll != null) {
            this.IllIIIllII.IIIlIIlIll.onHighResImageAvailable(HighResImageWrapper.Factory.createFromFrame(llllllilli, this.IllIIIllII.getOrientationForRecognition()));
        }
    }
}
