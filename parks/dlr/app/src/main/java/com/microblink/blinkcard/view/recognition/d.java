package com.microblink.blinkcard.view.recognition;

import android.content.DialogInterface;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ RecognizerRunnerView a;

    public d(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.a.m0.set(false);
        RecognizerRunnerView.Y(this.a);
    }
}
