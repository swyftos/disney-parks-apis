package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<N3.e> f16019a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<N3.e> f16020b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16021c;

    public boolean a(N3.e eVar) {
        boolean z4 = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.f16019a.remove(eVar);
        if (!this.f16020b.remove(eVar) && !zRemove) {
            z4 = false;
        }
        if (z4) {
            eVar.clear();
        }
        return z4;
    }

    public void b() {
        Iterator it = R3.l.k(this.f16019a).iterator();
        while (it.hasNext()) {
            a((N3.e) it.next());
        }
        this.f16020b.clear();
    }

    public void c() {
        this.f16021c = true;
        for (N3.e eVar : R3.l.k(this.f16019a)) {
            if (eVar.isRunning() || eVar.g()) {
                eVar.clear();
                this.f16020b.add(eVar);
            }
        }
    }

    public void d() {
        this.f16021c = true;
        for (N3.e eVar : R3.l.k(this.f16019a)) {
            if (eVar.isRunning()) {
                eVar.m();
                this.f16020b.add(eVar);
            }
        }
    }

    public void e() {
        for (N3.e eVar : R3.l.k(this.f16019a)) {
            if (!eVar.g() && !eVar.e()) {
                eVar.clear();
                if (this.f16021c) {
                    this.f16020b.add(eVar);
                } else {
                    eVar.k();
                }
            }
        }
    }

    public void f() {
        this.f16021c = false;
        for (N3.e eVar : R3.l.k(this.f16019a)) {
            if (!eVar.g() && !eVar.isRunning()) {
                eVar.k();
            }
        }
        this.f16020b.clear();
    }

    public void g(N3.e eVar) {
        this.f16019a.add(eVar);
        if (!this.f16021c) {
            eVar.k();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f16020b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f16019a.size() + ", isPaused=" + this.f16021c + "}";
    }
}
