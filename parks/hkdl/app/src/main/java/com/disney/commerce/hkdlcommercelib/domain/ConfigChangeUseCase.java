package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import javax.inject.Inject;
import kn0.k;
import kn0.m;
import kn0.t;
import kn0.v;
import kn0.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "configInfoRepository", "<init>", "(Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;)V", "Lln0/i;", "Ldp/g;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "configInfoChange", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ConfigChangeUseCase {
    public static final int $stable = 8;
    private final HKDLConfigInfoRepository configInfoRepository;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ConfigChangeUseCase$configInfoChange$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkn0/v;", "Ldp/g;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ConfigChangeUseCase$configInfoChange$2", f = "ConfigChangeUseCase.kt", i = {0, 0}, l = {C4Constants.LiteCoreError.DELTA_BASE_UNKNOWN}, m = "invokeSuspend", n = {"$this$callbackFlow", "changeListener"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nConfigChangeUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigChangeUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase$configInfoChange$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,36:1\n1009#2,2:37\n1026#2,2:39\n*S KotlinDebug\n*F\n+ 1 ConfigChangeUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ConfigChangeUseCase$configInfoChange$2\n*L\n21#1:37,2\n24#1:39,2\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<v<? super dp.g<HKDLConfigInfo>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(v vVar, dp.g gVar) {
            Object objB = m.b(vVar, gVar);
            boolean z = objB instanceof k.c;
            if (!z) {
                y.a.a(vVar.V(), (Throwable) null, 1, (Object) null);
            }
            if (z) {
                k.e(objB);
                y.a.a(vVar.V(), (Throwable) null, 1, (Object) null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ConfigChangeUseCase configChangeUseCase, dp.a aVar) {
            configChangeUseCase.configInfoRepository.getHkdlConfig().y(aVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ConfigChangeUseCase.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final dp.a aVar = new dp.a() { // from class: com.disney.commerce.hkdlcommercelib.domain.a
                    public final void a(Object obj2) {
                        ConfigChangeUseCase.AnonymousClass2.invokeSuspend$lambda$0(vVar, (dp.g) obj2);
                    }
                };
                ConfigChangeUseCase.this.configInfoRepository.getHkdlConfig().V(aVar);
                final ConfigChangeUseCase configChangeUseCase = ConfigChangeUseCase.this;
                Function0 function0 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.domain.b
                    public final Object invoke() {
                        return ConfigChangeUseCase.AnonymousClass2.invokeSuspend$lambda$1(configChangeUseCase, aVar);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                this.label = 1;
                if (t.b(vVar, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(v<? super dp.g<HKDLConfigInfo>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ConfigChangeUseCase(HKDLConfigInfoRepository hKDLConfigInfoRepository) {
        Intrinsics.checkNotNullParameter(hKDLConfigInfoRepository, "configInfoRepository");
        this.configInfoRepository = hKDLConfigInfoRepository;
    }

    public final Object configInfoChange(Continuation<? super i<? extends dp.g<HKDLConfigInfo>>> continuation) {
        return ln0.k.f(new AnonymousClass2(null));
    }
}
