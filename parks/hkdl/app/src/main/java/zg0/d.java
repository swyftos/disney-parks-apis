package zg0;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import ig0.i;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d implements View.OnClickListener {
    public final /* synthetic */ a a;

    public d(a aVar) {
        this.a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Context contextA = this.a.a.a();
        AlertDialog.Builder builder = new AlertDialog.Builder(contextA);
        boolean zH = a.h(this.a, contextA);
        builder.setCancelable(false).setTitle(i.e0).setMessage(zH ? i.Q : i.P).setNeutralButton(R.string.ok, new c(this, zH)).create().show();
    }
}
