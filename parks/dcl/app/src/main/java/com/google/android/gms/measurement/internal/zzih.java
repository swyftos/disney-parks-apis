package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlm;
import com.google.android.gms.internal.measurement.zzlr;
import com.twilio.voice.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: classes5.dex */
final class zzih extends zzkg {
    public zzih(zzkj zzkjVar) {
        super(zzkjVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkg
    protected final boolean zze() {
        return false;
    }

    public final byte[] zza(zzao zzaoVar, String str) {
        com.google.android.gms.internal.measurement.zzcb.zzf.zza zzaVar;
        zzks next;
        zzf zzfVar;
        com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVar2;
        Bundle bundleZzb;
        Bundle bundle;
        com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVar3;
        zzf zzfVar2;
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
        com.google.android.gms.internal.measurement.zzcb.zzf.zza zzaVarZzb = com.google.android.gms.internal.measurement.zzcb.zzf.zzb();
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
            com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVarZza = com.google.android.gms.internal.measurement.zzcb.zzg.zzbf().zza(1).zza(Constants.PLATFORM_ANDROID);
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
            if (zzlm.zzb() && zzt().zze(zzfVarZzb.zzc(), zzaq.zzbn)) {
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
            if (!zzfVarZzb.zzaf() || pairZza == null || TextUtils.isEmpty((CharSequence) pairZza.first)) {
                zzaVar = zzaVarZzb;
            } else {
                try {
                    zzaVar = zzaVarZzb;
                    zzaVarZza.zzh(zza((String) pairZza.first, Long.toString(zzaoVar.zzd)));
                    Object obj = pairZza.second;
                    if (obj != null) {
                        zzaVarZza.zza(((Boolean) obj).booleanValue());
                    }
                } catch (SecurityException e) {
                    zzr().zzw().zza("Resettable device id encryption failed", e.getMessage());
                    byte[] bArr4 = new byte[0];
                    zzi().zzh();
                    return bArr4;
                }
            }
            zzl().zzaa();
            com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVarZzc = zzaVarZza.zzc(Build.MODEL);
            zzl().zzaa();
            zzaVarZzc.zzb(Build.VERSION.RELEASE).zzf((int) zzl().zzf()).zzd(zzl().zzg());
            try {
                zzaVarZza.zzi(zza(zzfVarZzb.zzd(), Long.toString(zzaoVar.zzd)));
                if (!TextUtils.isEmpty(zzfVarZzb.zzi())) {
                    zzaVarZza.zzl(zzfVarZzb.zzi());
                }
                String strZzc = zzfVarZzb.zzc();
                List<zzks> listZza = zzi().zza(strZzc);
                Iterator<zzks> it = listZza.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!"_lte".equals(next.zzc));
                if (next == null || next.zze == null) {
                    zzks zzksVar = new zzks(strZzc, PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_lte", zzm().currentTimeMillis(), 0L);
                    listZza.add(zzksVar);
                    zzi().zza(zzksVar);
                }
                zzkn zzknVarZzg = zzg();
                zzknVarZzg.zzr().zzx().zza("Checking account type status for ad personalization signals");
                if (zzknVarZzg.zzl().zzj()) {
                    String strZzc2 = zzfVarZzb.zzc();
                    if (zzfVarZzb.zzaf() && zzknVarZzg.zzj().zze(strZzc2)) {
                        zzknVarZzg.zzr().zzw().zza("Turning off ad personalization due to account type");
                        Iterator<zzks> it2 = listZza.iterator();
                        while (it2.hasNext()) {
                            if ("_npa".equals(it2.next().zzc)) {
                                it2.remove();
                                break;
                            }
                        }
                        zzaVar2 = zzaVarZza;
                        zzfVar = zzfVarZzb;
                        listZza.add(new zzks(strZzc2, PushTemplateConstants.DefaultValues.AUTO_CAROUSEL_MODE, "_npa", zzknVarZzg.zzm().currentTimeMillis(), 1L));
                    } else {
                        zzfVar = zzfVarZzb;
                        zzaVar2 = zzaVarZza;
                    }
                } else {
                    zzfVar = zzfVarZzb;
                    zzaVar2 = zzaVarZza;
                }
                com.google.android.gms.internal.measurement.zzcb.zzk[] zzkVarArr = new com.google.android.gms.internal.measurement.zzcb.zzk[listZza.size()];
                for (int i = 0; i < listZza.size(); i++) {
                    com.google.android.gms.internal.measurement.zzcb.zzk.zza zzaVarZza2 = com.google.android.gms.internal.measurement.zzcb.zzk.zzj().zza(listZza.get(i).zzc).zza(listZza.get(i).zzd);
                    zzg().zza(zzaVarZza2, listZza.get(i).zze);
                    zzkVarArr[i] = (com.google.android.gms.internal.measurement.zzcb.zzk) ((com.google.android.gms.internal.measurement.zzfo) zzaVarZza2.zzv());
                }
                zzaVar2.zzb(Arrays.asList(zzkVarArr));
                if (zzlr.zzb() && zzt().zza(zzaq.zzcn) && zzt().zza(zzaq.zzco)) {
                    zzey zzeyVarZza = zzey.zza(zzaoVar);
                    zzp().zza(zzeyVarZza.zzb, zzi().zzi(str));
                    zzp().zza(zzeyVarZza, zzt().zza(str));
                    bundleZzb = zzeyVarZza.zzb;
                } else {
                    bundleZzb = zzaoVar.zzb.zzb();
                }
                bundleZzb.putLong("_c", 1L);
                zzr().zzw().zza("Marking in-app purchase as real-time");
                bundleZzb.putLong("_r", 1L);
                bundleZzb.putString("_o", zzaoVar.zzc);
                if (zzp().zzf(zzaVar2.zzj())) {
                    zzp().zza(bundleZzb, "_dbg", (Object) 1L);
                    zzp().zza(bundleZzb, "_r", (Object) 1L);
                }
                zzak zzakVarZza2 = zzi().zza(str, zzaoVar.zza);
                if (zzakVarZza2 == null) {
                    bundle = bundleZzb;
                    zzfVar2 = zzfVar;
                    bArr = null;
                    zzaVar3 = zzaVar2;
                    zzakVarZza = new zzak(str, zzaoVar.zza, 0L, 0L, zzaoVar.zzd, 0L, null, null, null, null);
                    j = 0;
                } else {
                    bundle = bundleZzb;
                    zzaVar3 = zzaVar2;
                    zzfVar2 = zzfVar;
                    bArr = null;
                    long j2 = zzakVarZza2.zzf;
                    zzakVarZza = zzakVarZza2.zza(zzaoVar.zzd);
                    j = j2;
                }
                zzak zzakVar = zzakVarZza;
                zzi().zza(zzakVar);
                zzal zzalVar = new zzal(this.zzy, zzaoVar.zzc, str, zzaoVar.zza, zzaoVar.zzd, j, bundle);
                com.google.android.gms.internal.measurement.zzcb.zzc.zza zzaVarZzb2 = com.google.android.gms.internal.measurement.zzcb.zzc.zzj().zza(zzalVar.zzc).zza(zzalVar.zzb).zzb(zzalVar.zzd);
                for (String str2 : zzalVar.zze) {
                    com.google.android.gms.internal.measurement.zzcb.zze.zza zzaVarZza3 = com.google.android.gms.internal.measurement.zzcb.zze.zzm().zza(str2);
                    zzg().zza(zzaVarZza3, zzalVar.zze.zza(str2));
                    zzaVarZzb2.zza(zzaVarZza3);
                }
                com.google.android.gms.internal.measurement.zzcb.zzg.zza zzaVar4 = zzaVar3;
                zzaVar4.zza(zzaVarZzb2).zza(com.google.android.gms.internal.measurement.zzcb.zzh.zza().zza(com.google.android.gms.internal.measurement.zzcb.zzd.zza().zza(zzakVar.zzc).zza(zzaoVar.zza)));
                zzaVar4.zzc(e_().zza(zzfVar2.zzc(), Collections.EMPTY_LIST, zzaVar4.zzd(), Long.valueOf(zzaVarZzb2.zzf()), Long.valueOf(zzaVarZzb2.zzf())));
                if (zzaVarZzb2.zze()) {
                    zzaVar4.zzb(zzaVarZzb2.zzf()).zzc(zzaVarZzb2.zzf());
                }
                long jZzk = zzfVar2.zzk();
                if (jZzk != 0) {
                    zzaVar4.zze(jZzk);
                }
                long jZzj = zzfVar2.zzj();
                if (jZzj != 0) {
                    zzaVar4.zzd(jZzj);
                } else if (jZzk != 0) {
                    zzaVar4.zzd(jZzk);
                }
                zzfVar2.zzv();
                zzaVar4.zzg((int) zzfVar2.zzs()).zzg(zzt().zzf()).zza(zzm().currentTimeMillis()).zzb(true);
                com.google.android.gms.internal.measurement.zzcb.zzf.zza zzaVar5 = zzaVar;
                zzaVar5.zza(zzaVar4);
                zzf zzfVar3 = zzfVar2;
                zzfVar3.zza(zzaVar4.zzf());
                zzfVar3.zzb(zzaVar4.zzg());
                zzi().zza(zzfVar3);
                zzi().b_();
                zzi().zzh();
                try {
                    return zzg().zzc(((com.google.android.gms.internal.measurement.zzcb.zzf) ((com.google.android.gms.internal.measurement.zzfo) zzaVar5.zzv())).zzbi());
                } catch (IOException e2) {
                    zzr().zzf().zza("Data loss. Failed to bundle and serialize. appId", zzeu.zza(str), e2);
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
