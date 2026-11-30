package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIIlllll implements Runnable {
    public final /* synthetic */ IllIIIIllI llIIlIlIIl;

    public llIIIlllll(IllIIIIllI illIIIIllI) {
        this.llIIlIlIIl = illIIIIllI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraEventsListener cameraEventsListener;
        if (this.llIIlIlIIl.llIIlIlIIl.IlllIIIllI || (cameraEventsListener = this.llIIlIlIIl.llIIlIlIIl.llIIlIlIIl) == null) {
            return;
        }
        cameraEventsListener.onCameraPreviewStopped();
    }
}
