package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.widget.ImageView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
