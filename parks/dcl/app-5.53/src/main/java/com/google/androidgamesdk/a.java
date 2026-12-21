package com.google.androidgamesdk;

import android.view.Choreographer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class a implements Runnable {
    final /* synthetic */ ChoreographerCallback a;

    a(ChoreographerCallback choreographerCallback) {
        this.a = choreographerCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Choreographer.getInstance().postFrameCallback(this.a);
    }
}
