package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmd;
import com.google.android.gms.internal.measurement.zzmo;
import com.google.android.gms.internal.measurement.zznn;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzof;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class zzkk implements zzgz {
    private static volatile zzkk zza;
    private zzfx zzb;
    private zzfc zzc;
    private zzad zzd;
    private zzfj zze;
    private zzkg zzf;
    private zzo zzg;
    private final zzks zzh;
    private zzii zzi;
    private final zzgd zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private List<Runnable> zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private FileLock zzt;
    private FileChannel zzu;
    private List<Long> zzv;
    private List<Long> zzw;
    private long zzx;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
    class zza implements zzaf {
        com.google.android.gms.internal.measurement.zzcc.zzg zza;
        List<Long> zzb;
        List<com.google.android.gms.internal.measurement.zzcc.zzc> zzc;
        private long zzd;

        private zza() {
        }

        @Override // com.google.android.gms.measurement.internal.zzaf
        public final void zza(com.google.android.gms.internal.measurement.zzcc.zzg zzgVar) {
            Preconditions.checkNotNull(zzgVar);
            this.zza = zzgVar;
        }

        @Override // com.google.android.gms.measurement.internal.zzaf
        public final boolean zza(long j, com.google.android.gms.internal.measurement.zzcc.zzc zzcVar) {
            Preconditions.checkNotNull(zzcVar);
            if (this.zzc == null) {
                this.zzc = new ArrayList();
            }
            if (this.zzb == null) {
                this.zzb = new ArrayList();
            }
            if (this.zzc.size() > 0 && zza(this.zzc.get(0)) != zza(zzcVar)) {
                return false;
            }
            long jZzbm = this.zzd + ((long) zzcVar.zzbm());
            if (jZzbm >= Math.max(0, zzaq.zzh.zza(null).intValue())) {
                return false;
            }
            this.zzd = jZzbm;
            this.zzc.add(zzcVar);
            this.zzb.add(Long.valueOf(j));
            return this.zzc.size() < Math.max(1, zzaq.zzi.zza(null).intValue());
        }

        private static long zza(com.google.android.gms.internal.measurement.zzcc.zzc zzcVar) {
            return ((zzcVar.zze() / 1000) / 60) / 60;
        }

        /* synthetic */ zza(zzkk zzkkVar, zzkn zzknVar) {
            this();
        }
    }

    public static zzkk zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zza == null) {
            synchronized (zzkk.class) {
                if (zza == null) {
                    zza = new zzkk(new zzkq(context));
                }
            }
        }
        return zza;
    }

    private zzkk(zzkq zzkqVar) {
        this(zzkqVar, null);
    }

    private zzkk(zzkq zzkqVar, zzgd zzgdVar) {
        this.zzk = false;
        Preconditions.checkNotNull(zzkqVar);
        zzgd zzgdVarZza = zzgd.zza(zzkqVar.zza, null, null);
        this.zzj = zzgdVarZza;
        this.zzx = -1L;
        zzks zzksVar = new zzks(this);
        zzksVar.zzal();
        this.zzh = zzksVar;
        zzfc zzfcVar = new zzfc(this);
        zzfcVar.zzal();
        this.zzc = zzfcVar;
        zzfx zzfxVar = new zzfx(this);
        zzfxVar.zzal();
        this.zzb = zzfxVar;
        zzgdVarZza.zzq().zza(new zzkn(this, zzkqVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzkq zzkqVar) {
        this.zzj.zzq().zzd();
        zzad zzadVar = new zzad(this);
        zzadVar.zzal();
        this.zzd = zzadVar;
        this.zzj.zzb().zza(this.zzb);
        zzo zzoVar = new zzo(this);
        zzoVar.zzal();
        this.zzg = zzoVar;
        zzii zziiVar = new zzii(this);
        zziiVar.zzal();
        this.zzi = zziiVar;
        zzkg zzkgVar = new zzkg(this);
        zzkgVar.zzal();
        this.zzf = zzkgVar;
        this.zze = new zzfj(this);
        if (this.zzo != this.zzp) {
            this.zzj.zzr().zzf().zza("Not all upload components initialized", Integer.valueOf(this.zzo), Integer.valueOf(this.zzp));
        }
        this.zzk = true;
    }

    protected final void zza() {
        this.zzj.zzq().zzd();
        zze().zzv();
        if (this.zzj.zzc().zzc.zza() == 0) {
            this.zzj.zzc().zzc.zza(this.zzj.zzm().currentTimeMillis());
        }
        zzz();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzx zzu() {
        return this.zzj.zzu();
    }

    public final zzy zzb() {
        return this.zzj.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzez zzr() {
        return this.zzj.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzfw zzq() {
        return this.zzj.zzq();
    }

    public final zzfx zzc() {
        zzb(this.zzb);
        return this.zzb;
    }

    public final zzfc zzd() {
        zzb(this.zzc);
        return this.zzc;
    }

    public final zzad zze() {
        zzb(this.zzd);
        return this.zzd;
    }

    private final zzfj zzt() {
        zzfj zzfjVar = this.zze;
        if (zzfjVar != null) {
            return zzfjVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final zzkg zzv() {
        zzb(this.zzf);
        return this.zzf;
    }

    public final zzo zzf() {
        zzb(this.zzg);
        return this.zzg;
    }

    public final zzii zzg() {
        zzb(this.zzi);
        return this.zzi;
    }

    public final zzks zzh() {
        zzb(this.zzh);
        return this.zzh;
    }

    public final zzex zzi() {
        return this.zzj.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Context zzn() {
        return this.zzj.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Clock zzm() {
        return this.zzj.zzm();
    }

    public final zzkw zzj() {
        return this.zzj.zzi();
    }

    private final void zzw() {
        this.zzj.zzq().zzd();
    }

    final void zzk() {
        if (!this.zzk) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    private static void zzb(zzkl zzklVar) {
        if (zzklVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzklVar.zzaj()) {
            return;
        }
        String strValueOf = String.valueOf(zzklVar.getClass());
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 27).append("Component not initialized: ").append(strValueOf).toString());
    }

    private final long zzx() {
        long jCurrentTimeMillis = this.zzj.zzm().currentTimeMillis();
        zzfl zzflVarZzc = this.zzj.zzc();
        zzflVarZzc.zzaa();
        zzflVarZzc.zzd();
        long jZza = zzflVarZzc.zzg.zza();
        if (jZza == 0) {
            jZza = ((long) zzflVarZzc.zzp().zzh().nextInt(86400000)) + 1;
            zzflVarZzc.zzg.zza(jZza);
        }
        return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.google.android.gms.measurement.internal.zzn, still in use, count: 2, list:
          (r2v3 com.google.android.gms.measurement.internal.zzn) from 0x00be: MOVE (r19v0 com.google.android.gms.measurement.internal.zzn) = (r2v3 com.google.android.gms.measurement.internal.zzn)
          (r2v3 com.google.android.gms.measurement.internal.zzn) from 0x00ab: MOVE (r19v4 com.google.android.gms.measurement.internal.zzn) = (r2v3 com.google.android.gms.measurement.internal.zzn)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    final void zza(com.google.android.gms.measurement.internal.zzao r32, java.lang.String r33) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkk.zza(com.google.android.gms.measurement.internal.zzao, java.lang.String):void");
    }

    private final void zzb(zzao zzaoVar, zzn zznVar) {
        if (zzof.zzb() && this.zzj.zzb().zza(zzaq.zzcn)) {
            zzfd zzfdVarZza = zzfd.zza(zzaoVar);
            this.zzj.zzi().zza(zzfdVarZza.zzb, zze().zzi(zznVar.zza));
            this.zzj.zzi().zza(zzfdVarZza, this.zzj.zzb().zza(zznVar.zza));
            zzaoVar = zzfdVarZza.zza();
        }
        zza(zzaoVar, zznVar);
    }

    final void zza(zzao zzaoVar, zzn zznVar) {
        List<zzw> listZza;
        List<zzw> listZza2;
        List<zzw> listZza3;
        zzao zzaoVar2 = zzaoVar;
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        zzw();
        zzk();
        String str = zznVar.zza;
        long j = zzaoVar2.zzd;
        zzh();
        if (zzks.zza(zzaoVar, zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            if (this.zzj.zzb().zze(str, zzaq.zzbb) && zznVar.zzu != null) {
                if (zznVar.zzu.contains(zzaoVar2.zza)) {
                    Bundle bundleZzb = zzaoVar2.zzb.zzb();
                    bundleZzb.putLong("ga_safelisted", 1L);
                    zzaoVar2 = new zzao(zzaoVar2.zza, new zzan(bundleZzb), zzaoVar2.zzc, zzaoVar2.zzd);
                } else {
                    this.zzj.zzr().zzw().zza("Dropping non-safelisted event. appId, event name, origin", str, zzaoVar2.zza, zzaoVar2.zzc);
                    return;
                }
            }
            zze().zzf();
            try {
                zzad zzadVarZze = zze();
                Preconditions.checkNotEmpty(str);
                zzadVarZze.zzd();
                zzadVarZze.zzak();
                char c = 2;
                int i = 0;
                if (j < 0) {
                    zzadVarZze.zzr().zzi().zza("Invalid time querying timed out conditional properties", zzez.zza(str), Long.valueOf(j));
                    listZza = Collections.emptyList();
                } else {
                    listZza = zzadVarZze.zza("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j)});
                }
                for (zzw zzwVar : listZza) {
                    if (zzwVar != null) {
                        int i2 = i;
                        this.zzj.zzr().zzx().zza("User property timed out", zzwVar.zza, this.zzj.zzj().zzc(zzwVar.zzc.zza), zzwVar.zzc.zza());
                        if (zzwVar.zzg != null) {
                            zzc(new zzao(zzwVar.zzg, j), zznVar);
                        }
                        zze().zze(str, zzwVar.zzc.zza);
                        i = i2;
                    }
                }
                int i3 = i;
                zzad zzadVarZze2 = zze();
                Preconditions.checkNotEmpty(str);
                zzadVarZze2.zzd();
                zzadVarZze2.zzak();
                if (j < 0) {
                    zzadVarZze2.zzr().zzi().zza("Invalid time querying expired conditional properties", zzez.zza(str), Long.valueOf(j));
                    listZza2 = Collections.emptyList();
                } else {
                    String[] strArr = new String[2];
                    strArr[i3] = str;
                    strArr[1] = String.valueOf(j);
                    listZza2 = zzadVarZze2.zza("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", strArr);
                }
                ArrayList arrayList = new ArrayList(listZza2.size());
                for (zzw zzwVar2 : listZza2) {
                    if (zzwVar2 != null) {
                        char c2 = c;
                        this.zzj.zzr().zzx().zza("User property expired", zzwVar2.zza, this.zzj.zzj().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                        zze().zzb(str, zzwVar2.zzc.zza);
                        if (zzwVar2.zzk != null) {
                            arrayList.add(zzwVar2.zzk);
                        }
                        zze().zze(str, zzwVar2.zzc.zza);
                        c = c2;
                    }
                }
                char c3 = c;
                int size = arrayList.size();
                int i4 = i3;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    zzc(new zzao((zzao) obj, j), zznVar);
                }
                zzad zzadVarZze3 = zze();
                String str2 = zzaoVar2.zza;
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotEmpty(str2);
                zzadVarZze3.zzd();
                zzadVarZze3.zzak();
                if (j < 0) {
                    zzadVarZze3.zzr().zzi().zza("Invalid time querying triggered conditional properties", zzez.zza(str), zzadVarZze3.zzo().zza(str2), Long.valueOf(j));
                    listZza3 = Collections.emptyList();
                } else {
                    String[] strArr2 = new String[3];
                    strArr2[i3] = str;
                    strArr2[1] = str2;
                    strArr2[c3] = String.valueOf(j);
                    listZza3 = zzadVarZze3.zza("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", strArr2);
                }
                ArrayList arrayList2 = new ArrayList(listZza3.size());
                for (zzw zzwVar3 : listZza3) {
                    if (zzwVar3 != null) {
                        zzkr zzkrVar = zzwVar3.zzc;
                        zzkt zzktVar = new zzkt(zzwVar3.zza, zzwVar3.zzb, zzkrVar.zza, j, zzkrVar.zza());
                        if (zze().zza(zzktVar)) {
                            this.zzj.zzr().zzx().zza("User property triggered", zzwVar3.zza, this.zzj.zzj().zzc(zzktVar.zzc), zzktVar.zze);
                        } else {
                            this.zzj.zzr().zzf().zza("Too many active user properties, ignoring", zzez.zza(zzwVar3.zza), this.zzj.zzj().zzc(zzktVar.zzc), zzktVar.zze);
                        }
                        if (zzwVar3.zzi != null) {
                            arrayList2.add(zzwVar3.zzi);
                        }
                        zzwVar3.zzc = new zzkr(zzktVar);
                        zzwVar3.zze = true;
                        zze().zza(zzwVar3);
                    }
                }
                zzc(zzaoVar2, zznVar);
                int size2 = arrayList2.size();
                int i5 = i3;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    zzc(new zzao((zzao) obj2, j), zznVar);
                }
                zze().b_();
            } finally {
                zze().zzh();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:269:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    private final void zzc(zzao zzaoVar, zzn zznVar) {
        long jLongValue;
        zzao zzaoVar2;
        zzkt zzktVar;
        long jZza;
        long j;
        boolean z;
        zzal zzalVarZza;
        zzak zzakVarZza;
        boolean z2;
        List<Integer> listZzf;
        zzkt zzktVarZzc;
        zzf zzfVarZzb;
        zzao zzaoVarZza = zzaoVar;
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        long jNanoTime = System.nanoTime();
        zzw();
        zzk();
        String str = zznVar.zza;
        zzh();
        if (zzks.zza(zzaoVar, zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            if (zzc().zzb(str, zzaoVarZza.zza)) {
                this.zzj.zzr().zzi().zza("Dropping blacklisted event. appId", zzez.zza(str), this.zzj.zzj().zza(zzaoVarZza.zza));
                boolean z3 = zzc().zzg(str) || zzc().zzh(str);
                if (!z3 && !"_err".equals(zzaoVarZza.zza)) {
                    this.zzj.zzi().zza(str, 11, "_ev", zzaoVarZza.zza, 0);
                }
                if (!z3 || (zzfVarZzb = zze().zzb(str)) == null) {
                    return;
                }
                if (Math.abs(this.zzj.zzm().currentTimeMillis() - Math.max(zzfVarZzb.zzu(), zzfVarZzb.zzt())) > zzaq.zzy.zza(null).longValue()) {
                    this.zzj.zzr().zzw().zza("Fetching config for blacklisted app");
                    zza(zzfVarZzb);
                    return;
                }
                return;
            }
            if (zzmd.zzb() && this.zzj.zzb().zza(zzaq.zzcj)) {
                zzfd zzfdVarZza = zzfd.zza(zzaoVarZza);
                this.zzj.zzi().zza(zzfdVarZza, this.zzj.zzb().zza(str));
                zzaoVarZza = zzfdVarZza.zza();
            }
            zzao zzaoVar3 = zzaoVarZza;
            char c = 2;
            if (this.zzj.zzr().zza(2)) {
                this.zzj.zzr().zzx().zza("Logging event", this.zzj.zzj().zza(zzaoVar3));
            }
            zze().zzf();
            try {
                zzc(zznVar);
                boolean z4 = "ecommerce_purchase".equals(zzaoVar3.zza) || ((zzmo.zzb() && this.zzj.zzb().zza(zzaq.zzci)) && ("purchase".equals(zzaoVar3.zza) || "refund".equals(zzaoVar3.zza)));
                if ("_iap".equals(zzaoVar3.zza) || z4) {
                    String strZzd = zzaoVar3.zzb.zzd("currency");
                    if (z4) {
                        double dDoubleValue = zzaoVar3.zzb.zzc(AppMeasurementSdk.ConditionalUserProperty.VALUE).doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            dDoubleValue = zzaoVar3.zzb.zzb(AppMeasurementSdk.ConditionalUserProperty.VALUE).longValue() * 1000000.0d;
                        }
                        if (dDoubleValue <= 9.223372036854776E18d && dDoubleValue >= -9.223372036854776E18d) {
                            jLongValue = Math.round(dDoubleValue);
                            if (zzmo.zzb() && this.zzj.zzb().zza(zzaq.zzci) && "refund".equals(zzaoVar3.zza)) {
                                jLongValue = -jLongValue;
                            }
                        } else {
                            this.zzj.zzr().zzi().zza("Data lost. Currency value is too big. appId", zzez.zza(str), Double.valueOf(dDoubleValue));
                            zze().b_();
                            zze().zzh();
                            return;
                        }
                    } else {
                        c = 2;
                        jLongValue = zzaoVar3.zzb.zzb(AppMeasurementSdk.ConditionalUserProperty.VALUE).longValue();
                    }
                    if (TextUtils.isEmpty(strZzd)) {
                        jNanoTime = jNanoTime;
                        zzaoVar2 = zzaoVar3;
                    } else {
                        String upperCase = strZzd.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            String strValueOf = String.valueOf("_ltv_");
                            String strValueOf2 = String.valueOf(upperCase);
                            String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                            zzkt zzktVarZzc2 = zze().zzc(str, strConcat);
                            if (zzktVarZzc2 == null || !(zzktVarZzc2.zze instanceof Long)) {
                                zzaoVar2 = zzaoVar3;
                                long j2 = jLongValue;
                                zzad zzadVarZze = zze();
                                int iZzb = this.zzj.zzb().zzb(str, zzaq.zzad) - 1;
                                Preconditions.checkNotEmpty(str);
                                zzadVarZze.zzd();
                                zzadVarZze.zzak();
                                try {
                                    SQLiteDatabase sQLiteDatabaseC_ = zzadVarZze.c_();
                                    String[] strArr = new String[3];
                                    strArr[0] = str;
                                    strArr[1] = str;
                                    strArr[c] = String.valueOf(iZzb);
                                    if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                        sQLiteDatabaseC_.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                    } else {
                                        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                                        SQLiteInstrumentation.execSQL(sQLiteDatabaseC_, "delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", strArr);
                                    }
                                } catch (SQLiteException e) {
                                    zzadVarZze.zzr().zzf().zza("Error pruning currencies. appId", zzez.zza(str), e);
                                }
                                zzktVar = new zzkt(str, zzaoVar2.zzc, strConcat, this.zzj.zzm().currentTimeMillis(), Long.valueOf(j2));
                            } else {
                                zzaoVar2 = zzaoVar3;
                                zzktVar = new zzkt(str, zzaoVar3.zzc, strConcat, this.zzj.zzm().currentTimeMillis(), Long.valueOf(((Long) zzktVarZzc2.zze).longValue() + jLongValue));
                            }
                            zzkt zzktVar2 = zzktVar;
                            if (!zze().zza(zzktVar2)) {
                                this.zzj.zzr().zzf().zza("Too many unique user properties are set. Ignoring user property. appId", zzez.zza(str), this.zzj.zzj().zzc(zzktVar2.zzc), zzktVar2.zze);
                                this.zzj.zzi().zza(str, 9, (String) null, (String) null, 0);
                            }
                        } else {
                            jNanoTime = jNanoTime;
                            zzaoVar2 = zzaoVar3;
                        }
                    }
                } else {
                    jNanoTime = jNanoTime;
                    zzaoVar2 = zzaoVar3;
                }
                boolean zZza = zzkw.zza(zzaoVar2.zza);
                boolean zEquals = "_err".equals(zzaoVar2.zza);
                if (zzmo.zzb() && this.zzj.zzb().zze(zznVar.zza, zzaq.zzce)) {
                    this.zzj.zzi();
                    jZza = zzkw.zza(zzaoVar2.zzb) + 1;
                } else {
                    jZza = 1;
                }
                zzao zzaoVar4 = zzaoVar2;
                zzac zzacVarZza = zze().zza(zzx(), str, jZza, true, zZza, false, zEquals, false);
                long jIntValue = zzacVarZza.zzb - ((long) zzaq.zzj.zza(null).intValue());
                if (jIntValue > 0) {
                    if (jIntValue % 1000 == 1) {
                        this.zzj.zzr().zzf().zza("Data loss. Too many events logged. appId, count", zzez.zza(str), Long.valueOf(zzacVarZza.zzb));
                    }
                    zze().b_();
                    zze().zzh();
                    return;
                }
                if (zZza) {
                    j = 0;
                    long jIntValue2 = zzacVarZza.zza - ((long) zzaq.zzl.zza(null).intValue());
                    if (jIntValue2 > 0) {
                        if (jIntValue2 % 1000 == 1) {
                            this.zzj.zzr().zzf().zza("Data loss. Too many public events logged. appId, count", zzez.zza(str), Long.valueOf(zzacVarZza.zza));
                        }
                        this.zzj.zzi().zza(str, 16, "_ev", zzaoVar4.zza, 0);
                        zze().b_();
                        zze().zzh();
                        return;
                    }
                } else {
                    j = 0;
                }
                if (zEquals) {
                    z = false;
                    long jMax = zzacVarZza.zzd - ((long) Math.max(0, Math.min(PlaybackException.CUSTOM_ERROR_CODE_BASE, this.zzj.zzb().zzb(zznVar.zza, zzaq.zzk))));
                    if (jMax > j) {
                        if (jMax == 1) {
                            this.zzj.zzr().zzf().zza("Too many error events logged. appId, count", zzez.zza(str), Long.valueOf(zzacVarZza.zzd));
                        }
                        zze().b_();
                        zze().zzh();
                        return;
                    }
                } else {
                    z = false;
                }
                Bundle bundleZzb = zzaoVar4.zzb.zzb();
                this.zzj.zzi().zza(bundleZzb, "_o", zzaoVar4.zzc);
                if (this.zzj.zzi().zzf(str)) {
                    this.zzj.zzi().zza(bundleZzb, "_dbg", (Object) 1L);
                    this.zzj.zzi().zza(bundleZzb, "_r", (Object) 1L);
                }
                if ("_s".equals(zzaoVar4.zza) && (zzktVarZzc = zze().zzc(zznVar.zza, "_sno")) != null && (zzktVarZzc.zze instanceof Long)) {
                    this.zzj.zzi().zza(bundleZzb, "_sno", zzktVarZzc.zze);
                }
                long jZzc = zze().zzc(str);
                if (jZzc > j) {
                    this.zzj.zzr().zzi().zza("Data lost. Too many events stored on disk, deleted. appId", zzez.zza(str), Long.valueOf(jZzc));
                }
                boolean z5 = z;
                long j3 = j;
                zzal zzalVar = new zzal(this.zzj, zzaoVar4.zzc, str, zzaoVar4.zza, zzaoVar4.zzd, 0L, bundleZzb);
                zzak zzakVarZza2 = zze().zza(str, zzalVar.zzb);
                if (zzakVarZza2 == null) {
                    if (zze().zzh(str) >= this.zzj.zzb().zzb(str) && zZza) {
                        this.zzj.zzr().zzf().zza("Too many event names used, ignoring event. appId, name, supported count", zzez.zza(str), this.zzj.zzj().zza(zzalVar.zzb), Integer.valueOf(this.zzj.zzb().zzb(str)));
                        this.zzj.zzi().zza(str, 8, (String) null, (String) null, 0);
                        zze().zzh();
                        return;
                    }
                    zzakVarZza = new zzak(str, zzalVar.zzb, 0L, 0L, zzalVar.zzc, 0L, null, null, null, null);
                    zzalVarZza = zzalVar;
                } else {
                    zzalVarZza = zzalVar.zza(this.zzj, zzakVarZza2.zzf);
                    zzakVarZza = zzakVarZza2.zza(zzalVarZza.zzc);
                }
                zze().zza(zzakVarZza);
                zzw();
                zzk();
                Preconditions.checkNotNull(zzalVarZza);
                Preconditions.checkNotNull(zznVar);
                Preconditions.checkNotEmpty(zzalVarZza.zza);
                Preconditions.checkArgument(zzalVarZza.zza.equals(zznVar.zza));
                com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZza = com.google.android.gms.internal.measurement.zzcc.zzg.zzbf().zza(1).zza("android");
                if (!TextUtils.isEmpty(zznVar.zza)) {
                    zzaVarZza.zzf(zznVar.zza);
                }
                if (!TextUtils.isEmpty(zznVar.zzd)) {
                    zzaVarZza.zze(zznVar.zzd);
                }
                if (!TextUtils.isEmpty(zznVar.zzc)) {
                    zzaVarZza.zzg(zznVar.zzc);
                }
                if (zznVar.zzj != -2147483648L) {
                    zzaVarZza.zzh((int) zznVar.zzj);
                }
                zzaVarZza.zzf(zznVar.zze);
                if (!TextUtils.isEmpty(zznVar.zzb)) {
                    zzaVarZza.zzk(zznVar.zzb);
                }
                if (zzoe.zzb() && this.zzj.zzb().zze(zznVar.zza, zzaq.zzbn)) {
                    if (TextUtils.isEmpty(zzaVarZza.zzl()) && !TextUtils.isEmpty(zznVar.zzv)) {
                        zzaVarZza.zzp(zznVar.zzv);
                    }
                    if (TextUtils.isEmpty(zzaVarZza.zzl()) && TextUtils.isEmpty(zzaVarZza.zzo()) && !TextUtils.isEmpty(zznVar.zzr)) {
                        zzaVarZza.zzo(zznVar.zzr);
                    }
                } else if (TextUtils.isEmpty(zzaVarZza.zzl()) && !TextUtils.isEmpty(zznVar.zzr)) {
                    zzaVarZza.zzo(zznVar.zzr);
                }
                if (zznVar.zzf != j3) {
                    zzaVarZza.zzh(zznVar.zzf);
                }
                zzaVarZza.zzk(zznVar.zzt);
                if (this.zzj.zzb().zze(zznVar.zza, zzaq.zzaw) && (listZzf = zzh().zzf()) != null) {
                    zzaVarZza.zzd(listZzf);
                }
                Pair<String, Boolean> pairZza = this.zzj.zzc().zza(zznVar.zza);
                if (pairZza != null && !TextUtils.isEmpty((CharSequence) pairZza.first)) {
                    if (zznVar.zzo) {
                        zzaVarZza.zzh((String) pairZza.first);
                        if (pairZza.second != null) {
                            zzaVarZza.zza(((Boolean) pairZza.second).booleanValue());
                        }
                    }
                } else if (!this.zzj.zzx().zza(this.zzj.zzn()) && zznVar.zzp) {
                    String string = Settings.Secure.getString(this.zzj.zzn().getContentResolver(), "android_id");
                    if (string == null) {
                        this.zzj.zzr().zzi().zza("null secure ID. appId", zzez.zza(zzaVarZza.zzj()));
                        string = "null";
                    } else if (string.isEmpty()) {
                        this.zzj.zzr().zzi().zza("empty secure ID. appId", zzez.zza(zzaVarZza.zzj()));
                    }
                    zzaVarZza.zzm(string);
                }
                this.zzj.zzx().zzaa();
                com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZzc = zzaVarZza.zzc(Build.MODEL);
                this.zzj.zzx().zzaa();
                zzaVarZzc.zzb(Build.VERSION.RELEASE).zzf((int) this.zzj.zzx().zzf()).zzd(this.zzj.zzx().zzg());
                if (!this.zzj.zzb().zza(zzaq.zzcl)) {
                    zzaVarZza.zzj(zznVar.zzl);
                }
                if (this.zzj.zzab()) {
                    zzaVarZza.zzj();
                    if (!TextUtils.isEmpty(null)) {
                        zzaVarZza.zzn(null);
                    }
                }
                zzf zzfVarZzb2 = zze().zzb(zznVar.zza);
                if (zzfVarZzb2 == null) {
                    zzfVarZzb2 = new zzf(this.zzj, zznVar.zza);
                    zzfVarZzb2.zza(this.zzj.zzi().zzk());
                    zzfVarZzb2.zzf(zznVar.zzk);
                    zzfVarZzb2.zzb(zznVar.zzb);
                    zzfVarZzb2.zze(this.zzj.zzc().zzb(zznVar.zza));
                    zzfVarZzb2.zzg(j3);
                    zzfVarZzb2.zza(j3);
                    zzfVarZzb2.zzb(j3);
                    zzfVarZzb2.zzg(zznVar.zzc);
                    zzfVarZzb2.zzc(zznVar.zzj);
                    zzfVarZzb2.zzh(zznVar.zzd);
                    zzfVarZzb2.zzd(zznVar.zze);
                    zzfVarZzb2.zze(zznVar.zzf);
                    zzfVarZzb2.zza(zznVar.zzh);
                    if (!this.zzj.zzb().zza(zzaq.zzcl)) {
                        zzfVarZzb2.zzp(zznVar.zzl);
                    }
                    zzfVarZzb2.zzf(zznVar.zzt);
                    zze().zza(zzfVarZzb2);
                }
                if (!TextUtils.isEmpty(zzfVarZzb2.zzd())) {
                    zzaVarZza.zzi(zzfVarZzb2.zzd());
                }
                if (!TextUtils.isEmpty(zzfVarZzb2.zzi())) {
                    zzaVarZza.zzl(zzfVarZzb2.zzi());
                }
                List<zzkt> listZza = zze().zza(zznVar.zza);
                for (?? r15 = z5; r15 < listZza.size(); r15++) {
                    com.google.android.gms.internal.measurement.zzcc.zzk.zza zzaVarZza2 = com.google.android.gms.internal.measurement.zzcc.zzk.zzj().zza(listZza.get(r15).zzc).zza(listZza.get(r15).zzd);
                    zzh().zza(zzaVarZza2, listZza.get(r15).zze);
                    zzaVarZza.zza(zzaVarZza2);
                }
                try {
                    long jZza2 = zze().zza((com.google.android.gms.internal.measurement.zzcc.zzg) ((com.google.android.gms.internal.measurement.zzib) zzaVarZza.zzv()));
                    zzad zzadVarZze2 = zze();
                    if (zzalVarZza.zze != null) {
                        Iterator<String> it = zzalVarZza.zze.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if ("_r".equals(it.next())) {
                                }
                            } else {
                                boolean zZzc = zzc().zzc(zzalVarZza.zza, zzalVarZza.zzb);
                                zzac zzacVarZza2 = zze().zza(zzx(), zzalVarZza.zza, false, false, false, false, false);
                                if (!zZzc || zzacVarZza2.zze >= this.zzj.zzb().zzc(zzalVarZza.zza)) {
                                    z2 = z5;
                                }
                            }
                            z2 = true;
                        }
                    } else {
                        z2 = z5;
                    }
                    if (zzadVarZze2.zza(zzalVarZza, jZza2, z2)) {
                        this.zzm = 0L;
                    }
                } catch (IOException e2) {
                    this.zzj.zzr().zzf().zza("Data loss. Failed to insert raw event metadata. appId", zzez.zza(zzaVarZza.zzj()), e2);
                }
                zze().b_();
                zze().zzh();
                zzz();
                this.zzj.zzr().zzx().zza("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
            } catch (Throwable th) {
                zze().zzh();
                throw th;
            }
        }
    }

    final void zzl() {
        zzf zzfVarZzb;
        String strZzad;
        zzw();
        zzk();
        this.zzs = true;
        try {
            this.zzj.zzu();
            Boolean boolZzag = this.zzj.zzw().zzag();
            if (boolZzag == null) {
                this.zzj.zzr().zzi().zza("Upload data called on the client side before use of service was decided");
                this.zzs = false;
                zzaa();
                return;
            }
            if (boolZzag.booleanValue()) {
                this.zzj.zzr().zzf().zza("Upload called in the client side when service should be used");
                this.zzs = false;
                zzaa();
                return;
            }
            if (this.zzm > 0) {
                zzz();
                this.zzs = false;
                zzaa();
                return;
            }
            zzw();
            if (this.zzv != null) {
                this.zzj.zzr().zzx().zza("Uploading requested multiple times");
                this.zzs = false;
                zzaa();
                return;
            }
            if (!zzd().zzf()) {
                this.zzj.zzr().zzx().zza("Network not connected, ignoring upload request");
                zzz();
                this.zzs = false;
                zzaa();
                return;
            }
            long jCurrentTimeMillis = this.zzj.zzm().currentTimeMillis();
            int iZzb = this.zzj.zzb().zzb(null, zzaq.zzap);
            long jZzv = jCurrentTimeMillis - zzy.zzv();
            for (int i = 0; i < iZzb && zza((String) null, jZzv); i++) {
            }
            long jZza = this.zzj.zzc().zzc.zza();
            if (jZza != 0) {
                this.zzj.zzr().zzw().zza("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - jZza)));
            }
            String strD_ = zze().d_();
            if (!TextUtils.isEmpty(strD_)) {
                if (this.zzx == -1) {
                    this.zzx = zze().zzaa();
                }
                List<Pair<com.google.android.gms.internal.measurement.zzcc.zzg, Long>> listZza = zze().zza(strD_, this.zzj.zzb().zzb(strD_, zzaq.zzf), Math.max(0, this.zzj.zzb().zzb(strD_, zzaq.zzg)));
                if (!listZza.isEmpty()) {
                    Iterator<Pair<com.google.android.gms.internal.measurement.zzcc.zzg, Long>> it = listZza.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strZzad = null;
                            break;
                        }
                        com.google.android.gms.internal.measurement.zzcc.zzg zzgVar = (com.google.android.gms.internal.measurement.zzcc.zzg) it.next().first;
                        if (!TextUtils.isEmpty(zzgVar.zzad())) {
                            strZzad = zzgVar.zzad();
                            break;
                        }
                    }
                    if (strZzad != null) {
                        for (int i2 = 0; i2 < listZza.size(); i2++) {
                            com.google.android.gms.internal.measurement.zzcc.zzg zzgVar2 = (com.google.android.gms.internal.measurement.zzcc.zzg) listZza.get(i2).first;
                            if (!TextUtils.isEmpty(zzgVar2.zzad()) && !zzgVar2.zzad().equals(strZzad)) {
                                listZza = listZza.subList(0, i2);
                                break;
                            }
                        }
                    }
                    com.google.android.gms.internal.measurement.zzcc.zzf.zza zzaVarZzb = com.google.android.gms.internal.measurement.zzcc.zzf.zzb();
                    int size = listZza.size();
                    ArrayList arrayList = new ArrayList(listZza.size());
                    boolean zZzg = this.zzj.zzb().zzg(strD_);
                    for (int i3 = 0; i3 < size; i3++) {
                        com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZzbl = ((com.google.android.gms.internal.measurement.zzcc.zzg) listZza.get(i3).first).zzbl();
                        com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar = zzaVarZzbl;
                        com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar2 = zzaVarZzbl;
                        arrayList.add((Long) listZza.get(i3).second);
                        com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVarZza = zzaVar2.zzg(this.zzj.zzb().zzf()).zza(jCurrentTimeMillis);
                        this.zzj.zzu();
                        zzaVarZza.zzb(false);
                        if (!zZzg) {
                            zzaVar2.zzn();
                        }
                        if (this.zzj.zzb().zze(strD_, zzaq.zzay)) {
                            zzaVar2.zzl(zzh().zza(((com.google.android.gms.internal.measurement.zzcc.zzg) ((com.google.android.gms.internal.measurement.zzib) zzaVar2.zzv())).zzbi()));
                        }
                        zzaVarZzb.zza(zzaVar2);
                    }
                    String strZza = this.zzj.zzr().zza(2) ? zzh().zza((com.google.android.gms.internal.measurement.zzcc.zzf) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzb.zzv())) : null;
                    zzh();
                    byte[] bArrZzbi = ((com.google.android.gms.internal.measurement.zzcc.zzf) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzb.zzv())).zzbi();
                    String strZza2 = zzaq.zzp.zza(null);
                    try {
                        URL url = new URL(strZza2);
                        Preconditions.checkArgument(!arrayList.isEmpty());
                        if (this.zzv != null) {
                            this.zzj.zzr().zzf().zza("Set uploading progress before finishing the previous upload");
                        } else {
                            this.zzv = new ArrayList(arrayList);
                        }
                        this.zzj.zzc().zzd.zza(jCurrentTimeMillis);
                        String strZzx = "?";
                        if (size > 0) {
                            strZzx = zzaVarZzb.zza(0).zzx();
                        }
                        this.zzj.zzr().zzx().zza("Uploading data. app, uncompressed size, data", strZzx, Integer.valueOf(bArrZzbi.length), strZza);
                        this.zzr = true;
                        zzfc zzfcVarZzd = zzd();
                        zzkm zzkmVar = new zzkm(this, strD_);
                        zzfcVarZzd.zzd();
                        zzfcVarZzd.zzak();
                        Preconditions.checkNotNull(url);
                        Preconditions.checkNotNull(bArrZzbi);
                        Preconditions.checkNotNull(zzkmVar);
                        zzfcVarZzd.zzq().zzb(new zzfg(zzfcVarZzd, strD_, url, bArrZzbi, null, zzkmVar));
                    } catch (MalformedURLException unused) {
                        this.zzj.zzr().zzf().zza("Failed to parse upload URL. Not uploading. appId", zzez.zza(strD_), strZza2);
                    }
                }
            } else {
                this.zzx = -1L;
                String strZza3 = zze().zza(jCurrentTimeMillis - zzy.zzv());
                if (!TextUtils.isEmpty(strZza3) && (zzfVarZzb = zze().zzb(strZza3)) != null) {
                    zza(zzfVarZzb);
                }
            }
            this.zzs = false;
            zzaa();
        } catch (Throwable th) {
            this.zzs = false;
            zzaa();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v50 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v50 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v50 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v50 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v51 ??, new type: android.database.Cursor
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v51 ??, new type: android.database.Cursor
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v65 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v65 ??, new type: android.database.Cursor
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v112 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v112 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v112 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v112 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v40 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v40 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v49 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v49 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v49 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v49 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r51v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r51v0 'this'  ??, new type: com.google.android.gms.measurement.internal.zzkk
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v83 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v83 ??, new type: android.database.Cursor
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v83 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v83 ??, new type: android.database.Cursor
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v90 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v90 ??, new type: android.database.sqlite.SQLiteDatabase
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v0 ??, new type: com.google.android.gms.measurement.internal.zzad
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v0 ??, new type: com.google.android.gms.measurement.internal.zzad
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v68 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v68 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v69 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v69 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v72 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v72 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r51v0 'this'  ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r51v0 'this'  ??, new type: com.google.android.gms.measurement.internal.zzkk
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$0(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v68 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private final boolean zza(java.lang.String r52, long r53) {
        /*
            Method dump skipped, instruction units count: 4013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkk.zza(java.lang.String, long):boolean");
    }

    private static void zza(com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar) {
        zzaVar.zzb(Long.MAX_VALUE).zzc(Long.MIN_VALUE);
        for (int i = 0; i < zzaVar.zzb(); i++) {
            com.google.android.gms.internal.measurement.zzcc.zzc zzcVarZzb = zzaVar.zzb(i);
            if (zzcVarZzb.zze() < zzaVar.zzf()) {
                zzaVar.zzb(zzcVarZzb.zze());
            }
            if (zzcVarZzb.zze() > zzaVar.zzg()) {
                zzaVar.zzc(zzcVarZzb.zze());
            }
        }
    }

    private final void zza(com.google.android.gms.internal.measurement.zzcc.zzg.zza zzaVar, long j, boolean z) {
        String str;
        zzkt zzktVar;
        String str2;
        if (!z) {
            str = "_lte";
        } else {
            str = "_se";
        }
        String str3 = str;
        zzkt zzktVarZzc = zze().zzc(zzaVar.zzj(), str3);
        if (zzktVarZzc == null || zzktVarZzc.zze == null) {
            zzktVar = new zzkt(zzaVar.zzj(), TtmlNode.TEXT_EMPHASIS_AUTO, str3, this.zzj.zzm().currentTimeMillis(), Long.valueOf(j));
        } else {
            zzktVar = new zzkt(zzaVar.zzj(), TtmlNode.TEXT_EMPHASIS_AUTO, str3, this.zzj.zzm().currentTimeMillis(), Long.valueOf(((Long) zzktVarZzc.zze).longValue() + j));
        }
        com.google.android.gms.internal.measurement.zzcc.zzk zzkVar = (com.google.android.gms.internal.measurement.zzcc.zzk) ((com.google.android.gms.internal.measurement.zzib) com.google.android.gms.internal.measurement.zzcc.zzk.zzj().zza(str3).zza(this.zzj.zzm().currentTimeMillis()).zzb(((Long) zzktVar.zze).longValue()).zzv());
        int iZza = zzks.zza(zzaVar, str3);
        if (iZza >= 0) {
            zzaVar.zza(iZza, zzkVar);
        } else {
            zzaVar.zza(zzkVar);
        }
        if (j > 0) {
            zze().zza(zzktVar);
            if (!z) {
                str2 = "lifetime";
            } else {
                str2 = "session-scoped";
            }
            this.zzj.zzr().zzx().zza("Updated engagement user property. scope, value", str2, zzktVar.zze);
        }
    }

    private final boolean zza(com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar, com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar2) {
        Preconditions.checkArgument("_e".equals(zzaVar.zzd()));
        zzh();
        com.google.android.gms.internal.measurement.zzcc.zze zzeVarZza = zzks.zza((com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) zzaVar.zzv()), "_sc");
        String strZzd = zzeVarZza == null ? null : zzeVarZza.zzd();
        zzh();
        com.google.android.gms.internal.measurement.zzcc.zze zzeVarZza2 = zzks.zza((com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) zzaVar2.zzv()), "_pc");
        String strZzd2 = zzeVarZza2 != null ? zzeVarZza2.zzd() : null;
        if (strZzd2 == null || !strZzd2.equals(strZzd)) {
            return false;
        }
        zzb(zzaVar, zzaVar2);
        return true;
    }

    private final void zzb(com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar, com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar2) {
        Preconditions.checkArgument("_e".equals(zzaVar.zzd()));
        zzh();
        com.google.android.gms.internal.measurement.zzcc.zze zzeVarZza = zzks.zza((com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) zzaVar.zzv()), "_et");
        if (!zzeVarZza.zze() || zzeVarZza.zzf() <= 0) {
            return;
        }
        long jZzf = zzeVarZza.zzf();
        zzh();
        com.google.android.gms.internal.measurement.zzcc.zze zzeVarZza2 = zzks.zza((com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) zzaVar2.zzv()), "_et");
        if (zzeVarZza2 != null && zzeVarZza2.zzf() > 0) {
            jZzf += zzeVarZza2.zzf();
        }
        zzh().zza(zzaVar2, "_et", Long.valueOf(jZzf));
        zzh().zza(zzaVar, "_fr", (Object) 1L);
    }

    private static void zza(com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar, String str) {
        List<com.google.android.gms.internal.measurement.zzcc.zze> listZza = zzaVar.zza();
        for (int i = 0; i < listZza.size(); i++) {
            if (str.equals(listZza.get(i).zzb())) {
                zzaVar.zzb(i);
                return;
            }
        }
    }

    private static void zza(com.google.android.gms.internal.measurement.zzcc.zzc.zza zzaVar, int i, String str) {
        List<com.google.android.gms.internal.measurement.zzcc.zze> listZza = zzaVar.zza();
        for (int i2 = 0; i2 < listZza.size(); i2++) {
            if ("_err".equals(listZza.get(i2).zzb())) {
                return;
            }
        }
        zzaVar.zza((com.google.android.gms.internal.measurement.zzcc.zze) ((com.google.android.gms.internal.measurement.zzib) com.google.android.gms.internal.measurement.zzcc.zze.zzm().zza("_err").zza(Long.valueOf(i).longValue()).zzv())).zza((com.google.android.gms.internal.measurement.zzcc.zze) ((com.google.android.gms.internal.measurement.zzib) com.google.android.gms.internal.measurement.zzcc.zze.zzm().zza("_ev").zzb(str).zzv()));
    }

    final void zza(int i, Throwable th, byte[] bArr, String str) {
        int iDelete;
        zzw();
        zzk();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzr = false;
                zzaa();
                throw th2;
            }
        }
        List<Long> list = this.zzv;
        this.zzv = null;
        if ((i == 200 || i == 204) && th == null) {
            try {
                this.zzj.zzc().zzc.zza(this.zzj.zzm().currentTimeMillis());
                this.zzj.zzc().zzd.zza(0L);
                zzz();
                this.zzj.zzr().zzx().zza("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                zze().zzf();
                try {
                    for (Long l : list) {
                        try {
                            zzad zzadVarZze = zze();
                            long jLongValue = l.longValue();
                            zzadVarZze.zzd();
                            zzadVarZze.zzak();
                            SQLiteDatabase sQLiteDatabaseC_ = zzadVarZze.c_();
                            String[] strArr = {String.valueOf(jLongValue)};
                            try {
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete = sQLiteDatabaseC_.delete("queue", "rowid=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                                    iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "queue", "rowid=?", strArr);
                                }
                                if (iDelete != 1) {
                                    throw new SQLiteException("Deleted fewer rows from queue than expected");
                                }
                            } catch (SQLiteException e) {
                                zzadVarZze.zzr().zzf().zza("Failed to delete a bundle in a queue table", e);
                                throw e;
                            }
                        } catch (SQLiteException e2) {
                            List<Long> list2 = this.zzw;
                            if (list2 == null || !list2.contains(l)) {
                                throw e2;
                            }
                        }
                    }
                    zze().b_();
                    zze().zzh();
                    this.zzw = null;
                    if (zzd().zzf() && zzy()) {
                        zzl();
                    } else {
                        this.zzx = -1L;
                        zzz();
                    }
                    this.zzm = 0L;
                } catch (Throwable th3) {
                    zze().zzh();
                    throw th3;
                }
            } catch (SQLiteException e3) {
                this.zzj.zzr().zzf().zza("Database error while trying to delete uploaded bundles", e3);
                this.zzm = this.zzj.zzm().elapsedRealtime();
                this.zzj.zzr().zzx().zza("Disable upload, time", Long.valueOf(this.zzm));
            }
        } else {
            this.zzj.zzr().zzx().zza("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.zzj.zzc().zzd.zza(this.zzj.zzm().currentTimeMillis());
            if (i == 503 || i == 429) {
                this.zzj.zzc().zze.zza(this.zzj.zzm().currentTimeMillis());
            }
            zze().zza(list);
            zzz();
        }
        this.zzr = false;
        zzaa();
    }

    private final boolean zzy() {
        zzw();
        zzk();
        return zze().zzy() || !TextUtils.isEmpty(zze().d_());
    }

    private final void zza(zzf zzfVar) {
        zzkk zzkkVar;
        ArrayMap arrayMap;
        zzw();
        if (zzoe.zzb() && this.zzj.zzb().zze(zzfVar.zzc(), zzaq.zzbn)) {
            if (TextUtils.isEmpty(zzfVar.zze()) && TextUtils.isEmpty(zzfVar.zzg()) && TextUtils.isEmpty(zzfVar.zzf())) {
                zza(zzfVar.zzc(), 204, null, null, null);
                return;
            }
            zzkkVar = this;
        } else {
            zzkkVar = this;
            if (TextUtils.isEmpty(zzfVar.zze()) && TextUtils.isEmpty(zzfVar.zzf())) {
                zzkkVar.zza(zzfVar.zzc(), 204, null, null, null);
                return;
            }
        }
        String strZza = zzkkVar.zzj.zzb().zza(zzfVar);
        try {
            URL url = new URL(strZza);
            zzkkVar.zzj.zzr().zzx().zza("Fetching remote configuration", zzfVar.zzc());
            com.google.android.gms.internal.measurement.zzca.zzb zzbVarZza = zzkkVar.zzc().zza(zzfVar.zzc());
            String strZzb = zzkkVar.zzc().zzb(zzfVar.zzc());
            if (zzbVarZza == null || TextUtils.isEmpty(strZzb)) {
                arrayMap = null;
            } else {
                arrayMap = new ArrayMap();
                arrayMap.put("If-Modified-Since", strZzb);
            }
            zzkkVar.zzq = true;
            zzfc zzfcVarZzd = zzkkVar.zzd();
            String strZzc = zzfVar.zzc();
            zzkp zzkpVar = new zzkp(zzkkVar);
            zzfcVarZzd.zzd();
            zzfcVarZzd.zzak();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzkpVar);
            zzfcVarZzd.zzq().zzb(new zzfg(zzfcVarZzd, strZzc, url, null, arrayMap, zzkpVar));
        } catch (MalformedURLException unused) {
            zzkkVar.zzj.zzr().zzf().zza("Failed to parse config URL. Not fetching. appId", zzez.zza(zzfVar.zzc()), strZza);
        }
    }

    final void zza(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        zzw();
        zzk();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzq = false;
                zzaa();
                throw th2;
            }
        }
        this.zzj.zzr().zzx().zza("onConfigFetched. Response size", Integer.valueOf(bArr.length));
        zze().zzf();
        try {
            zzf zzfVarZzb = zze().zzb(str);
            boolean z = (i == 200 || i == 204 || i == 304) && th == null;
            if (zzfVarZzb == null) {
                this.zzj.zzr().zzi().zza("App does not exist in onConfigFetched. appId", zzez.zza(str));
            } else if (z || i == 404) {
                List<String> list = map != null ? map.get("Last-Modified") : null;
                String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                if (i == 404 || i == 304) {
                    if (zzc().zza(str) == null && !zzc().zza(str, null, null)) {
                        zze().zzh();
                        this.zzq = false;
                        zzaa();
                        return;
                    }
                } else if (!zzc().zza(str, bArr, str2)) {
                    zze().zzh();
                    this.zzq = false;
                    zzaa();
                    return;
                }
                zzfVarZzb.zzh(this.zzj.zzm().currentTimeMillis());
                zze().zza(zzfVarZzb);
                if (i == 404) {
                    this.zzj.zzr().zzk().zza("Config not found. Using empty config. appId", str);
                } else {
                    this.zzj.zzr().zzx().zza("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                }
                if (zzd().zzf() && zzy()) {
                    zzl();
                } else {
                    zzz();
                }
            } else {
                zzfVarZzb.zzi(this.zzj.zzm().currentTimeMillis());
                zze().zza(zzfVarZzb);
                this.zzj.zzr().zzx().zza("Fetching config failed. code, error", Integer.valueOf(i), th);
                zzc().zzc(str);
                this.zzj.zzc().zzd.zza(this.zzj.zzm().currentTimeMillis());
                if (i == 503 || i == 429) {
                    this.zzj.zzc().zze.zza(this.zzj.zzm().currentTimeMillis());
                }
                zzz();
            }
            zze().b_();
            zze().zzh();
            this.zzq = false;
            zzaa();
        } catch (Throwable th3) {
            zze().zzh();
            throw th3;
        }
    }

    private final void zzz() {
        long jMax;
        long jMax2;
        zzw();
        zzk();
        if (this.zzm > 0) {
            long jAbs = 3600000 - Math.abs(this.zzj.zzm().elapsedRealtime() - this.zzm);
            if (jAbs > 0) {
                this.zzj.zzr().zzx().zza("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                zzt().zzb();
                zzv().zzf();
                return;
            }
            this.zzm = 0L;
        }
        if (!this.zzj.zzag() || !zzy()) {
            this.zzj.zzr().zzx().zza("Nothing to upload or uploading impossible");
            zzt().zzb();
            zzv().zzf();
            return;
        }
        long jCurrentTimeMillis = this.zzj.zzm().currentTimeMillis();
        long jMax3 = Math.max(0L, zzaq.zzz.zza(null).longValue());
        boolean z = zze().zzz() || zze().zzk();
        if (z) {
            String strZzw = this.zzj.zzb().zzw();
            if (!TextUtils.isEmpty(strZzw) && !".none.".equals(strZzw)) {
                jMax = Math.max(0L, zzaq.zzu.zza(null).longValue());
            } else {
                jMax = Math.max(0L, zzaq.zzt.zza(null).longValue());
            }
        } else {
            jMax = Math.max(0L, zzaq.zzs.zza(null).longValue());
        }
        long jZza = this.zzj.zzc().zzc.zza();
        long jZza2 = this.zzj.zzc().zzd.zza();
        long j = 0;
        long jMax4 = Math.max(zze().zzw(), zze().zzx());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jZza - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jZza2 - jCurrentTimeMillis);
            long jMax5 = Math.max(jAbs3, jAbs4);
            long jMin = jAbs2 + jMax3;
            if (z && jMax5 > 0) {
                jMin = Math.min(jAbs2, jMax5) + jMax;
            }
            jMax2 = !zzh().zza(jMax5, jMax) ? jMax5 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    if (i >= Math.min(20, Math.max(0, zzaq.zzab.zza(null).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    jMax2 += Math.max(j, zzaq.zzaa.zza(null).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i++;
                    j = 0;
                }
            }
            j = 0;
        }
        if (jMax2 == j) {
            this.zzj.zzr().zzx().zza("Next upload time is 0");
            zzt().zzb();
            zzv().zzf();
            return;
        }
        if (!zzd().zzf()) {
            this.zzj.zzr().zzx().zza("No network");
            zzt().zza();
            zzv().zzf();
            return;
        }
        long jZza3 = this.zzj.zzc().zze.zza();
        long jMax6 = Math.max(0L, zzaq.zzq.zza(null).longValue());
        if (!zzh().zza(jZza3, jMax6)) {
            jMax2 = Math.max(jMax2, jZza3 + jMax6);
        }
        zzt().zzb();
        long jCurrentTimeMillis2 = jMax2 - this.zzj.zzm().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            jCurrentTimeMillis2 = Math.max(0L, zzaq.zzv.zza(null).longValue());
            this.zzj.zzc().zzc.zza(this.zzj.zzm().currentTimeMillis());
        }
        this.zzj.zzr().zzx().zza("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        zzv().zza(jCurrentTimeMillis2);
    }

    final void zza(Runnable runnable) {
        zzw();
        if (this.zzn == null) {
            this.zzn = new ArrayList();
        }
        this.zzn.add(runnable);
    }

    private final void zzaa() {
        zzw();
        if (this.zzq || this.zzr || this.zzs) {
            this.zzj.zzr().zzx().zza("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzq), Boolean.valueOf(this.zzr), Boolean.valueOf(this.zzs));
            return;
        }
        this.zzj.zzr().zzx().zza("Stopping uploading service(s)");
        List<Runnable> list = this.zzn;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.zzn.clear();
    }

    private final Boolean zzb(zzf zzfVar) {
        try {
            if (zzfVar.zzm() != -2147483648L) {
                if (zzfVar.zzm() == Wrappers.packageManager(this.zzj.zzn()).getPackageInfo(zzfVar.zzc(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzj.zzn()).getPackageInfo(zzfVar.zzc(), 0).versionName;
                if (zzfVar.zzl() != null && zzfVar.zzl().equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    final void zzo() {
        zzw();
        zzk();
        if (this.zzl) {
            return;
        }
        this.zzl = true;
        if (zzab()) {
            int iZza = zza(this.zzu);
            int iZzaf = this.zzj.zzy().zzaf();
            zzw();
            if (iZza > iZzaf) {
                this.zzj.zzr().zzf().zza("Panic: can't downgrade version. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzaf));
            } else if (iZza < iZzaf) {
                if (zza(iZzaf, this.zzu)) {
                    this.zzj.zzr().zzx().zza("Storage version upgraded. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzaf));
                } else {
                    this.zzj.zzr().zzf().zza("Storage version upgrade failed. Previous, current version", Integer.valueOf(iZza), Integer.valueOf(iZzaf));
                }
            }
        }
    }

    private final boolean zzab() {
        FileLock fileLock;
        zzw();
        if (this.zzj.zzb().zza(zzaq.zzbl) && (fileLock = this.zzt) != null && fileLock.isValid()) {
            this.zzj.zzr().zzx().zza("Storage concurrent access okay");
            return true;
        }
        try {
            FileChannel channel = new RandomAccessFile(new File(this.zzj.zzn().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.zzu = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.zzt = fileLockTryLock;
            if (fileLockTryLock != null) {
                this.zzj.zzr().zzx().zza("Storage concurrent access okay");
                return true;
            }
            this.zzj.zzr().zzf().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            this.zzj.zzr().zzf().zza("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            this.zzj.zzr().zzf().zza("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            this.zzj.zzr().zzi().zza("Storage lock already acquired", e3);
            return false;
        }
    }

    private final int zza(FileChannel fileChannel) {
        zzw();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.zzj.zzr().zzf().zza("Bad channel to read from");
            return 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int i = fileChannel.read(byteBufferAllocate);
            if (i == 4) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.getInt();
            }
            if (i != -1) {
                this.zzj.zzr().zzi().zza("Unexpected data length. Bytes read", Integer.valueOf(i));
            }
            return 0;
        } catch (IOException e) {
            this.zzj.zzr().zzf().zza("Failed to read from channel", e);
            return 0;
        }
    }

    private final boolean zza(int i, FileChannel fileChannel) {
        zzw();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.zzj.zzr().zzf().zza("Bad channel to read from");
            return false;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.flip();
        try {
            fileChannel.truncate(0L);
            this.zzj.zzb().zza(zzaq.zzby);
            fileChannel.write(byteBufferAllocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                this.zzj.zzr().zzf().zza("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e) {
            this.zzj.zzr().zzf().zza("Failed to write to channel", e);
            return false;
        }
    }

    final void zza(zzn zznVar) {
        int iDelete;
        int iDelete2;
        int iDelete3;
        int iDelete4;
        int iDelete5;
        int iDelete6;
        int iDelete7;
        int iDelete8;
        int iDelete9;
        int iDelete10;
        if (this.zzv != null) {
            ArrayList arrayList = new ArrayList();
            this.zzw = arrayList;
            arrayList.addAll(this.zzv);
        }
        zzad zzadVarZze = zze();
        String str = zznVar.zza;
        Preconditions.checkNotEmpty(str);
        zzadVarZze.zzd();
        zzadVarZze.zzak();
        try {
            SQLiteDatabase sQLiteDatabaseC_ = zzadVarZze.c_();
            String[] strArr = {str};
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete = sQLiteDatabaseC_.delete("apps", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "apps", "app_id=?", strArr);
            }
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete2 = sQLiteDatabaseC_.delete("events", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_;
                iDelete2 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "events", "app_id=?", strArr);
            }
            int i = iDelete + iDelete2;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete3 = sQLiteDatabaseC_.delete("user_attributes", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase3 = sQLiteDatabaseC_;
                iDelete3 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "user_attributes", "app_id=?", strArr);
            }
            int i2 = i + iDelete3;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete4 = sQLiteDatabaseC_.delete("conditional_properties", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase4 = sQLiteDatabaseC_;
                iDelete4 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "conditional_properties", "app_id=?", strArr);
            }
            int i3 = i2 + iDelete4;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete5 = sQLiteDatabaseC_.delete("raw_events", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase5 = sQLiteDatabaseC_;
                iDelete5 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events", "app_id=?", strArr);
            }
            int i4 = i3 + iDelete5;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete6 = sQLiteDatabaseC_.delete("raw_events_metadata", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase6 = sQLiteDatabaseC_;
                iDelete6 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events_metadata", "app_id=?", strArr);
            }
            int i5 = i4 + iDelete6;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete7 = sQLiteDatabaseC_.delete("queue", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase7 = sQLiteDatabaseC_;
                iDelete7 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "queue", "app_id=?", strArr);
            }
            int i6 = i5 + iDelete7;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete8 = sQLiteDatabaseC_.delete("audience_filter_values", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase8 = sQLiteDatabaseC_;
                iDelete8 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "audience_filter_values", "app_id=?", strArr);
            }
            int i7 = i6 + iDelete8;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete9 = sQLiteDatabaseC_.delete("main_event_params", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase9 = sQLiteDatabaseC_;
                iDelete9 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "main_event_params", "app_id=?", strArr);
            }
            int i8 = i7 + iDelete9;
            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                iDelete10 = sQLiteDatabaseC_.delete("default_event_params", "app_id=?", strArr);
            } else {
                SQLiteDatabase sQLiteDatabase10 = sQLiteDatabaseC_;
                iDelete10 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "default_event_params", "app_id=?", strArr);
            }
            int i9 = i8 + iDelete10;
            if (i9 > 0) {
                zzadVarZze.zzr().zzx().zza("Reset analytics data. app, records", str, Integer.valueOf(i9));
            }
        } catch (SQLiteException e) {
            zzadVarZze.zzr().zzf().zza("Error resetting analytics data. appId, error", zzez.zza(str), e);
        }
        if (zznVar.zzh) {
            zzb(zznVar);
        }
    }

    final void zza(zzkr zzkrVar, zzn zznVar) {
        long jLongValue;
        zzw();
        zzk();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            int iZzc = this.zzj.zzi().zzc(zzkrVar.zza);
            int length = 0;
            if (iZzc != 0) {
                this.zzj.zzi();
                this.zzj.zzi().zza(zznVar.zza, iZzc, "_ev", zzkw.zza(zzkrVar.zza, 24, true), zzkrVar.zza != null ? zzkrVar.zza.length() : 0);
                return;
            }
            int iZzb = this.zzj.zzi().zzb(zzkrVar.zza, zzkrVar.zza());
            if (iZzb != 0) {
                this.zzj.zzi();
                String strZza = zzkw.zza(zzkrVar.zza, 24, true);
                Object objZza = zzkrVar.zza();
                if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                    length = String.valueOf(objZza).length();
                }
                this.zzj.zzi().zza(zznVar.zza, iZzb, "_ev", strZza, length);
                return;
            }
            Object objZzc = this.zzj.zzi().zzc(zzkrVar.zza, zzkrVar.zza());
            if (objZzc == null) {
                return;
            }
            if ("_sid".equals(zzkrVar.zza)) {
                long j = zzkrVar.zzb;
                String str = zzkrVar.zze;
                zzkt zzktVarZzc = zze().zzc(zznVar.zza, "_sno");
                if (zzktVarZzc != null && (zzktVarZzc.zze instanceof Long)) {
                    jLongValue = ((Long) zzktVarZzc.zze).longValue();
                } else {
                    if (zzktVarZzc != null) {
                        this.zzj.zzr().zzi().zza("Retrieved last session number from database does not contain a valid (long) value", zzktVarZzc.zze);
                    }
                    zzak zzakVarZza = zze().zza(zznVar.zza, "_s");
                    if (zzakVarZza != null) {
                        jLongValue = zzakVarZza.zzc;
                        this.zzj.zzr().zzx().zza("Backfill the session number. Last used session number", Long.valueOf(jLongValue));
                    } else {
                        jLongValue = 0;
                    }
                }
                zza(new zzkr("_sno", j, Long.valueOf(jLongValue + 1), str), zznVar);
            }
            zzkt zzktVar = new zzkt(zznVar.zza, zzkrVar.zze, zzkrVar.zza, zzkrVar.zzb, objZzc);
            this.zzj.zzr().zzx().zza("Setting user property", this.zzj.zzj().zzc(zzktVar.zzc), objZzc);
            zze().zzf();
            try {
                zzc(zznVar);
                boolean zZza = zze().zza(zzktVar);
                zze().b_();
                if (!zZza) {
                    this.zzj.zzr().zzf().zza("Too many unique user properties are set. Ignoring user property", this.zzj.zzj().zzc(zzktVar.zzc), zzktVar.zze);
                    this.zzj.zzi().zza(zznVar.zza, 9, (String) null, (String) null, 0);
                }
            } finally {
                zze().zzh();
            }
        }
    }

    final void zzb(zzkr zzkrVar, zzn zznVar) {
        zzw();
        zzk();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            if ("_npa".equals(zzkrVar.zza) && zznVar.zzs != null) {
                this.zzj.zzr().zzw().zza("Falling back to manifest metadata value for ad personalization");
                zza(new zzkr("_npa", this.zzj.zzm().currentTimeMillis(), Long.valueOf(zznVar.zzs.booleanValue() ? 1L : 0L), TtmlNode.TEXT_EMPHASIS_AUTO), zznVar);
                return;
            }
            this.zzj.zzr().zzw().zza("Removing user property", this.zzj.zzj().zzc(zzkrVar.zza));
            zze().zzf();
            try {
                zzc(zznVar);
                zze().zzb(zznVar.zza, zzkrVar.zza);
                zze().b_();
                this.zzj.zzr().zzw().zza("User property removed", this.zzj.zzj().zzc(zzkrVar.zza));
            } finally {
                zze().zzh();
            }
        }
    }

    final void zza(zzkl zzklVar) {
        this.zzo++;
    }

    final void zzp() {
        this.zzp++;
    }

    final zzgd zzs() {
        return this.zzj;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0280  */
    /* JADX WARN: Code duplicated, block: B:118:0x0285 A[Catch: all -> 0x0526, TryCatch #1 {all -> 0x0526, blocks: (B:25:0x00a0, B:27:0x00ae, B:45:0x0112, B:47:0x0120, B:49:0x0139, B:50:0x0161, B:53:0x0171, B:57:0x0182, B:59:0x0186, B:61:0x0192, B:63:0x0199, B:65:0x01a5, B:67:0x01ac, B:69:0x01b8, B:71:0x01bf, B:73:0x01cb, B:75:0x01d2, B:77:0x01de, B:79:0x01e5, B:81:0x01f1, B:83:0x01f8, B:85:0x0204, B:87:0x020b, B:89:0x0217, B:91:0x021a, B:88:0x0210, B:84:0x01fd, B:80:0x01ea, B:76:0x01d7, B:72:0x01c4, B:68:0x01b1, B:64:0x019e, B:60:0x018b, B:97:0x0231, B:54:0x0176, B:101:0x0249, B:103:0x0254, B:108:0x0264, B:110:0x026c, B:112:0x0272, B:116:0x0282, B:118:0x0285, B:119:0x02a6, B:121:0x02ab, B:127:0x02cc, B:130:0x02de, B:132:0x02fe, B:133:0x030c, B:135:0x033d, B:137:0x0345, B:139:0x0349, B:140:0x034c, B:142:0x036d, B:180:0x0449, B:181:0x044c, B:192:0x04b8, B:194:0x04c8, B:196:0x04e2, B:197:0x04e9, B:201:0x0517, B:144:0x0386, B:149:0x03b3, B:151:0x03bb, B:153:0x03c4, B:157:0x03d8, B:161:0x03e6, B:165:0x03f1, B:158:0x03de, B:166:0x03fd, B:171:0x042a, B:173:0x0432, B:175:0x043a, B:177:0x0440, B:169:0x0412, B:147:0x039a, B:184:0x0463, B:186:0x0496, B:188:0x049e, B:190:0x04a2, B:191:0x04a5, B:198:0x04fc, B:200:0x0500, B:124:0x02bb, B:31:0x00c0, B:33:0x00c4, B:37:0x00d7, B:39:0x00ef, B:41:0x00f9, B:44:0x0105), top: B:209:0x00a0, inners: #0, #2 }] */
    final void zzb(zzn zznVar) {
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        long j3;
        zzak zzakVarZza;
        long j4;
        long j5;
        PackageInfo packageInfo;
        long j6;
        boolean z;
        long j7;
        int i4;
        int i5;
        zzad zzadVar;
        int iDelete;
        int iDelete2;
        int iDelete3;
        int iDelete4;
        int iDelete5;
        int iDelete6;
        int iDelete7;
        int iDelete8;
        int iDelete9;
        zzw();
        zzk();
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        if (zze(zznVar)) {
            zzf zzfVarZzb = zze().zzb(zznVar.zza);
            if (zzfVarZzb != null && TextUtils.isEmpty(zzfVarZzb.zze()) && !TextUtils.isEmpty(zznVar.zzb)) {
                zzfVarZzb.zzh(0L);
                zze().zza(zzfVarZzb);
                zzc().zzd(zznVar.zza);
            }
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            long jCurrentTimeMillis = zznVar.zzm;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = this.zzj.zzm().currentTimeMillis();
            }
            long j8 = jCurrentTimeMillis;
            this.zzj.zzx().zzi();
            int i6 = zznVar.zzn;
            if (i6 == 0 || i6 == 1) {
                i = i6;
            } else {
                this.zzj.zzr().zzi().zza("Incorrect app type, assuming installed app. appId, appType", zzez.zza(zznVar.zza), Integer.valueOf(i6));
                i = 0;
            }
            zze().zzf();
            try {
                zzkt zzktVarZzc = zze().zzc(zznVar.zza, "_npa");
                if (zzktVarZzc != null && !TtmlNode.TEXT_EMPHASIS_AUTO.equals(zzktVarZzc.zzb)) {
                    i2 = i;
                    j = j8;
                    j2 = 1;
                    i3 = 0;
                } else if (zznVar.zzs != null) {
                    j = j8;
                    i2 = i;
                    j2 = 1;
                    i3 = 0;
                    zzkr zzkrVar = new zzkr("_npa", j, Long.valueOf(zznVar.zzs.booleanValue() ? 1L : 0L), TtmlNode.TEXT_EMPHASIS_AUTO);
                    if (zzktVarZzc == null || !zzktVarZzc.zze.equals(zzkrVar.zzc)) {
                        zza(zzkrVar, zznVar);
                    }
                } else {
                    i2 = i;
                    j = j8;
                    j2 = 1;
                    i3 = 0;
                    if (zzktVarZzc != null) {
                        zzb(new zzkr("_npa", j, null, TtmlNode.TEXT_EMPHASIS_AUTO), zznVar);
                    }
                }
                zzf zzfVarZzb2 = zze().zzb(zznVar.zza);
                ApplicationInfo applicationInfo = null;
                if (zzfVarZzb2 != null) {
                    this.zzj.zzi();
                    j3 = j2;
                    if (zzkw.zza(zznVar.zzb, zzfVarZzb2.zze(), zznVar.zzr, zzfVarZzb2.zzf())) {
                        this.zzj.zzr().zzi().zza("New GMP App Id passed in. Removing cached database data. appId", zzez.zza(zzfVarZzb2.zzc()));
                        zzad zzadVarZze = zze();
                        String strZzc = zzfVarZzb2.zzc();
                        zzadVarZze.zzak();
                        zzadVarZze.zzd();
                        Preconditions.checkNotEmpty(strZzc);
                        try {
                            SQLiteDatabase sQLiteDatabaseC_ = zzadVarZze.c_();
                            String[] strArr = new String[1];
                            strArr[i3] = strZzc;
                            if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                iDelete = sQLiteDatabaseC_.delete("events", "app_id=?", strArr);
                            } else {
                                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                                iDelete = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "events", "app_id=?", strArr);
                            }
                            zzadVar = zzadVarZze;
                            try {
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete2 = sQLiteDatabaseC_.delete("user_attributes", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_;
                                    iDelete2 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "user_attributes", "app_id=?", strArr);
                                }
                                int i7 = iDelete + iDelete2;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete3 = sQLiteDatabaseC_.delete("conditional_properties", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase3 = sQLiteDatabaseC_;
                                    iDelete3 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "conditional_properties", "app_id=?", strArr);
                                }
                                int i8 = i7 + iDelete3;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete4 = sQLiteDatabaseC_.delete("apps", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase4 = sQLiteDatabaseC_;
                                    iDelete4 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "apps", "app_id=?", strArr);
                                }
                                int i9 = i8 + iDelete4;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete5 = sQLiteDatabaseC_.delete("raw_events", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase5 = sQLiteDatabaseC_;
                                    iDelete5 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events", "app_id=?", strArr);
                                }
                                int i10 = i9 + iDelete5;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete6 = sQLiteDatabaseC_.delete("raw_events_metadata", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase6 = sQLiteDatabaseC_;
                                    iDelete6 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "raw_events_metadata", "app_id=?", strArr);
                                }
                                int i11 = i10 + iDelete6;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete7 = sQLiteDatabaseC_.delete("event_filters", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase7 = sQLiteDatabaseC_;
                                    iDelete7 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "event_filters", "app_id=?", strArr);
                                }
                                int i12 = i11 + iDelete7;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete8 = sQLiteDatabaseC_.delete("property_filters", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase8 = sQLiteDatabaseC_;
                                    iDelete8 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "property_filters", "app_id=?", strArr);
                                }
                                int i13 = i12 + iDelete8;
                                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                                    iDelete9 = sQLiteDatabaseC_.delete("audience_filter_values", "app_id=?", strArr);
                                } else {
                                    SQLiteDatabase sQLiteDatabase9 = sQLiteDatabaseC_;
                                    iDelete9 = SQLiteInstrumentation.delete(sQLiteDatabaseC_, "audience_filter_values", "app_id=?", strArr);
                                }
                                int i14 = i13 + iDelete9;
                                if (i14 > 0) {
                                    zzadVar.zzr().zzx().zza("Deleted application data. app, records", strZzc, Integer.valueOf(i14));
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                zzadVar.zzr().zzf().zza("Error deleting application data. appId, error", zzez.zza(strZzc), e);
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            zzadVar = zzadVarZze;
                        }
                        zzfVarZzb2 = null;
                    }
                } else {
                    j3 = j2;
                }
                if (zzfVarZzb2 != null) {
                    if (zzfVarZzb2.zzm() != -2147483648L) {
                        j7 = -2147483648L;
                        if (zzfVarZzb2.zzm() != zznVar.zzj) {
                            i4 = 1;
                        }
                        if (zzfVarZzb2.zzm() == j7 || zzfVarZzb2.zzl() == null || zzfVarZzb2.zzl().equals(zznVar.zzc)) {
                            i5 = i3;
                        } else {
                            i5 = 1;
                        }
                        if ((i4 | i5) != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putString("_pv", zzfVarZzb2.zzl());
                            long j9 = j;
                            j = j9;
                            zza(new zzao("_au", new zzan(bundle), TtmlNode.TEXT_EMPHASIS_AUTO, j9), zznVar);
                        }
                    } else {
                        j7 = -2147483648L;
                    }
                    i4 = i3;
                    if (zzfVarZzb2.zzm() == j7) {
                        i5 = i3;
                    } else {
                        i5 = i3;
                    }
                    if ((i4 | i5) != 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("_pv", zzfVarZzb2.zzl());
                        long j10 = j;
                        j = j10;
                        zza(new zzao("_au", new zzan(bundle2), TtmlNode.TEXT_EMPHASIS_AUTO, j10), zznVar);
                    }
                }
                zzc(zznVar);
                if (i2 == 0) {
                    zzakVarZza = zze().zza(zznVar.zza, "_f");
                } else {
                    zzakVarZza = i2 == 1 ? zze().zza(zznVar.zza, "_v") : null;
                }
                if (zzakVarZza == null) {
                    long j11 = ((j / 3600000) + j3) * 3600000;
                    if (i2 == 0) {
                        zza(new zzkr("_fot", j, Long.valueOf(j11), TtmlNode.TEXT_EMPHASIS_AUTO), zznVar);
                        if (this.zzj.zzb().zze(zznVar.zzb, zzaq.zzar)) {
                            zzw();
                            this.zzj.zzf().zza(zznVar.zza);
                        }
                        zzw();
                        zzk();
                        Bundle bundle3 = new Bundle();
                        long j12 = j3;
                        bundle3.putLong("_c", j12);
                        bundle3.putLong("_r", j12);
                        bundle3.putLong("_uwa", 0L);
                        bundle3.putLong("_pfo", 0L);
                        bundle3.putLong("_sys", 0L);
                        bundle3.putLong("_sysu", 0L);
                        if (this.zzj.zzb().zze(zznVar.zza, zzaq.zzat)) {
                            j5 = 1;
                            bundle3.putLong("_et", 1L);
                        } else {
                            j5 = 1;
                        }
                        if (zznVar.zzq) {
                            bundle3.putLong("_dac", j5);
                        }
                        zzad zzadVarZze2 = zze();
                        String str = zznVar.zza;
                        Preconditions.checkNotEmpty(str);
                        zzadVarZze2.zzd();
                        zzadVarZze2.zzak();
                        long jZzh = zzadVarZze2.zzh(str, "first_open_count");
                        if (this.zzj.zzn().getPackageManager() == null) {
                            this.zzj.zzr().zzf().zza("PackageManager is null, first open report might be inaccurate. appId", zzez.zza(zznVar.zza));
                        } else {
                            try {
                                packageInfo = Wrappers.packageManager(this.zzj.zzn()).getPackageInfo(zznVar.zza, i3);
                            } catch (PackageManager.NameNotFoundException e3) {
                                this.zzj.zzr().zzf().zza("Package info is null, first open report might be inaccurate. appId", zzez.zza(zznVar.zza), e3);
                                packageInfo = null;
                            }
                            if (packageInfo != null && packageInfo.firstInstallTime != 0) {
                                if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                    if (!this.zzj.zzb().zza(zzaq.zzbs) || jZzh == 0) {
                                        bundle3.putLong("_uwa", 1L);
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                                zza(new zzkr("_fi", j, Long.valueOf(z ? 1L : 0L), TtmlNode.TEXT_EMPHASIS_AUTO), zznVar);
                            }
                            try {
                                applicationInfo = Wrappers.packageManager(this.zzj.zzn()).getApplicationInfo(zznVar.zza, 0);
                            } catch (PackageManager.NameNotFoundException e4) {
                                this.zzj.zzr().zzf().zza("Application info is null, first open report might be inaccurate. appId", zzez.zza(zznVar.zza), e4);
                            }
                            ApplicationInfo applicationInfo2 = applicationInfo;
                            if (applicationInfo2 != null) {
                                if ((applicationInfo2.flags & 1) != 0) {
                                    j6 = 1;
                                    bundle3.putLong("_sys", 1L);
                                } else {
                                    j6 = 1;
                                }
                                if ((applicationInfo2.flags & 128) != 0) {
                                    bundle3.putLong("_sysu", j6);
                                }
                            }
                        }
                        if (jZzh >= 0) {
                            bundle3.putLong("_pfo", jZzh);
                        }
                        long j13 = j;
                        j = j13;
                        zzb(new zzao("_f", new zzan(bundle3), TtmlNode.TEXT_EMPHASIS_AUTO, j13), zznVar);
                    } else if (i2 == 1) {
                        zza(new zzkr("_fvt", j, Long.valueOf(j11), TtmlNode.TEXT_EMPHASIS_AUTO), zznVar);
                        zzw();
                        zzk();
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("_c", 1L);
                        bundle4.putLong("_r", 1L);
                        if (this.zzj.zzb().zze(zznVar.zza, zzaq.zzat)) {
                            j4 = 1;
                            bundle4.putLong("_et", 1L);
                        } else {
                            j4 = 1;
                        }
                        if (zznVar.zzq) {
                            bundle4.putLong("_dac", j4);
                        }
                        long j14 = j;
                        j = j14;
                        zzb(new zzao("_v", new zzan(bundle4), TtmlNode.TEXT_EMPHASIS_AUTO, j14), zznVar);
                    }
                    if (!this.zzj.zzb().zze(zznVar.zza, zzaq.zzau)) {
                        Bundle bundle5 = new Bundle();
                        bundle5.putLong("_et", 1L);
                        if (this.zzj.zzb().zze(zznVar.zza, zzaq.zzat)) {
                            bundle5.putLong("_fr", 1L);
                        }
                        zzb(new zzao("_e", new zzan(bundle5), TtmlNode.TEXT_EMPHASIS_AUTO, j), zznVar);
                    }
                } else if (zznVar.zzi) {
                    zzb(new zzao("_cd", new zzan(new Bundle()), TtmlNode.TEXT_EMPHASIS_AUTO, j), zznVar);
                }
                zze().b_();
                zze().zzh();
            } catch (Throwable th) {
                zze().zzh();
                throw th;
            }
        }
    }

    private final zzn zza(String str) {
        zzf zzfVarZzb = zze().zzb(str);
        if (zzfVarZzb == null || TextUtils.isEmpty(zzfVarZzb.zzl())) {
            this.zzj.zzr().zzw().zza("No app data available; dropping", str);
            return null;
        }
        Boolean boolZzb = zzb(zzfVarZzb);
        if (boolZzb != null && !boolZzb.booleanValue()) {
            this.zzj.zzr().zzf().zza("App version does not match; dropping. appId", zzez.zza(str));
            return null;
        }
        return new zzn(str, zzfVarZzb.zze(), zzfVarZzb.zzl(), zzfVarZzb.zzm(), zzfVarZzb.zzn(), zzfVarZzb.zzo(), zzfVarZzb.zzp(), (String) null, zzfVarZzb.zzr(), false, zzfVarZzb.zzi(), zzfVarZzb.zzae(), 0L, 0, zzfVarZzb.zzaf(), zzfVarZzb.zzag(), false, zzfVarZzb.zzf(), zzfVarZzb.zzah(), zzfVarZzb.zzq(), zzfVarZzb.zzai(), (zzoe.zzb() && this.zzj.zzb().zze(str, zzaq.zzbn)) ? zzfVarZzb.zzg() : null);
    }

    final void zza(zzw zzwVar) {
        zzn zznVarZza = zza(zzwVar.zza);
        if (zznVarZza != null) {
            zza(zzwVar, zznVarZza);
        }
    }

    final void zza(zzw zzwVar, zzn zznVar) {
        Preconditions.checkNotNull(zzwVar);
        Preconditions.checkNotEmpty(zzwVar.zza);
        Preconditions.checkNotNull(zzwVar.zzb);
        Preconditions.checkNotNull(zzwVar.zzc);
        Preconditions.checkNotEmpty(zzwVar.zzc.zza);
        zzw();
        zzk();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            zzw zzwVar2 = new zzw(zzwVar);
            boolean z = false;
            zzwVar2.zze = false;
            zze().zzf();
            try {
                zzw zzwVarZzd = zze().zzd(zzwVar2.zza, zzwVar2.zzc.zza);
                if (zzwVarZzd != null && !zzwVarZzd.zzb.equals(zzwVar2.zzb)) {
                    this.zzj.zzr().zzi().zza("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzj.zzj().zzc(zzwVar2.zzc.zza), zzwVar2.zzb, zzwVarZzd.zzb);
                }
                if (zzwVarZzd != null && zzwVarZzd.zze) {
                    zzwVar2.zzb = zzwVarZzd.zzb;
                    zzwVar2.zzd = zzwVarZzd.zzd;
                    zzwVar2.zzh = zzwVarZzd.zzh;
                    zzwVar2.zzf = zzwVarZzd.zzf;
                    zzwVar2.zzi = zzwVarZzd.zzi;
                    zzwVar2.zze = zzwVarZzd.zze;
                    zzwVar2.zzc = new zzkr(zzwVar2.zzc.zza, zzwVarZzd.zzc.zzb, zzwVar2.zzc.zza(), zzwVarZzd.zzc.zze);
                } else if (TextUtils.isEmpty(zzwVar2.zzf)) {
                    zzwVar2.zzc = new zzkr(zzwVar2.zzc.zza, zzwVar2.zzd, zzwVar2.zzc.zza(), zzwVar2.zzc.zze);
                    z = true;
                    zzwVar2.zze = true;
                }
                if (zzwVar2.zze) {
                    zzkr zzkrVar = zzwVar2.zzc;
                    zzkt zzktVar = new zzkt(zzwVar2.zza, zzwVar2.zzb, zzkrVar.zza, zzkrVar.zzb, zzkrVar.zza());
                    if (zze().zza(zzktVar)) {
                        this.zzj.zzr().zzw().zza("User property updated immediately", zzwVar2.zza, this.zzj.zzj().zzc(zzktVar.zzc), zzktVar.zze);
                    } else {
                        this.zzj.zzr().zzf().zza("(2)Too many active user properties, ignoring", zzez.zza(zzwVar2.zza), this.zzj.zzj().zzc(zzktVar.zzc), zzktVar.zze);
                    }
                    if (z && zzwVar2.zzi != null) {
                        zzc(new zzao(zzwVar2.zzi, zzwVar2.zzd), zznVar);
                    }
                }
                if (zze().zza(zzwVar2)) {
                    this.zzj.zzr().zzw().zza("Conditional property added", zzwVar2.zza, this.zzj.zzj().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                } else {
                    this.zzj.zzr().zzf().zza("Too many conditional properties, ignoring", zzez.zza(zzwVar2.zza), this.zzj.zzj().zzc(zzwVar2.zzc.zza), zzwVar2.zzc.zza());
                }
                zze().b_();
            } finally {
                zze().zzh();
            }
        }
    }

    final void zzb(zzw zzwVar) {
        zzn zznVarZza = zza(zzwVar.zza);
        if (zznVarZza != null) {
            zzb(zzwVar, zznVarZza);
        }
    }

    final void zzb(zzw zzwVar, zzn zznVar) {
        Preconditions.checkNotNull(zzwVar);
        Preconditions.checkNotEmpty(zzwVar.zza);
        Preconditions.checkNotNull(zzwVar.zzc);
        Preconditions.checkNotEmpty(zzwVar.zzc.zza);
        zzw();
        zzk();
        if (zze(zznVar)) {
            if (!zznVar.zzh) {
                zzc(zznVar);
                return;
            }
            zze().zzf();
            try {
                zzc(zznVar);
                zzw zzwVarZzd = zze().zzd(zzwVar.zza, zzwVar.zzc.zza);
                if (zzwVarZzd != null) {
                    this.zzj.zzr().zzw().zza("Removing conditional user property", zzwVar.zza, this.zzj.zzj().zzc(zzwVar.zzc.zza));
                    zze().zze(zzwVar.zza, zzwVar.zzc.zza);
                    if (zzwVarZzd.zze) {
                        zze().zzb(zzwVar.zza, zzwVar.zzc.zza);
                    }
                    if (zzwVar.zzk != null) {
                        zzc(this.zzj.zzi().zza(zzwVar.zza, zzwVar.zzk.zza, zzwVar.zzk.zzb != null ? zzwVar.zzk.zzb.zzb() : null, zzwVarZzd.zzb, zzwVar.zzk.zzd, true, false), zznVar);
                    }
                } else {
                    this.zzj.zzr().zzi().zza("Conditional user property doesn't exist", zzez.zza(zzwVar.zza), this.zzj.zzj().zzc(zzwVar.zzc.zza));
                }
                zze().b_();
            } finally {
                zze().zzh();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    private final zzf zza(zzn zznVar, zzf zzfVar, String str) {
        boolean z;
        boolean z2 = true;
        if (zzfVar == null) {
            zzfVar = new zzf(this.zzj, zznVar.zza);
            zzfVar.zza(this.zzj.zzi().zzk());
            zzfVar.zze(str);
        } else {
            if (str.equals(zzfVar.zzh())) {
                z = false;
            } else {
                zzfVar.zze(str);
                zzfVar.zza(this.zzj.zzi().zzk());
            }
            if (!TextUtils.equals(zznVar.zzb, zzfVar.zze())) {
                zzfVar.zzb(zznVar.zzb);
                z = true;
            }
            if (!TextUtils.equals(zznVar.zzr, zzfVar.zzf())) {
                zzfVar.zzc(zznVar.zzr);
                z = true;
            }
            if (zzoe.zzb() && this.zzj.zzb().zze(zzfVar.zzc(), zzaq.zzbn) && !TextUtils.equals(zznVar.zzv, zzfVar.zzg())) {
                zzfVar.zzd(zznVar.zzv);
                z = true;
            }
            if (!TextUtils.isEmpty(zznVar.zzk) && !zznVar.zzk.equals(zzfVar.zzi())) {
                zzfVar.zzf(zznVar.zzk);
                z = true;
            }
            if (zznVar.zze != 0 && zznVar.zze != zzfVar.zzo()) {
                zzfVar.zzd(zznVar.zze);
                z = true;
            }
            if (!TextUtils.isEmpty(zznVar.zzc) && !zznVar.zzc.equals(zzfVar.zzl())) {
                zzfVar.zzg(zznVar.zzc);
                z = true;
            }
            if (zznVar.zzj != zzfVar.zzm()) {
                zzfVar.zzc(zznVar.zzj);
                z = true;
            }
            if (zznVar.zzd != null && !zznVar.zzd.equals(zzfVar.zzn())) {
                zzfVar.zzh(zznVar.zzd);
                z = true;
            }
            if (zznVar.zzf != zzfVar.zzp()) {
                zzfVar.zze(zznVar.zzf);
                z = true;
            }
            if (zznVar.zzh != zzfVar.zzr()) {
                zzfVar.zza(zznVar.zzh);
                z = true;
            }
            if (!TextUtils.isEmpty(zznVar.zzg) && !zznVar.zzg.equals(zzfVar.zzac())) {
                zzfVar.zzi(zznVar.zzg);
                z = true;
            }
            if (!this.zzj.zzb().zza(zzaq.zzcl) && zznVar.zzl != zzfVar.zzae()) {
                zzfVar.zzp(zznVar.zzl);
                z = true;
            }
            if (zznVar.zzo != zzfVar.zzaf()) {
                zzfVar.zzb(zznVar.zzo);
                z = true;
            }
            if (zznVar.zzp != zzfVar.zzag()) {
                zzfVar.zzc(zznVar.zzp);
                z = true;
            }
            if (zznVar.zzs != zzfVar.zzah()) {
                zzfVar.zza(zznVar.zzs);
                z = true;
            }
            if (zznVar.zzt != 0 || zznVar.zzt == zzfVar.zzq()) {
                z2 = z;
            } else {
                zzfVar.zzf(zznVar.zzt);
            }
            if (z2) {
                zze().zza(zzfVar);
            }
            return zzfVar;
        }
        z = true;
        if (!TextUtils.equals(zznVar.zzb, zzfVar.zze())) {
            zzfVar.zzb(zznVar.zzb);
            z = true;
        }
        if (!TextUtils.equals(zznVar.zzr, zzfVar.zzf())) {
            zzfVar.zzc(zznVar.zzr);
            z = true;
        }
        if (zzoe.zzb()) {
            zzfVar.zzd(zznVar.zzv);
            z = true;
        }
        if (!TextUtils.isEmpty(zznVar.zzk)) {
            zzfVar.zzf(zznVar.zzk);
            z = true;
        }
        if (zznVar.zze != 0) {
            zzfVar.zzd(zznVar.zze);
            z = true;
        }
        if (!TextUtils.isEmpty(zznVar.zzc)) {
            zzfVar.zzg(zznVar.zzc);
            z = true;
        }
        if (zznVar.zzj != zzfVar.zzm()) {
            zzfVar.zzc(zznVar.zzj);
            z = true;
        }
        if (zznVar.zzd != null) {
            zzfVar.zzh(zznVar.zzd);
            z = true;
        }
        if (zznVar.zzf != zzfVar.zzp()) {
            zzfVar.zze(zznVar.zzf);
            z = true;
        }
        if (zznVar.zzh != zzfVar.zzr()) {
            zzfVar.zza(zznVar.zzh);
            z = true;
        }
        if (!TextUtils.isEmpty(zznVar.zzg)) {
            zzfVar.zzi(zznVar.zzg);
            z = true;
        }
        if (!this.zzj.zzb().zza(zzaq.zzcl)) {
            zzfVar.zzp(zznVar.zzl);
            z = true;
        }
        if (zznVar.zzo != zzfVar.zzaf()) {
            zzfVar.zzb(zznVar.zzo);
            z = true;
        }
        if (zznVar.zzp != zzfVar.zzag()) {
            zzfVar.zzc(zznVar.zzp);
            z = true;
        }
        if (zznVar.zzs != zzfVar.zzah()) {
            zzfVar.zza(zznVar.zzs);
            z = true;
        }
        if (zznVar.zzt != 0) {
            z2 = z;
        } else {
            z2 = z;
        }
        if (z2) {
            zze().zza(zzfVar);
        }
        return zzfVar;
    }

    final zzf zzc(zzn zznVar) {
        zzw();
        zzk();
        Preconditions.checkNotNull(zznVar);
        Preconditions.checkNotEmpty(zznVar.zza);
        zzf zzfVarZzb = zze().zzb(zznVar.zza);
        String strZzb = this.zzj.zzc().zzb(zznVar.zza);
        if (zznn.zzb() && this.zzj.zzb().zza(zzaq.zzbt)) {
            if (zzfVarZzb == null) {
                zzfVarZzb = new zzf(this.zzj, zznVar.zza);
                zzfVarZzb.zza(this.zzj.zzi().zzk());
                zzfVarZzb.zze(strZzb);
            } else if (!strZzb.equals(zzfVarZzb.zzh())) {
                zzfVarZzb.zze(strZzb);
                zzfVarZzb.zza(this.zzj.zzi().zzk());
            }
            zzfVarZzb.zzb(zznVar.zzb);
            zzfVarZzb.zzc(zznVar.zzr);
            if (zzoe.zzb() && this.zzj.zzb().zze(zzfVarZzb.zzc(), zzaq.zzbn)) {
                zzfVarZzb.zzd(zznVar.zzv);
            }
            if (!TextUtils.isEmpty(zznVar.zzk)) {
                zzfVarZzb.zzf(zznVar.zzk);
            }
            if (zznVar.zze != 0) {
                zzfVarZzb.zzd(zznVar.zze);
            }
            if (!TextUtils.isEmpty(zznVar.zzc)) {
                zzfVarZzb.zzg(zznVar.zzc);
            }
            zzfVarZzb.zzc(zznVar.zzj);
            if (zznVar.zzd != null) {
                zzfVarZzb.zzh(zznVar.zzd);
            }
            zzfVarZzb.zze(zznVar.zzf);
            zzfVarZzb.zza(zznVar.zzh);
            if (!TextUtils.isEmpty(zznVar.zzg)) {
                zzfVarZzb.zzi(zznVar.zzg);
            }
            if (!this.zzj.zzb().zza(zzaq.zzcl)) {
                zzfVarZzb.zzp(zznVar.zzl);
            }
            zzfVarZzb.zzb(zznVar.zzo);
            zzfVarZzb.zzc(zznVar.zzp);
            zzfVarZzb.zza(zznVar.zzs);
            zzfVarZzb.zzf(zznVar.zzt);
            if (zzfVarZzb.zza()) {
                zze().zza(zzfVarZzb);
            }
            return zzfVarZzb;
        }
        return zza(zznVar, zzfVarZzb, strZzb);
    }

    final String zzd(zzn zznVar) {
        try {
            return (String) this.zzj.zzq().zza(new zzko(this, zznVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.zzj.zzr().zzf().zza("Failed to get app instance id. appId", zzez.zza(zznVar.zza), e);
            return null;
        }
    }

    final void zza(boolean z) {
        zzz();
    }

    private final boolean zze(zzn zznVar) {
        if (zzoe.zzb() && this.zzj.zzb().zze(zznVar.zza, zzaq.zzbn)) {
            return (TextUtils.isEmpty(zznVar.zzb) && TextUtils.isEmpty(zznVar.zzv) && TextUtils.isEmpty(zznVar.zzr)) ? false : true;
        }
        return (TextUtils.isEmpty(zznVar.zzb) && TextUtils.isEmpty(zznVar.zzr)) ? false : true;
    }
}
