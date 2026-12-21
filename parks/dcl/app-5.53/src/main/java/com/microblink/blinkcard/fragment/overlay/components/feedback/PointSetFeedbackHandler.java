package com.microblink.blinkcard.fragment.overlay.components.feedback;

import android.content.Context;
import android.view.View;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.metadata.detection.points.PointsType;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;
import com.microblink.blinkcard.view.viewfinder.points.PointSetView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class PointSetFeedbackHandler implements RecognitionFeedbackHandler {
    private final PointsType IlIllIlIIl;
    private PointSetView llIIlIlIIl;

    public PointSetFeedbackHandler(PointsType pointsType) {
        this.IlIllIlIIl = pointsType;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void clear() {
        this.llIIlIlIIl.clearDisplayedContent();
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public View createView(RecognizerRunnerView recognizerRunnerView, MetadataCallbacks metadataCallbacks) {
        Context context = recognizerRunnerView.getContext();
        if (this.IlIllIlIIl == PointsType.MRTD_DETECTION) {
            this.llIIlIlIIl = new PointSetView(context, null, recognizerRunnerView.getHostScreenOrientation(), 7, context.getResources().getColor(R.color.mb_mrz_point_color));
        } else {
            this.llIIlIlIIl = new PointSetView(context, null, recognizerRunnerView.getHostScreenOrientation());
        }
        return this.llIIlIlIIl;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void onOrientationChange(int i) {
        this.llIIlIlIIl.setHostActivityOrientation(i);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void onPointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        if (displayablePointsDetection.getPointsType() == this.IlIllIlIIl) {
            this.llIIlIlIIl.addDisplayablePointsDetection(displayablePointsDetection);
        }
    }
}
