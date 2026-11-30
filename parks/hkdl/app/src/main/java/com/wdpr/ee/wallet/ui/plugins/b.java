package com.wdpr.ee.wallet.ui.plugins;

import android.content.DialogInterface;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class b implements DialogInterface.OnClickListener {
    final /* synthetic */ WalletModalTriggerPlugin.AnonymousClass2 a;

    b(WalletModalTriggerPlugin.AnonymousClass2 anonymousClass2) {
        this.a = anonymousClass2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        WalletModalTriggerPlugin walletModalTriggerPlugin = WalletModalTriggerPlugin.this;
        walletModalTriggerPlugin.a = (WalletModalSendMessagePlugin) walletModalTriggerPlugin.b.getPlugin("WalletModalSendMessagePlugin");
        WalletModalTriggerPlugin.this.a.a("POSITIVE_RESP");
        dialogInterface.cancel();
    }
}
