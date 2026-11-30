package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIllIlIIl implements Runnable {
    public final /* synthetic */ IllIIIIllI llIIlIlIIl;

    public IlIllIlIIl(IllIIIIllI illIIIIllI) {
        this.llIIlIlIIl = illIIIIllI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraEventsListener cameraEventsListener;
        if (!this.llIIlIlIIl.llIIlIlIIl.IlllIIIllI || (cameraEventsListener = this.llIIlIlIIl.llIIlIlIIl.llIIlIlIIl) == null) {
            return;
        }
        cameraEventsListener.onCameraPreviewStarted();
    }
}
