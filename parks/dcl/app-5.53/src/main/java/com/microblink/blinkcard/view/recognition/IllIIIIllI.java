package com.microblink.blinkcard.view.recognition;

import android.content.DialogInterface;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
