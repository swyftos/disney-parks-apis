package com.adobe.marketing.mobile;

import apptentive.com.android.feedback.Apptentive;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yc.q;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2", f = "MobileCoreInitializer.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {252}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMobileCoreInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,246:1\n107#2,10:247\n*S KotlinDebug\n*F\n+ 1 MobileCoreInitializer.kt\ncom/adobe/marketing/mobile/MobileCoreInitializer$registerExtensions$2\n*L\n198#1:247,10\n*E\n"})
final class MobileCoreInitializer$registerExtensions$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    Object o;
    Object p;
    Object q;
    int r;
    final /* synthetic */ MobileCoreInitializer s;
    final /* synthetic */ Set<Class<? extends Extension>> t;
    final /* synthetic */ AdobeCallback<?> u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileCoreInitializer$registerExtensions$2(MobileCoreInitializer mobileCoreInitializer, Set<Class<? extends Extension>> set, AdobeCallback<?> adobeCallback, Continuation<? super MobileCoreInitializer$registerExtensions$2> continuation) {
        super(2, continuation);
        this.s = mobileCoreInitializer;
        this.t = set;
        this.u = adobeCallback;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MobileCoreInitializer$registerExtensions$2(this.s, this.t, this.u, continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Set<Class<? extends Extension>> set;
        gn0.a aVar;
        final AdobeCallback<?> adobeCallback;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.r;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            gn0.a aVar2 = this.s.mutex;
            set = this.t;
            AdobeCallback<?> adobeCallback2 = this.u;
            this.o = aVar2;
            this.p = set;
            this.q = adobeCallback2;
            this.r = 1;
            if (aVar2.q((Object) null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            adobeCallback = adobeCallback2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adobeCallback = (AdobeCallback) this.q;
            set = (Set) this.p;
            aVar = (gn0.a) this.o;
            ResultKt.throwOnFailure(obj);
        }
        try {
            q.INSTANCE.a().c0(set, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m207invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m207invoke() {
                    AdobeCallback<?> adobeCallback3 = adobeCallback;
                    if (adobeCallback3 != null) {
                        adobeCallback3.b(null);
                    }
                }
            });
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
