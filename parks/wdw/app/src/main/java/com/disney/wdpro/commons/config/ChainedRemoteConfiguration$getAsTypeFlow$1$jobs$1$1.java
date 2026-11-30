package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import oo0.v;

/* JADX INFO: loaded from: classes35.dex */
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
    static final class AnonymousClass1<T> implements po0.j {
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
        
            if (r8.r(r10, r0) == r1) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r10
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 r0 = (com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 r0 = new com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1
                r0.<init>(r8, r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3e
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6f
            L2c:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L34:
                java.lang.Object r8 = r0.L$1
                oo0.v r8 = (oo0.v) r8
                java.lang.Object r9 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5d
            L3e:
                kotlin.ResultKt.throwOnFailure(r10)
                oo0.v<T> r10 = r8.$$this$callbackFlow
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration r2 = r8.this$0
                java.lang.String r5 = r8.$key
                java.lang.Class<T> r8 = r8.$clazz
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r6
                r0.L$1 = r10
                r0.label = r4
                java.lang.Object r8 = com.disney.wdpro.commons.config.ChainedRemoteConfiguration.AnonymousClass1.access$invokeSuspend$resolve(r2, r5, r8, r0)
                if (r8 != r1) goto L5a
                goto L6e
            L5a:
                r7 = r10
                r10 = r8
                r8 = r7
            L5d:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r9
                r9 = 0
                r0.L$1 = r9
                r0.label = r3
                java.lang.Object r8 = r8.r(r10, r0)
                if (r8 != r1) goto L6f
            L6e:
                return r1
            L6f:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
            po0.i asTypeFlow = this.$delegate.getAsTypeFlow(this.$key, this.$clazz);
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
