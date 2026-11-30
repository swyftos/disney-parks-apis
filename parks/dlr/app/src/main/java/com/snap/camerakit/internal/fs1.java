package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fs1 implements sc2, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(fs1.class, Object.class, "b");
    public volatile ec2 a;
    public volatile Object b = fg.a;

    /* JADX WARN: Multi-variable type inference failed */
    public fs1(hc hcVar) {
        this.a = (ec2) hcVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.sc2
    public final Object getValue() {
        Object obj = this.b;
        fg fgVar = fg.a;
        if (obj != fgVar) {
            return obj;
        }
        ?? r0 = this.a;
        if (r0 != 0) {
            Object objA = r0.a();
            if (androidx.concurrent.futures.b.a(c, this, fgVar, objA)) {
                this.a = null;
                return objA;
            }
        }
        return this.b;
    }

    public final String toString() {
        return this.b != fg.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
