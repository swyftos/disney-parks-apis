package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzlf extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlf(zzly zzlyVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzlyVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzlf(this.zzc, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0057 A[PHI: r7
  0x0057: PHI (r7v14 java.lang.Object) = (r7v11 java.lang.Object), (r7v0 java.lang.Object) binds: [B:16:0x0055, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r7 == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzly zzlyVar = this.zzc;
            this.zzb = 1;
            obj = zzlyVar.zzv(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                ((WebView) obj).getSettings().setJavaScriptEnabled(true);
                zzly zzlyVar2 = this.zzc;
                this.zza = null;
                this.zzb = 3;
                obj = zzlyVar2.zzv(this);
                if (obj != coroutine_suspended) {
                    zzly zzlyVar3 = this.zzc;
                    ((WebView) obj).addJavascriptInterface(zzlyVar3.zzr(), "RN");
                    this.zzb = 4;
                    obj = zzlyVar3.zzv(this);
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            if (i == 3) {
                zzly zzlyVar4 = this.zzc;
                ((WebView) obj).addJavascriptInterface(zzlyVar4.zzr(), "RN");
                this.zzb = 4;
                obj = zzlyVar4.zzv(this);
            }
        }
        ((WebView) obj).setWebViewClient(new zzle(this.zzc));
        return Unit.INSTANCE;
        ((WebView) obj).removeJavascriptInterface("RN");
        zzly zzlyVar5 = this.zzc;
        this.zza = zzlyVar5;
        this.zzb = 2;
        obj = zzlyVar5.zzv(this);
        if (obj != coroutine_suspended) {
            ((WebView) obj).getSettings().setJavaScriptEnabled(true);
            zzly zzlyVar6 = this.zzc;
            this.zza = null;
            this.zzb = 3;
            obj = zzlyVar6.zzv(this);
            if (obj != coroutine_suspended) {
                zzly zzlyVar7 = this.zzc;
                ((WebView) obj).addJavascriptInterface(zzlyVar7.zzr(), "RN");
                this.zzb = 4;
                obj = zzlyVar7.zzv(this);
            }
        }
        return coroutine_suspended;
    }
}
