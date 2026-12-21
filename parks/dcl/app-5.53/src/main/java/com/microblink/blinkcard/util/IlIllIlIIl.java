package com.microblink.blinkcard.util;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIllIlIIl implements DialogInterface.OnClickListener {
    public final /* synthetic */ IllIIIllII IlIllIlIIl;
    public final /* synthetic */ boolean llIIlIlIIl;

    public IlIllIlIIl(IllIIIllII illIIIllII, boolean z) {
        this.IlIllIlIIl = illIIIllII;
        this.llIIlIlIIl = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.IlIllIlIIl.llIIlIlIIl.IlIllIlIIl.setVisibility(8);
        if (this.llIIlIlIIl) {
            return;
        }
        this.IlIllIlIIl.llIIlIlIIl.llIIlIlIIl.llIIIlllll.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.IlIllIlIIl.llIIlIlIIl.llIIlIlIIl.llIIIlllll.getPackageName())));
    }
}
