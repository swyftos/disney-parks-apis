package com.disney.wdpro.park.dashsecure;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.k;
import ym0.t;
import ym0.v;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0\u000e\"\u0004\b\u0001\u0010\u00012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/dashsecure/g;", "E", "", "<init>", "()V", "Lym0/k;", "", "result", "", "className", "c", "(Ljava/lang/Object;Ljava/lang/String;)V", "Lcom/disney/wdpro/dash/g;", "cbResult", "Lzm0/i;", "Lkotlin/Result;", "b", "(Lcom/disney/wdpro/dash/g;)Lzm0/i;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g<E> {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "Lym0/v;", "Lkotlin/Result;", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashsecure.CBResultFlow$asFlow$1", f = "CBResultFlow.kt", i = {0, 0, 0, 0}, l = {39}, m = "invokeSuspend", n = {"$this$callbackFlow", "it", "listener", "$i$a$-let-CBResultFlow$asFlow$1$1"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<v<? super Result<? extends E>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.disney.wdpro.dash.g<E> $cbResult;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ g<E> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.disney.wdpro.dash.g<E> gVar, g<E> gVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$cbResult = gVar;
            this.this$0 = gVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(g gVar, v vVar, com.disney.wdpro.dash.g gVar2) {
            Object objFirstOrNull;
            if (gVar2 == null || (objFirstOrNull = CollectionsKt.firstOrNull(gVar2)) == null) {
                Result.Companion companion = Result.Companion;
                gVar.c(vVar.e(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new b("The CB document is null"))))), "AccessDocumentException");
            } else {
                Object objE = vVar.e(Result.box-impl(Result.constructor-impl(objFirstOrNull)));
                String simpleName = objFirstOrNull.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                gVar.c(objE, simpleName);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(com.disney.wdpro.dash.g gVar, com.disney.wdpro.dash.a aVar) {
            gVar.j0(aVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.$cbResult, this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final com.disney.wdpro.dash.g<E> gVar = this.$cbResult;
                if (gVar != null) {
                    final g<E> gVar2 = this.this$0;
                    final com.disney.wdpro.dash.a aVar = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.dashsecure.e
                        public final void a(Object obj2) {
                            g.a.d(gVar2, vVar, (com.disney.wdpro.dash.g) obj2);
                        }
                    };
                    gVar.q1(aVar);
                    Function0 function0 = new Function0() { // from class: com.disney.wdpro.park.dashsecure.f
                        public final Object invoke() {
                            return g.a.e(gVar, aVar);
                        }
                    };
                    this.L$0 = vVar;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.I$0 = 0;
                    this.label = 1;
                    if (t.b(vVar, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    g<E> gVar3 = this.this$0;
                    Result.Companion companion = Result.Companion;
                    gVar3.c(vVar.e(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new com.disney.wdpro.park.dashsecure.a("The CB result is null"))))), "AccessDatabaseException");
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(v<? super Result<? extends E>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Object result, String className) {
        k.j(result);
        if (k.i(result)) {
            new RuntimeException("trySend isFailure");
        }
        if (k.h(result)) {
            new RuntimeException("trySend isClosed");
        }
    }

    @NotNull
    public final <E> i<Result<E>> b(@Nullable com.disney.wdpro.dash.g<E> cbResult) {
        return zm0.k.f(new a(cbResult, this, null));
    }
}
