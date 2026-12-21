package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<M3.e> f25497a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<M3.e> f25498b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25499c;

    public boolean a(M3.e eVar) {
        boolean z10 = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.f25497a.remove(eVar);
        if (!this.f25498b.remove(eVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            eVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = Q3.l.k(this.f25497a).iterator();
        while (it.hasNext()) {
            a((M3.e) it.next());
        }
        this.f25498b.clear();
    }

    public void c() {
        this.f25499c = true;
        for (M3.e eVar : Q3.l.k(this.f25497a)) {
            if (eVar.isRunning() || eVar.h()) {
                eVar.clear();
                this.f25498b.add(eVar);
            }
        }
    }

    public void d() {
        this.f25499c = true;
        for (M3.e eVar : Q3.l.k(this.f25497a)) {
            if (eVar.isRunning()) {
                eVar.m();
                this.f25498b.add(eVar);
            }
        }
    }

    public void e() {
        for (M3.e eVar : Q3.l.k(this.f25497a)) {
            if (!eVar.h() && !eVar.f()) {
                eVar.clear();
                if (this.f25499c) {
                    this.f25498b.add(eVar);
                } else {
                    eVar.k();
                }
            }
        }
    }

    public void f() {
        this.f25499c = false;
        for (M3.e eVar : Q3.l.k(this.f25497a)) {
            if (!eVar.h() && !eVar.isRunning()) {
                eVar.k();
            }
        }
        this.f25498b.clear();
    }

    public void g(M3.e eVar) {
        this.f25497a.add(eVar);
        if (!this.f25499c) {
            eVar.k();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f25498b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f25497a.size() + ", isPaused=" + this.f25499c + "}";
    }
}
