package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzly extends zzg {
    public x zza;
    public zzik zzb;
    private zzxn zze;

    @NotNull
    private final Lazy zzi;

    @NotNull
    private final Lazy zzj;

    @NotNull
    private final Lazy zzk;

    @NotNull
    private final Lazy zzl;

    @NotNull
    private final Lazy zzm;

    @NotNull
    private final Lazy zzn;

    @NotNull
    private final Lazy zzo;

    @NotNull
    private final Map zzc = zzlz.zza();

    @NotNull
    private final Map zzd = new LinkedHashMap();

    @NotNull
    private final zzdj zzf = new zzdj(zzmc.zza);

    @NotNull
    private final zzmf zzg = zzmf.zzc();

    @NotNull
    private final zzld zzh = new zzld(this);

    public zzly() {
        int i = zzby.zza;
        this.zzi = LazyKt.lazy(zzlm.zza);
        this.zzj = LazyKt.lazy(zzln.zza);
        this.zzk = LazyKt.lazy(zzlo.zza);
        this.zzl = LazyKt.lazy(zzlp.zza);
        this.zzm = LazyKt.lazy(zzlq.zza);
        this.zzn = LazyKt.lazy(zzlr.zza);
        this.zzo = LazyKt.lazy(zzls.zza);
    }

    private final Application zzC() {
        return (Application) this.zzm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzcr zzD() {
        return (zzcr) this.zzn.getValue();
    }

    public static final /* synthetic */ zzcy zzm(zzly zzlyVar) {
        return (zzcy) zzlyVar.zzj.getValue();
    }

    public static final /* synthetic */ zzgs zzo(zzly zzlyVar) {
        return (zzgs) zzlyVar.zzo.getValue();
    }

    public static final /* synthetic */ zzib zzp(zzly zzlyVar) {
        return (zzib) zzlyVar.zzl.getValue();
    }

    public static final /* synthetic */ zzig zzq(zzly zzlyVar) {
        return (zzig) zzlyVar.zzk.getValue();
    }

    public static final /* synthetic */ Object zzu(zzly zzlyVar, Continuation continuation) {
        return new zzhg(new zzlu(zzlyVar, null));
    }

    @NotNull
    public final zzip zzB(@NotNull zzxn zzxnVar, @NotNull zzdo zzdoVar, @NotNull WebView webView) {
        zzis zzisVar = new zzis(webView, zzD().zzb());
        zzku zzkuVar = new zzku();
        zzkuVar.zzb(CollectionsKt.toLongArray(zzxnVar.zzQ()));
        zzjb zzjbVar = new zzjb(zzisVar, zzdoVar, new zzct());
        zzkv zzkvVar = new zzkv(zzkuVar, new zzks());
        zzjbVar.zze(3, zzC());
        zzjbVar.zze(5, zzlb.class.getMethod("cs", new Object[0].getClass()));
        zzjbVar.zze(6, new zzkw(zzC()));
        zzjbVar.zze(7, new zzky());
        zzjbVar.zze(8, new zzlc(zzC()));
        zzjbVar.zze(9, new zzkz(zzC()));
        zzjbVar.zze(10, new zzkx(zzC()));
        return new zzip(zzD().zzd(), zzjbVar, zzkvVar, zzij.zza());
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zza(@NotNull String str, @NotNull Continuation continuation) {
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        return zzxwVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zzb(@NotNull String str, @NotNull Continuation continuation) {
        return new zzhg(new zzlk(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zzc(@NotNull zzcg zzcgVar, @NotNull Continuation continuation) {
        Intrinsics.areEqual(zzcgVar.zza(), zzcd.zzb);
        return Unit.INSTANCE;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zzd(@NotNull zzxn zzxnVar, @NotNull Continuation continuation) {
        return new zzhg(new zzll(zzxnVar, this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zze(@NotNull String str, long j, @NotNull Exception exc, @NotNull Continuation continuation) {
        exc.getMessage();
        x xVar = (x) this.zzd.remove(str);
        if (xVar != null) {
            Boxing.boxBoolean(xVar.a(exc));
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @Nullable
    protected final Object zzf(@NotNull Exception exc, @NotNull Continuation continuation) {
        return ((exc instanceof k3) && this.zzh.zza() == null) ? new zzcg(zzce.zzc, zzcd.zzH, null, null, 12, null) : zzh.zza(exc, new zzcg(zzce.zzb, zzcd.zzV, exc.getMessage(), null, 8, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @NotNull
    protected final int zzj() {
        return 33;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    @NotNull
    protected final int zzk() {
        return 32;
    }

    @NotNull
    public final zzdj zzn() {
        return this.zzf;
    }

    @NotNull
    public final zzld zzr() {
        return this.zzh;
    }

    @Nullable
    public final Object zzv(@NotNull Continuation continuation) {
        return i.g(zzD().zzb().getCoroutineContext(), new zzma((zzmb) this.zzi.getValue(), zzC(), null), continuation);
    }

    @Nullable
    public final Object zzw(@NotNull Continuation continuation) {
        Object objG = i.g(zzD().zzb().getCoroutineContext(), new zzlf(this, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @NotNull
    public final x zzz() {
        x xVar = this.zza;
        if (xVar != null) {
            return xVar;
        }
        return null;
    }
}
