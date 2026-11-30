package ig0;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
class f implements View.OnClickListener {
    final /* synthetic */ e a;

    f(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e eVar = this.a;
        eVar.k(!eVar.e);
    }
}
