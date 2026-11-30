package com.microblink.blinkcard.view.blinkcard;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIlIIlll implements Runnable {
    public final /* synthetic */ LabeledEditText IlIllIlIIl;
    public final /* synthetic */ View llIIlIlIIl;

    public llIIlIIlll(LabeledEditText labeledEditText, View view) {
        this.IlIllIlIIl = labeledEditText;
        this.llIIlIlIIl = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        this.IlIllIlIIl.llIIIlllll.getHitRect(rect);
        Rect rect2 = new Rect();
        this.llIIlIlIIl.getHitRect(rect2);
        rect.top = rect2.top;
        rect.bottom = rect2.bottom;
        rect.left = rect2.left;
        rect.right = rect2.right;
        this.llIIlIlIIl.setTouchDelegate(new TouchDelegate(rect, this.IlIllIlIIl.llIIIlllll));
    }
}
