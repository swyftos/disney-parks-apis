package com.microblink.blinkcard.view.viewfinder.quadview;

import android.content.Context;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.hardware.orientation.OrientationChangeListener;
import com.microblink.blinkcard.secured.IIIIIIllIl;
import com.microblink.blinkcard.secured.IIlIIlIIII;
import com.microblink.blinkcard.secured.IIlIIllIII;
import com.microblink.blinkcard.secured.IlIllIIlIl;
import com.microblink.blinkcard.secured.IlllllIIll;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIlIIl extends QuadViewManager implements OrientationChangeListener {
    public final Context IllIIIIllI;
    public final double[] llIIIlllll;
    public double IlIllIlIIl = 1.0d;
    public final double[] IllIIIllII = {0.4d, 0.4d};

    public llIIlIlIIl(RecognizerRunnerView recognizerRunnerView) {
        double[] dArr = {0.1d, 0.1d};
        this.llIIIlllll = dArr;
        Context context = recognizerRunnerView.getContext();
        this.IllIIIIllI = context;
        int hostScreenOrientation = recognizerRunnerView.getHostScreenOrientation();
        IIlIIllIII iIlIIllIII = new IIlIIllIII(context, new IIIIIIllIl(new IlIllIIlIl(hostScreenOrientation != 0 ? hostScreenOrientation != 1 ? hostScreenOrientation != 8 ? hostScreenOrientation != 9 ? Orientation.ORIENTATION_UNKNOWN : Orientation.ORIENTATION_PORTRAIT_UPSIDE : Orientation.ORIENTATION_LANDSCAPE_LEFT : Orientation.ORIENTATION_PORTRAIT : Orientation.ORIENTATION_LANDSCAPE_RIGHT), context), dArr[0], dArr[1], hostScreenOrientation);
        this.llIIlIlIIl = iIlIIllIII;
        iIlIIllIII.setMovable(true);
        this.llIIlIlIIl.setOnSizeChangedListener(new IIlIIlIIII(this));
        recognizerRunnerView.addOrientationChangeListener(this);
    }

    public final void llIIlIlIIl() {
        Orientation orientation = ((IIIIIIllIl) this.llIIlIlIIl.getQuadDrawer()).llIIlIlIIl.llIIlIlIIl;
        if (IlllllIIll.llIIlIlIIl(this.IllIIIIllI)) {
            if (orientation.isVertical()) {
                IIlIIllIII iIlIIllIII = this.llIIlIlIIl;
                double[] dArr = this.llIIIlllll;
                iIlIIllIII.llIIlIlIIl(dArr[0], dArr[1]);
                return;
            } else {
                IIlIIllIII iIlIIllIII2 = this.llIIlIlIIl;
                double[] dArr2 = this.IllIIIllII;
                iIlIIllIII2.llIIlIlIIl(dArr2[0], dArr2[1]);
                return;
            }
        }
        if (orientation.isVertical()) {
            IIlIIllIII iIlIIllIII3 = this.llIIlIlIIl;
            double[] dArr3 = this.llIIIlllll;
            iIlIIllIII3.llIIlIlIIl(dArr3[1], dArr3[0]);
        } else {
            IIlIIllIII iIlIIllIII4 = this.llIIlIlIIl;
            double[] dArr4 = this.IllIIIllII;
            iIlIIllIII4.llIIlIlIIl(dArr4[1], dArr4[0]);
        }
    }

    @Override // com.microblink.blinkcard.hardware.orientation.OrientationChangeListener
    public final void onOrientationChange(Orientation orientation) {
        IlIllIIlIl ilIllIIlIl = ((IIIIIIllIl) this.llIIlIlIIl.getQuadDrawer()).llIIlIlIIl;
        if (orientation != null && orientation != Orientation.ORIENTATION_UNKNOWN) {
            ilIllIIlIl.llIIlIlIIl = orientation;
        }
        llIIlIlIIl();
    }

    @Override // com.microblink.blinkcard.view.viewfinder.quadview.QuadViewManager
    public final void setInitialHostActivityOrientation(int i) {
        Orientation orientation;
        super.setInitialHostActivityOrientation(i);
        if (i == 0) {
            orientation = Orientation.ORIENTATION_LANDSCAPE_RIGHT;
        } else if (i == 1) {
            orientation = Orientation.ORIENTATION_PORTRAIT;
        } else if (i != 8) {
            orientation = i != 9 ? Orientation.ORIENTATION_UNKNOWN : Orientation.ORIENTATION_PORTRAIT_UPSIDE;
        } else {
            orientation = Orientation.ORIENTATION_LANDSCAPE_LEFT;
        }
        IlIllIIlIl ilIllIIlIl = ((IIIIIIllIl) this.llIIlIlIIl.getQuadDrawer()).llIIlIlIIl;
        if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
            return;
        }
        ilIllIIlIl.llIIlIlIIl = orientation;
    }
}
