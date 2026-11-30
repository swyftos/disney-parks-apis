package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import ym0.v;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1", f = "ChainedRemoteConfiguration.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ v<T> $$this$callbackFlow;
    final /* synthetic */ Class<T> $clazz;
    final /* synthetic */ RemoteConfiguration $delegate;
    final /* synthetic */ String $key;
    int label;
    final /* synthetic */ ChainedRemoteConfiguration this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class AnonymousClass1<T> implements zm0.j {
        final /* synthetic */ v<T> $$this$callbackFlow;
        final /* synthetic */ Class<T> $clazz;
        final /* synthetic */ String $key;
        final /* synthetic */ ChainedRemoteConfiguration this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(v<? super T> vVar, ChainedRemoteConfiguration chainedRemoteConfiguration, String str, Class<T> cls) {
            this.$$this$callbackFlow = vVar;
            this.this$0 = chainedRemoteConfiguration;
            this.$key = str;
            this.$clazz = cls;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
        
            if (r8.p(r10, r0) == r1) goto L22;
         */
        @Override // zm0.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1;
            v vVar;
            if (continuation instanceof ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1) {
                chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 = (ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1) continuation;
                int i = chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 = new ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1(this, continuation);
                }
            } else {
                chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 = new ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1(this, continuation);
            }
            Object obj = chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    vVar = (v) chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$1;
                    t = (T) chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            v<T> vVar2 = this.$$this$callbackFlow;
            ChainedRemoteConfiguration chainedRemoteConfiguration = this.this$0;
            String str = this.$key;
            Class<T> cls = this.$clazz;
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(t);
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$1 = vVar2;
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.label = 1;
            Object objInvokeSuspend$resolve = ChainedRemoteConfiguration.AnonymousClass1.invokeSuspend$resolve(chainedRemoteConfiguration, str, cls, chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1);
            if (objInvokeSuspend$resolve != coroutine_suspended) {
                obj = objInvokeSuspend$resolve;
                vVar = vVar2;
            }
            return coroutine_suspended;
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(t);
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.L$1 = null;
            chainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1.label = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1(RemoteConfiguration remoteConfiguration, String str, Class<T> cls, v<? super T> vVar, ChainedRemoteConfiguration chainedRemoteConfiguration, Continuation<? super ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1> continuation) {
        super(2, continuation);
        this.$delegate = remoteConfiguration;
        this.$key = str;
        this.$clazz = cls;
        this.$$this$callbackFlow = vVar;
        this.this$0 = chainedRemoteConfiguration;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1(this.$delegate, this.$key, this.$clazz, this.$$this$callbackFlow, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zm0.i asTypeFlow = this.$delegate.getAsTypeFlow(this.$key, this.$clazz);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$callbackFlow, this.this$0, this.$key, this.$clazz);
            this.label = 1;
            if (asTypeFlow.collect(anonymousClass1, this) == coroutine_suspended) {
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

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
