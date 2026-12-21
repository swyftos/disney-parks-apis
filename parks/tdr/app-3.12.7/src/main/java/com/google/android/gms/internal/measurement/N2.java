package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class N2 implements Serializable, M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final M2 f27232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f27233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object f27234c;

    N2(M2 m10) {
        m10.getClass();
        this.f27232a = m10;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (this.f27233b) {
            obj = "<supplier that returned " + this.f27234c + ">";
        } else {
            obj = this.f27232a;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Object zza() {
        if (!this.f27233b) {
            synchronized (this) {
                try {
                    if (!this.f27233b) {
                        Object objZza = this.f27232a.zza();
                        this.f27234c = objZza;
                        this.f27233b = true;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f27234c;
    }
}
