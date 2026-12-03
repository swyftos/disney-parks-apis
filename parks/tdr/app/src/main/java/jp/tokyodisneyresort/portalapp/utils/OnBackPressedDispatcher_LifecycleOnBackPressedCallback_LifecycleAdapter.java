package jp.tokyodisneyresort.portalapp.utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class OnBackPressedDispatcher_LifecycleOnBackPressedCallback_LifecycleAdapter implements androidx.lifecycle.f {
    final OnBackPressedDispatcher.LifecycleOnBackPressedCallback a;

    OnBackPressedDispatcher_LifecycleOnBackPressedCallback_LifecycleAdapter(OnBackPressedDispatcher.LifecycleOnBackPressedCallback lifecycleOnBackPressedCallback) {
        this.a = lifecycleOnBackPressedCallback;
    }

    public void a(androidx.lifecycle.m mVar, androidx.lifecycle.h.a aVar, boolean z, androidx.lifecycle.s sVar) {
        boolean z2 = sVar != null;
        if (z) {
            return;
        }
        if (aVar == androidx.lifecycle.h.a.ON_START) {
            if (!z2 || sVar.a("onStart", 1)) {
                this.a.onStart();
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
