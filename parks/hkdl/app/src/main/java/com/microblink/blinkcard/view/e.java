package com.microblink.blinkcard.view;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public e(d dVar, int i, int i2) {
        this.c = dVar;
        this.a = i;
        this.b = i2;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.microblink.blinkcard.view.surface.a] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r0 = this.c.a.e;
        if (r0 != 0) {
            r0.c(this.a, this.b);
        }
    }
}
