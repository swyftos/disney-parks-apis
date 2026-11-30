package com.microblink.blinkcard.view.recognition;

import android.content.DialogInterface;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IllIIIIllI implements DialogInterface.OnClickListener {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public IllIIIIllI(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.llIIlIlIIl.lIIIIIllIl.set(false);
        RecognizerRunnerView.IlllIIIllI(this.llIIlIlIIl);
    }
}
