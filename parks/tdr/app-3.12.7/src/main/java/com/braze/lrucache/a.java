package com.braze.lrucache;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f24008a;

    public a(f fVar) {
        this.f24008a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f24008a) {
            try {
                f fVar = this.f24008a;
                if (fVar.f24026i == null) {
                    return null;
                }
                while (fVar.f24025h > fVar.f24023f) {
                    fVar.d((String) ((Map.Entry) fVar.f24027j.entrySet().iterator().next()).getKey());
                }
                if (this.f24008a.a()) {
                    this.f24008a.d();
                    this.f24008a.f24028k = 0;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
