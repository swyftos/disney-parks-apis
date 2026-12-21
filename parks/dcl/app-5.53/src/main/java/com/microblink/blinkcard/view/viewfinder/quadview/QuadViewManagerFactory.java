package com.microblink.blinkcard.view.viewfinder.quadview;

import android.content.Context;
import android.graphics.Color;
import androidx.core.content.ContextCompat;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.secured.IIIlllIIlI;
import com.microblink.blinkcard.secured.IIIlllllll;
import com.microblink.blinkcard.secured.IIlIIllIII;
import com.microblink.blinkcard.secured.IlIlIlllIl;
import com.microblink.blinkcard.secured.IllllIIIIl;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class QuadViewManagerFactory {
    public static QuadViewManager createDocumentDetectionQuadViewManager(RecognizerRunnerView recognizerRunnerView, int i) {
        IIlIIllIII iIlIIllIII = new IIlIIllIII(recognizerRunnerView.getContext(), new IllllIIIIl(), 0.5d, 0.5d, recognizerRunnerView.getHostScreenOrientation());
        iIlIIllIII.setMovable(true);
        iIlIIllIII.setAnimationDuration(200L);
        iIlIIllIII.setDefaultQuadColor(Color.argb(0, Color.red(i), Color.green(i), Color.blue(i)));
        iIlIIllIII.setDetectedQuadColor(i);
        iIlIIllIII.lIIIIIlIlI = true;
        recognizerRunnerView.addChildView(iIlIIllIII, false, 0);
        return new QuadViewManager(iIlIIllIII);
    }

    public static QuadViewManager createQuadViewFromPreset(RecognizerRunnerView recognizerRunnerView, QuadViewPreset quadViewPreset) {
        Context context = recognizerRunnerView.getContext();
        switch (IIIlllIIlI.llIIlIlIIl[quadViewPreset.ordinal()]) {
            case 1:
                IIIlllllll iIIlllllll = new IIIlllllll(context);
                iIIlllllll.llIIlIlIIl = 0.05f;
                iIIlllllll.IlIllIlIIl = 54;
                IIlIIllIII iIlIIllIII = new IIlIIllIII(context, iIIlllllll, 0.25d, 0.25d, recognizerRunnerView.getHostScreenOrientation());
                iIlIIllIII.setMovable(true);
                iIlIIllIII.setAnimationDuration(200L);
                recognizerRunnerView.addChildView(iIlIIllIII, false, 0);
                return new QuadViewManager(iIlIIllIII);
            case 2:
                IIIlllllll iIIlllllll2 = new IIIlllllll(context);
                iIIlllllll2.llIIlIlIIl = 0.05f;
                iIIlllllll2.IlIllIlIIl = 54;
                IIlIIllIII iIlIIllIII2 = new IIlIIllIII(context, iIIlllllll2, 0.25d, 0.25d, recognizerRunnerView.getHostScreenOrientation());
                iIlIIllIII2.setAnimationDuration(150L);
                recognizerRunnerView.addChildView(iIlIIllIII2, false, 0);
                return new QuadViewManager(iIlIIllIII2);
            case 3:
                IIlIIllIII iIlIIllIII3 = new IIlIIllIII(context, new IlIlIlllIl(), 0.2d, 0.0d, recognizerRunnerView.getHostScreenOrientation());
                iIlIIllIII3.setMovable(true);
                iIlIIllIII3.setAnimationDuration(200L);
                recognizerRunnerView.addChildView(iIlIIllIII3, false, 0);
                return new QuadViewManager(iIlIIllIII3);
            case 4:
                IIlIIllIII iIlIIllIII4 = new IIlIIllIII(context, new IlIlIlllIl(), 0.4d, 0.0d, recognizerRunnerView.getHostScreenOrientation());
                iIlIIllIII4.setMovable(true);
                iIlIIllIII4.setAnimationDuration(200L);
                recognizerRunnerView.addChildView(iIlIIllIII4, false, 0);
                return new QuadViewManager(iIlIIllIII4);
            case 5:
                llIIlIlIIl lliililiil = new llIIlIlIIl(recognizerRunnerView);
                lliililiil.llIIlIlIIl.setMovable(false);
                lliililiil.llIIlIlIIl.setAnimationDuration(0L);
                recognizerRunnerView.addChildView(lliililiil.llIIlIlIIl, false, 0);
                return lliililiil;
            case 6:
                return createDocumentDetectionQuadViewManager(recognizerRunnerView, ContextCompat.getColor(context, R.color.mb_blue));
            default:
                return new QuadViewManager();
        }
    }
}
