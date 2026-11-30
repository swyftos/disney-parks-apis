package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzof;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzii extends zzkl {
    public zzii(zzkk zzkkVar) {
        super(zzkkVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkl
    protected final boolean zze() {
        return false;
    }

    public final byte[] zza(zzao zzaoVar, String str) {
        zzkt next;
        List<zzkt> list;
        Bundle bundleZzb;
        com.google.android.gms.internal.measurement.zzcc.zzf.zza zzaVar;
        Bundle bundle;
        zzf zzfVar;
        com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar2;
        byte[] bArr;
        zzak zzakVarZza;
        long j;
        zzd();
        this.zzy.zzae();
        Preconditions.checkNotNull(zzaoVar);
        Preconditions.checkNotEmpty(str);
        if (!zzt().zze(str, zzaq.zzax)) {
            zzr().zzw().zza("Generating ScionPayload disabled. packageName", str);
            return new byte[0];
        }
        if (!"_iap".equals(zzaoVar.zza) && !"_iapx".equals(zzaoVar.zza)) {
            zzr().zzw().zza("Generating a payload for this event is not available. package_name, event_name", str, zzaoVar.zza);
            return null;
        }
        com.google.android.gms.internal.measurement.zzcc.zzf.zza zzaVarZzb = com.google.android.gms.internal.measurement.zzcc.zzf.zzb();
        zzi().zzf();
        try {
            zzf zzfVarZzb = zzi().zzb(str);
            if (zzfVarZzb == null) {
                zzr().zzw().zza("Log and bundle not available. package_name", str);
                byte[] bArr2 = new byte[0];
                zzi().zzh();
                return bArr2;
            }
            if (!zzfVarZzb.zzr()) {
                zzr().zzw().zza("Log and bundle disabled. package_name", str);
                byte[] bArr3 = new byte[0];
                zzi().zzh();
                return bArr3;
            }
            com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZza = com.google.android.gms.internal.measurement.zzcc.zzg.zzbf().zza(1).zza("android");
            if (!TextUtils.isEmpty(zzfVarZzb.zzc())) {
                zzaVarZza.zzf(zzfVarZzb.zzc());
            }
            if (!TextUtils.isEmpty(zzfVarZzb.zzn())) {
                zzaVarZza.zze(zzfVarZzb.zzn());
            }
            if (!TextUtils.isEmpty(zzfVarZzb.zzl())) {
                zzaVarZza.zzg(zzfVarZzb.zzl());
            }
            if (zzfVarZzb.zzm() != -2147483648L) {
                zzaVarZza.zzh((int) zzfVarZzb.zzm());
            }
            zzaVarZza.zzf(zzfVarZzb.zzo()).zzk(zzfVarZzb.zzq());
            if (zzoe.zzb() && zzt().zze(zzfVarZzb.zzc(), zzaq.zzbn)) {
                if (!TextUtils.isEmpty(zzfVarZzb.zze())) {
                    zzaVarZza.zzk(zzfVarZzb.zze());
                } else if (!TextUtils.isEmpty(zzfVarZzb.zzg())) {
                    zzaVarZza.zzp(zzfVarZzb.zzg());
                } else if (!TextUtils.isEmpty(zzfVarZzb.zzf())) {
                    zzaVarZza.zzo(zzfVarZzb.zzf());
                }
            } else if (!TextUtils.isEmpty(zzfVarZzb.zze())) {
                zzaVarZza.zzk(zzfVarZzb.zze());
            } else if (!TextUtils.isEmpty(zzfVarZzb.zzf())) {
                zzaVarZza.zzo(zzfVarZzb.zzf());
            }
            zzaVarZza.zzh(zzfVarZzb.zzp());
            if (this.zzy.zzab() && zzt().zzg(zzaVarZza.zzj())) {
                zzaVarZza.zzj();
                if (!TextUtils.isEmpty(null)) {
                    zzaVarZza.zzn(null);
                }
            }
            Pair<String, Boolean> pairZza = zzs().zza(zzfVarZzb.zzc());
            if (zzfVarZzb.zzaf() && pairZza != null && !TextUtils.isEmpty((CharSequence) pairZza.first)) {
                try {
                    zzaVarZza.zzh(zza((String) pairZza.first, Long.toString(zzaoVar.zzd)));
                    if (pairZza.second != null) {
                        zzaVarZza.zza(((Boolean) pairZza.second).booleanValue());
                    }
                } catch (SecurityException e) {
                    zzr().zzw().zza("Resettable device id encryption failed", e.getMessage());
                    byte[] bArr4 = new byte[0];
                    zzi().zzh();
                    return bArr4;
                }
            }
            zzl().zzaa();
            com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZzc = zzaVarZza.zzc(Build.MODEL);
            zzl().zzaa();
            zzaVarZzc.zzb(Build.VERSION.RELEASE).zzf((int) zzl().zzf()).zzd(zzl().zzg());
            try {
                zzaVarZza.zzi(zza(zzfVarZzb.zzd(), Long.toString(zzaoVar.zzd)));
                if (!TextUtils.isEmpty(zzfVarZzb.zzi())) {
                    zzaVarZza.zzl(zzfVarZzb.zzi());
                }
                String strZzc = zzfVarZzb.zzc();
                List<zzkt> listZza = zzi().zza(strZzc);
                Iterator<zzkt> it = listZza.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!"_lte".equals(next.zzc));
                if (next == null || next.zze == null) {
                    list = listZza;
                    zzkt zzktVar = new zzkt(strZzc, TtmlNode.TEXT_EMPHASIS_AUTO, "_lte", zzm().currentTimeMillis(), 0L);
                    list.add(zzktVar);
                    zzi().zza(zzktVar);
                } else {
                    list = listZza;
                }
                zzks zzksVarZzg = zzg();
                zzksVarZzg.zzr().zzx().zza("Checking account type status for ad personalization signals");
                if (zzksVarZzg.zzl().zzj()) {
                    String strZzc2 = zzfVarZzb.zzc();
                    if (zzfVarZzb.zzaf() && zzksVarZzg.zzj().zze(strZzc2)) {
                        zzksVarZzg.zzr().zzw().zza("Turning off ad personalization due to account type");
                        Iterator<zzkt> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if ("_npa".equals(it2.next().zzc)) {
                                it2.remove();
                                break;
                            }
                        }
                        list.add(new zzkt(strZzc2, TtmlNode.TEXT_EMPHASIS_AUTO, "_npa", zzksVarZzg.zzm().currentTimeMillis(), 1L));
                    }
                }
                com.google.android.gms.internal.measurement.zzcc.zzk[] zzkVarArr = new com.google.android.gms.internal.measurement.zzcc.zzk[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    com.google.android.gms.internal.measurement.zzcc.zzk.zza zzaVarZza2 = com.google.android.gms.internal.measurement.zzcc.zzk.zzj().zza(list.get(i).zzc).zza(list.get(i).zzd);
                    zzg().zza(zzaVarZza2, list.get(i).zze);
                    zzkVarArr[i] = (com.google.android.gms.internal.measurement.zzcc.zzk) ((com.google.android.gms.internal.measurement.zzib) zzaVarZza2.zzv());
                }
                zzaVarZza.zzb(Arrays.asList(zzkVarArr));
                if (zzof.zzb() && zzt().zza(zzaq.zzcn) && zzt().zza(zzaq.zzco)) {
                    zzfd zzfdVarZza = zzfd.zza(zzaoVar);
                    zzp().zza(zzfdVarZza.zzb, zzi().zzi(str));
                    zzp().zza(zzfdVarZza, zzt().zza(str));
                    bundleZzb = zzfdVarZza.zzb;
                } else {
                    bundleZzb = zzaoVar.zzb.zzb();
                }
                bundleZzb.putLong("_c", 1L);
                zzr().zzw().zza("Marking in-app purchase as real-time");
                bundleZzb.putLong("_r", 1L);
                bundleZzb.putString("_o", zzaoVar.zzc);
                if (zzp().zzf(zzaVarZza.zzj())) {
                    zzp().zza(bundleZzb, "_dbg", (Object) 1L);
                    zzp().zza(bundleZzb, "_r", (Object) 1L);
                }
                zzak zzakVarZza2 = zzi().zza(str, zzaoVar.zza);
                if (zzakVarZza2 == null) {
                    bundle = bundleZzb;
                    zzfVar = zzfVarZzb;
                    zzaVar = zzaVarZzb;
                    zzaVar2 = zzaVarZza;
                    bArr = null;
                    zzakVarZza = new zzak(str, zzaoVar.zza, 0L, 0L, zzaoVar.zzd, 0L, null, null, null, null);
                    j = 0;
                } else {
                    zzaVar = zzaVarZzb;
                    bundle = bundleZzb;
                    zzfVar = zzfVarZzb;
                    zzaVar2 = zzaVarZza;
                    bArr = null;
                    long j2 = zzakVarZza2.zzf;
                    zzakVarZza = zzakVarZza2.zza(zzaoVar.zzd);
                    j = j2;
                }
                zzak zzakVar = zzakVarZza;
                zzi().zza(zzakVar);
                zzal zzalVar = new zzal(this.zzy, zzaoVar.zzc, str, zzaoVar.zza, zzaoVar.zzd, j, bundle);
                com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVarZzb2 = com.google.android.gms.internal.measurement.zzcc.zzc.zzj().zza(zzalVar.zzc).zza(zzalVar.zzb).zzb(zzalVar.zzd);
                for (String str2 : zzalVar.zze) {
                    com.google.android.gms.internal.measurement.zzcc.zze.zza zzaVarZza3 = com.google.android.gms.internal.measurement.zzcc.zze.zzm().zza(str2);
                    zzg().zza(zzaVarZza3, zzalVar.zze.zza(str2));
                    zzaVarZzb2.zza(zzaVarZza3);
                }
                com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar3 = zzaVar2;
                zzaVar3.zza(zzaVarZzb2).zza(com.google.android.gms.internal.measurement.zzcc.zzh.zza().zza(com.google.android.gms.internal.measurement.zzcc.zzd.zza().zza(zzakVar.zzc).zza(zzaoVar.zza)));
                zzaVar3.zzc(e_().zza(zzfVar.zzc(), Collections.emptyList(), zzaVar3.zzd(), Long.valueOf(zzaVarZzb2.zzf()), Long.valueOf(zzaVarZzb2.zzf())));
                if (zzaVarZzb2.zze()) {
                    zzaVar3.zzb(zzaVarZzb2.zzf()).zzc(zzaVarZzb2.zzf());
                }
                long jZzk = zzfVar.zzk();
                if (jZzk != 0) {
                    zzaVar3.zze(jZzk);
                }
                long jZzj = zzfVar.zzj();
                if (jZzj != 0) {
                    zzaVar3.zzd(jZzj);
                } else if (jZzk != 0) {
                    zzaVar3.zzd(jZzk);
                }
                zzfVar.zzv();
                zzaVar3.zzg((int) zzfVar.zzs()).zzg(zzt().zzf()).zza(zzm().currentTimeMillis()).zzb(Boolean.TRUE.booleanValue());
                com.google.android.gms.internal.measurement.zzcc.zzf.zza zzaVar4 = zzaVar;
                zzaVar4.zza(zzaVar3);
                zzf zzfVar2 = zzfVar;
                zzfVar2.zza(zzaVar3.zzf());
                zzfVar2.zzb(zzaVar3.zzg());
                zzi().zza(zzfVar2);
                zzi().b_();
                zzi().zzh();
                try {
                    return zzg().zzc(((com.google.android.gms.internal.measurement.zzcc.zzf) ((com.google.android.gms.internal.measurement.zzib) zzaVar4.zzv())).zzbi());
                } catch (IOException e2) {
                    zzr().zzf().zza("Data loss. Failed to bundle and serialize. appId", zzez.zza(str), e2);
                    return bArr;
                }
            } catch (SecurityException e3) {
                zzr().zzw().zza("app instance id encryption failed", e3.getMessage());
                byte[] bArr5 = new byte[0];
                zzi().zzh();
                return bArr5;
            }
        } catch (Throwable th) {
            zzi().zzh();
            throw th;
        }
    }

    private static String zza(String str, String str2) {
        throw new SecurityException("This implementation should not be used.");
    }
}
