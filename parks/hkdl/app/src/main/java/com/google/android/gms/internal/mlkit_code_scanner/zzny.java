package com.google.android.gms.internal.mlkit_code_scanner;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.common.sdkinternal.n;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import p4.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class zzny {
    private static zzp zza;
    private static final zzr zzb = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zznr zze;
    private final n zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzny(Context context, final n nVar, zznr zznrVar, String str) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = nVar;
        this.zze = zznrVar;
        zzok.zza();
        this.zzi = str;
        this.zzg = g.a().b(new Callable() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zznv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza();
            }
        });
        g gVarA = g.a();
        nVar.getClass();
        this.zzh = gVarA.b(new Callable() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zznw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        zzr zzrVar = zzb;
        this.zzj = zzrVar.containsKey(str) ? DynamiteModule.getRemoteVersion(context, (String) zzrVar.get(str)) : -1;
    }

    private static synchronized zzp zzd() {
        try {
            zzp zzpVar = zza;
            if (zzpVar != null) {
                return zzpVar;
            }
            j jVarA = p4.g.a(Resources.getSystem().getConfiguration());
            zzm zzmVar = new zzm();
            for (int i = 0; i < jVarA.f(); i++) {
                zzmVar.zza(c.b(jVarA.c(i)));
            }
            zzp zzpVarZzb = zzmVar.zzb();
            zza = zzpVarZzb;
            return zzpVarZzb;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String zza() throws Exception {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    final /* synthetic */ void zzb(zznq zznqVar, zzkb zzkbVar, String str) {
        zznqVar.zza(zzkbVar);
        String strZzc = zznqVar.zzc();
        zzmq zzmqVar = new zzmq();
        zzmqVar.zzb(this.zzc);
        zzmqVar.zzc(this.zzd);
        zzmqVar.zzh(zzd());
        zzmqVar.zzg(Boolean.TRUE);
        zzmqVar.zzl(strZzc);
        zzmqVar.zzj(str);
        zzmqVar.zzi(this.zzh.isSuccessful() ? (String) this.zzh.getResult() : this.zzf.a());
        zzmqVar.zzd(10);
        zzmqVar.zzk(Integer.valueOf(this.zzj));
        zznqVar.zzb(zzmqVar);
        this.zze.zza(zznqVar);
    }

    public final void zzc(final zznq zznqVar, final zzkb zzkbVar) {
        final String version = this.zzg.isSuccessful() ? (String) this.zzg.getResult() : LibraryVersion.getInstance().getVersion(this.zzi);
        g.d().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zznx
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(zznqVar, zzkbVar, version);
            }
        });
    }
}
