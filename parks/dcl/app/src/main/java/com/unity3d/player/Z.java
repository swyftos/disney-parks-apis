package com.unity3d.player;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes6.dex */
final class Z implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ C1519c0 a;

    Z(C1519c0 c1519c0) {
        this.a = c1519c0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.reportSoftInputArea();
        this.a.h.b();
    }
}
