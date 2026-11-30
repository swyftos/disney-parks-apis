package uf0;

import android.content.DialogInterface;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class a implements DialogInterface.OnClickListener {
    final /* synthetic */ Runnable a;

    a(Runnable runnable) {
        this.a = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.a.run();
    }
}
