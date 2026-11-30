package com.microblink.blinkcard.view.blinkcard;

import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d implements View.OnFocusChangeListener {
    public final /* synthetic */ LabeledEditText a;

    public d(LabeledEditText labeledEditText) {
        this.a = labeledEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (!z) {
            LabeledEditText.g(this.a);
        } else {
            if (LabeledEditText.o(this.a)) {
                return;
            }
            LabeledEditText.c(this.a);
        }
    }
}
