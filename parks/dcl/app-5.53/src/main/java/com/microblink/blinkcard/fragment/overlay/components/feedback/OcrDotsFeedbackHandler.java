package com.microblink.blinkcard.fragment.overlay.components.feedback;

import android.view.View;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.metadata.detection.points.PointsType;
import com.microblink.blinkcard.metadata.ocr.DisplayableOcrResult;
import com.microblink.blinkcard.metadata.ocr.OcrCallback;
import com.microblink.blinkcard.view.ocrResult.OcrResultDotsView;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OcrDotsFeedbackHandler implements RecognitionFeedbackHandler {
    private OcrResultDotsView llIIlIlIIl;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(DisplayableOcrResult displayableOcrResult) {
        this.llIIlIlIIl.addOcrResult(displayableOcrResult);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void clear() {
        this.llIIlIlIIl.clearDisplayedContent();
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public View createView(RecognizerRunnerView recognizerRunnerView, MetadataCallbacks metadataCallbacks) {
        OcrResultDotsView ocrResultDotsView = new OcrResultDotsView(recognizerRunnerView.getContext(), recognizerRunnerView.getHostScreenOrientation(), recognizerRunnerView.getInitialOrientation());
        this.llIIlIlIIl = ocrResultDotsView;
        recognizerRunnerView.addOrientationChangeListener(ocrResultDotsView);
        metadataCallbacks.setOcrCallback(new OcrCallback() { // from class: com.microblink.blinkcard.fragment.overlay.components.feedback.OcrDotsFeedbackHandler$$ExternalSyntheticLambda0
            @Override // com.microblink.blinkcard.metadata.ocr.OcrCallback
            public final void onOcrResult(DisplayableOcrResult displayableOcrResult) {
                this.f$0.llIIlIlIIl(displayableOcrResult);
            }
        });
        return this.llIIlIlIIl;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void onOrientationChange(int i) {
        this.llIIlIlIIl.setHostActivityOrientation(i);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
    public void onPointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        if (displayablePointsDetection.getPointsType() == PointsType.OCR_RESULT) {
            this.llIIlIlIIl.addDisplayablePointsDetection(displayablePointsDetection);
        }
    }
}
