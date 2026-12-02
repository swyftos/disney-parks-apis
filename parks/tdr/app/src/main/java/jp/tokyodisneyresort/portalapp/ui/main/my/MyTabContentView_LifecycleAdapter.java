package jp.tokyodisneyresort.portalapp.ui.main.my;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class MyTabContentView_LifecycleAdapter implements androidx.lifecycle.f {
    final MyTabContentView a;

    MyTabContentView_LifecycleAdapter(MyTabContentView myTabContentView) {
        this.a = myTabContentView;
    }

    public void a(androidx.lifecycle.m mVar, androidx.lifecycle.h.a aVar, boolean z, androidx.lifecycle.s sVar) {
        boolean z2 = sVar != null;
        if (z) {
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_CREATE) {
            if (!z2 || sVar.a("onCreate", 1)) {
                this.a.onCreate();
                return;
            }
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_RESUME) {
            if (!z2 || sVar.a("onResume", 1)) {
                this.a.onResume();
                return;
            }
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_STOP) {
            if (!z2 || sVar.a("onStop", 1)) {
                this.a.onStop();
                return;
            }
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_DESTROY) {
            if (!z2 || sVar.a("onDestroy", 1)) {
                this.a.onDestroy();
            }
        }
    }
}
