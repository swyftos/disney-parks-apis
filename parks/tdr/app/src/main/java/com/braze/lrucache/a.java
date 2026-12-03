package com.braze.lrucache;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f14530a;

    public a(f fVar) {
        this.f14530a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f14530a) {
            try {
                f fVar = this.f14530a;
                if (fVar.f14548i == null) {
                    return null;
                }
                while (fVar.f14547h > fVar.f14545f) {
                    fVar.d((String) ((Map.Entry) fVar.f14549j.entrySet().iterator().next()).getKey());
                }
                if (this.f14530a.a()) {
                    this.f14530a.d();
                    this.f14530a.f14550k = 0;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
