package com.disney.wdpro.park.fragments;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.model.About;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/fragments/j2;", "Landroidx/lifecycle/r1;", "Lt10/a;", "aboutRepository", "<init>", "(Lt10/a;)V", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/park/fragments/g2;", "privacyAndLegacyUiState", "Lkotlinx/coroutines/flow/StateFlow;", "E", "()Lkotlinx/coroutines/flow/StateFlow;", "getPrivacyAndLegacyUiState$annotations", "()V", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrivacyAndLegalViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyAndLegalViewModel.kt\ncom/disney/wdpro/park/fragments/PrivacyAndLegalViewModel\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,41:1\n189#2:42\n*S KotlinDebug\n*F\n+ 1 PrivacyAndLegalViewModel.kt\ncom/disney/wdpro/park/fragments/PrivacyAndLegalViewModel\n*L\n21#1:42\n*E\n"})
public final class j2 extends androidx.lifecycle.r1 {
    private final StateFlow<g2> privacyAndLegacyUiState;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lln0/j;", "Lcom/disney/wdpro/park/fragments/g2$b;", "", "<anonymous>", "(Lln0/j;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.PrivacyAndLegalViewModel$privacyAndLegacyUiState$1$1", f = "PrivacyAndLegalViewModel.kt", i = {0}, l = {23}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<ln0.j<? super g2.Success>, Continuation<? super Unit>, Object> {
        final /* synthetic */ dp.g<About> $it;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(dp.g<About> gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$it = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.$it, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            ln0.j jVar = (ln0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object objFirst = CollectionsKt.first(this.$it);
                Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                g2.Success success = new g2.Success((About) objFirst);
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.label = 1;
                if (jVar.emit(success, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super g2.Success> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, d2 = {"R", "T", "Lln0/j;", "it", "", "<anonymous>"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.fragments.PrivacyAndLegalViewModel$special$$inlined$flatMapLatest$1", f = "PrivacyAndLegalViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 PrivacyAndLegalViewModel.kt\ncom/disney/wdpro/park/fragments/PrivacyAndLegalViewModel\n*L\n1#1,189:1\n22#2,3:190\n*E\n"})
    public static final class c extends SuspendLambda implements Function3<ln0.j<? super g2.Success>, dp.g<About>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public c(Continuation continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ln0.j<? super g2.Success> jVar, dp.g<About> gVar, Continuation<? super Unit> continuation) {
            c cVar = new c(continuation);
            cVar.L$0 = jVar;
            cVar.L$1 = gVar;
            return cVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar = (ln0.j) this.L$0;
                Object obj2 = this.L$1;
                ln0.i iVarJ = ln0.k.J(new b((dp.g) obj2, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                this.label = 1;
                if (ln0.k.x(jVar, iVarJ, this) == coroutine_suspended) {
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
    }

    public j2(p001t10.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "aboutRepository");
        this.privacyAndLegacyUiState = ln0.k.c0(ln0.k.f0(aVar.a(), new c(null)), androidx.lifecycle.s1.a(this), ln0.n0.a.b(ln0.n0.a, 5000L, 0L, 2, (Object) null), g2.a.INSTANCE);
    }

    public final StateFlow<g2> E() {
        return this.privacyAndLegacyUiState;
    }
}
