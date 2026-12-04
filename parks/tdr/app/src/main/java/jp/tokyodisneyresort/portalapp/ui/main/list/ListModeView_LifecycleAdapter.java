package jp.tokyodisneyresort.portalapp.ui.main.list;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class ListModeView_LifecycleAdapter implements androidx.lifecycle.f {
    final ListModeView a;

    ListModeView_LifecycleAdapter(ListModeView listModeView) {
        this.a = listModeView;
    }

    public void a(androidx.lifecycle.m mVar, androidx.lifecycle.h.a aVar, boolean z, androidx.lifecycle.s sVar) {
        boolean z2 = sVar != null;
        if (z) {
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_RESUME) {
            if (!z2 || sVar.a("onResume", 1)) {
                this.a.onResume();
                return;
            }
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_PAUSE) {
            if (!z2 || sVar.a("onPause", 1)) {
                this.a.onPause();
            }
        }
    }
}
