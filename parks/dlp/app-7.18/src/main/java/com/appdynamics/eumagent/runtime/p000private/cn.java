package com.appdynamics.eumagent.runtime.p000private;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class cn<T> implements Iterable<T> {
    private final ArrayDeque<T> a = new ArrayDeque<>();
    private final int b = 99;

    public final synchronized void a(T t) {
        try {
            if (this.a.size() == 99) {
                this.a.removeFirst();
            }
            this.a.add(t);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Iterable
    public final synchronized Iterator<T> iterator() {
        return this.a.clone().iterator();
    }
}
