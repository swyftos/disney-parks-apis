package com.disney.wdpro.hawkeye.headless.agt.directive.operation;

import com.disney.wdpro.hawkeye.headless.agt.directive.i;
import ct.Gadget;
import ct.HawkeyePeripheralBatteryStatus;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0094@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/operation/a;", StringUtils.EMPTY, "Lct/d;", "Lkotlinx/coroutines/l0;", "dispatcher", "<init>", "(Lkotlinx/coroutines/l0;)V", "parameters", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lwt/a;", "c", "(Lkotlin/Unit;Lct/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends com.disney.wdpro.hawkeye.headless.agt.directive.operation.a<Unit, HawkeyePeripheralBatteryStatus> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.operation.GetBatteryStatusAGTDirectiveOperation", f = "GetBatteryStatusAGTDirectiveOperation.kt", i = {0, 0, 0, 0}, l = {22}, m = "execute", n = {"parameters", "gadget", "directiveExecutor", "gadget"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class a extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.a(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull l0 l0Var) {
        super(l0Var);
        Intrinsics.checkNotNullParameter(l0Var, "dispatcher");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.operation.a
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object a(@NotNull Unit unit, @Nullable Gadget gadget, @Nullable com.disney.wdpro.hawkeye.headless.agt.directive.g gVar, @NotNull Continuation<? super wt.a<HawkeyePeripheralBatteryStatus>> continuation) throws Exception {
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
                throw new Exception(new at.b());
            }
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.GetBatteryStatus getBatteryStatus = new com.disney.wdpro.hawkeye.headless.agt.directive.f.GetBatteryStatus(gadget);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(i.BatteryStatus.class);
                aVar.L$0 = SpillingKt.nullOutSpilledVariable(unit);
                aVar.L$1 = SpillingKt.nullOutSpilledVariable(gadget);
                aVar.L$2 = SpillingKt.nullOutSpilledVariable(gVar);
                aVar.L$3 = SpillingKt.nullOutSpilledVariable(gadget);
                aVar.label = 1;
                objA = gVar.a(getBatteryStatus, orCreateKotlinClass, aVar);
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
                return new wt.a.Failure(((wt.a.Failure) aVar2).getException());
            }
            if (!(aVar2 instanceof wt.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            i.BatteryStatus batteryStatus = (i.BatteryStatus) ((wt.a.Success) aVar2).a();
            return batteryStatus != null ? new wt.a.Success(new HawkeyePeripheralBatteryStatus(batteryStatus.getBatteryStatusEventPayload().getPercentage(), batteryStatus.getBatteryStatusEventPayload().getCharging())) : new wt.a.Failure(new at.a(null, 1, null));
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }
}
