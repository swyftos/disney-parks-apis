package com.microblink.blinkcard.view;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar;
        if (!this.a.a.v || (bVar = this.a.a.a) == null) {
            return;
        }
        bVar.i();
    }
}
