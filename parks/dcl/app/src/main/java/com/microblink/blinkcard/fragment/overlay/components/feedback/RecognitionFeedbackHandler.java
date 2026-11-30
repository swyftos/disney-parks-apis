package com.microblink.blinkcard.fragment.overlay.components.feedback;

import android.view.View;
import com.microblink.blinkcard.metadata.MetadataCallbacks;
import com.microblink.blinkcard.metadata.detection.points.DisplayablePointsDetection;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface RecognitionFeedbackHandler {
    public static final RecognitionFeedbackHandler EMPTY = new RecognitionFeedbackHandler() { // from class: com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler.1
        @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
        public void clear() {
        }

        @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
        public View createView(RecognizerRunnerView recognizerRunnerView, MetadataCallbacks metadataCallbacks) {
            return null;
        }

        @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
        public void onOrientationChange(int i) {
        }

        @Override // com.microblink.blinkcard.fragment.overlay.components.feedback.RecognitionFeedbackHandler
        public void onPointsDetection(DisplayablePointsDetection displayablePointsDetection) {
        }
    };

    void clear();

    View createView(RecognizerRunnerView recognizerRunnerView, MetadataCallbacks metadataCallbacks);

    void onOrientationChange(int i);

    void onPointsDetection(DisplayablePointsDetection displayablePointsDetection);
}
