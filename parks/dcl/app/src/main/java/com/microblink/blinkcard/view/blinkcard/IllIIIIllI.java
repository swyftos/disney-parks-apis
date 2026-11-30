package com.microblink.blinkcard.view.blinkcard;

import android.view.View;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IllIIIIllI implements View.OnFocusChangeListener {
    public final /* synthetic */ LabeledEditText llIIlIlIIl;

    public IllIIIIllI(LabeledEditText labeledEditText) {
        this.llIIlIlIIl = labeledEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (!z) {
            LabeledEditText.IllIIIllII(this.llIIlIlIIl);
        } else {
            if (LabeledEditText.llIIlIlIIl(this.llIIlIlIIl)) {
                return;
            }
            LabeledEditText.IlIllIlIIl(this.llIIlIlIIl);
        }
    }
}
