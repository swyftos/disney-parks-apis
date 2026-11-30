package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIlIlIIl implements Runnable {
    public final /* synthetic */ IllIIIIllI IlIllIlIIl;
    public final /* synthetic */ Throwable llIIlIlIIl;

    public llIIlIlIIl(IllIIIIllI illIIIIllI, Throwable th) {
        this.IlIllIlIIl = illIIIIllI;
        this.llIIlIlIIl = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraEventsListener cameraEventsListener = this.IlIllIlIIl.llIIlIlIIl.llIIlIlIIl;
        if (cameraEventsListener != null) {
            cameraEventsListener.onError(this.llIIlIlIIl);
        }
    }
}
