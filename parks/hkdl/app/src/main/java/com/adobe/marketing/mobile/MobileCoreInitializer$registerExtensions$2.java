package com.adobe.marketing.mobile;

import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import rc.q;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2", f = "MobileCoreInitializer.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,246:1\n107#2,10:247\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n*L\n198#1:247,10\n*E\n"})
final class MobileCoreInitializer$registerExtensions$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    Object j;
    Object k;
    Object l;
    int m;
    final /* synthetic */ MobileCoreInitializer n;
    final /* synthetic */ Set<Class<? extends Extension>> o;
    final /* synthetic */ AdobeCallback<?> p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileCoreInitializer$registerExtensions$2(MobileCoreInitializer mobileCoreInitializer, Set<Class<? extends Extension>> set, AdobeCallback<?> adobeCallback, Continuation<? super MobileCoreInitializer$registerExtensions$2> continuation) {
        super(2, continuation);
        this.n = mobileCoreInitializer;
        this.o = set;
        this.p = adobeCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileCoreInitializer$registerExtensions$2(this.n, this.o, this.p, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Set<Class<? extends Extension>> set;
        rn0.a aVar;
        final AdobeCallback<?> adobeCallback;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.m;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            rn0.a aVar2 = this.n.mutex;
            set = this.o;
            AdobeCallback<?> adobeCallback2 = this.p;
            this.j = aVar2;
            this.k = set;
            this.l = adobeCallback2;
            this.m = 1;
            if (aVar2.i((Object) null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            adobeCallback = adobeCallback2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adobeCallback = (AdobeCallback) this.l;
            set = (Set) this.k;
            aVar = (rn0.a) this.j;
            ResultKt.throwOnFailure(obj);
        }
        try {
            q.INSTANCE.a().c0(set, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m204invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m204invoke() {
                    AdobeCallback<?> adobeCallback3 = adobeCallback;
                    if (adobeCallback3 != null) {
                        adobeCallback3.b(null);
                    }
                }
            });
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.k((Object) null);
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
