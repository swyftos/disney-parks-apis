package com.microblink.blinkcard.view.blinkcard;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import dg0.g2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class g implements TextView.OnEditorActionListener {
    public final /* synthetic */ LabeledEditText a;

    public g(LabeledEditText labeledEditText) {
        this.a = labeledEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        this.a.d.clearFocus();
        ((View) this.a.getParent()).requestFocus();
        g2.b(this.a.d);
        return false;
    }
}
