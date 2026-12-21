package com.bumptech.glide.manager;

import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.InterfaceC2339l;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.v;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class LifecycleLifecycle implements j, InterfaceC2339l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<k> f25475a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC2335h f25476b;

    LifecycleLifecycle(AbstractC2335h abstractC2335h) {
        this.f25476b = abstractC2335h;
        abstractC2335h.a(this);
    }

    @Override // com.bumptech.glide.manager.j
    public void a(k kVar) {
        this.f25475a.remove(kVar);
    }

    @Override // com.bumptech.glide.manager.j
    public void b(k kVar) {
        this.f25475a.add(kVar);
        if (this.f25476b.getState() == AbstractC2335h.b.DESTROYED) {
            kVar.r();
        } else if (this.f25476b.getState().b(AbstractC2335h.b.STARTED)) {
            kVar.o();
        } else {
            kVar.w();
        }
    }

    @v(AbstractC2335h.a.ON_DESTROY)
    public void onDestroy(InterfaceC2340m interfaceC2340m) {
        Iterator it = Q3.l.k(this.f25475a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).r();
        }
        interfaceC2340m.getLifecycle().c(this);
    }

    @v(AbstractC2335h.a.ON_START)
    public void onStart(InterfaceC2340m interfaceC2340m) {
        Iterator it = Q3.l.k(this.f25475a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).o();
        }
    }

    @v(AbstractC2335h.a.ON_STOP)
    public void onStop(InterfaceC2340m interfaceC2340m) {
        Iterator it = Q3.l.k(this.f25475a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).w();
        }
    }
}
