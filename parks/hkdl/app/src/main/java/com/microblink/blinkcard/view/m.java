package com.microblink.blinkcard.view;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class m implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ d b;

    public m(d dVar, Throwable th) {
        this.b = dVar;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.b.a.a;
        if (bVar != null) {
            bVar.onError(this.a);
        }
    }
}
