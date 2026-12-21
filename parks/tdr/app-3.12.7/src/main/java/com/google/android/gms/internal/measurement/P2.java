package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class P2 implements Serializable, M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f27244a;

    P2(Object obj) {
        this.f27244a = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof P2)) {
            return false;
        }
        Object obj2 = this.f27244a;
        Object obj3 = ((P2) obj).f27244a;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27244a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f27244a + ")";
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Object zza() {
        return this.f27244a;
    }
}
