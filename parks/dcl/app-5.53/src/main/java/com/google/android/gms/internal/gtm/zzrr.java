package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class zzrr {
    private static final zzqp zzavr = zzqp.zzoq();
    private zzps zzbcb;
    private volatile zzsk zzbcc;
    private volatile zzps zzbcd;

    public int hashCode() {
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzrr)) {
            return false;
        }
        zzrr zzrrVar = (zzrr) obj;
        zzsk zzskVar = this.zzbcc;
        zzsk zzskVar2 = zzrrVar.zzbcc;
        if (zzskVar == null && zzskVar2 == null) {
            return zzmv().equals(zzrrVar.zzmv());
        }
        if (zzskVar != null && zzskVar2 != null) {
            return zzskVar.equals(zzskVar2);
        }
        if (zzskVar != null) {
            return zzskVar.equals(zzrrVar.zzh(zzskVar.zzpi()));
        }
        return zzh(zzskVar2.zzpi()).equals(zzskVar2);
    }

    private final zzsk zzh(zzsk zzskVar) {
        if (this.zzbcc == null) {
            synchronized (this) {
                try {
                    if (this.zzbcc == null) {
                        try {
                            this.zzbcc = zzskVar;
                            this.zzbcd = zzps.zzavx;
                        } catch (zzrk unused) {
                            this.zzbcc = zzskVar;
                            this.zzbcd = zzps.zzavx;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzbcc;
    }

    public final zzsk zzi(zzsk zzskVar) {
        zzsk zzskVar2 = this.zzbcc;
        this.zzbcb = null;
        this.zzbcd = null;
        this.zzbcc = zzskVar;
        return zzskVar2;
    }

    public final int zzpe() {
        if (this.zzbcd != null) {
            return this.zzbcd.size();
        }
        if (this.zzbcc != null) {
            return this.zzbcc.zzpe();
        }
        return 0;
    }

    public final zzps zzmv() {
        if (this.zzbcd != null) {
            return this.zzbcd;
        }
        synchronized (this) {
            try {
                if (this.zzbcd != null) {
                    return this.zzbcd;
                }
                if (this.zzbcc == null) {
                    this.zzbcd = zzps.zzavx;
                } else {
                    this.zzbcd = this.zzbcc.zzmv();
                }
                return this.zzbcd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
