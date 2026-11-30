package com.snap.camerakit.internal;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sh2 extends sr0 {
    public static final ReferenceQueue c = new ReferenceQueue();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public static final Logger e = Logger.getLogger(sh2.class.getName());
    public final x72 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh2(wn1 wn1Var) {
        super(wn1Var);
        ReferenceQueue referenceQueue = c;
        ConcurrentHashMap concurrentHashMap = d;
        this.b = new x72(this, wn1Var, referenceQueue, concurrentHashMap);
    }

    @Override // com.snap.camerakit.internal.m35
    public final m35 g() {
        x72 x72Var = this.b;
        if (!x72Var.e.getAndSet(true)) {
            x72Var.a();
            x72.b(x72Var.a);
        }
        return this.a.g();
    }
}
