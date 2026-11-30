package com.disney.wdpro.commons.config;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import oo0.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\bJ1\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/config/ChainedRemoteConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "", "chain", "<init>", "(Ljava/util/List;)V", "", "delegates", "([Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "", "T", "", "key", "Ljava/lang/Class;", "clazz", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lpo0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lpo0/i;", "Ljava/util/List;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChainedRemoteConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedRemoteConfiguration.kt\ncom/disney/wdpro/commons/config/ChainedRemoteConfiguration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class ChainedRemoteConfiguration implements RemoteConfiguration {

    @NotNull
    private final List<RemoteConfiguration> chain;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Loo0/v;", "", "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1", f = "ChainedRemoteConfiguration.kt", i = {0, 1, 2, 2}, l = {34, 34, 44}, m = "invokeSuspend", n = {"$this$callbackFlow", "$this$callbackFlow", "$this$callbackFlow", "jobs"}, s = {"L$0", "L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nChainedRemoteConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedRemoteConfiguration.kt\ncom/disney/wdpro/commons/config/ChainedRemoteConfiguration$getAsTypeFlow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1563#2:50\n1634#2,3:51\n1869#2,2:54\n*S KotlinDebug\n*F\n+ 1 ChainedRemoteConfiguration.kt\ncom/disney/wdpro/commons/config/ChainedRemoteConfiguration$getAsTypeFlow$1\n*L\n36#1:50\n36#1:51,3\n45#1:54,2\n*E\n"})
    static final class AnonymousClass1<T> extends SuspendLambda implements Function2<v<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Class<T> $clazz;
        final /* synthetic */ String $key;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Class<T> cls, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$clazz = cls;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(List list) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                f2.a.b((f2) it.next(), (CancellationException) null, 1, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final <T> Object invokeSuspend$resolve(ChainedRemoteConfiguration chainedRemoteConfiguration, String str, Class<T> cls, Continuation<? super T> continuation) {
            return chainedRemoteConfiguration.getAsType(str, cls);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ChainedRemoteConfiguration.this.new AnonymousClass1(this.$key, this.$clazz, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x007c A[LOOP:0: B:20:0x0076->B:22:0x007c, LOOP_END] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00b7, code lost:
        
            if (oo0.t.b(r5, r13, r12) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                r1 = r0
                oo0.v r1 = (oo0.v) r1
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r12.label
                r8 = 3
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L33
                if (r2 == r4) goto L2b
                if (r2 == r3) goto L27
                if (r2 != r8) goto L1f
                java.lang.Object r12 = r12.L$1
                java.util.List r12 = (java.util.List) r12
                kotlin.ResultKt.throwOnFailure(r13)
                goto Lba
            L1f:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L27:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L59
            L2b:
                java.lang.Object r2 = r12.L$1
                oo0.v r2 = (oo0.v) r2
                kotlin.ResultKt.throwOnFailure(r13)
                goto L4b
            L33:
                kotlin.ResultKt.throwOnFailure(r13)
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration r13 = com.disney.wdpro.commons.config.ChainedRemoteConfiguration.this
                java.lang.String r2 = r12.$key
                java.lang.Class<T> r5 = r12.$clazz
                r12.L$0 = r1
                r12.L$1 = r1
                r12.label = r4
                java.lang.Object r13 = invokeSuspend$resolve(r13, r2, r5, r12)
                if (r13 != r0) goto L4a
                goto Lb9
            L4a:
                r2 = r1
            L4b:
                r12.L$0 = r1
                r4 = 0
                r12.L$1 = r4
                r12.label = r3
                java.lang.Object r13 = r2.r(r13, r12)
                if (r13 != r0) goto L59
                goto Lb9
            L59:
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration r13 = com.disney.wdpro.commons.config.ChainedRemoteConfiguration.this
                java.util.List r13 = com.disney.wdpro.commons.config.ChainedRemoteConfiguration.access$getChain$p(r13)
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.lang.String r3 = r12.$key
                java.lang.Class<T> r4 = r12.$clazz
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration r6 = com.disney.wdpro.commons.config.ChainedRemoteConfiguration.this
                java.util.ArrayList r9 = new java.util.ArrayList
                r2 = 10
                int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r13, r2)
                r9.<init>(r2)
                java.util.Iterator r13 = r13.iterator()
            L76:
                boolean r2 = r13.hasNext()
                if (r2 == 0) goto L9f
                java.lang.Object r2 = r13.next()
                com.disney.wdpro.commons.config.RemoteConfiguration r2 = (com.disney.wdpro.commons.config.RemoteConfiguration) r2
                r5 = r1
                com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1 r1 = new com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1
                r7 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7)
                r7 = r3
                r10 = r4
                r11 = r6
                r2 = 3
                r6 = 0
                r4 = r1
                r1 = r5
                r5 = r2
                r2 = 0
                r3 = 0
                kotlinx.coroutines.f2 r2 = kotlinx.coroutines.i.d(r1, r2, r3, r4, r5, r6)
                r5 = r1
                r9.add(r2)
                r3 = r7
                r4 = r10
                r6 = r11
                goto L76
            L9f:
                r5 = r1
                com.disney.wdpro.commons.config.a r13 = new com.disney.wdpro.commons.config.a
                r13.<init>()
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r12.L$0 = r1
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r12.L$1 = r1
                r12.label = r8
                java.lang.Object r12 = oo0.t.b(r5, r13, r12)
                if (r12 != r0) goto Lba
            Lb9:
                return r0
            Lba:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.commons.config.ChainedRemoteConfiguration.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChainedRemoteConfiguration(@NotNull List<? extends RemoteConfiguration> list) {
        Intrinsics.checkNotNullParameter(list, "chain");
        this.chain = list;
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @Nullable
    public <T> T getAsType(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<RemoteConfiguration> it = this.chain.iterator();
        while (it.hasNext()) {
            T t = (T) it.next().getAsType(key, clazz);
            if (t != null) {
                return t;
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    @NotNull
    public <T> po0.i<T> getAsTypeFlow(@NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return po0.k.t(po0.k.f(new AnonymousClass1(key, clazz, null)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChainedRemoteConfiguration(@NotNull RemoteConfiguration... remoteConfigurationArr) {
        this((List<? extends RemoteConfiguration>) ArraysKt.toList(remoteConfigurationArr));
        Intrinsics.checkNotNullParameter(remoteConfigurationArr, "delegates");
    }
}
