package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<N3.i<?>> f25514a = Collections.newSetFromMap(new WeakHashMap());

    public void b() {
        this.f25514a.clear();
    }

    public List<N3.i<?>> d() {
        return Q3.l.k(this.f25514a);
    }

    public void i(N3.i<?> iVar) {
        this.f25514a.add(iVar);
    }

    public void l(N3.i<?> iVar) {
        this.f25514a.remove(iVar);
    }

    @Override // com.bumptech.glide.manager.k
    public void o() {
        Iterator it = Q3.l.k(this.f25514a).iterator();
        while (it.hasNext()) {
            ((N3.i) it.next()).o();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void r() {
        Iterator it = Q3.l.k(this.f25514a).iterator();
        while (it.hasNext()) {
            ((N3.i) it.next()).r();
        }
    }

    @Override // com.bumptech.glide.manager.k
    public void w() {
        Iterator it = Q3.l.k(this.f25514a).iterator();
        while (it.hasNext()) {
            ((N3.i) it.next()).w();
        }
    }
}
