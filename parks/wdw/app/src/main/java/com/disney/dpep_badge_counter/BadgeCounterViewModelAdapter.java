package com.disney.dpep_badge_counter;

import androidx.lifecycle.m0;
import androidx.lifecycle.q;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.badging.u;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/dpep_badge_counter/BadgeCounterViewModelAdapter;", "Lcom/disney/dpep_badge_counter/BadgeCountProviding;", "Lcom/disney/wdpro/support/badging/u;", "viewModel", "<init>", "(Lcom/disney/wdpro/support/badging/u;)V", "Lkotlin/Function1;", "Lcom/disney/dpep_badge_counter/BadgeCountData;", C4Constants.LogDomain.DEFAULT, "onUpdate", "startObserving", "(Lkotlin/jvm/functions/Function1;)V", "stopObserving", "()V", "Lcom/disney/wdpro/support/badging/u;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "observationJob", "Lkotlinx/coroutines/f2;", "dpep_badge_counter_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class BadgeCounterViewModelAdapter implements BadgeCountProviding {

    @Nullable
    private f2 observationJob;

    @NotNull
    private final p0 scope;

    @NotNull
    private final u viewModel;

    /* JADX INFO: renamed from: com.disney.dpep_badge_counter.BadgeCounterViewModelAdapter$startObserving$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_badge_counter.BadgeCounterViewModelAdapter$startObserving$1", f = "BadgeCounterViewModelAdapter.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ i<Integer> $chatFlow;
        final /* synthetic */ i<Integer> $notificationFlow;
        final /* synthetic */ Function1<BadgeCountData, Unit> $onUpdate;
        final /* synthetic */ i<Integer> $vpwFlow;
        int label;

        /* JADX INFO: renamed from: com.disney.dpep_badge_counter.BadgeCounterViewModelAdapter$startObserving$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/dpep_badge_counter/BadgeCountData;", "notification", C4Constants.LogDomain.DEFAULT, "vpw", "chat"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.dpep_badge_counter.BadgeCounterViewModelAdapter$startObserving$1$1", f = "BadgeCounterViewModelAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00111 extends SuspendLambda implements Function4<Integer, Integer, Integer, Continuation<? super BadgeCountData>, Object> {
            /* synthetic */ int I$0;
            /* synthetic */ int I$1;
            /* synthetic */ int I$2;
            int label;

            C00111(Continuation<? super C00111> continuation) {
                super(4, continuation);
            }

            public final Object invoke(int i, int i2, int i3, Continuation<? super BadgeCountData> continuation) {
                C00111 c00111 = new C00111(continuation);
                c00111.I$0 = i;
                c00111.I$1 = i2;
                c00111.I$2 = i3;
                return c00111.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                int i2 = this.I$1;
                int i3 = this.I$2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new BadgeCountData(i, i2, i3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), (Continuation<? super BadgeCountData>) obj4);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(i<Integer> iVar, i<Integer> iVar2, i<Integer> iVar3, Function1<? super BadgeCountData, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$notificationFlow = iVar;
            this.$vpwFlow = iVar2;
            this.$chatFlow = iVar3;
            this.$onUpdate = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$notificationFlow, this.$vpwFlow, this.$chatFlow, this.$onUpdate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            i<Integer> iVar;
            i<Integer> iVar2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i<Integer> iVar3 = this.$notificationFlow;
                if (iVar3 != null && (iVar = this.$vpwFlow) != null && (iVar2 = this.$chatFlow) != null) {
                    i iVarN = k.n(iVar3, iVar, iVar2, new C00111(null));
                    final Function1<BadgeCountData, Unit> function1 = this.$onUpdate;
                    j jVar = new j() { // from class: com.disney.dpep_badge_counter.BadgeCounterViewModelAdapter.startObserving.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((BadgeCountData) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(BadgeCountData badgeCountData, Continuation<? super Unit> continuation) {
                            function1.invoke(badgeCountData);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (iVarN.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public BadgeCounterViewModelAdapter(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "viewModel");
        this.viewModel = uVar;
        this.scope = q0.a(g1.c().plus(i2.b((f2) null, 1, (Object) null)));
    }

    @Override // com.disney.dpep_badge_counter.BadgeCountProviding
    public void startObserving(@NotNull Function1<? super BadgeCountData, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        m0 m0VarH = this.viewModel.H("BADGE_IN_NOTIFICATION_CENTER");
        i iVarA = m0VarH != null ? q.a(m0VarH) : null;
        m0 m0VarH2 = this.viewModel.H("BADGE_IN_VPW");
        i iVarA2 = m0VarH2 != null ? q.a(m0VarH2) : null;
        m0 m0VarH3 = this.viewModel.H("BADGE_IN_LIVE_CHAT");
        this.observationJob = kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new AnonymousClass1(iVarA, iVarA2, m0VarH3 != null ? q.a(m0VarH3) : null, onUpdate, null), 3, (Object) null);
    }

    @Override // com.disney.dpep_badge_counter.BadgeCountProviding
    public void stopObserving() {
        f2 f2Var = this.observationJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.observationJob = null;
    }
}
