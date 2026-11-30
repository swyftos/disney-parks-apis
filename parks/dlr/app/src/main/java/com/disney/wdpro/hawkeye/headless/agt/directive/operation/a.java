package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import ct.Gadget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086B¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH¤@¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/a;", "P", "R", StringUtils.EMPTY, "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "parameters", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lwt/a;", "b", "(Ljava/lang/Object;Lct/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/l0;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a<P, R> {

    @NotNull
    private final l0 coroutineDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.operation.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.AGTDirectiveOperation", f = "AGTDirectiveOperation.kt", i = {0, 0, 0}, l = {16}, m = "invoke", n = {"parameters", "gadget", "directiveExecutor"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C0036a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ a<P, R> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0036a(a<? super P, R> aVar, Continuation<? super C0036a> continuation) {
            super(continuation);
            this.this$0 = aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.b(null, null, null, this);
        }
    }

    public a(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.coroutineDispatcher = l0Var;
    }

    @Nullable
    protected abstract Object a(P p, @Nullable Gadget gadget, @Nullable com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull Continuation<? super wt.a<? extends R>> continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(P p, @Nullable Gadget gadget, @Nullable com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull Continuation<? super wt.a<? extends R>> continuation) {
        C0036a c0036a;
        if (continuation instanceof C0036a) {
            c0036a = (C0036a) continuation;
            int i = c0036a.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0036a.label = i - Integer.MIN_VALUE;
            } else {
                c0036a = new C0036a(this, continuation);
            }
        } else {
            c0036a = new C0036a(this, continuation);
        }
        Object objA = c0036a.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0036a.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                c0036a.L$0 = SpillingKt.nullOutSpilledVariable(p);
                c0036a.L$1 = SpillingKt.nullOutSpilledVariable(gadget);
                c0036a.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                c0036a.label = 1;
                objA = a(p, gadget, gVar, c0036a);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            return (wt.a) objA;
        } catch (Exception e) {
            return new wt.a.Failure(new Exception(e));
        }
    }
}
