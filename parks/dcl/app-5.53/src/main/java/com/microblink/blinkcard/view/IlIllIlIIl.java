package com.microblink.blinkcard.view;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
