package zg0;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c implements DialogInterface.OnClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ d b;

    public c(d dVar, boolean z) {
        this.b = dVar;
        this.a = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        this.b.a.b.setVisibility(8);
        if (this.a) {
            return;
        }
        this.b.a.a.d.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.b.a.a.d.getPackageName())));
    }
}
