package com.disney.wdpro.commons.config;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kn0.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\bJ1\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/config/ChainedRemoteConfiguration;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "", "chain", "<init>", "(Ljava/util/List;)V", "", "delegates", "([Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "", "T", "", "key", "Ljava/lang/Class;", "clazz", "getAsType", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "Lln0/i;", "getAsTypeFlow", "(Ljava/lang/String;Ljava/lang/Class;)Lln0/i;", "Ljava/util/List;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChainedRemoteConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChainedRemoteConfiguration.kt\ncom/disney/wdpro/commons/config/ChainedRemoteConfiguration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class ChainedRemoteConfiguration implements RemoteConfiguration {
    private final List<RemoteConfiguration> chain;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkn0/v;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {2, 2, 0})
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
        
            if (kn0.t.b(r5, r13, r12) == r0) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            v vVar;
            String str;
            Class<T> cls;
            ChainedRemoteConfiguration chainedRemoteConfiguration;
            final ArrayList arrayList;
            Iterator<T> it;
            v vVar2 = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChainedRemoteConfiguration chainedRemoteConfiguration2 = ChainedRemoteConfiguration.this;
                String str2 = this.$key;
                Class<T> cls2 = this.$clazz;
                this.L$0 = vVar2;
                this.L$1 = vVar2;
                this.label = 1;
                obj = invokeSuspend$resolve(chainedRemoteConfiguration2, str2, cls2, this);
                if (obj != coroutine_suspended) {
                    vVar = vVar2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                vVar = (v) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                List list = ChainedRemoteConfiguration.this.chain;
                str = this.$key;
                cls = this.$clazz;
                chainedRemoteConfiguration = ChainedRemoteConfiguration.this;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    v vVar3 = vVar2;
                    vVar2 = vVar3;
                    arrayList.add(kotlinx.coroutines.i.d(vVar2, (CoroutineContext) null, (r0) null, new ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1((RemoteConfiguration) it.next(), str, cls, vVar3, chainedRemoteConfiguration, null), 3, (Object) null));
                    str = str;
                    cls = cls;
                    chainedRemoteConfiguration = chainedRemoteConfiguration;
                }
                v vVar4 = vVar2;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.commons.config.a
                    public final Object invoke() {
                        return ChainedRemoteConfiguration.AnonymousClass1.invokeSuspend$lambda$1(arrayList);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar4);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = vVar2;
            this.L$1 = null;
            this.label = 2;
            if (vVar.o(obj, this) != coroutine_suspended) {
                List list2 = ChainedRemoteConfiguration.this.chain;
                str = this.$key;
                cls = this.$clazz;
                chainedRemoteConfiguration = ChainedRemoteConfiguration.this;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    v vVar5 = vVar2;
                    vVar2 = vVar5;
                    arrayList.add(kotlinx.coroutines.i.d(vVar2, (CoroutineContext) null, (r0) null, new ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1((RemoteConfiguration) it.next(), str, cls, vVar5, chainedRemoteConfiguration, null), 3, (Object) null));
                    str = str;
                    cls = cls;
                    chainedRemoteConfiguration = chainedRemoteConfiguration;
                }
                v vVar6 = vVar2;
                Function0 function1 = new Function0() { // from class: com.disney.wdpro.commons.config.a
                    public final Object invoke() {
                        return ChainedRemoteConfiguration.AnonymousClass1.invokeSuspend$lambda$1(arrayList);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar6);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.label = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(v<? super T> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChainedRemoteConfiguration(List<? extends RemoteConfiguration> list) {
        Intrinsics.checkNotNullParameter(list, "chain");
        this.chain = list;
    }

    @Override // com.disney.wdpro.commons.config.RemoteConfiguration
    public <T> T getAsType(String key, Class<T> clazz) {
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
    public <T> ln0.i<T> getAsTypeFlow(String key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return ln0.k.t(ln0.k.f(new AnonymousClass1(key, clazz, null)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChainedRemoteConfiguration(RemoteConfiguration... remoteConfigurationArr) {
        this((List<? extends RemoteConfiguration>) ArraysKt.toList(remoteConfigurationArr));
        Intrinsics.checkNotNullParameter(remoteConfigurationArr, "delegates");
    }
}
