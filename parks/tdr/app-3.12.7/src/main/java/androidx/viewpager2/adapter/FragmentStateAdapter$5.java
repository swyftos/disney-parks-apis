package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2338k;
import androidx.p013lifecycle.InterfaceC2340m;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class FragmentStateAdapter$5 implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f22237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f22238b;

    @Override // androidx.p013lifecycle.InterfaceC2338k
    public void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar) {
        if (aVar == AbstractC2335h.a.ON_DESTROY) {
            this.f22237a.removeCallbacks(this.f22238b);
            interfaceC2340m.getLifecycle().c(this);
        }
    }
}
