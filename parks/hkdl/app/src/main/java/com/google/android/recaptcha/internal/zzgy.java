package com.google.android.recaptcha.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Instrumented
final class zzgy extends SuspendLambda implements Function2 {
    final /* synthetic */ zzgz zza;
    final /* synthetic */ zzzm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgy(zzgz zzgzVar, zzzm zzzmVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzgzVar;
        this.zzb = zzzmVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgy(this.zza, this.zzb, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzzm zzzmVar = this.zzb;
        zzgz zzgzVar = this.zza;
        synchronized (zzgs.class) {
            try {
                if (zzgzVar.zzc != null) {
                    byte[] bArrZzd = zzzmVar.zzd();
                    zzgp zzgpVar = new zzgp(zzpp.zzg().zzi(bArrZzd, 0, bArrZzd.length), System.currentTimeMillis(), 0);
                    zzgo zzgoVar = zzgzVar.zzc;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ss", zzgpVar.zzc());
                    contentValues.put("ts", Long.valueOf(zzgpVar.zzb()));
                    SQLiteDatabase writableDatabase = zzgoVar.getWritableDatabase();
                    if (writableDatabase == null) {
                        writableDatabase.insert("ce", null, contentValues);
                    } else {
                        SQLiteInstrumentation.insert(writableDatabase, "ce", (String) null, contentValues);
                    }
                    int iZzb = zzgzVar.zzc.zzb() - 500;
                    if (iZzb > 0) {
                        zzgzVar.zzc.zza(CollectionsKt.take(zzgzVar.zzc.zzd(), iZzb));
                    }
                    if (zzgzVar.zzc.zzb() >= 20) {
                        zzgzVar.zzf();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
