package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<O3.i<?>> f16036a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f16036a.clear();
    }

    public List<O3.i<?>> f() {
        return R3.l.k(this.f16036a);
    }

    public void k(O3.i<?> iVar) {
        this.f16036a.add(iVar);
    }

    public void l(O3.i<?> iVar) {
        this.f16036a.remove(iVar);
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
        Iterator it = R3.l.k(this.f16036a).iterator();
        while (it.hasNext()) {
            ((O3.i) it.next()).o();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
        Iterator it = R3.l.k(this.f16036a).iterator();
        while (it.hasNext()) {
            ((O3.i) it.next()).r();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
        Iterator it = R3.l.k(this.f16036a).iterator();
        while (it.hasNext()) {
            ((O3.i) it.next()).w();
        }
    }
}
