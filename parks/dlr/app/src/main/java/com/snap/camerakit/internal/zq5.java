package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zq5 {
    public boolean a;
    public final AtomicReference b;
    public final Map c;

    public zq5() {
        AtomicReference atomicReference = new AtomicReference();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = false;
        this.b = atomicReference;
        this.c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq5)) {
            return false;
        }
        zq5 zq5Var = (zq5) obj;
        return this.a == zq5Var.a && vc0.f(this.b, zq5Var.b) && vc0.f(this.c, zq5Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = this.b.hashCode();
        return this.c.hashCode() + ((iHashCode + (r0 * 31)) * 31);
    }

    public final String toString() {
        return "InternalCarouselConfigurationProperties(observedGroupIdsProvidedAsync=" + this.a + ", itemOptionsConsumer=" + this.b + ", attachedCarouselWidgetsConsumers=" + this.c + ')';
    }
}
