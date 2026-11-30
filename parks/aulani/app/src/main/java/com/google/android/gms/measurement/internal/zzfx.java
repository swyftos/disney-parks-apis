package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzmo;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class zzfx extends zzkl implements zzaa {
    private static int zzb = 65535;
    private static int zzc = 2;
    private final Map<String, Map<String, String>> zzd;
    private final Map<String, Map<String, Boolean>> zze;
    private final Map<String, Map<String, Boolean>> zzf;
    private final Map<String, com.google.android.gms.internal.measurement.zzca.zzb> zzg;
    private final Map<String, Map<String, Integer>> zzh;
    private final Map<String, String> zzi;

    zzfx(zzkk zzkkVar) {
        super(zzkkVar);
        this.zzd = new ArrayMap();
        this.zze = new ArrayMap();
        this.zzf = new ArrayMap();
        this.zzg = new ArrayMap();
        this.zzi = new ArrayMap();
        this.zzh = new ArrayMap();
    }

    @Override // com.google.android.gms.measurement.internal.zzkl
    protected final boolean zze() {
        return false;
    }

    private final void zzi(String str) throws Throwable {
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        if (this.zzg.get(str) == null) {
            byte[] bArrZzd = zzi().zzd(str);
            if (bArrZzd == null) {
                this.zzd.put(str, null);
                this.zze.put(str, null);
                this.zzf.put(str, null);
                this.zzg.put(str, null);
                this.zzi.put(str, null);
                this.zzh.put(str, null);
                return;
            }
            com.google.android.gms.internal.measurement.zzca.zzb.zza zzaVarZzbl = zza(str, bArrZzd).zzbl();
            zza(str, zzaVarZzbl);
            this.zzd.put(str, zza((com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv())));
            this.zzg.put(str, (com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv()));
            this.zzi.put(str, null);
        }
    }

    protected final com.google.android.gms.internal.measurement.zzca.zzb zza(String str) {
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        zzi(str);
        return this.zzg.get(str);
    }

    protected final String zzb(String str) {
        zzd();
        return this.zzi.get(str);
    }

    protected final void zzc(String str) {
        zzd();
        this.zzi.put(str, null);
    }

    final void zzd(String str) {
        zzd();
        this.zzg.remove(str);
    }

    final boolean zze(String str) {
        zzd();
        com.google.android.gms.internal.measurement.zzca.zzb zzbVarZza = zza(str);
        if (zzbVarZza == null) {
            return false;
        }
        return zzbVarZza.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    public final String zza(String str, String str2) throws Throwable {
        zzd();
        zzi(str);
        Map<String, String> map = this.zzd.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    private static Map<String, String> zza(com.google.android.gms.internal.measurement.zzca.zzb zzbVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzbVar != null) {
            for (com.google.android.gms.internal.measurement.zzca.zzc zzcVar : zzbVar.zze()) {
                arrayMap.put(zzcVar.zza(), zzcVar.zzb());
            }
        }
        return arrayMap;
    }

    private final void zza(String str, com.google.android.gms.internal.measurement.zzca.zzb.zza zzaVar) {
        Map<String, Boolean> arrayMap = new ArrayMap<>();
        Map<String, Boolean> arrayMap2 = new ArrayMap<>();
        Map<String, Integer> arrayMap3 = new ArrayMap<>();
        if (zzaVar != null) {
            for (int i = 0; i < zzaVar.zza(); i++) {
                com.google.android.gms.internal.measurement.zzca.zza.C0010zza c0010zzaZzbl = zzaVar.zza(i).zzbl();
                if (TextUtils.isEmpty(c0010zzaZzbl.zza())) {
                    zzr().zzi().zza("EventConfig contained null event name");
                } else {
                    String strZzb = zzhb.zzb(c0010zzaZzbl.zza());
                    if (!TextUtils.isEmpty(strZzb)) {
                        c0010zzaZzbl = c0010zzaZzbl.zza(strZzb);
                        zzaVar.zza(i, c0010zzaZzbl);
                    }
                    arrayMap.put(c0010zzaZzbl.zza(), Boolean.valueOf(c0010zzaZzbl.zzb()));
                    arrayMap2.put(c0010zzaZzbl.zza(), Boolean.valueOf(c0010zzaZzbl.zzc()));
                    if (c0010zzaZzbl.zzd()) {
                        if (c0010zzaZzbl.zze() < zzc || c0010zzaZzbl.zze() > zzb) {
                            zzr().zzi().zza("Invalid sampling rate. Event name, sample rate", c0010zzaZzbl.zza(), Integer.valueOf(c0010zzaZzbl.zze()));
                        } else {
                            arrayMap3.put(c0010zzaZzbl.zza(), Integer.valueOf(c0010zzaZzbl.zze()));
                        }
                    }
                }
            }
        }
        this.zze.put(str, arrayMap);
        this.zzf.put(str, arrayMap2);
        this.zzh.put(str, arrayMap3);
    }

    protected final boolean zza(String str, byte[] bArr, String str2) {
        int iUpdate;
        zzak();
        zzd();
        Preconditions.checkNotEmpty(str);
        com.google.android.gms.internal.measurement.zzca.zzb.zza zzaVarZzbl = zza(str, bArr).zzbl();
        if (zzaVarZzbl == null) {
            return false;
        }
        zza(str, zzaVarZzbl);
        this.zzg.put(str, (com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv()));
        this.zzi.put(str, str2);
        this.zzd.put(str, zza((com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv())));
        zzi().zza(str, new ArrayList(zzaVarZzbl.zzb()));
        try {
            zzaVarZzbl.zzc();
            bArr = ((com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv())).zzbi();
        } catch (RuntimeException e) {
            zzr().zzi().zza("Unable to serialize reduced-size config. Storing full config instead. appId", zzez.zza(str), e);
        }
        zzad zzadVarZzi = zzi();
        Preconditions.checkNotEmpty(str);
        zzadVarZzi.zzd();
        zzadVarZzi.zzak();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        try {
            SQLiteDatabase sQLiteDatabaseC_ = zzadVarZzi.c_();
            String[] strArr = {str};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iUpdate = sQLiteDatabaseC_.update("apps", contentValues, "app_id = ?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                iUpdate = SQLiteInstrumentation.update(sQLiteDatabaseC_, "apps", contentValues, "app_id = ?", strArr);
            }
            if (iUpdate == 0) {
                zzadVarZzi.zzr().zzf().zza("Failed to update remote config (got 0). appId", zzez.zza(str));
            }
        } catch (SQLiteException e2) {
            zzadVarZzi.zzr().zzf().zza("Error storing remote config. appId", zzez.zza(str), e2);
        }
        this.zzg.put(str, (com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzbl.zzv()));
        return true;
    }

    final boolean zzb(String str, String str2) throws Throwable {
        Boolean bool;
        zzd();
        zzi(str);
        if (zzg(str) && zzkw.zze(str2)) {
            return true;
        }
        if (zzh(str) && zzkw.zza(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zze.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean zzc(String str, String str2) throws Throwable {
        Boolean bool;
        zzd();
        zzi(str);
        if ("ecommerce_purchase".equals(str2)) {
            return true;
        }
        if (zzmo.zzb() && zzt().zza(zzaq.zzci) && ("purchase".equals(str2) || "refund".equals(str2))) {
            return true;
        }
        Map<String, Boolean> map = this.zzf.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final int zzd(String str, String str2) throws Throwable {
        Integer num;
        zzd();
        zzi(str);
        Map<String, Integer> map = this.zzh.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    final long zzf(String str) throws Throwable {
        String strZza = zza(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strZza)) {
            return 0L;
        }
        try {
            return Long.parseLong(strZza);
        } catch (NumberFormatException e) {
            zzr().zzi().zza("Unable to parse timezone offset. appId", zzez.zza(str), e);
            return 0L;
        }
    }

    private final com.google.android.gms.internal.measurement.zzca.zzb zza(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.zzca.zzb.zzj();
        }
        try {
            com.google.android.gms.internal.measurement.zzca.zzb zzbVar = (com.google.android.gms.internal.measurement.zzca.zzb) ((com.google.android.gms.internal.measurement.zzib) ((com.google.android.gms.internal.measurement.zzca.zzb.zza) zzks.zza(com.google.android.gms.internal.measurement.zzca.zzb.zzi(), bArr)).zzv());
            zzr().zzx().zza("Parsed config. version, gmp_app_id", zzbVar.zza() ? Long.valueOf(zzbVar.zzb()) : null, zzbVar.zzc() ? zzbVar.zzd() : null);
            return zzbVar;
        } catch (com.google.android.gms.internal.measurement.zzij e) {
            zzr().zzi().zza("Unable to merge remote config. appId", zzez.zza(str), e);
            return com.google.android.gms.internal.measurement.zzca.zzb.zzj();
        } catch (RuntimeException e2) {
            zzr().zzi().zza("Unable to merge remote config. appId", zzez.zza(str), e2);
            return com.google.android.gms.internal.measurement.zzca.zzb.zzj();
        }
    }

    final boolean zzg(String str) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    final boolean zzh(String str) {
        return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(zza(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.zzki
    public final /* bridge */ /* synthetic */ zzks zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzki
    public final /* bridge */ /* synthetic */ zzo e_() {
        return super.e_();
    }

    @Override // com.google.android.gms.measurement.internal.zzki
    public final /* bridge */ /* synthetic */ zzad zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzki
    public final /* bridge */ /* synthetic */ zzfx zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zza() {
        super.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzb() {
        super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzc() {
        super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ void zzd() {
        super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzai zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Clock zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ Context zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzex zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzkw zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzfw zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzez zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzfl zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    public final /* bridge */ /* synthetic */ zzy zzt() {
        return super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzgx, com.google.android.gms.measurement.internal.zzgz
    public final /* bridge */ /* synthetic */ zzx zzu() {
        return super.zzu();
    }
}
