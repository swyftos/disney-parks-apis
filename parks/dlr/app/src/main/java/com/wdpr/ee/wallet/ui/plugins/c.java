package com.wdpr.ee.wallet.ui.plugins;

import android.content.DialogInterface;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class c implements DialogInterface.OnClickListener {
    final /* synthetic */ WalletModalTriggerPlugin.AnonymousClass2 a;

    c(WalletModalTriggerPlugin.AnonymousClass2 anonymousClass2) {
        this.a = anonymousClass2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
