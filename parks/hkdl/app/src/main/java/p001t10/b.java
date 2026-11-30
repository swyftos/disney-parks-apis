package p001t10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.model.About;
import dp.g;
import ep.w;
import jr.e;
import kn0.t;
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
import ln0.k;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\rB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0017"}, d2 = {"Lt10/b;", "Lt10/a;", "Lep/w;", "finderDB", "Lqm/n;", "crashHelper", "Lkotlinx/coroutines/l0;", "coroutineIODispatcher", "<init>", "(Lep/w;Lqm/n;Lkotlinx/coroutines/l0;)V", "Lln0/i;", "Ldp/g;", "Lcom/disney/wdpro/park/model/About;", "a", "()Lln0/i;", "Lep/w;", "c", "()Lep/w;", "Lqm/n;", "b", "()Lqm/n;", "Lkotlinx/coroutines/l0;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b implements a {
    private final l0 coroutineIODispatcher;
    private final n crashHelper;
    private final w finderDB;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: t10.b$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkn0/v;", "Ldp/g;", "Lcom/disney/wdpro/park/model/About;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Lkn0/v;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$1", f = "DefaultAboutRepository.kt", i = {0, 0, 0, 0}, l = {38}, m = "invokeSuspend", n = {"$this$callbackFlow", "listener", "couchBaseChannel", "result"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class v extends SuspendLambda implements Function2<kn0.v<? super g<About>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: t10.b$b$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$1$listener$1$1", f = "DefaultAboutRepository.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ kn0.v<g<About>> $$this$callbackFlow;
            final /* synthetic */ g<About> $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g<About> gVar, kn0.v<? super g<About>> vVar, Continuation<? super a> continuation) {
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
                            Boxing.boxInt(e.c("Result error or empty", new Object[]{Boxing.boxBoolean(this.$result.isEmpty())}));
                        } else {
                            kn0.v<g<About>> vVar = this.$$this$callbackFlow;
                            g<About> gVar2 = this.$result;
                            this.label = 1;
                            if (vVar.o(gVar2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        Boxing.boxInt(e.c("Result error or empty", new Object[]{Boxing.boxBoolean(this.$result.isEmpty())}));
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

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(g gVar, dp.a aVar) {
            gVar.y(aVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(kn0.v vVar, g gVar) {
            i.d(vVar, (CoroutineContext) null, (r0) null, new a(gVar, vVar, null), 3, (Object) null);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = b.this.new v(continuation);
            vVar.L$0 = obj;
            return vVar;
        }

        public final Object invokeSuspend(Object obj) {
            final kn0.v vVar = (kn0.v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final dp.a aVar = new dp.a() { // from class: t10.c
                    public final void a(Object obj2) {
                        b.v.invokeSuspend$lambda$0(vVar, (g) obj2);
                    }
                };
                ep.i iVarF = b.this.getFinderDB().F(ep.i.a.EXPERIENCE);
                w finderDB = b.this.getFinderDB();
                Intrinsics.checkNotNull(iVarF);
                final g<About> gVarA = ep.w.a(finderDB, iVarF);
                gVarA.V(aVar);
                Function0 function0 = new Function0() { // from class: t10.d
                    public final Object invoke() {
                        return b.v.d(gVarA, aVar);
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

        public final Object invoke(kn0.v<? super g<About>> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: t10.b$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lln0/j;", "Ldp/g;", "Lcom/disney/wdpro/park/model/About;", "kotlin.jvm.PlatformType", "", "it", "", "<anonymous>", "(Lln0/j;Ljava/lang/Throwable;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.data.repositories.DefaultAboutRepository$getPrivacyAndLegal$2", f = "DefaultAboutRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class j extends SuspendLambda implements Function3<ln0.j<? super g<About>>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ln0.j<? super g<About>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            j jVar2 = b.this.new j(continuation);
            jVar2.L$0 = th;
            return jVar2.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b.this.getCrashHelper().recordHandledException(new Exception("Privacy And Legal Error", th));
            return Unit.INSTANCE;
        }
    }

    public b(w wVar, n nVar, l0 l0Var) {
        Intrinsics.checkNotNullParameter(wVar, "finderDB");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineIODispatcher");
        this.finderDB = wVar;
        this.crashHelper = nVar;
        this.coroutineIODispatcher = l0Var;
    }

    @Override // p001t10.a
    public ln0.i<g<About>> a() {
        return k.N(k.h(k.f(new v(null)), new j(null)), this.coroutineIODispatcher);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final n getCrashHelper() {
        return this.crashHelper;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final w getFinderDB() {
        return this.finderDB;
    }
}
