package com.microblink.blinkcard.view;

import android.graphics.Rect;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class l implements Runnable {
    public final /* synthetic */ Rect[] a;
    public final /* synthetic */ BaseCameraView.a b;

    public l(BaseCameraView.a aVar, Rect[] rectArr) {
        this.b = aVar;
        this.a = rectArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.a.f(BaseCameraView.F(this.b.a, this.a));
    }
}
