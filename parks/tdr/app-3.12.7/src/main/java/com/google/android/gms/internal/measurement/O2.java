package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class O2 implements M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile M2 f27237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f27238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f27239c;

    O2(M2 m10) {
        m10.getClass();
        this.f27237a = m10;
    }

    public final String toString() {
        Object obj = this.f27237a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f27239c + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.M2
    public final Object zza() {
        if (!this.f27238b) {
            synchronized (this) {
                try {
                    if (!this.f27238b) {
                        M2 m10 = this.f27237a;
                        m10.getClass();
                        Object objZza = m10.zza();
                        this.f27239c = objZza;
                        this.f27238b = true;
                        this.f27237a = null;
                        return objZza;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f27239c;
    }
}
