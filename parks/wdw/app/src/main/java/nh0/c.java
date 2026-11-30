package nh0;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import wg0.i;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements View.OnClickListener {
    public final /* synthetic */ a a;

    public c(a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Context contextA = this.a.a.a();
        AlertDialog.Builder builder = new AlertDialog.Builder(contextA);
        boolean zH = a.h(this.a, contextA);
        builder.setCancelable(false).setTitle(i.mb_warning_title).setMessage(zH ? i.mb_enable_permission_help_instant_app : i.mb_enable_permission_help).setNeutralButton(R.string.ok, new b(this, zH)).create().show();
    }
}
