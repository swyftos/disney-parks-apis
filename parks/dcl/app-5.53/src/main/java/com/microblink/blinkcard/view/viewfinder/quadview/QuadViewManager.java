package com.microblink.blinkcard.view.viewfinder.quadview;

import android.content.res.Configuration;
import com.microblink.blinkcard.geometry.Point;
import com.microblink.blinkcard.geometry.Quadrilateral;
import com.microblink.blinkcard.metadata.detection.quad.DisplayableQuadDetection;
import com.microblink.blinkcard.secured.IIlIIllIII;
import com.microblink.blinkcard.util.Log;
import com.microblink.blinkcard.view.recognition.DetectionStatus;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class QuadViewManager {
    protected IIlIIllIII llIIlIlIIl;

    QuadViewManager(IIlIIllIII iIlIIllIII) {
        this.llIIlIlIIl = iIlIIllIII;
    }

    public void animateQuadToDefaultPosition() {
        Quadrilateral quadrilateral;
        IIlIIllIII iIlIIllIII = this.llIIlIlIIl;
        DetectionStatus detectionStatus = DetectionStatus.FAILED;
        if (!iIlIIllIII.lIlllIlIlI || (quadrilateral = iIlIIllIII.IlIllIlllI) == null) {
            return;
        }
        quadrilateral.setMargins(iIlIIllIII.IllIIIIllI, iIlIIllIII.IIlIIIllIl, iIlIIllIII.lIlIIIIlIl, iIlIIllIII.llIIlIIlll, iIlIIllIII.IlIIlllIIl);
        iIlIIllIII.IlIllIlllI.setIsDefaultQuad(true);
        if (iIlIIllIII.llIllIIlll) {
            iIlIIllIII.IlIllIlllI.mirror(iIlIIllIII.IllIIIllII, iIlIIllIII.llIIIlllll, iIlIIllIII.IlIIlllIIl);
        }
        iIlIIllIII.llIIlIlIIl(detectionStatus);
    }

    public void animateQuadToDetectionPosition(DisplayableQuadDetection displayableQuadDetection) {
        Quadrilateral quadrilateral;
        if (displayableQuadDetection.getDisplayLocation().isEmpty()) {
            IIlIIllIII iIlIIllIII = this.llIIlIlIIl;
            DetectionStatus detectionStatus = displayableQuadDetection.getDetectionStatus();
            if (!iIlIIllIII.lIlllIlIlI || (quadrilateral = iIlIIllIII.IlIllIlllI) == null) {
                return;
            }
            quadrilateral.setMargins(iIlIIllIII.IllIIIIllI, iIlIIllIII.IIlIIIllIl, iIlIIllIII.lIlIIIIlIl, iIlIIllIII.llIIlIIlll, iIlIIllIII.IlIIlllIIl);
            iIlIIllIII.IlIllIlllI.setIsDefaultQuad(true);
            if (iIlIIllIII.llIllIIlll) {
                iIlIIllIII.IlIllIlllI.mirror(iIlIIllIII.IllIIIllII, iIlIIllIII.llIIIlllll, iIlIIllIII.IlIIlllIIl);
            }
            iIlIIllIII.llIIlIlIIl(detectionStatus);
            return;
        }
        IIlIIllIII iIlIIllIII2 = this.llIIlIlIIl;
        Quadrilateral transformedDisplayLocation = displayableQuadDetection.getTransformedDisplayLocation();
        DetectionStatus detectionStatus2 = displayableQuadDetection.getDetectionStatus();
        if (iIlIIllIII2.lIlllIlIlI) {
            Quadrilateral sortedQuad = transformedDisplayLocation.getSortedQuad();
            Log.i(QuadViewManager.class, "Building quad from unit quad {} and view size ({}x{}) in host activity orientation {}.", sortedQuad, Integer.valueOf(iIlIIllIII2.IllIIIllII), Integer.valueOf(iIlIIllIII2.llIIIlllll), Integer.valueOf(iIlIIllIII2.IlIIlllIIl));
            Point upperLeft = sortedQuad.getUpperLeft();
            Point upperRight = sortedQuad.getUpperRight();
            Point lowerLeft = sortedQuad.getLowerLeft();
            Point lowerRight = sortedQuad.getLowerRight();
            int i = iIlIIllIII2.IlIIlllIIl;
            if (i == 9 || i == 8) {
                upperLeft = upperLeft.mirrorXY(1.0f, 1.0f);
                upperRight = upperRight.mirrorXY(1.0f, 1.0f);
                lowerLeft = lowerLeft.mirrorXY(1.0f, 1.0f);
                lowerRight = lowerRight.mirrorXY(1.0f, 1.0f);
            }
            int i2 = iIlIIllIII2.IlIIlllIIl;
            iIlIIllIII2.IlIllIlllI = (i2 == 1 || i2 == 9) ? new Quadrilateral(new Point((1.0f - upperLeft.getY()) * iIlIIllIII2.IllIIIllII, upperLeft.getX() * iIlIIllIII2.llIIIlllll), new Point((1.0f - upperRight.getY()) * iIlIIllIII2.IllIIIllII, upperRight.getX() * iIlIIllIII2.llIIIlllll), new Point((1.0f - lowerLeft.getY()) * iIlIIllIII2.IllIIIllII, lowerLeft.getX() * iIlIIllIII2.llIIIlllll), new Point((1.0f - lowerRight.getY()) * iIlIIllIII2.IllIIIllII, lowerRight.getX() * iIlIIllIII2.llIIIlllll)) : new Quadrilateral(new Point(upperLeft.getX() * iIlIIllIII2.IllIIIllII, upperLeft.getY() * iIlIIllIII2.llIIIlllll), new Point(upperRight.getX() * iIlIIllIII2.IllIIIllII, upperRight.getY() * iIlIIllIII2.llIIIlllll), new Point(lowerLeft.getX() * iIlIIllIII2.IllIIIllII, lowerLeft.getY() * iIlIIllIII2.llIIIlllll), new Point(lowerRight.getX() * iIlIIllIII2.IllIIIllII, lowerRight.getY() * iIlIIllIII2.llIIIlllll));
            iIlIIllIII2.llIIlIlIIl(detectionStatus2);
        }
    }

    public void configurationChanged(RecognizerRunnerView recognizerRunnerView, Configuration configuration) {
        if (recognizerRunnerView.getContext().getResources().getConfiguration().orientation != configuration.orientation) {
            throw new IllegalStateException("You must first call changeConfiguration on recognizerView and then on QuadViewManager");
        }
        this.llIIlIlIIl.setHostActivityOrientation(recognizerRunnerView.getHostScreenOrientation());
    }

    public boolean isAnimationInProgress() {
        return this.llIIlIlIIl.llIIlIlIIl();
    }

    public void setAnimationDuration(long j) {
        this.llIIlIlIIl.setAnimationDuration(j);
    }

    public void setAnimationListener(QuadViewAnimationListener quadViewAnimationListener) {
        this.llIIlIlIIl.setAnimationListener(quadViewAnimationListener);
    }

    public void setInitialHostActivityOrientation(int i) {
        this.llIIlIlIIl.setHostActivityOrientation(i);
    }

    QuadViewManager() {
    }
}
