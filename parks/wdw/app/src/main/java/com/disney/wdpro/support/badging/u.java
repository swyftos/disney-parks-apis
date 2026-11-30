package com.disney.wdpro.support.badging;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.async_messaging.viewmodels.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/badging/u;", "Lcom/disney/wdpro/support/badging/a;", "badgeCounter", "", "b", "(Lcom/disney/wdpro/support/badging/u;Lcom/disney/wdpro/support/badging/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgm/a;", "repository", "Lkotlinx/coroutines/p0;", "scope", "c", "(Lcom/disney/wdpro/support/badging/u;Lgm/a;Lkotlinx/coroutines/p0;)V", "", "subscriber", "a", "(Lcom/disney/wdpro/support/badging/u;Ljava/lang/String;Lkotlinx/coroutines/p0;)V", "async-messaging_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.viewmodels.a$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.viewmodels.BadgeCounterViewModelExtensionsKt$incrementCounter$1", f = "BadgeCounterViewModelExtensions.kt", i = {}, l = {38, 38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $subscriber;
        final /* synthetic */ com.disney.wdpro.support.badging.u $this_incrementCounter;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.disney.wdpro.support.badging.u uVar, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_incrementCounter = uVar;
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_incrementCounter, this.$subscriber, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
        
            if (com.disney.wdpro.support.badging.u.b(r4, r3, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.support.badging.u uVar;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    str = (String) this.L$1;
                    uVar = (com.disney.wdpro.support.badging.u) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            uVar = this.$this_incrementCounter;
            str = this.$subscriber;
            this.L$0 = uVar;
            this.L$1 = str;
            this.label = 1;
            obj = uVar.M(str, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            com.disney.wdpro.support.badging.a aVar = new com.disney.wdpro.support.badging.a(str, ((Number) obj).intValue() + 1, "");
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.viewmodels.a$b */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.viewmodels.BadgeCounterViewModelExtensionsKt", f = "BadgeCounterViewModelExtensions.kt", i = {0, 0, 0}, l = {Alexa.ErrorResponse.Type.TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE}, m = "setBadgeCounter", n = {"$this$setBadgeCounter", "badgeCounter", "subscriber"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return u.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.async_messaging.viewmodels.a$c */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.viewmodels.BadgeCounterViewModelExtensionsKt$setFromUnreadMessageCount$1", f = "BadgeCounterViewModelExtensions.kt", i = {1}, l = {28, 29}, m = "invokeSuspend", n = {"count"}, s = {"I$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ gm.a $repository;
        final /* synthetic */ String $subscriber;
        final /* synthetic */ com.disney.wdpro.support.badging.u $this_setFromUnreadMessageCount;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(gm.a aVar, com.disney.wdpro.support.badging.u uVar, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$repository = aVar;
            this.$this_setFromUnreadMessageCount = uVar;
            this.$subscriber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$repository, this.$this_setFromUnreadMessageCount, this.$subscriber, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (com.disney.wdpro.support.badging.u.b(r1, r3, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            gm.a aVar = this.$repository;
            this.label = 1;
            obj = aVar.a(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            int iIntValue = ((Number) obj).intValue();
            com.disney.wdpro.support.badging.u uVar = this.$this_setFromUnreadMessageCount;
            com.disney.wdpro.support.badging.a aVar2 = new com.disney.wdpro.support.badging.a(this.$subscriber, iIntValue, "");
            this.I$0 = iIntValue;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void a(@NotNull com.disney.wdpro.support.badging.u uVar, @NotNull String str, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "subscriber");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        i.d(p0Var, (CoroutineContext) null, (r0) null, new a(uVar, str, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object b(@NotNull com.disney.wdpro.support.badging.u uVar, @NotNull com.disney.wdpro.support.badging.a aVar, @NotNull Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            String strC = aVar.c();
            uVar.T(aVar);
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(uVar);
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
            bVar.L$2 = SpillingKt.nullOutSpilledVariable(strC);
            bVar.L$3 = strC;
            bVar.label = 1;
            objM = uVar.M(strC, bVar);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        Objects.toString(objM);
        return Unit.INSTANCE;
    }

    public static final void c(@NotNull com.disney.wdpro.support.badging.u uVar, @NotNull gm.a aVar, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "repository");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        i.d(p0Var, (CoroutineContext) null, (r0) null, new c(aVar, uVar, "BADGE_IN_LIVE_CHAT", null), 3, (Object) null);
    }
}
