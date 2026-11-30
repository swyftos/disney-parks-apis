package com.microblink.blinkcard.view.blinkcard;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.microblink.blinkcard.secured.IlllIIlIIl;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lIlIIIIlIl implements TextView.OnEditorActionListener {
    public final /* synthetic */ LabeledEditText llIIlIlIIl;

    public lIlIIIIlIl(LabeledEditText labeledEditText) {
        this.llIIlIlIIl = labeledEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        this.llIIlIlIIl.llIIIlllll.clearFocus();
        ((View) this.llIIlIlIIl.getParent()).requestFocus();
        IlllIIlIIl.llIIlIlIIl(this.llIIlIlIIl.llIIIlllll);
        return false;
    }
}
