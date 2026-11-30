package com.disney.wdpro.ma.orion.domain.repositories.park;

import gn0.a;
import gn0.g;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "<init>", "()V", "", "parkId", "", "put", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "Lgn0/a;", "parkIdMutex", "Lgn0/a;", "latestParkId", "Ljava/lang/String;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionParkPreselectionChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkPreselectionChannel.kt\ncom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,47:1\n116#2,11:48\n116#2,11:59\n116#2,11:70\n*S KotlinDebug\n*F\n+ 1 OrionParkPreselectionChannel.kt\ncom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel\n*L\n27#1:48,11\n33#1:59,11\n41#1:70,11\n*E\n"})
public final class OrionInMemoryParkSelectionChannel implements OrionParkPreselectionChannel {

    @Nullable
    private String latestParkId;

    @NotNull
    private final a parkIdMutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel$consume$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel", f = "OrionParkPreselectionChannel.kt", i = {0, 0}, l = {53}, m = "consume", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionInMemoryParkSelectionChannel.this.consume(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel$peek$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel", f = "OrionParkPreselectionChannel.kt", i = {0, 0}, l = {53}, m = "peek", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00901 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00901(Continuation<? super C00901> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionInMemoryParkSelectionChannel.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel$put$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.park.OrionInMemoryParkSelectionChannel", f = "OrionParkPreselectionChannel.kt", i = {0, 0, 0}, l = {53}, m = "put", n = {"parkId", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C00911 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00911(Continuation<? super C00911> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionInMemoryParkSelectionChannel.this.put(null, this);
        }
    }

    @Inject
    public OrionInMemoryParkSelectionChannel() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel
    @Nullable
    public Object consume(@NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        a aVar;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = this.parkIdMutex;
            anonymousClass1.L$0 = aVar2;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (aVar2.q((Object) null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            String str = this.latestParkId;
            this.latestParkId = null;
            return str;
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel
    @Nullable
    public Object peek(@NotNull Continuation<? super String> continuation) {
        C00901 c00901;
        a aVar;
        if (continuation instanceof C00901) {
            c00901 = (C00901) continuation;
            int i = c00901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00901.label = i - Integer.MIN_VALUE;
            } else {
                c00901 = new C00901(continuation);
            }
        } else {
            c00901 = new C00901(continuation);
        }
        Object obj = c00901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00901.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = this.parkIdMutex;
            c00901.L$0 = aVar2;
            c00901.I$0 = 0;
            c00901.label = 1;
            if (aVar2.q((Object) null, c00901) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c00901.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return this.latestParkId;
        } finally {
            aVar.u((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel
    @Nullable
    public Object put(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C00911 c00911;
        a aVar;
        if (continuation instanceof C00911) {
            c00911 = (C00911) continuation;
            int i = c00911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00911.label = i - Integer.MIN_VALUE;
            } else {
                c00911 = new C00911(continuation);
            }
        } else {
            c00911 = new C00911(continuation);
        }
        Object obj = c00911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00911.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.parkIdMutex;
            c00911.L$0 = str;
            c00911.L$1 = aVar;
            c00911.I$0 = 0;
            c00911.label = 1;
            if (aVar.q((Object) null, c00911) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) c00911.L$1;
            String str2 = (String) c00911.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            str = str2;
        }
        try {
            this.latestParkId = str;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.u((Object) null);
        }
    }
}
