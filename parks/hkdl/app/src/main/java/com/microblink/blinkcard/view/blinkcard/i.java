package com.microblink.blinkcard.view.blinkcard;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ LabeledEditText b;

    public i(LabeledEditText labeledEditText, View view) {
        this.b = labeledEditText;
        this.a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        this.b.d.getHitRect(rect);
        Rect rect2 = new Rect();
        this.a.getHitRect(rect2);
        rect.top = rect2.top;
        rect.bottom = rect2.bottom;
        rect.left = rect2.left;
        rect.right = rect2.right;
        this.a.setTouchDelegate(new TouchDelegate(rect, this.b.d));
    }
}
