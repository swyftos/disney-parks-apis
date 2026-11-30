package com.adobe.marketing.mobile;

import ed.t;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import rc.q;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$setApplication$1", f = "MobileCoreInitializer.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$setApplication$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,246:1\n107#2,10:247\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$setApplication$1\n*L\n164#1:247,10\n*E\n"})
final class MobileCoreInitializer$setApplication$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    Object j;
    int k;
    final /* synthetic */ MobileCoreInitializer l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileCoreInitializer$setApplication$1(MobileCoreInitializer mobileCoreInitializer, Continuation<? super MobileCoreInitializer$setApplication$1> continuation) {
        super(2, continuation);
        this.l = mobileCoreInitializer;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileCoreInitializer$setApplication$1(this.l, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        rn0.a aVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.k;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            rn0.a aVar2 = this.l.mutex;
            this.j = aVar2;
            this.k = 1;
            if (aVar2.i((Object) null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (rn0.a) this.j;
            ResultKt.throwOnFailure(obj);
        }
        try {
            try {
                new tc.b().f();
            } catch (Exception e) {
                t.b("MobileCore", "MobileCoreInitializer", "Migration from V4 SDK failed with error - " + e.getLocalizedMessage(), new Object[0]);
            }
            try {
                tc.c.a.a();
            } catch (Exception e2) {
                t.b("MobileCore", "MobileCoreInitializer", "Unable to clean the V5 legacy data due to an error - " + e2.getLocalizedMessage(), new Object[0]);
            }
            q.INSTANCE.a().W();
            Unit unit = Unit.INSTANCE;
            aVar.k((Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            aVar.k((Object) null);
            throw th;
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
