package com.google.android.recaptcha.internal;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzji implements zzjt {

    @NotNull
    public static final zzji zza = new zzji();

    private zzji() {
    }

    @Override // com.google.android.recaptcha.internal.zzjt
    public final void zza(int i, @NotNull zziz zzizVar, @NotNull zzzt... zzztVarArr) throws zzdm {
        boolean z = true;
        if (zzztVarArr.length != 1) {
            throw new zzdm(4, 3, null);
        }
        Object objZza = zzizVar.zzc().zza(zzztVarArr[0]);
        if (true != Objects.nonNull(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzdm(4, 5, null);
        }
        try {
            try {
                if (objZza instanceof String) {
                    objZza = zzizVar.zzh().zza((String) objZza);
                }
                zzja zzjaVarZzc = zzizVar.zzc();
                try {
                    zziy.zza(objZza);
                } catch (zzdm e) {
                    if (e.zzb() == 8 || e.zzb() == 6) {
                        z = false;
                    } else if (e.zzb() != 47) {
                        throw e;
                    }
                }
                zzjaVarZzc.zze(i, Boolean.valueOf(z));
            } catch (zzdm e2) {
                throw e2;
            }
        } catch (Exception e3) {
            throw new zzdm(6, 8, e3);
        }
    }
}
