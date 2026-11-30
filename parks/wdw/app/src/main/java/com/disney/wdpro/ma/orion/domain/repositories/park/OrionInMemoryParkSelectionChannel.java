package com.disney.wdpro.ma.orion.domain.repositories.park;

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
import wo0.a;
import wo0.g;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionInMemoryParkSelectionChannel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/park/OrionParkPreselectionChannel;", "<init>", "()V", "", "parkId", "", "put", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "Lwo0/a;", "parkIdMutex", "Lwo0/a;", "latestParkId", "Ljava/lang/String;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    static final class C01321 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01321(Continuation<? super C01321> continuation) {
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
    static final class C01331 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01331(Continuation<? super C01331> continuation) {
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
            aVar.E((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel
    @Nullable
    public Object peek(@NotNull Continuation<? super String> continuation) {
        C01321 c01321;
        a aVar;
        if (continuation instanceof C01321) {
            c01321 = (C01321) continuation;
            int i = c01321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01321.label = i - Integer.MIN_VALUE;
            } else {
                c01321 = new C01321(continuation);
            }
        } else {
            c01321 = new C01321(continuation);
        }
        Object obj = c01321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar2 = this.parkIdMutex;
            c01321.L$0 = aVar2;
            c01321.I$0 = 0;
            c01321.label = 1;
            if (aVar2.q((Object) null, c01321) == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c01321.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return this.latestParkId;
        } finally {
            aVar.E((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel
    @Nullable
    public Object put(@Nullable String str, @NotNull Continuation<? super Unit> continuation) {
        C01331 c01331;
        a aVar;
        if (continuation instanceof C01331) {
            c01331 = (C01331) continuation;
            int i = c01331.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01331.label = i - Integer.MIN_VALUE;
            } else {
                c01331 = new C01331(continuation);
            }
        } else {
            c01331 = new C01331(continuation);
        }
        Object obj = c01331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01331.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar = this.parkIdMutex;
            c01331.L$0 = str;
            c01331.L$1 = aVar;
            c01331.I$0 = 0;
            c01331.label = 1;
            if (aVar.q((Object) null, c01331) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) c01331.L$1;
            String str2 = (String) c01331.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar2;
            str = str2;
        }
        try {
            this.latestParkId = str;
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            aVar.E((Object) null);
        }
    }
}
