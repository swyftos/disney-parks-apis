package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.m3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzcx {

    @NotNull
    public static final zzcx zza = new zzcx();

    private zzcx() {
    }

    @Nullable
    public static final Object zzc(long j, int i, long j2, long j3, double d, @NotNull Function1 function1, @NotNull Continuation continuation) {
        return m3.c(j, new zzcw(20, 100L, 1000L, 2.0d, function1, null), continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:38|24|(0)(1:27)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        r13 = r3;
        r3 = r12;
        r12 = r9;
        r8 = r7;
        r7 = r11;
        r1 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c0, code lost:
    
        if (kotlinx.coroutines.z0.b(r14, r1) != r2) goto L18;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c0 -> B:18:0x004c). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(int i, long j, long j2, double d, @NotNull Function1 function1, @NotNull Continuation continuation) {
        zzcu zzcuVar;
        Ref.LongRef longRef;
        zzcu zzcuVar2;
        int i2;
        int i3;
        long j3;
        double d2;
        Function1 function2;
        Function1 function3;
        Ref.LongRef longRef2;
        long j4;
        double d3;
        int i4;
        int i5;
        if (continuation instanceof zzcu) {
            zzcuVar = (zzcu) continuation;
            int i6 = zzcuVar.zzh;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                zzcuVar.zzh = i6 - Integer.MIN_VALUE;
            } else {
                zzcuVar = new zzcu(this, continuation);
            }
        } else {
            zzcuVar = new zzcu(this, continuation);
        }
        Object obj = zzcuVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = zzcuVar.zzh;
        if (i7 != 0) {
            if (i7 == 1) {
                i5 = zzcuVar.zze;
                i4 = zzcuVar.zzd;
                d3 = zzcuVar.zzb;
                j4 = zzcuVar.zza;
                longRef2 = zzcuVar.zzi;
                function3 = (Function1) zzcuVar.zzc;
                try {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                } catch (Exception unused) {
                }
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                i5 = zzcuVar.zze;
                i4 = zzcuVar.zzd;
                d3 = zzcuVar.zzb;
                j4 = zzcuVar.zza;
                longRef2 = zzcuVar.zzi;
                function3 = (Function1) zzcuVar.zzc;
                ResultKt.throwOnFailure(obj);
                long j5 = j4;
                zzcuVar2 = zzcuVar;
                j3 = j5;
                i2 = i4;
                int i8 = i5;
                function2 = function3;
                Ref.LongRef longRef3 = longRef2;
                i3 = i8 + 1;
                d2 = d3;
                longRef = longRef3;
            }
            long jCoerceAtMost = RangesKt.coerceAtMost((long) (longRef2.element * d3), j4);
            longRef2.element = jCoerceAtMost;
            zzcuVar.zzc = function3;
            zzcuVar.zzi = longRef2;
            zzcuVar.zza = j4;
            zzcuVar.zzb = d3;
            zzcuVar.zzd = i4;
            zzcuVar.zze = i5;
            zzcuVar.zzh = 2;
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef4 = new Ref.LongRef();
            longRef4.element = j;
            longRef = longRef4;
            zzcuVar2 = zzcuVar;
            i2 = i - 1;
            i3 = 0;
            j3 = j2;
            d2 = d;
            function2 = function1;
        }
        if (i3 < i2) {
            zzcuVar2.zzc = function2;
            zzcuVar2.zzi = longRef;
            zzcuVar2.zza = j3;
            zzcuVar2.zzb = d2;
            zzcuVar2.zzd = i2;
            zzcuVar2.zze = i3;
            zzcuVar2.zzh = 1;
            Object objInvoke = function2.invoke(zzcuVar2);
            if (objInvoke != coroutine_suspended) {
                return objInvoke;
            }
        } else {
            zzcuVar2.zzc = null;
            zzcuVar2.zzi = null;
            zzcuVar2.zzh = 3;
            Object objInvoke2 = function2.invoke(zzcuVar2);
            if (objInvoke2 != coroutine_suspended) {
                return objInvoke2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(3:(1:(2:12|13)(2:14|15))(4:16|35|17|18)|28|(1:30)(1:34))(1:21)|37|22|(1:33)(1:25)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        r14 = r12;
        r12 = r1;
        r1 = r14;
        r14 = r10;
        r10 = r8;
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (kotlinx.coroutines.z0.b(r6, r1) != r2) goto L13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:13:0x003d). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(@NotNull Function1 function1, long j, long j2, double d, @NotNull Function1 function2, @NotNull Continuation continuation) throws Exception {
        zzcv zzcvVar;
        long jCoerceAtMost;
        long j3;
        double d2;
        Function1 function3;
        zzcv zzcvVar2;
        Function1 function4;
        Function1 function5;
        long j4;
        double d3;
        Exception e;
        if (continuation instanceof zzcv) {
            zzcvVar = (zzcv) continuation;
            int i = zzcvVar.zzh;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvVar.zzh = i - Integer.MIN_VALUE;
            } else {
                zzcvVar = new zzcv(this, continuation);
            }
        } else {
            zzcvVar = new zzcv(this, continuation);
        }
        Object obj = zzcvVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvVar.zzh;
        if (i2 != 0) {
            if (i2 == 1) {
                jCoerceAtMost = zzcvVar.zzd;
                d3 = zzcvVar.zze;
                j4 = zzcvVar.zzc;
                function3 = (Function1) zzcvVar.zzb;
                function5 = (Function1) zzcvVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCoerceAtMost = zzcvVar.zzd;
                d3 = zzcvVar.zze;
                j4 = zzcvVar.zzc;
                function3 = (Function1) zzcvVar.zzb;
                function5 = (Function1) zzcvVar.zza;
                ResultKt.throwOnFailure(obj);
                Function1 function6 = function5;
                zzcvVar2 = zzcvVar;
                function4 = function6;
                long j5 = j4;
                d2 = d3;
                j3 = j5;
            }
            if (!((Boolean) function5.invoke(e)).booleanValue()) {
                throw e;
            }
            jCoerceAtMost = RangesKt.coerceAtMost((long) (jCoerceAtMost * d3), j4);
            zzcvVar.zza = function5;
            zzcvVar.zzb = function3;
            zzcvVar.zzc = j4;
            zzcvVar.zze = d3;
            zzcvVar.zzd = jCoerceAtMost;
            zzcvVar.zzh = 2;
        } else {
            ResultKt.throwOnFailure(obj);
            jCoerceAtMost = j;
            j3 = j2;
            d2 = d;
            function3 = function2;
            zzcvVar2 = zzcvVar;
            function4 = function1;
        }
        zzcvVar2.zza = function4;
        zzcvVar2.zzb = function3;
        zzcvVar2.zzc = j3;
        zzcvVar2.zze = d2;
        zzcvVar2.zzd = jCoerceAtMost;
        zzcvVar2.zzh = 1;
        Object objInvoke = function3.invoke(zzcvVar2);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
