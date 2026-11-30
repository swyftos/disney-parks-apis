package com.google.android.recaptcha.internal;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzxp extends zzsn implements zztt {
    private static final zzxp zzb;
    private static volatile zzua zzd;
    private zzqm zze;
    private String zzf;
    private long zzg;
    private zzqm zzh;
    private String zzi;
    private String zzj;

    static {
        zzxp zzxpVar = new zzxp();
        zzb = zzxpVar;
        zzsn.zzI(zzxp.class, zzxpVar);
    }

    private zzxp() {
        zzqm zzqmVar = zzqm.zzb;
        this.zze = zzqmVar;
        this.zzf = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        this.zzh = zzqmVar;
        this.zzi = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        this.zzj = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
    }

    public static zzxp zzk() {
        return zzb;
    }

    public final long zzf() {
        return this.zzg;
    }

    public final zzqm zzg() {
        return this.zzh;
    }

    @Override // com.google.android.recaptcha.internal.zzsn
    protected final Object zzh(int i, Object obj, Object obj2) {
        zzua zzsiVar;
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzsn.zzF(zzb, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003\u0002\u0004\n\u0005Ȉ\u0006Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzxp();
        }
        zzyc zzycVar = null;
        if (i2 == 4) {
            return new zzxo(zzycVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            throw null;
        }
        zzua zzuaVar = zzd;
        if (zzuaVar != null) {
            return zzuaVar;
        }
        synchronized (zzxp.class) {
            try {
                zzsiVar = zzd;
                if (zzsiVar == null) {
                    zzsiVar = new zzsi(zzb);
                    zzd = zzsiVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzsiVar;
    }

    public final zzqm zzi() {
        return this.zze;
    }

    public final String zzl() {
        return this.zzf;
    }
}
