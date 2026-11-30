package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzbd extends SuspendLambda implements Function2 {
    long zza;
    boolean zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    final /* synthetic */ Ref.ObjectRef zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbd(zzbo zzboVar, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzboVar;
        this.zze = objectRef;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbd(this.zzd, this.zze, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.android.play.core.integrity.StandardIntegrityException */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r8 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (kotlinx.coroutines.z0.b(r4, r7) != r0) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0042 -> B:13:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0075 -> B:6:0x0013). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws StandardIntegrityException {
        long j;
        boolean z;
        boolean z2;
        int errorCode;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i != 0) {
            if (i != 1) {
                z2 = this.zzb;
                j = this.zza;
                ResultKt.throwOnFailure(obj);
                z = z2;
                j += j;
            } else {
                j = this.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e) {
                    this.zze.element = e;
                    z2 = (e instanceof StandardIntegrityException) && ((errorCode = e.getErrorCode()) == -100 || errorCode == -18 || errorCode == -12 || errorCode == -8 || errorCode == -3);
                    if (!z2) {
                        throw e;
                    }
                    this.zza = j;
                    this.zzb = true;
                    this.zzc = 2;
                }
            }
            zzbo zzboVar = this.zzd;
            zzboVar.zzf().s((StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
            zzboVar.zzc = zzbp.zzc;
            z = false;
        } else {
            ResultKt.throwOnFailure(obj);
            j = 1000;
            z = true;
        }
        if (!z) {
            return Unit.INSTANCE;
        }
        zzbo zzboVar2 = this.zzd;
        this.zza = j;
        this.zzc = 1;
        obj = zzboVar2.zzl(this);
    }
}
