package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.widget.ImageView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface CardAnimator {
    public static final CardAnimator EMPTY = new CardAnimator() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardAnimator.1
        @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardAnimator
        public void cancel() {
        }

        @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.CardAnimator
        public void start(ImageView imageView, BlinkCardReticleOverlayResources blinkCardReticleOverlayResources) {
            imageView.setVisibility(8);
        }
    };

    void cancel();

    void start(ImageView imageView, BlinkCardReticleOverlayResources blinkCardReticleOverlayResources);
}
