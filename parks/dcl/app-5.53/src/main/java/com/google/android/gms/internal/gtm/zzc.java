package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class zzc {

    public static final class zza extends zzrc<zza, C0053zza> implements zzsm {
        private static final zza zznv;
        private static volatile zzsu<zza> zznw;
        private int zznr;
        private int zzns = 1;
        private int zznt;
        private int zznu;

        public enum zzb implements zzrf {
            NO_CACHE(1),
            PRIVATE(2),
            PUBLIC(3);

            private static final zzrg<zzb> zzoa = new com.google.android.gms.internal.gtm.zze();
            private final int value;

            @Override // com.google.android.gms.internal.gtm.zzrf
            public final int zzc() {
                return this.value;
            }

            public static zzb zza(int i) {
                if (i == 1) {
                    return NO_CACHE;
                }
                if (i == 2) {
                    return PRIVATE;
                }
                if (i != 3) {
                    return null;
                }
                return PUBLIC;
            }

            public static zzrh zzd() {
                return zzf.zzoc;
            }

            zzb(int i) {
                this.value = i;
            }
        }

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.gtm.zzc$zza$zza, reason: collision with other inner class name */
        public static final class C0053zza extends zzrc.zza<zza, C0053zza> implements zzsm {
            private C0053zza() {
                super(zza.zznv);
            }

            /* synthetic */ C0053zza(com.google.android.gms.internal.gtm.zzd zzdVar) {
                this();
            }
        }

        @Override // com.google.android.gms.internal.gtm.zzrc
        protected final Object zza(int i, Object obj, Object obj2) {
            zzsu zzbVar;
            int i2 = com.google.android.gms.internal.gtm.zzd.zznq[i - 1];
            com.google.android.gms.internal.gtm.zzd zzdVar = null;
            switch (i2) {
                case 1:
                    return new zza();
                case 2:
                    return new C0053zza(zzdVar);
                case 3:
                    return zzrc.zza(zznv, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0000\u0002\u0004\u0001\u0003\u0004\u0002", new Object[]{"zznr", "zzns", zzb.zzd(), "zznt", "zznu"});
                case 4:
                    return zznv;
                case 5:
                    zzsu<zza> zzsuVar = zznw;
                    if (zzsuVar != null) {
                        return zzsuVar;
                    }
                    synchronized (zza.class) {
                        try {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzrc.zzb(zznv);
                                zznw = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return zzbVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzsu<zza> zza() {
            return (zzsu) zznv.zza(zzrc.zze.zzbax, (Object) null, (Object) null);
        }

        static {
            zza zzaVar = new zza();
            zznv = zzaVar;
            zzrc.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    public static final class zzb extends zzrc<zzb, zza> implements zzsm {
        private static volatile zzsu<zzb> zznw;
        private static final zzb zzoj;
        private int zznr;
        private int zzoe;
        private int zzof;
        private boolean zzog;
        private boolean zzoh;
        private byte zzoi = 2;
        private zzri zzod = zzrc.zzpf();

        private zzb() {
        }

        public static final class zza extends zzrc.zza<zzb, zza> implements zzsm {
            private zza() {
                super(zzb.zzoj);
            }

            /* synthetic */ zza(com.google.android.gms.internal.gtm.zzd zzdVar) {
                this();
            }
        }

        public final List<Integer> zze() {
            return this.zzod;
        }

        @Override // com.google.android.gms.internal.gtm.zzrc
        protected final Object zza(int i, Object obj, Object obj2) {
            zzsu zzbVar;
            com.google.android.gms.internal.gtm.zzd zzdVar = null;
            switch (com.google.android.gms.internal.gtm.zzd.zznq[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzdVar);
                case 3:
                    return zzrc.zza(zzoj, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0001\u0001\u0007\u0003\u0002Ԅ\u0000\u0003\u0016\u0004\u0004\u0001\u0006\u0007\u0002", new Object[]{"zznr", "zzoh", "zzoe", "zzod", "zzof", "zzog"});
                case 4:
                    return zzoj;
                case 5:
                    zzsu<zzb> zzsuVar = zznw;
                    if (zzsuVar != null) {
                        return zzsuVar;
                    }
                    synchronized (zzb.class) {
                        try {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzrc.zzb(zzoj);
                                zznw = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return zzbVar;
                case 6:
                    return Byte.valueOf(this.zzoi);
                case 7:
                    this.zzoi = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzsu<zzb> zza() {
            return (zzsu) zzoj.zza(zzrc.zze.zzbax, (Object) null, (Object) null);
        }

        static {
            zzb zzbVar = new zzb();
            zzoj = zzbVar;
            zzrc.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.gtm.zzc$zzc, reason: collision with other inner class name */
    public static final class C0054zzc extends zzrc<C0054zzc, zza> implements zzsm {
        private static volatile zzsu<C0054zzc> zznw;
        private static final C0054zzc zzop;
        private int zznr;
        private long zzol;
        private boolean zzon;
        private long zzoo;
        private String zzok = "";
        private long zzom = 2147483647L;

        private C0054zzc() {
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.gtm.zzc$zzc$zza */
        public static final class zza extends zzrc.zza<C0054zzc, zza> implements zzsm {
            private zza() {
                super(C0054zzc.zzop);
            }

            /* synthetic */ zza(com.google.android.gms.internal.gtm.zzd zzdVar) {
                this();
            }
        }

        public final boolean hasKey() {
            return (this.zznr & 1) != 0;
        }

        public final String getKey() {
            return this.zzok;
        }

        public final long zzg() {
            return this.zzol;
        }

        public final long zzh() {
            return this.zzom;
        }

        public final boolean zzi() {
            return this.zzon;
        }

        public final long zzj() {
            return this.zzoo;
        }

        @Override // com.google.android.gms.internal.gtm.zzrc
        protected final Object zza(int i, Object obj, Object obj2) {
            zzsu zzbVar;
            int i2 = com.google.android.gms.internal.gtm.zzd.zznq[i - 1];
            com.google.android.gms.internal.gtm.zzd zzdVar = null;
            switch (i2) {
                case 1:
                    return new C0054zzc();
                case 2:
                    return new zza(zzdVar);
                case 3:
                    return zzrc.zza(zzop, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\b\u0000\u0002\u0002\u0001\u0003\u0002\u0002\u0004\u0007\u0003\u0005\u0002\u0004", new Object[]{"zznr", "zzok", "zzol", "zzom", "zzon", "zzoo"});
                case 4:
                    return zzop;
                case 5:
                    zzsu<C0054zzc> zzsuVar = zznw;
                    if (zzsuVar != null) {
                        return zzsuVar;
                    }
                    synchronized (C0054zzc.class) {
                        try {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzrc.zzb(zzop);
                                zznw = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return zzbVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzsu<C0054zzc> zza() {
            return (zzsu) zzop.zza(zzrc.zze.zzbax, (Object) null, (Object) null);
        }

        static {
            C0054zzc c0054zzc = new C0054zzc();
            zzop = c0054zzc;
            zzrc.zza((Class<C0054zzc>) C0054zzc.class, c0054zzc);
        }
    }

    public static final class zzd extends zzrc<zzd, zza> implements zzsm {
        private static volatile zzsu<zzd> zznw;
        private static final zzd zzos;
        private int zznr;
        private byte zzoi = 2;
        private int zzoq;
        private int zzor;

        private zzd() {
        }

        public static final class zza extends zzrc.zza<zzd, zza> implements zzsm {
            private zza() {
                super(zzd.zzos);
            }

            /* synthetic */ zza(com.google.android.gms.internal.gtm.zzd zzdVar) {
                this();
            }
        }

        public final int zzl() {
            return this.zzoq;
        }

        public final int getValue() {
            return this.zzor;
        }

        @Override // com.google.android.gms.internal.gtm.zzrc
        protected final Object zza(int i, Object obj, Object obj2) {
            zzsu zzbVar;
            com.google.android.gms.internal.gtm.zzd zzdVar = null;
            switch (com.google.android.gms.internal.gtm.zzd.zznq[i - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzdVar);
                case 3:
                    return zzrc.zza(zzos, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Ԅ\u0000\u0002Ԅ\u0001", new Object[]{"zznr", "zzoq", "zzor"});
                case 4:
                    return zzos;
                case 5:
                    zzsu<zzd> zzsuVar = zznw;
                    if (zzsuVar != null) {
                        return zzsuVar;
                    }
                    synchronized (zzd.class) {
                        try {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzrc.zzb(zzos);
                                zznw = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return zzbVar;
                case 6:
                    return Byte.valueOf(this.zzoi);
                case 7:
                    this.zzoi = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzsu<zzd> zza() {
            return (zzsu) zzos.zza(zzrc.zze.zzbax, (Object) null, (Object) null);
        }

        static {
            zzd zzdVar = new zzd();
            zzos = zzdVar;
            zzrc.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    public static final class zze extends zzrc<zze, zza> implements zzsm {
        private static volatile zzsu<zze> zznw;
        private static final zze zzpd;
        private zzri zzot = zzrc.zzpf();
        private zzri zzou = zzrc.zzpf();
        private zzri zzov = zzrc.zzpf();
        private zzri zzow = zzrc.zzpf();
        private zzri zzox = zzrc.zzpf();
        private zzri zzoy = zzrc.zzpf();
        private zzri zzoz = zzrc.zzpf();
        private zzri zzpa = zzrc.zzpf();
        private zzri zzpb = zzrc.zzpf();
        private zzri zzpc = zzrc.zzpf();

        private zze() {
        }

        public static final class zza extends zzrc.zza<zze, zza> implements zzsm {
            private zza() {
                super(zze.zzpd);
            }

            /* synthetic */ zza(com.google.android.gms.internal.gtm.zzd zzdVar) {
                this();
            }
        }

        public final List<Integer> zzn() {
            return this.zzot;
        }

        public final List<Integer> zzo() {
            return this.zzou;
        }

        public final List<Integer> zzp() {
            return this.zzov;
        }

        public final List<Integer> zzq() {
            return this.zzow;
        }

        public final List<Integer> zzr() {
            return this.zzox;
        }

        public final List<Integer> zzs() {
            return this.zzoy;
        }

        public final List<Integer> zzt() {
            return this.zzoz;
        }

        public final List<Integer> zzu() {
            return this.zzpa;
        }

        public final List<Integer> zzv() {
            return this.zzpb;
        }

        public final List<Integer> zzw() {
            return this.zzpc;
        }

        @Override // com.google.android.gms.internal.gtm.zzrc
        protected final Object zza(int i, Object obj, Object obj2) {
            zzsu zzbVar;
            int i2 = com.google.android.gms.internal.gtm.zzd.zznq[i - 1];
            com.google.android.gms.internal.gtm.zzd zzdVar = null;
            switch (i2) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzdVar);
                case 3:
                    return zzrc.zza(zzpd, "\u0001\n\u0000\u0000\u0001\n\n\u0000\n\u0000\u0001\u0016\u0002\u0016\u0003\u0016\u0004\u0016\u0005\u0016\u0006\u0016\u0007\u0016\b\u0016\t\u0016\n\u0016", new Object[]{"zzot", "zzou", "zzov", "zzow", "zzox", "zzoy", "zzoz", "zzpa", "zzpb", "zzpc"});
                case 4:
                    return zzpd;
                case 5:
                    zzsu<zze> zzsuVar = zznw;
                    if (zzsuVar != null) {
                        return zzsuVar;
                    }
                    synchronized (zze.class) {
                        try {
                            zzbVar = zznw;
                            if (zzbVar == null) {
                                zzbVar = new zzrc.zzb(zzpd);
                                zznw = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return zzbVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static zzsu<zze> zza() {
            return (zzsu) zzpd.zza(zzrc.zze.zzbax, (Object) null, (Object) null);
        }

        static {
            zze zzeVar = new zze();
            zzpd = zzeVar;
            zzrc.zza((Class<zze>) zze.class, zzeVar);
        }
    }
}
