package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.view.BaseCameraView;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class f implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ c b;

    public f(c cVar, Throwable th) {
        this.b = cVar;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((BaseCameraView) this.b.a).a.onError(this.a);
    }
}
