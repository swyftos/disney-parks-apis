package com.microblink.blinkcard.fragment.overlay.components;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.view.View;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class FlipManager {
    public static long FLIP_DURATION_MS = 2300;
    private final AnimatorSet IlIllIlIIl;
    private final View llIIlIlIIl;

    public FlipManager(View view) {
        this.llIIlIlIIl = view;
        this.IlIllIlIIl = (AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), R.animator.mb_card_flip);
    }

    public void cancel() {
        this.IlIllIlIIl.end();
    }

    public long flipToBackSide() {
        float f = this.llIIlIlIIl.getResources().getDisplayMetrics().density;
        View view = this.llIIlIlIIl;
        view.setCameraDistance(view.getWidth() * 60 * f);
        this.IlIllIlIIl.setTarget(this.llIIlIlIIl);
        this.IlIllIlIIl.start();
        return FLIP_DURATION_MS;
    }
}
