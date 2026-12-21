package jp.tokyodisneyresort.portalapp.utils;

import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2333f;
import androidx.p013lifecycle.InterfaceC2340m;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class OnBackPressedDispatcher_LifecycleOnBackPressedCallback_LifecycleAdapter implements InterfaceC2333f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OnBackPressedDispatcher.LifecycleOnBackPressedCallback f46844a;

    OnBackPressedDispatcher_LifecycleOnBackPressedCallback_LifecycleAdapter(OnBackPressedDispatcher.LifecycleOnBackPressedCallback lifecycleOnBackPressedCallback) {
        this.f46844a = lifecycleOnBackPressedCallback;
    }

    @Override // androidx.p013lifecycle.InterfaceC2333f
    public void a(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar, boolean z10, androidx.p013lifecycle.s sVar) {
        boolean z11 = sVar != null;
        if (z10) {
            return;
        }
        if (aVar == AbstractC2335h.a.ON_START) {
            if (!z11 || sVar.a("onStart", 1)) {
                this.f46844a.onStart();
                return;
            }
            return;
        }
        if (aVar == AbstractC2335h.a.ON_STOP) {
            if (!z11 || sVar.a("onStop", 1)) {
                this.f46844a.onStop();
                return;
            }
            return;
        }
        if (aVar == AbstractC2335h.a.ON_DESTROY) {
            if (!z11 || sVar.a("onDestroy", 1)) {
                this.f46844a.onDestroy();
            }
        }
    }
}
