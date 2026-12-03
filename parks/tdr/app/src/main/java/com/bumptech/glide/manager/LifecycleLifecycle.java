package com.bumptech.glide.manager;

import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.InterfaceC0866l;
import androidx.p005lifecycle.InterfaceC0867m;
import androidx.p005lifecycle.v;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class LifecycleLifecycle implements j, InterfaceC0866l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<k> f15997a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0862h f15998b;

    LifecycleLifecycle(AbstractC0862h abstractC0862h) {
        this.f15998b = abstractC0862h;
        abstractC0862h.a(this);
    }

    @Override // com.bumptech.glide.manager.j
    public void a(k kVar) {
        this.f15997a.remove(kVar);
    }

    @Override // com.bumptech.glide.manager.j
    public void b(k kVar) {
        this.f15997a.add(kVar);
        if (this.f15998b.getState() == AbstractC0862h.b.DESTROYED) {
            kVar.r();
        } else if (this.f15998b.getState().b(AbstractC0862h.b.STARTED)) {
            kVar.o();
        } else {
            kVar.w();
        }
    }

    @v(AbstractC0862h.a.ON_DESTROY)
    public void onDestroy(InterfaceC0867m interfaceC0867m) {
        Iterator it = R3.l.k(this.f15997a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).r();
        }
        interfaceC0867m.getLifecycle().c(this);
    }

    @v(AbstractC0862h.a.ON_START)
    public void onStart(InterfaceC0867m interfaceC0867m) {
        Iterator it = R3.l.k(this.f15997a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).o();
        }
    }

    @v(AbstractC0862h.a.ON_STOP)
    public void onStop(InterfaceC0867m interfaceC0867m) {
        Iterator it = R3.l.k(this.f15997a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).w();
        }
    }
}
