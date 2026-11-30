package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzcm implements zzcr {

    @NotNull
    private final p0 zza = q0.b();

    @NotNull
    private final p0 zzb;

    @NotNull
    private final p0 zzc;

    @NotNull
    private final p0 zzd;

    public zzcm() {
        p0 p0VarA = q0.a(v1.c(Executors.newSingleThreadExecutor()));
        i.d(p0VarA, (CoroutineContext) null, (r0) null, new zzcl(null), 3, (Object) null);
        this.zzb = p0VarA;
        this.zzc = q0.a(g1.b());
        p0 p0VarA2 = q0.a(v1.c(Executors.newSingleThreadExecutor()));
        i.d(p0VarA2, (CoroutineContext) null, (r0) null, new zzck(null), 3, (Object) null);
        this.zzd = p0VarA2;
        i.d(q0.a(v1.c(Executors.newSingleThreadExecutor())), (CoroutineContext) null, (r0) null, new zzcj(null), 3, (Object) null);
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    @NotNull
    public final p0 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    @NotNull
    public final p0 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    @NotNull
    public final p0 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    @NotNull
    public final p0 zzd() {
        return this.zzb;
    }
}
