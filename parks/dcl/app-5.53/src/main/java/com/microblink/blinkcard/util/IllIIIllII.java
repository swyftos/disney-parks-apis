package com.microblink.blinkcard.util;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IllIIIllII implements View.OnClickListener {
    public final /* synthetic */ CameraPermissionManager llIIlIlIIl;

    public IllIIIllII(CameraPermissionManager cameraPermissionManager) {
        this.llIIlIlIIl = cameraPermissionManager;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Context contextIlIllIlIIl = this.llIIlIlIIl.llIIlIlIIl.IlIllIlIIl();
        AlertDialog.Builder builder = new AlertDialog.Builder(contextIlIllIlIIl);
        boolean zLlIIlIlIIl = CameraPermissionManager.llIIlIlIIl(this.llIIlIlIIl, contextIlIllIlIIl);
        builder.setCancelable(false).setTitle(R.string.mb_warning_title).setMessage(zLlIIlIlIIl ? R.string.mb_enable_permission_help_instant_app : R.string.mb_enable_permission_help).setNeutralButton(android.R.string.ok, new IlIllIlIIl(this, zLlIIlIlIIl)).create().show();
    }
}
