package com.microblink.blinkcard.fragment.overlay.blinkcard;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.microblink.blinkcard.entities.recognizers.blinkcard.BlinkCardProcessingStatus;
import com.microblink.blinkcard.fragment.overlay.components.TorchController;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView;
import com.microblink.blinkcard.fragment.overlay.reticle.RetryDialogStrings;
import com.microblink.blinkcard.view.recognition.DetectionStatus;
import com.microblink.blinkcard.view.recognition.RecognizerRunnerView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface BlinkCardOverlayView {
    void cleanup();

    ViewGroup createLayout(Activity activity, RecognizerRunnerView recognizerRunnerView);

    TorchController createTorchController(RecognizerRunnerView recognizerRunnerView);

    void disableManualEntryButton();

    void enableManualEntryButton(View.OnClickListener onClickListener);

    OnboardingView getOnboardingView();

    RetryDialogStrings getRecognitionTimeoutDialogStrings();

    void onCardDetectionUpdate(DetectionStatus detectionStatus);

    void onConfigurationChanged(int i);

    void onErrorDialogShown();

    void onFirstSideScanStarted();

    void onFrameProcessingStatus(BlinkCardProcessingStatus blinkCardProcessingStatus);

    long onScanSuccess();

    void onSecondSideScanStarted();

    void onTorchStateChanged(boolean z);
}
