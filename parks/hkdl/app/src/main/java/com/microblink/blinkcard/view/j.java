package com.microblink.blinkcard.view;

import android.graphics.Rect;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j implements Runnable {
    public final /* synthetic */ Rect[] a;
    public final /* synthetic */ BaseCameraView.a b;

    public j(BaseCameraView.a aVar, Rect[] rectArr) {
        this.b = aVar;
        this.a = rectArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.a.b(BaseCameraView.E(this.b.a, this.a));
    }
}
