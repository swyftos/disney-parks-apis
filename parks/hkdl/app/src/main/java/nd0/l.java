package nd0;

import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzfr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzft;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwe;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzws;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l extends com.google.mlkit.common.sdkinternal.f {
    private static final rd0.d j = rd0.d.b();
    static boolean k = true;
    private final kd0.b d;
    private final m e;
    private final zzwp f;
    private final zzwr g;
    private final rd0.a h = new rd0.a();
    private boolean i;

    public l(com.google.mlkit.common.sdkinternal.i iVar, kd0.b bVar, m mVar, zzwp zzwpVar) {
        Preconditions.checkNotNull(iVar, "MlKitContext can not be null");
        Preconditions.checkNotNull(bVar, "BarcodeScannerOptions can not be null");
        this.d = bVar;
        this.e = mVar;
        this.f = zzwpVar;
        this.g = zzwr.zza(iVar.b());
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [nd0.k] */
    private final void m(final zzrb zzrbVar, long j2, final qd0.a aVar, List list) {
        final zzcp zzcpVar = new zzcp();
        final zzcp zzcpVar2 = new zzcp();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ld0.a aVar2 = (ld0.a) it.next();
                zzcpVar.zzd(b.a(aVar2.b()));
                zzcpVar2.zzd(b.b(aVar2.d()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.zzf(new zzwo() { // from class: nd0.j
            public final zzwe zza() {
                return this.a.j(jElapsedRealtime, zzrbVar, zzcpVar, zzcpVar2, aVar);
            }
        }, zzrc.zzj);
        zzfr zzfrVar = new zzfr();
        zzfrVar.zze(zzrbVar);
        zzfrVar.zzf(Boolean.valueOf(k));
        zzfrVar.zzg(b.c(this.d));
        zzfrVar.zzc(zzcpVar.zzf());
        zzfrVar.zzd(zzcpVar2.zzf());
        com.google.mlkit.common.sdkinternal.g.d().execute(new zzwn(this.f, zzrc.zzbe, zzfrVar.zzh(), jElapsedRealtime, (k) new Object() { // from class: nd0.k
            public final zzwe a(Object obj, int i, zzqd zzqdVar) {
                return this.a.k((zzft) obj, i, zzqdVar);
            }
        }));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.zzc(true != this.i ? 24301 : 24302, zzrbVar.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void b() throws fd0.a {
        this.i = this.e.zzc();
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void d() {
        try {
            this.e.zzb();
            k = true;
            zzrd zzrdVar = new zzrd();
            zzra zzraVar = this.i ? zzra.zzc : zzra.zzb;
            zzwp zzwpVar = this.f;
            zzrdVar.zze(zzraVar);
            zzrp zzrpVar = new zzrp();
            zzrpVar.zzi(b.c(this.d));
            zzrdVar.zzg(zzrpVar.zzj());
            zzwpVar.zzd(zzws.zzf(zzrdVar), zzrc.zzl);
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ zzwe j(long j2, zzrb zzrbVar, zzcp zzcpVar, zzcp zzcpVar2, qd0.a aVar) {
        zzqi zzqiVar;
        zzrp zzrpVar = new zzrp();
        zzqo zzqoVar = new zzqo();
        zzqoVar.zzc(Long.valueOf(j2));
        zzqoVar.zzd(zzrbVar);
        zzqoVar.zze(Boolean.valueOf(k));
        Boolean bool = Boolean.TRUE;
        zzqoVar.zza(bool);
        zzqoVar.zzb(bool);
        zzrpVar.zzh(zzqoVar.zzf());
        zzrpVar.zzi(b.c(this.d));
        zzrpVar.zze(zzcpVar.zzf());
        zzrpVar.zzf(zzcpVar2.zzf());
        int iE = aVar.e();
        int iC = j.c(aVar);
        zzqh zzqhVar = new zzqh();
        if (iE == -1) {
            zzqiVar = zzqi.zzg;
        } else if (iE == 35) {
            zzqiVar = zzqi.zze;
        } else if (iE == 842094169) {
            zzqiVar = zzqi.zzd;
        } else if (iE != 16) {
            zzqiVar = iE != 17 ? zzqi.zza : zzqi.zzc;
        } else {
            zzqiVar = zzqi.zzb;
        }
        zzqhVar.zza(zzqiVar);
        zzqhVar.zzb(Integer.valueOf(iC));
        zzrpVar.zzg(zzqhVar.zzd());
        zzrd zzrdVar = new zzrd();
        zzrdVar.zze(this.i ? zzra.zzc : zzra.zzb);
        zzrdVar.zzg(zzrpVar.zzj());
        return zzws.zzf(zzrdVar);
    }

    final /* synthetic */ zzwe k(zzft zzftVar, int i, zzqd zzqdVar) {
        zzrd zzrdVar = new zzrd();
        zzrdVar.zze(this.i ? zzra.zzc : zzra.zzb);
        zzfq zzfqVar = new zzfq();
        zzfqVar.zza(Integer.valueOf(i));
        zzfqVar.zzc(zzftVar);
        zzfqVar.zzb(zzqdVar);
        zzrdVar.zzd(zzfqVar.zze());
        return zzws.zzf(zzrdVar);
    }

    @Override // com.google.mlkit.common.sdkinternal.f
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized List i(qd0.a aVar) throws Throwable {
        l lVar;
        qd0.a aVar2;
        try {
            try {
                rd0.a aVar3 = this.h;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                aVar3.a(aVar);
                try {
                    List listA = this.e.a(aVar);
                    lVar = this;
                    aVar2 = aVar;
                    try {
                        lVar.m(zzrb.zza, jElapsedRealtime, aVar2, listA);
                        k = false;
                        return listA;
                    } catch (fd0.a e) {
                        e = e;
                        fd0.a aVar4 = e;
                        lVar.m(aVar4.a() == 14 ? zzrb.zzk : zzrb.zzab, jElapsedRealtime, aVar2, null);
                        throw aVar4;
                    }
                } catch (fd0.a e2) {
                    e = e2;
                    lVar = this;
                    aVar2 = aVar;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }
}
