package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0865k;
import androidx.p005lifecycle.InterfaceC0867m;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class FragmentStateAdapter$5 implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f12885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f12886b;

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
        if (aVar == AbstractC0862h.a.ON_DESTROY) {
            this.f12885a.removeCallbacks(this.f12886b);
            interfaceC0867m.getLifecycle().c(this);
        }
    }
}
