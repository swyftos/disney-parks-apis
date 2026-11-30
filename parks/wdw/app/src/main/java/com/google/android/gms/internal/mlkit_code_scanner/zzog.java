package com.google.android.gms.internal.mlkit_code_scanner;

import android.content.Context;
import ba0.c;
import ba0.d;
import ba0.g;
import ba0.h;
import ba0.i;
import com.google.android.datatransport.cct.a;
import da0.t;
import oc0.w;
import zc0.b;

/* JADX INFO: loaded from: classes30.dex */
public final class zzog implements zznr {
    private b zza;
    private final b zzb;
    private final zznt zzc;

    public zzog(Context context, zznt zzntVar) {
        this.zzc = zzntVar;
        a aVar = a.g;
        t.f(context);
        final i iVarG = t.c().g(aVar);
        if (aVar.a().contains(c.b("json"))) {
            this.zza = new w(new b() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zzod
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("json"), new g() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zzof
                        @Override // ba0.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new w(new b() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zzoe
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, c.b("proto"), new g() { // from class: com.google.android.gms.internal.mlkit_code_scanner.zzoc
                    @Override // ba0.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static d zzb(zznt zzntVar, zznq zznqVar) {
        return d.g(zznqVar.zzd(zzntVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_code_scanner.zznr
    public final void zza(zznq zznqVar) {
        if (this.zzc.zza() != 0) {
            ((h) this.zzb.get()).a(zzb(this.zzc, zznqVar));
            return;
        }
        b bVar = this.zza;
        if (bVar != null) {
            ((h) bVar.get()).a(zzb(this.zzc, zznqVar));
        }
    }
}
