package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import com.disney.wdpro.hawkeye.headless.agt.directive.i;
import ct.Gadget;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.l0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0094@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/a;", StringUtils.EMPTY, StringUtils.EMPTY, "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "enabled", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lwt/a;", "c", "(ZLct/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h extends com.disney.wdpro.hawkeye.headless.agt.directive.operation.a<Boolean, Unit> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetReduceBrightnessOperation", f = "SetReduceBrightnessOperation.kt", i = {0, 0, 0}, l = {23}, m = "execute", n = {"gadget", "directiveExecutor", "enabled"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return h.this.c(false, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull l0 l0Var) {
        super(l0Var);
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
    }

    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.operation.a
    public /* bridge */ /* synthetic */ Object a(Boolean bool, Gadget gadget, com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, Continuation<? super wt.a<? extends Unit>> continuation) {
        return c(bool.booleanValue(), gadget, gVar, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    protected Object c(boolean z, @Nullable Gadget gadget, @Nullable com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull Continuation<? super wt.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (gadget == null) {
                return new wt.a.Failure(new at.b());
            }
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetReducedBrightnessEnabled setReducedBrightnessEnabled = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetReducedBrightnessEnabled(gadget, z);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(i.w.class);
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(gVar);
                aVar.Z$0 = z;
                aVar.label = 1;
                objA = gVar.a(setReducedBrightnessEnabled, orCreateKotlinClass, aVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        wt.a aVar2 = (wt.a) objA;
        if (aVar2 != null) {
            if (aVar2 instanceof wt.a.Failure) {
                return aVar2;
            }
            if (aVar2 instanceof wt.a.Success) {
                return new wt.a.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }
}
