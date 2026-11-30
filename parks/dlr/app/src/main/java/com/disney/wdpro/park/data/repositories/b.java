package com.disney.wdpro.park.data.repositories;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.park.model.About;
import gn.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import ym0.t;
import ym0.v;
import zm0.j;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/data/repositories/b;", "Lcom/disney/wdpro/park/data/repositories/a;", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlinx/coroutines/l0;", "coroutineIODispatcher", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/analytics/o;Lkotlinx/coroutines/l0;)V", "Lzm0/i;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/park/model/About;", "a", "()Lzm0/i;", "Lcom/disney/wdpro/dash/couchbase/w;", "c", "()Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/analytics/o;", "b", "()Lcom/disney/wdpro/analytics/o;", "Lkotlinx/coroutines/l0;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private static final String PRIVACY_AND_LEGAL_ERROR_MESSAGE = "Privacy And Legal Error";

    @NotNull
    private static final String RESULT_ERROR_OR_EMPTY = "Result error or empty";

    @NotNull
    private final l0 coroutineIODispatcher;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final w finderDB;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.data.repositories.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lym0/v;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/park/model/About;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$1", f = "DefaultAboutRepository.kt", i = {0, 0, 0, 0}, l = {38}, m = "invokeSuspend", n = {"$this$callbackFlow", "listener", "couchBaseChannel", "result"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C0009b extends SuspendLambda implements Function2<v<? super g<About>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.park.data.repositories.b$b$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$1$listener$1$1", f = "DefaultAboutRepository.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ v<g<About>> $$this$callbackFlow;
            final /* synthetic */ g<About> $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g<About> gVar, v<? super g<About>> vVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$result = gVar;
                this.$$this$callbackFlow = vVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$result, this.$$this$callbackFlow, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003a  */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$result.z0()) {
                        g<About> gVar = this.$result;
                        Intrinsics.checkNotNull(gVar);
                        if (gVar.isEmpty()) {
                            Boxing.boxInt(e.d(b.RESULT_ERROR_OR_EMPTY, new Object[]{Boxing.boxBoolean(this.$result.isEmpty())}));
                        } else {
                            v<g<About>> vVar = this.$$this$callbackFlow;
                            g<About> gVar2 = this.$result;
                            this.label = 1;
                            if (vVar.p(gVar2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        Boxing.boxInt(e.d(b.RESULT_ERROR_OR_EMPTY, new Object[]{Boxing.boxBoolean(this.$result.isEmpty())}));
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

        C0009b(Continuation<? super C0009b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(v vVar, g gVar) {
            i.d(vVar, (CoroutineContext) null, (r0) null, new a(gVar, vVar, null), 3, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(g gVar, com.disney.wdpro.dash.a aVar) {
            gVar.j0(aVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0009b c0009b = b.this.new C0009b(continuation);
            c0009b.L$0 = obj;
            return c0009b;
        }

        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final com.disney.wdpro.dash.a aVar = new com.disney.wdpro.dash.a() { // from class: com.disney.wdpro.park.data.repositories.c
                    public final void a(Object obj2) {
                        b.C0009b.d(vVar, (g) obj2);
                    }
                };
                com.disney.wdpro.dash.couchbase.i iVarF = b.this.getFinderDB().F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE);
                w finderDB = b.this.getFinderDB();
                Intrinsics.checkNotNull(iVarF);
                final g<About> gVarA = com.disney.wdpro.dash.couchbase.w.a(finderDB, iVarF);
                gVarA.q1(aVar);
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.park.data.repositories.d
                    public final Object invoke() {
                        return b.C0009b.e(gVarA, aVar);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                this.L$2 = SpillingKt.nullOutSpilledVariable(iVarF);
                this.L$3 = SpillingKt.nullOutSpilledVariable(gVarA);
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

        public final Object invoke(v<? super g<About>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lzm0/j;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/park/model/About;", "kotlin.jvm.PlatformType", "", "it", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$2", f = "DefaultAboutRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function3<j<? super g<About>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<? super g<About>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            c cVar = b.this.new c(continuation);
            cVar.L$0 = th;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.this.getCrashHelper().recordHandledException(new Exception(b.PRIVACY_AND_LEGAL_ERROR_MESSAGE, th));
            return Unit.INSTANCE;
        }
    }

    public b(@NotNull w wVar, @NotNull o oVar, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(wVar, "finderDB");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineIODispatcher");
        this.finderDB = wVar;
        this.crashHelper = oVar;
        this.coroutineIODispatcher = l0Var;
    }

    @Override // com.disney.wdpro.park.data.repositories.a
    @NotNull
    public zm0.i<g<About>> a() {
        return k.O(k.h(k.f(new C0009b(null)), new c(null)), this.coroutineIODispatcher);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final w getFinderDB() {
        return this.finderDB;
    }
}
