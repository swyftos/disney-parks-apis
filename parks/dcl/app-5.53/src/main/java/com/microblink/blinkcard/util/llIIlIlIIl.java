package com.microblink.blinkcard.util;

import android.view.View;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIIlIlIIl implements View.OnClickListener {
    public final /* synthetic */ CameraPermissionManager llIIlIlIIl;

    public llIIlIlIIl(CameraPermissionManager cameraPermissionManager) {
        this.llIIlIlIIl = cameraPermissionManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraPermissionManager.llIIlIlIIl(this.llIIlIlIIl);
    }
}
