package com.microblink.blinkcard.util;

import android.view.View;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
