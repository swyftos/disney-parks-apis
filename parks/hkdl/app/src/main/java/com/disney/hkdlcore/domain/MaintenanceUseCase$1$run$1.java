package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.RemoteMaintenanceDataSource;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import java.util.Objects;
import jr.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.domain.MaintenanceUseCase$1$run$1", f = "MaintenanceUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {C4Constants.LiteCoreError.UNUSED, 40}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MaintenanceUseCase$1$run$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "commerceMaintenance", "$i$a$-runCatching-MaintenanceUseCase$1$run$1$1"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "I$0"}, v = 1)
final class MaintenanceUseCase$1$run$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MaintenanceUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MaintenanceUseCase$1$run$1(MaintenanceUseCase maintenanceUseCase, Continuation<? super MaintenanceUseCase$1$run$1> continuation) {
        super(2, continuation);
        this.this$0 = maintenanceUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MaintenanceUseCase$1$run$1 maintenanceUseCase$1$run$1 = new MaintenanceUseCase$1$run$1(this.this$0, continuation);
        maintenanceUseCase$1$run$1.L$0 = obj;
        return maintenanceUseCase$1$run$1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9 A[Catch: all -> 0x00e0, TryCatch #0 {all -> 0x00e0, blocks: (B:7:0x001f, B:26:0x00a5, B:28:0x00a9, B:29:0x00b0, B:12:0x0036, B:19:0x0067, B:21:0x006b, B:22:0x0072, B:15:0x0044), top: B:38:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Throwable th;
        MaintenanceUseCase maintenanceUseCase;
        Object maintenance;
        p0 p0Var;
        int i;
        MaintenanceUseCase maintenanceUseCase2;
        Boolean bool;
        p0 p0Var2 = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                maintenanceUseCase = this.this$0;
                Result.Companion companion = Result.Companion;
                RemoteMaintenanceDataSource remoteMaintenanceDataSource = maintenanceUseCase.remoteMaintenanceDataSource;
                MaintenanceDomain maintenanceDomain = MaintenanceDomain.COMMERCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = maintenanceUseCase;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.I$0 = 0;
                this.label = 1;
                maintenance = remoteMaintenanceDataSource.getMaintenance(maintenanceDomain, this);
                if (maintenance != coroutine_suspended) {
                    p0Var = p0Var2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                int i3 = this.I$0;
                p0 p0Var3 = (p0) this.L$2;
                MaintenanceUseCase maintenanceUseCase3 = (MaintenanceUseCase) this.L$1;
                ResultKt.throwOnFailure(obj);
                maintenance = obj;
                maintenanceUseCase = maintenanceUseCase3;
                p0Var = p0Var3;
                i = i3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                maintenanceUseCase2 = (MaintenanceUseCase) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            bool = (Boolean) obj;
            if (bool != null) {
                maintenanceUseCase2._isFulfillmentMaintenance.setValue(bool);
            }
            obj2 = Result.constructor-impl(Boxing.boxInt(e.a("Fulfillment maintenance response=" + bool + "; value=" + maintenanceUseCase2._isFulfillmentMaintenance.getValue(), new Object[0])));
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                th.getLocalizedMessage();
            }
            return Unit.INSTANCE;
            Boolean bool2 = (Boolean) maintenance;
            if (bool2 != null) {
                maintenanceUseCase._isCommerceMaintenance.setValue(bool2);
            }
            Objects.toString(maintenanceUseCase._isCommerceMaintenance.getValue());
            RemoteMaintenanceDataSource remoteMaintenanceDataSource2 = maintenanceUseCase.remoteMaintenanceDataSource;
            MaintenanceDomain maintenanceDomain2 = MaintenanceDomain.FULFILLMENT;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
            this.L$1 = maintenanceUseCase;
            this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$3 = SpillingKt.nullOutSpilledVariable(bool2);
            this.I$0 = i;
            this.label = 2;
            Object maintenance2 = remoteMaintenanceDataSource2.getMaintenance(maintenanceDomain2, this);
            if (maintenance2 != coroutine_suspended) {
                MaintenanceUseCase maintenanceUseCase4 = maintenanceUseCase;
                obj = maintenance2;
                maintenanceUseCase2 = maintenanceUseCase4;
                bool = (Boolean) obj;
                if (bool != null) {
                    maintenanceUseCase2._isFulfillmentMaintenance.setValue(bool);
                }
                obj2 = Result.constructor-impl(Boxing.boxInt(e.a("Fulfillment maintenance response=" + bool + "; value=" + maintenanceUseCase2._isFulfillmentMaintenance.getValue(), new Object[0])));
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    th.getLocalizedMessage();
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
