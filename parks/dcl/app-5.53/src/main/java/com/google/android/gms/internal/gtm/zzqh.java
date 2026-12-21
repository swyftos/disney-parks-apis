package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzqh implements zzsy {
    private int tag;
    private final zzqe zzawp;
    private int zzawq;
    private int zzawr = 0;

    public static zzqh zza(zzqe zzqeVar) {
        zzqh zzqhVar = zzqeVar.zzawi;
        return zzqhVar != null ? zzqhVar : new zzqh(zzqeVar);
    }

    private zzqh(zzqe zzqeVar) {
        zzqe zzqeVar2 = (zzqe) zzre.zza(zzqeVar, "input");
        this.zzawp = zzqeVar2;
        zzqeVar2.zzawi = this;
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zzog() throws IOException {
        int i = this.zzawr;
        if (i != 0) {
            this.tag = i;
            this.zzawr = 0;
        } else {
            this.tag = this.zzawp.zzni();
        }
        int i2 = this.tag;
        return (i2 == 0 || i2 == this.zzawq) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int getTag() {
        return this.tag;
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final boolean zzoh() throws IOException {
        int i;
        if (this.zzawp.zzny() || (i = this.tag) == this.zzawq) {
            return false;
        }
        return this.zzawp.zzao(i);
    }

    private final void zzat(int i) throws IOException {
        if ((this.tag & 7) != i) {
            throw zzrk.zzpt();
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final double readDouble() throws IOException {
        zzat(1);
        return this.zzawp.readDouble();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final float readFloat() throws IOException {
        zzat(5);
        return this.zzawp.readFloat();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final long zznj() throws IOException {
        zzat(0);
        return this.zzawp.zznj();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final long zznk() throws IOException {
        zzat(0);
        return this.zzawp.zznk();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zznl() throws IOException {
        zzat(0);
        return this.zzawp.zznl();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final long zznm() throws IOException {
        zzat(1);
        return this.zzawp.zznm();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zznn() throws IOException {
        zzat(5);
        return this.zzawp.zznn();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final boolean zzno() throws IOException {
        zzat(0);
        return this.zzawp.zzno();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final String readString() throws IOException {
        zzat(2);
        return this.zzawp.readString();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final String zznp() throws IOException {
        zzat(2);
        return this.zzawp.zznp();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final <T> T zza(zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        zzat(2);
        return (T) zzc(zzszVar, zzqpVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final <T> T zzb(zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        zzat(3);
        return (T) zzd(zzszVar, zzqpVar);
    }

    private final <T> T zzc(zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        int iZznr = this.zzawp.zznr();
        zzqe zzqeVar = this.zzawp;
        if (zzqeVar.zzawf >= zzqeVar.zzawg) {
            throw zzrk.zzpu();
        }
        int iZzaq = zzqeVar.zzaq(iZznr);
        T tNewInstance = zzszVar.newInstance();
        this.zzawp.zzawf++;
        zzszVar.zza(tNewInstance, this, zzqpVar);
        zzszVar.zzt(tNewInstance);
        this.zzawp.zzan(0);
        zzqe zzqeVar2 = this.zzawp;
        zzqeVar2.zzawf--;
        zzqeVar2.zzar(iZzaq);
        return tNewInstance;
    }

    private final <T> T zzd(zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        int i = this.zzawq;
        this.zzawq = ((this.tag >>> 3) << 3) | 4;
        try {
            T tNewInstance = zzszVar.newInstance();
            zzszVar.zza(tNewInstance, this, zzqpVar);
            zzszVar.zzt(tNewInstance);
            if (this.tag != this.zzawq) {
                throw zzrk.zzpv();
            }
            this.zzawq = i;
            return tNewInstance;
        } catch (Throwable th) {
            this.zzawq = i;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final zzps zznq() throws IOException {
        zzat(2);
        return this.zzawp.zznq();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zznr() throws IOException {
        zzat(0);
        return this.zzawp.zznr();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zzns() throws IOException {
        zzat(0);
        return this.zzawp.zzns();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zznt() throws IOException {
        zzat(5);
        return this.zzawp.zznt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final long zznu() throws IOException {
        zzat(1);
        return this.zzawp.zznu();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final int zznv() throws IOException {
        zzat(0);
        return this.zzawp.zznv();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final long zznw() throws IOException {
        zzat(0);
        return this.zzawp.zznw();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzg(List<Double> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzqm) {
            zzqm zzqmVar = (zzqm) list;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    zzqmVar.zzd(this.zzawp.readDouble());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzau(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzqmVar.zzd(this.zzawp.readDouble());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                list.add(Double.valueOf(this.zzawp.readDouble()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzau(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Double.valueOf(this.zzawp.readDouble()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzh(List<Float> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzqz) {
            zzqz zzqzVar = (zzqz) list;
            int i = this.tag & 7;
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzav(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzqzVar.zzc(this.zzawp.readFloat());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            if (i == 5) {
                do {
                    zzqzVar.zzc(this.zzawp.readFloat());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzav(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Float.valueOf(this.zzawp.readFloat()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        if (i2 == 5) {
            do {
                list.add(Float.valueOf(this.zzawp.readFloat()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzi(List<Long> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzry) {
            zzry zzryVar = (zzry) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzryVar.zzaa(this.zzawp.zznj());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzryVar.zzaa(this.zzawp.zznj());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(this.zzawp.zznj()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Long.valueOf(this.zzawp.zznj()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzj(List<Long> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzry) {
            zzry zzryVar = (zzry) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzryVar.zzaa(this.zzawp.zznk());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzryVar.zzaa(this.zzawp.zznk());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(this.zzawp.zznk()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Long.valueOf(this.zzawp.zznk()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzk(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzrdVar.zzbm(this.zzawp.zznl());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzrdVar.zzbm(this.zzawp.zznl());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(this.zzawp.zznl()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Integer.valueOf(this.zzawp.zznl()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzl(List<Long> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzry) {
            zzry zzryVar = (zzry) list;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    zzryVar.zzaa(this.zzawp.zznm());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzau(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzryVar.zzaa(this.zzawp.zznm());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                list.add(Long.valueOf(this.zzawp.zznm()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzau(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Long.valueOf(this.zzawp.zznm()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzm(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzav(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzrdVar.zzbm(this.zzawp.zznn());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            if (i == 5) {
                do {
                    zzrdVar.zzbm(this.zzawp.zznn());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzav(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Integer.valueOf(this.zzawp.zznn()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        if (i2 == 5) {
            do {
                list.add(Integer.valueOf(this.zzawp.zznn()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzn(List<Boolean> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzpq) {
            zzpq zzpqVar = (zzpq) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzpqVar.addBoolean(this.zzawp.zzno());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzpqVar.addBoolean(this.zzawp.zzno());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Boolean.valueOf(this.zzawp.zzno()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Boolean.valueOf(this.zzawp.zzno()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void readStringList(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzo(List<String> list) throws IOException {
        zza(list, true);
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int iZzni;
        int iZzni2;
        if ((this.tag & 7) != 2) {
            throw zzrk.zzpt();
        }
        if ((list instanceof zzrt) && !z) {
            zzrt zzrtVar = (zzrt) list;
            do {
                zzrtVar.zzc(zznq());
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni2 = this.zzawp.zzni();
                }
            } while (iZzni2 == this.tag);
            this.zzawr = iZzni2;
            return;
        }
        do {
            list.add(z ? zznp() : readString());
            if (this.zzawp.zzny()) {
                return;
            } else {
                iZzni = this.zzawp.zzni();
            }
        } while (iZzni == this.tag);
        this.zzawr = iZzni;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzsy
    public final <T> void zza(List<T> list, zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        int iZzni;
        int i = this.tag;
        if ((i & 7) != 2) {
            throw zzrk.zzpt();
        }
        do {
            list.add(zzc(zzszVar, zzqpVar));
            if (this.zzawp.zzny() || this.zzawr != 0) {
                return;
            } else {
                iZzni = this.zzawp.zzni();
            }
        } while (iZzni == i);
        this.zzawr = iZzni;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzsy
    public final <T> void zzb(List<T> list, zzsz<T> zzszVar, zzqp zzqpVar) throws IOException {
        int iZzni;
        int i = this.tag;
        if ((i & 7) != 3) {
            throw zzrk.zzpt();
        }
        do {
            list.add(zzd(zzszVar, zzqpVar));
            if (this.zzawp.zzny() || this.zzawr != 0) {
                return;
            } else {
                iZzni = this.zzawp.zzni();
            }
        } while (iZzni == i);
        this.zzawr = iZzni;
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzp(List<zzps> list) throws IOException {
        int iZzni;
        if ((this.tag & 7) != 2) {
            throw zzrk.zzpt();
        }
        do {
            list.add(zznq());
            if (this.zzawp.zzny()) {
                return;
            } else {
                iZzni = this.zzawp.zzni();
            }
        } while (iZzni == this.tag);
        this.zzawr = iZzni;
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzq(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzrdVar.zzbm(this.zzawp.zznr());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzrdVar.zzbm(this.zzawp.zznr());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(this.zzawp.zznr()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Integer.valueOf(this.zzawp.zznr()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzr(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzrdVar.zzbm(this.zzawp.zzns());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzrdVar.zzbm(this.zzawp.zzns());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(this.zzawp.zzns()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Integer.valueOf(this.zzawp.zzns()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzs(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzav(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzrdVar.zzbm(this.zzawp.zznt());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            if (i == 5) {
                do {
                    zzrdVar.zzbm(this.zzawp.zznt());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzav(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Integer.valueOf(this.zzawp.zznt()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        if (i2 == 5) {
            do {
                list.add(Integer.valueOf(this.zzawp.zznt()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzt(List<Long> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzry) {
            zzry zzryVar = (zzry) list;
            int i = this.tag & 7;
            if (i == 1) {
                do {
                    zzryVar.zzaa(this.zzawp.zznu());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznr = this.zzawp.zznr();
                zzau(iZznr);
                int iZznz = this.zzawp.zznz() + iZznr;
                do {
                    zzryVar.zzaa(this.zzawp.zznu());
                } while (this.zzawp.zznz() < iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 1) {
            do {
                list.add(Long.valueOf(this.zzawp.zznu()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznr2 = this.zzawp.zznr();
            zzau(iZznr2);
            int iZznz2 = this.zzawp.zznz() + iZznr2;
            do {
                list.add(Long.valueOf(this.zzawp.zznu()));
            } while (this.zzawp.zznz() < iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzu(List<Integer> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzrd) {
            zzrd zzrdVar = (zzrd) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzrdVar.zzbm(this.zzawp.zznv());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzrdVar.zzbm(this.zzawp.zznv());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Integer.valueOf(this.zzawp.zznv()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Integer.valueOf(this.zzawp.zznv()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    @Override // com.google.android.gms.internal.gtm.zzsy
    public final void zzv(List<Long> list) throws IOException {
        int iZzni;
        int iZzni2;
        if (list instanceof zzry) {
            zzry zzryVar = (zzry) list;
            int i = this.tag & 7;
            if (i == 0) {
                do {
                    zzryVar.zzaa(this.zzawp.zznw());
                    if (this.zzawp.zzny()) {
                        return;
                    } else {
                        iZzni2 = this.zzawp.zzni();
                    }
                } while (iZzni2 == this.tag);
                this.zzawr = iZzni2;
                return;
            }
            if (i == 2) {
                int iZznz = this.zzawp.zznz() + this.zzawp.zznr();
                do {
                    zzryVar.zzaa(this.zzawp.zznw());
                } while (this.zzawp.zznz() < iZznz);
                zzaw(iZznz);
                return;
            }
            throw zzrk.zzpt();
        }
        int i2 = this.tag & 7;
        if (i2 == 0) {
            do {
                list.add(Long.valueOf(this.zzawp.zznw()));
                if (this.zzawp.zzny()) {
                    return;
                } else {
                    iZzni = this.zzawp.zzni();
                }
            } while (iZzni == this.tag);
            this.zzawr = iZzni;
            return;
        }
        if (i2 == 2) {
            int iZznz2 = this.zzawp.zznz() + this.zzawp.zznr();
            do {
                list.add(Long.valueOf(this.zzawp.zznw()));
            } while (this.zzawp.zznz() < iZznz2);
            zzaw(iZznz2);
            return;
        }
        throw zzrk.zzpt();
    }

    private static void zzau(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzrk.zzpv();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.gtm.zzsy
    public final <K, V> void zza(Map<K, V> map, zzsd<K, V> zzsdVar, zzqp zzqpVar) throws IOException {
        zzat(2);
        int iZzaq = this.zzawp.zzaq(this.zzawp.zznr());
        Object objZza = zzsdVar.zzbcq;
        Object objZza2 = zzsdVar.zzbcs;
        while (true) {
            try {
                int iZzog = zzog();
                if (iZzog == Integer.MAX_VALUE || this.zzawp.zzny()) {
                    break;
                }
                if (iZzog == 1) {
                    objZza = zza(zzsdVar.zzbcp, (Class<?>) null, (zzqp) null);
                } else if (iZzog == 2) {
                    objZza2 = zza(zzsdVar.zzbcr, zzsdVar.zzbcs.getClass(), zzqpVar);
                } else {
                    try {
                        if (!zzoh()) {
                            throw new zzrk("Unable to parse map entry.");
                        }
                    } catch (zzrl unused) {
                        if (!zzoh()) {
                            throw new zzrk("Unable to parse map entry.");
                        }
                    }
                }
            } catch (Throwable th) {
                this.zzawp.zzar(iZzaq);
                throw th;
            }
        }
        map.put(objZza, objZza2);
        this.zzawp.zzar(iZzaq);
    }

    private final Object zza(zzug zzugVar, Class<?> cls, zzqp zzqpVar) throws IOException {
        switch (zzqi.zzaws[zzugVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzno());
            case 2:
                return zznq();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(zzns());
            case 5:
                return Integer.valueOf(zznn());
            case 6:
                return Long.valueOf(zznm());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(zznl());
            case 9:
                return Long.valueOf(zznk());
            case 10:
                zzat(2);
                return zzc(zzsw.zzqs().zzi(cls), zzqpVar);
            case 11:
                return Integer.valueOf(zznt());
            case 12:
                return Long.valueOf(zznu());
            case 13:
                return Integer.valueOf(zznv());
            case 14:
                return Long.valueOf(zznw());
            case 15:
                return zznp();
            case 16:
                return Integer.valueOf(zznr());
            case 17:
                return Long.valueOf(zznj());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static void zzav(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzrk.zzpv();
        }
    }

    private final void zzaw(int i) throws IOException {
        if (this.zzawp.zznz() != i) {
            throw zzrk.zzpp();
        }
    }
}
